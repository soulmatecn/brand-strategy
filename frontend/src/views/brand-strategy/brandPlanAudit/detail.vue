<template>
  <div class="brand-plan-audit-detail">
    <!-- 头部信息 -->
    <el-descriptions :column="4" border class="detail-header">
      <el-descriptions-item label="规划名称">{{ headerInfo.planName }}</el-descriptions-item>
      <el-descriptions-item label="地市">{{ headerInfo.regionName }}</el-descriptions-item>
      <el-descriptions-item label="状态">
        <el-tag :type="getStatusType(headerInfo.status)">{{ getStatusLabel(headerInfo.status) }}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="创建人">{{ headerInfo.createUser }}</el-descriptions-item>
    </el-descriptions>

    <!-- 规划数据（只读） -->
    <div class="section">
      <h4>五年规划销量（单位：万支）</h4>
      <el-table :data="planData" border stripe size="small">
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="cartonCode" label="品规条码" width="150" />
        <el-table-column prop="productName" label="品规名称" width="180" />
        <el-table-column
          v-for="year in planYears"
          :key="'plan_' + year"
          :prop="'plan_' + year"
          :label="year + '年规划'"
          width="120"
        />
      </el-table>
    </div>

    <!-- 审批操作 -->
    <div class="audit-form">
      <h4>审批意见</h4>
      <el-form :model="auditForm" label-width="100px">
        <el-form-item label="审批操作">
          <el-radio-group v-model="auditForm.action">
            <el-radio label="approve">通过</el-radio>
            <el-radio label="reject">驳回</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="意见说明">
          <el-input
            v-model="auditForm.opinion"
            type="textarea"
            :rows="3"
            :placeholder="auditForm.action === 'reject' ? '请输入驳回原因' : '请输入审批意见'"
          />
        </el-form-item>
      </el-form>
    </div>

    <!-- 操作按钮 -->
    <div class="footer-btn">
      <el-button type="primary" @click="handleAudit">确认</el-button>
      <el-button @click="handleClose">关闭</el-button>
    </div>
  </div>
</template>

<script>
import { getDetail } from '@/api/brand-strategy/brandPlanReport';
import { approve, reject } from '@/api/brand-strategy/brandPlanAudit';

export default {
  name: 'BrandPlanAuditDetail',
  props: {
    planId: {
      type: [String, Number],
      required: true,
    },
  },
  emits: ['refresh', 'close'],
  data() {
    return {
      headerInfo: {},
      planData: [],
      planYears: [],
      auditForm: {
        action: 'approve',
        opinion: '',
      },
    };
  },
  mounted() {
    this.loadDetail();
  },
  methods: {
    loadDetail() {
      getDetail(this.planId).then((res) => {
        const data = res.data.data;
        this.headerInfo = {
          planName: data.planName,
          regionName: data.regionName,
          status: data.status,
          createUser: data.createUser,
        };
        this.planYears = data.planYears || [];
        this.planData = (data.products || []).map((p) => {
          const row = {
            cartonCode: p.cartonCode,
            productName: p.productName,
          };
          (data.planItems || []).forEach((item) => {
            if (item.cartonCode === p.cartonCode) {
              row['plan_' + item.year] = item.reportQty;
            }
          });
          return row;
        });
      });
    },
    getStatusLabel(status) {
      const map = {
        '00': '待填报',
        '01': '保存',
        '02': '待区域审核',
        '03': '区域驳回',
        '04': '区域已审核',
      };
      return map[status] || status;
    },
    getStatusType(status) {
      const map = {
        '00': 'info',
        '01': 'success',
        '02': 'warning',
        '03': 'danger',
        '04': 'success',
      };
      return map[status] || '';
    },
    handleAudit() {
      if (!this.auditForm.opinion) {
        this.$message.warning('请输入审批意见');
        return;
      }
      const action = this.auditForm.action === 'approve' ? approve : reject;
      action({
        id: this.planId,
        opinion: this.auditForm.opinion,
      }).then(() => {
        this.$message.success('审批成功');
        this.$emit('refresh');
        this.$emit('close');
      });
    },
    handleClose() {
      this.$emit('close');
    },
  },
};
</script>

<style scoped>
.brand-plan-audit-detail {
  padding: 20px;
}
.detail-header {
  margin-bottom: 20px;
}
.section {
  margin-bottom: 20px;
}
.section h4 {
  margin-bottom: 10px;
  color: #409eff;
}
.audit-form {
  margin-bottom: 20px;
  padding: 20px;
  border: 1px solid #ebeef5;
  border-radius: 4px;
}
.audit-form h4 {
  margin-bottom: 15px;
  color: #409eff;
}
.footer-btn {
  text-align: center;
  margin-top: 20px;
}
</style>
