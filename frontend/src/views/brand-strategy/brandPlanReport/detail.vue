<template>
  <div class="brand-plan-report-detail">
    <!-- 头部信息 -->
    <el-descriptions :column="4" border class="detail-header">
      <el-descriptions-item label="规划起始年份">{{ headerInfo.startYear }}</el-descriptions-item>
      <el-descriptions-item label="截止年份">{{ headerInfo.endYear }}</el-descriptions-item>
      <el-descriptions-item label="地市">{{ headerInfo.regionName }}</el-descriptions-item>
      <el-descriptions-item label="状态">
        <el-tag :type="getStatusType(headerInfo.status)">{{ getStatusLabel(headerInfo.status) }}</el-tag>
      </el-descriptions-item>
    </el-descriptions>

    <!-- 历史参考区域 -->
    <div class="section">
      <h4>历史参考销量（不可编辑）</h4>
      <el-table :data="historyData" border stripe size="small">
        <el-table-column prop="year" label="年份" width="100" />
        <el-table-column
          v-for="col in productColumns"
          :key="col.prop"
          :prop="col.prop"
          :label="col.label"
          width="120"
        />
      </el-table>
    </div>

    <!-- 规划区域 -->
    <div class="section">
      <h4>规划销量（单位：万支）</h4>
      <el-table
        :data="planData"
        border
        stripe
        size="small"
        :editabel="!readonly"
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
            <span v-else>{{ row['plan_' + year] }}</span>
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
import { getDetail, save, submit, getHistory } from '@/api/brand-strategy/brandPlanReport';

export default {
  name: 'BrandPlanReportDetail',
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
        regionName: '',
        status: '00',
      },
      historyData: [],
      productColumns: [],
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
        // 头部信息
        this.headerInfo = {
          startYear: data.startYear,
          endYear: data.endYear,
          regionName: data.regionName,
          status: data.status,
        };
        // 规划年份
        this.planYears = data.planYears || [];
        // 品规列
        this.productColumns = (data.products || []).map((p) => ({
          label: p.productName,
          prop: 'product_' + p.cartonCode,
        }));
        // 历史数据
        this.historyData = data.history || [];
        // 规划数据
        this.planData = (data.products || []).map((p) => {
          const row = {
            id: p.id,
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
              reportQty: row['plan_' + year],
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
.brand-plan-report-detail {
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
