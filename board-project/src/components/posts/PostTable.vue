<template>
  <BaseGrid
    :column-defs="columnDefs"
    :row-data="posts"
    @row-clicked="onRowClicked"
  />
</template>

<script setup>
import BaseGrid from '@/components/common/BaseGrid.vue';

defineProps({
  posts: {
    type: Array,
    default: () => [],
  },
});

const emit = defineEmits(['row-click']);

const columnDefs = [
  {
    headerName: '번호',
    field: 'number',
    width: 90,
  },
  {
    headerName: '카테고리',
    field: 'categoryName',
    width: 150,
  },
  {
    headerName: '제목',
    field: 'title',
    flex: 1,
    minWidth: 250,
  },
  {
    headerName: '작성자',
    field: 'author',
    width: 130,
  },
  {
    headerName: '조회수',
    field: 'views',
    width: 100,
  },
  {
    headerName: '작성일',
    field: 'createdAt',
    width: 140,
  },
];

const onRowClicked = event => {
  emit('row-click', event.data);
};
</script>
