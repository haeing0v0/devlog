<template>
  <div>
    <!-- Header -->
    <div class="mb-8">
      <div class="flex items-center gap-3">
        <div
          class="flex h-11 w-11 items-center justify-center rounded-xl bg-violet-100 text-violet-600 dark:bg-violet-500/20 dark:text-violet-400"
        >
          <i class="bi bi-shield-lock text-xl"></i>
        </div>

        <div>
          <h1 class="text-2xl font-bold text-gray-800 dark:text-gray-100">
            관리자
          </h1>

          <p class="mt-1 text-sm text-gray-500 dark:text-gray-400">
            Devlog 서비스를 관리합니다.
          </p>
        </div>
      </div>
    </div>

    <!-- 관리자 메뉴 -->
    <div class="mb-8 flex gap-2 border-b border-gray-200 dark:border-gray-700">
      <button
        v-for="tab in tabs"
        :key="tab.id"
        type="button"
        class="admin-tab"
        :class="{
          'admin-tab-active': activeTab === tab.id,
        }"
        @click="changeTab(tab.id)"
      >
        <i :class="['bi', tab.icon]"></i>
        {{ tab.label }}
      </button>
    </div>

    <AdminDashboard v-if="activeTab === 'dashboard'" @change-tab="changeTab" />

    <AdminUserGrid v-else-if="activeTab === 'users'" />

    <AdminPostGrid v-else-if="activeTab === 'posts'" />

    <AdminCommentGrid v-else-if="activeTab === 'comments'" />
  </div>
</template>

<script setup>
import { ref } from 'vue';

import AdminCommentGrid from '@/components/admin/AdminCommentGrid.vue';
import AdminDashboard from '@/components/admin/AdminDashboard.vue';
import AdminPostGrid from '@/components/admin/AdminPostGrid.vue';
import AdminUserGrid from '@/components/admin/AdminUserGrid.vue';

const activeTab = ref('dashboard');

const tabs = [
  { id: 'dashboard', icon: 'bi-grid', label: '대시보드' },
  { id: 'users', icon: 'bi-people', label: '회원 관리' },
  { id: 'posts', icon: 'bi-file-text', label: '게시글 관리' },
  { id: 'comments', icon: 'bi-chat-left-text', label: '댓글 관리' },
];

// 대시보드에서 관리 탭 이동
const changeTab = tab => {
  activeTab.value = tab;
};
</script>

<style scoped>
.admin-tab {
  @apply flex items-center gap-2 border-b-2
    border-transparent px-4 py-3 text-sm font-medium
    text-gray-500 transition hover:text-violet-600
    dark:text-gray-400 dark:hover:text-violet-400;
}

.admin-tab-active {
  @apply border-violet-600 text-violet-600
    dark:border-violet-400 dark:text-violet-400;
}
</style>
