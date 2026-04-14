<template>
  <basic-container>
    <avue-crud
      ref="crud"
      :data="data"
      :option="option"
      :table-loading="loading"
      v-model="form"
      v-model:page="page"
      v-model:search="search"
      @search-change="searchChange"
      @search-reset="searchReset"
      @refresh-change="refreshChange"
      @on-load="onLoad"
      @row-click="rowClick"
    />
    <el-dialog
      title="总监审批 - 详情"
      v-model="detailBox"
      width="95%"
      append-to-body
      :close-on-click-modal="false"
    >
      <brand-plan-audit-detail
        v-if="detailBox"
        :plan-id="currentId"
        @refresh="onLoad"
        @close="detailBox = false"
      />
    </el-dialog>
  </basic-container>
</template>

<script>
import { getList } from '@/api/brand-strategy/brandPlanAudit';
import { default as brandPlanAuditOption } from '@/option/brand-strategy/brandPlanAudit';
import BrandPlanAuditDetail from './detail.vue';

export default {
  components: { BrandPlanAuditDetail },
  data() {
    return {
      form: {},
      search: {},
      data: [],
      loading: false,
      page: {
        currentPage: 1,
        pageSize: 20,
        total: 0,
      },
      option: brandPlanAuditOption,
      detailBox: false,
      currentId: null,
    };
  },
  methods: {
    onLoad() {
      this.loading = true;
      // 只显示待区域审核的记录
      const params = {
        ...this.search,
        status: '02',
      };
      getList(this.page.currentPage, this.page.pageSize, params).then(
        (res) => {
          this.data = res.data.data?.records || [];
          this.page.total = res.data.data?.total || 0;
          this.loading = false;
        },
        () => {
          this.loading = false;
        }
      );
    },
    searchChange(params, done) {
      this.page.currentPage = 1;
      this.onLoad();
      done();
    },
    searchReset() {
      this.search = {};
      this.page.currentPage = 1;
      this.onLoad();
    },
    refreshChange() {
      this.onLoad();
    },
    rowClick(row) {
      this.currentId = row.id;
      this.detailBox = true;
    },
  },
};
</script>
