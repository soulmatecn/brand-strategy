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
      :before-open="beforeOpen"
      @row-save="rowSave"
      @row-update="rowUpdate"
      @row-del="rowDel"
      @search-change="searchChange"
      @search-reset="searchReset"
      @refresh-change="refreshChange"
      @on-load="onLoad"
    />
  </basic-container>
</template>

<script>
import { getList, getDetail, submit, update, remove, hasProduct } from '@/api/brand-strategy/productExtend';
import { productExtendStatusDic, productTypeDic, yesNoDic, default as productExtendOption } from '@/option/brand-strategy/productExtend';

export default {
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
      option: productExtendOption,
    };
  },
  computed: {
    ids() {
      let ids = [];
      this.$refs.crud?.selectionList?.forEach((ele) => {
        ids.push(ele.id);
      });
      return ids.join(',');
    },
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
    beforeOpen(done, type) {
      if (type === 'edit') {
        getDetail(this.$refs.crud?.rowId).then((res) => {
          this.form = res.data.data || {};
        });
      }
      done();
    },
    rowSave(form, done, loading) {
      submit(form).then(
        () => {
          this.$message.success('操作成功');
          this.onLoad();
          done();
        },
        () => {
          loading();
        }
      );
    },
    rowUpdate(form, index, done, loading) {
      update(form).then(
        () => {
          this.$message.success('操作成功');
          this.onLoad();
          done();
        },
        () => {
          loading();
        }
      );
    },
    rowDel(form, index) {
      // 判断是否在销品规，在销品规不可删除
      if (form.ac_cgt_on_sale_flag === 'Y') {
        this.$message.warning('在销品规不可删除');
        return;
      }
      // 判断是否已用于销量规划
      hasProduct(form.ac_cgt_carton_code).then((res) => {
        if (res.data.data) {
          this.$message.warning('该品规已用于销量规划，不可删除');
          return;
        }
        this.$confirm('确定删除该品规?', {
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
      });
    },
  },
};
</script>
