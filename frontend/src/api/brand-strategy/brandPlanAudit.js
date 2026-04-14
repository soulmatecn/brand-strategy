import request from '@/axios';

export const getList = (current, size, params) => {
  return request({
    url: '/brand-strategy/brand-plan-audit/list',
    method: 'get',
    params: {
      ...params,
      current,
      size,
    },
  });
};

export const approve = (row) => {
  return request({
    url: '/brand-strategy/brand-plan-audit/approve',
    method: 'post',
    data: row,
  });
};

export const reject = (row) => {
  return request({
    url: '/brand-strategy/brand-plan-audit/reject',
    method: 'post',
    data: row,
  });
};
