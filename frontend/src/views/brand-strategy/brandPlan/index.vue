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
      @row-save="rowSave"
      @row-update="rowUpdate"
      @row-del="rowDel"
      @search-change="searchChange"
      @search-reset="searchReset"
      @refresh-change="refreshChange"
      @on-load="onLoad"
      @row-click="rowClick"
    />
    <el-dialog
      title="品牌部编制五年销量规划 - 编制"
      v-model="detailBox"
      width="95%"
      append-to-body
      :close-on-click-modal="false"
    >
      <brand-plan-detail
        v-if="detailBox"
        :plan-id="currentId"
        :readonly="detailReadonly"
        @refresh="onLoad"
        @close="detailBox = false"
      />
    </el-dialog>
  </basic-container>
</template>

<script>
import { getList, remove } from '@/api/brand-strategy/brandPlan';
import { default as brandPlanOption } from '@/option/brand-strategy/brandPlan';
import BrandPlanDetail from './detail.vue';

export default {
  components: { BrandPlanDetail },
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
      option: brandPlanOption,
      detailBox: false,
      currentId: null,
      detailReadonly: false,
    };
  },
  methods: {
    onLoad() {
      this.loading = true;
      const params = {
        ...this.search,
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
      // 只有保存状态可编辑
      this.detailReadonly = !['00', '01'].includes(row.status);
      this.detailBox = true;
    },
    rowSave(form, done, loading) {
      done();
    },
    rowUpdate(form, index, done, loading) {
      done();
    },
    rowDel(form, index) {
      if (form.status !== '00' && form.status !== '01') {
        this.$message.warning('只有待填报或保存状态可删除');
        return;
      }
      this.$confirm('确定删除该规划?', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      })
        .then(() => {
          return remove(form.id);
        })
        .then(() => {
          this.$message.success('操作成功');
          this.onLoad();
        });
    },
  },
};
</script>
