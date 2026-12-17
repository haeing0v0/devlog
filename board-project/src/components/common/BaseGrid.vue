<template>
  <div class="app-grid ag-theme-alpine w-full">
    <AgGridVue
      class="w-full"
      domLayout="autoHeight"
      :columnDefs="columnDefs"
      :rowData="rowData"
      :defaultColDef="defaultColDef"
      :pagination="true"
      :paginationPageSize="10"
      :animateRows="animateRows"
      @row-clicked="emit('row-clicked', $event)"
      @cell-clicked="emit('cell-clicked', $event)"
    />
  </div>
</template>

<script setup>
import { AgGridVue } from 'ag-grid-vue3';

defineProps({
  rowData: {
    type: Array,
    required: true,
  },
  columnDefs: {
    type: Array,
    required: true,
  },
  animateRows: {
    type: Boolean,
    default: false,
  },
});

const emit = defineEmits(['row-clicked', 'cell-clicked']);

const defaultColDef = {
  sortable: true,
  resizable: true,
};
</script>
