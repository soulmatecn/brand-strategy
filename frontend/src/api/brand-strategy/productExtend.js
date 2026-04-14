import request from '@/axios';

export const getList = (current, size, params) => {
  return request({
    url: '/brand-strategy/product-extend/list',
    method: 'get',
    params: {
      ...params,
      current,
      size,
    },
  });
};

export const getMockList = (params) => {
  return request({
    url: '/mock/product/list',
    method: 'get',
    params,
  });
};

export const getDetail = (id) => {
  return request({
    url: '/brand-strategy/product-extend/detail',
    method: 'get',
    params: { id },
  });
};

export const submit = (row) => {
  return request({
    url: '/brand-strategy/product-extend/save',
    method: 'post',
    data: row,
  });
};

export const update = (row) => {
  return request({
    url: '/brand-strategy/product-extend/update',
    method: 'post',
    data: row,
  });
};

export const remove = (id) => {
  return request({
    url: '/brand-strategy/product-extend/remove',
    method: 'post',
    params: { id },
  });
};

export const hasProduct = (cartonCode) => {
  return request({
    url: '/brand-strategy/brand-plan/has-product',
    method: 'get',
    params: { cartonCode },
  });
};
