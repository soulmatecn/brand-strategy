// 卷烟属性设置 Option 配置
export const productExtendStatusDic = [
  { label: '待填报', value: '00' },
  { label: '保存', value: '01' },
  { label: '待审核', value: '02' },
  { label: '驳回', value: '03' },
  { label: '已审核', value: '04' },
];

export const productTypeDic = [
  { label: '常规烟', value: 'NORMAL' },
  { label: '中支烟', value: 'CENTER' },
  { label: '细支烟', value: 'SLIM' },
];

export const yesNoDic = [
  { label: '是', value: 'Y' },
  { label: '否', value: 'N' },
];

export default {
  height: 'auto',
  calcHeight: 30,
  tip: false,
  searchShow: true,
  searchMenuSpan: 6,
  border: true,
  index: true,
  selection: true,
  grid: true,
  labelWidth: 120,
  menuWidth: 200,
  dialogWidth: 900,
  dialogClickModal: false,
  column: [
    {
      label: '序号',
      prop: 'index',
      width: 60,
      display: false,
    },
    {
      label: '卷烟条码',
      prop: 'ac_cgt_carton_code',
      width: 150,
      search: true,
    },
    {
      label: '卷烟名称',
      prop: 'ac_cgt_cigarette_name',
      width: 150,
      search: true,
    },
    {
      label: '价位段',
      prop: 'price_segment',
      width: 100,
      search: true,
    },
    {
      label: '是否中支',
      prop: 'is_center',
      width: 90,
      type: 'select',
      dicData: yesNoDic,
    },
    {
      label: '是否细支',
      prop: 'is_slim',
      width: 90,
      type: 'select',
      dicData: yesNoDic,
    },
    {
      label: '焦油含量',
      prop: 'tar_content',
      width: 90,
    },
    {
      label: '调拨价(标准条)',
      prop: 'allot_price',
      width: 120,
      type: 'number',
    },
    {
      label: '批发价(标准条)',
      prop: 'wholesale_price',
      width: 120,
      type: 'number',
    },
    {
      label: '品规类型',
      prop: 'product_type',
      width: 100,
      type: 'select',
      dicData: productTypeDic,
      search: true,
    },
    {
      label: '是否新品',
      prop: 'is_new',
      width: 90,
      type: 'select',
      dicData: yesNoDic,
    },
    {
      label: '是否关注品规',
      prop: 'is_attention',
      width: 110,
      type: 'select',
      dicData: yesNoDic,
    },
    {
      label: '是否在销',
      prop: 'ac_cgt_on_sale_flag',
      width: 90,
      type: 'select',
      dicData: yesNoDic,
    },
    {
      label: '操作',
      prop: 'menu',
      width: 150,
      slot: true,
    },
  ],
  group: [
    {
      label: '基础信息',
      prop: 'baseInfo',
      icon: 'el-icon-info',
      column: [
        {
          label: '卷烟条码',
          prop: 'ac_cgt_carton_code',
          span: 12,
          rules: [
            { required: true, message: '请输入卷烟条码', trigger: 'blur' },
          ],
        },
        {
          label: '卷烟名称',
          prop: 'ac_cgt_cigarette_name',
          span: 12,
          rules: [
            { required: true, message: '请输入卷烟名称', trigger: 'blur' },
          ],
        },
        {
          label: '价位段',
          prop: 'price_segment',
          span: 12,
        },
        {
          label: '品规类型',
          prop: 'product_type',
          span: 12,
          type: 'select',
          dicData: productTypeDic,
        },
        {
          label: '焦油含量',
          prop: 'tar_content',
          span: 12,
          type: 'number',
        },
        {
          label: '调拨价(标准条)',
          prop: 'allot_price',
          span: 12,
          type: 'number',
        },
        {
          label: '批发价(标准条)',
          prop: 'wholesale_price',
          span: 12,
          type: 'number',
        },
        {
          label: '是否在销',
          prop: 'ac_cgt_on_sale_flag',
          span: 12,
          type: 'radio',
          dicData: yesNoDic,
          value: 'N',
          display: false,
        },
      ],
    },
    {
      label: '扩展信息',
      prop: 'extendInfo',
      icon: 'el-icon-setting',
      column: [
        {
          label: '是否新品',
          prop: 'is_new',
          span: 12,
          type: 'radio',
          dicData: yesNoDic,
        },
        {
          label: '是否关注品规',
          prop: 'is_attention',
          span: 12,
          type: 'radio',
          dicData: yesNoDic,
        },
        {
          label: '是否中支',
          prop: 'is_center',
          span: 12,
          type: 'radio',
          dicData: yesNoDic,
        },
        {
          label: '是否细支',
          prop: 'is_slim',
          span: 12,
          type: 'radio',
          dicData: yesNoDic,
        },
      ],
    },
  ],
};
