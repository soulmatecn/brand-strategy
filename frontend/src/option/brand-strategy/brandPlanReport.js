// 销区提报滚动五年销量规划 Option 配置
export const planStatusDic = [
  { label: '待填报', value: '00' },
  { label: '保存', value: '01' },
  { label: '待区域审核', value: '02' },
  { label: '区域驳回', value: '03' },
  { label: '区域已审核', value: '04' },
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
  menuWidth: 280,
  dialogWidth: 1100,
  dialogClickModal: false,
  column: [
    {
      label: '规划名称',
      prop: 'plan_name',
      width: 200,
      search: true,
    },
    {
      label: '年度',
      prop: 'brand_plan_year',
      width: 100,
      search: true,
    },
    {
      label: '起始年份',
      prop: 'start_year',
      width: 100,
    },
    {
      label: '截止年份',
      prop: 'end_year',
      width: 100,
    },
    {
      label: '地市',
      prop: 'region_name',
      width: 120,
      search: true,
    },
    {
      label: '状态',
      prop: 'status',
      width: 100,
      type: 'select',
      dicData: planStatusDic,
      search: true,
    },
    {
      label: '创建人',
      prop: 'create_user',
      width: 100,
    },
    {
      label: '创建日期',
      prop: 'create_time',
      width: 160,
    },
    {
      label: '操作',
      prop: 'menu',
      width: 280,
      slot: true,
    },
  ],
};
