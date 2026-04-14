<template>
  <div class="brand-plan-detail">
    <!-- 头部信息 -->
    <el-descriptions :column="3" border class="detail-header">
      <el-descriptions-item label="规划起始年份">{{ headerInfo.startYear }}</el-descriptions-item>
      <el-descriptions-item label="截止年份">{{ headerInfo.endYear }}</el-descriptions-item>
      <el-descriptions-item label="状态">
        <el-tag :type="getStatusType(headerInfo.status)">{{ getStatusLabel(headerInfo.status) }}</el-tag>
      </el-descriptions-item>
    </el-descriptions>

    <!-- 省级参考数据 -->
    <div class="section">
      <h4>省级汇总参考数据（仅供参考）</h4>
      <el-table :data="provinceData" border stripe size="small">
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="cartonCode" label="品规条码" width="150" />
        <el-table-column prop="productName" label="品规名称" width="180" />
        <el-table-column
          v-for="year in planYears"
          :key="'province_' + year"
          :prop="'province_' + year"
          :label="year + '年汇总'"
          width="120"
        />
      </el-table>
    </div>

    <!-- 品牌部规划区域 -->
    <div class="section">
      <h4>品牌部规划销量（单位：万支）</h4>
      <el-table
        :data="planData"
        border
        stripe
        size="small"
        @cell-edit="handleCellEdit"
      >
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="cartonCode" label="品规条码" width="150" />
        <el-table-column prop="productName" label="品规名称" width="180" />
        <el-table-column
          v-for="year in planYears"
          :key="'plan_' + year"
          :prop="'plan_' + year"
          :label="year + '年规划'"
          width="120"
        >
          <template #default="{ row }">
            <el-input-number
              v-if="!readonly"
              v-model="row['plan_' + year]"
              :min="0"
              :step="10"
              size="small"
              controls-position="right"
            />
            <span v-else>{{ row['plan_' + year] || '-' }}</span>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 操作按钮 -->
    <div class="footer-btn">
      <el-button v-if="!readonly" type="primary" @click="handleSave">保存</el-button>
      <el-button v-if="!readonly && headerInfo.status !== '02'" type="success" @click="handleSubmit">提交</el-button>
      <el-button @click="handleClose">关闭</el-button>
    </div>
  </div>
</template>

<script>
import { getDetail, save, submit, getProvinceSummary } from '@/api/brand-strategy/brandPlan';

export default {
  name: 'BrandPlanDetail',
  props: {
    planId: {
      type: [String, Number],
      required: true,
    },
    readonly: {
      type: Boolean,
      default: false,
    },
  },
  emits: ['refresh', 'close'],
  data() {
    return {
      headerInfo: {
        startYear: '',
        endYear: '',
        status: '00',
      },
      provinceData: [],
      planData: [],
      planYears: [],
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
          startYear: data.startYear,
          endYear: data.endYear,
          status: data.status,
        };
        this.planYears = data.planYears || [];

        // 省级汇总数据
        this.provinceData = (data.products || []).map((p) => {
          const row = {
            cartonCode: p.cartonCode,
            productName: p.productName,
          };
          (data.provinceSummary || []).forEach((item) => {
            if (item.cartonCode === p.cartonCode) {
              row['province_' + item.year] = item.totalQty;
            }
          });
          return row;
        });

        // 品牌部规划数据
        this.planData = (data.products || []).map((p) => {
          const row = {
            id: p.id,
            cartonCode: p.cartonCode,
            productName: p.productName,
          };
          // 默认填充省级汇总值
          (data.provinceSummary || []).forEach((item) => {
            if (item.cartonCode === p.cartonCode) {
              row['plan_' + item.year] = item.totalQty;
            }
          });
          // 覆盖为实际规划值
          (data.planItems || []).forEach((item) => {
            if (item.cartonCode === p.cartonCode) {
              row['plan_' + item.year] = item.saleQty;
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
        '02': '待审核',
        '03': '驳回',
        '04': '已审核',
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
    handleCellEdit(row, column, cell, event) {
      // 行内编辑处理
    },
    handleSave() {
      const planItems = [];
      this.planData.forEach((row) => {
        this.planYears.forEach((year) => {
          if (row['plan_' + year] !== undefined) {
            planItems.push({
              cartonCode: row.cartonCode,
              year: year,
              saleQty: row['plan_' + year],
            });
          }
        });
      });
      save({
        id: this.planId,
        items: planItems,
      }).then(() => {
        this.$message.success('保存成功');
        this.$emit('refresh');
      });
    },
    handleSubmit() {
      this.$confirm('提交后将锁定数据，确定要提交吗?', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }).then(() => {
        submit(this.planId).then(() => {
          this.$message.success('提交成功');
          this.$emit('refresh');
          this.$emit('close');
        });
      });
    },
    handleClose() {
      this.$emit('close');
    },
  },
};
</script>

<style scoped>
.brand-plan-detail {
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
.footer-btn {
  text-align: center;
  margin-top: 20px;
}
</style>
