<template>
  <div class="admin-card">
    <!-- Header -->
    <div class="mb-6 flex items-center justify-between">
      <div>
        <h2 class="text-lg font-bold text-gray-800 dark:text-gray-100">
          {{ entityName }} 관리
        </h2>

        <p class="mt-1 text-sm text-gray-500 dark:text-gray-400">
          {{ description }}
        </p>
      </div>

      <!-- 검색 -->
      <form class="flex gap-2" @submit.prevent="emit('search')">
        <input
          v-model="searchKeyword"
          type="text"
          :placeholder="searchPlaceholder"
          class="h-10 w-64 rounded-lg border border-gray-200 bg-white px-3 text-sm text-gray-700 outline-none transition placeholder:text-gray-400 focus:border-violet-500 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-200"
        />

        <button
          type="submit"
          class="flex h-10 items-center gap-2 rounded-lg bg-violet-600 px-4 text-sm font-medium text-white transition hover:bg-violet-700"
        >
          <i class="bi bi-search"></i>
          검색
        </button>
      </form>
    </div>

    <!-- Loading -->
    <div v-if="isLoading" class="py-12 text-center text-sm text-gray-400">
      {{ entityName }} 목록을 불러오는 중입니다.
    </div>

    <!-- AG Grid -->
    <BaseGrid
      v-else
      :column-defs="columnDefs"
      :row-data="rowData"
      :animate-rows="animateRows"
      @cell-clicked="emit('cell-clicked', $event)"
    />

    <!-- 조회 개수 -->
    <div
      v-if="!isLoading"
      class="mt-4 text-sm text-gray-400 dark:text-gray-500"
    >
      총 {{ rowData.length }}{{ countUnit }}의 {{ entityName }}이
      조회되었습니다.
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue';
import BaseGrid from '@/components/common/BaseGrid.vue';

const props = defineProps({
  entityName: {
    type: String,
    required: true,
  },
  description: {
    type: String,
    required: true,
  },
  searchPlaceholder: {
    type: String,
    required: true,
  },
  countUnit: {
    type: String,
    default: '개',
  },
  keyword: {
    type: String,
    required: true,
  },
  rowData: {
    type: Array,
    required: true,
  },
  columnDefs: {
    type: Array,
    required: true,
  },
  isLoading: {
    type: Boolean,
    default: false,
  },
  animateRows: {
    type: Boolean,
    default: false,
  },
});

const emit = defineEmits(['update:keyword', 'search', 'cell-clicked']);

const searchKeyword = computed({
  get: () => props.keyword,
  set: value => emit('update:keyword', value),
});
</script>
