import request from '@/axios';

export const getList = (current, size, params) => {
  return request({
    url: '/brand-strategy/brand-plan/list',
    method: 'get',
    params: {
      ...params,
      current,
      size,
    },
  });
};

export const getDetail = (id) => {
  return request({
    url: '/brand-strategy/brand-plan/detail',
    method: 'get',
    params: { id },
  });
};

export const save = (row) => {
  return request({
    url: '/brand-strategy/brand-plan/save',
    method: 'post',
    data: row,
  });
};

export const submit = (id) => {
  return request({
    url: '/brand-strategy/brand-plan/submit',
    method: 'post',
    params: { id },
  });
};

export const remove = (id) => {
  return request({
    url: '/brand-strategy/brand-plan/remove',
    method: 'post',
    params: { id },
  });
};

export const getProvinceSummary = (year) => {
  return request({
    url: '/brand-strategy/brand-plan/province-summary',
    method: 'get',
    params: { year },
  });
};
