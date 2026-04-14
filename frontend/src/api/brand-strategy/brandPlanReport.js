import request from '@/axios';

export const getList = (current, size, params) => {
  return request({
    url: '/brand-strategy/brand-plan-report/list',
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
    url: '/brand-strategy/brand-plan-report/detail',
    method: 'get',
    params: { id },
  });
};

export const save = (row) => {
  return request({
    url: '/brand-strategy/brand-plan-report/save',
    method: 'post',
    data: row,
  });
};

export const submit = (id) => {
  return request({
    url: '/brand-strategy/brand-plan-report/submit',
    method: 'post',
    params: { id },
  });
};

export const recall = (id) => {
  return request({
    url: '/brand-strategy/brand-plan-report/recall',
    method: 'post',
    params: { id },
  });
};

export const remove = (id) => {
  return request({
    url: '/brand-strategy/brand-plan-report/remove',
    method: 'post',
    params: { id },
  });
};

export const getHistory = (planId) => {
  return request({
    url: '/brand-strategy/brand-plan-report/history',
    method: 'get',
    params: { planId },
  });
};
