<template>
  <div class="post-grid ag-theme-alpine w-full">
    <AgGridVue
      class="w-full"
      domLayout="autoHeight"
      :columnDefs="columnDefs"
      :rowData="posts"
      :defaultColDef="defaultColDef"
      :pagination="true"
      :paginationPageSize="10"
      @row-clicked="onRowClicked"
    />
  </div>
</template>

<script setup>
import { AgGridVue } from 'ag-grid-vue3';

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

const defaultColDef = {
  sortable: true,
  resizable: true,
};

const onRowClicked = event => {
  emit('row-click', event.data);
};
</script>
