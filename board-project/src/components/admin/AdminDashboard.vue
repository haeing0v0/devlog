<template>
  <div>
    <!-- 통계 -->
    <h2 class="mb-5 text-lg font-bold">서비스 현황</h2>

    <div class="grid grid-cols-3 gap-5">
      <div v-for="stat in stats" :key="stat.field" class="admin-card">
        <p class="text-sm text-gray-500">{{ stat.label }}</p>

        <strong class="mt-2 block text-3xl">
          {{ dashboard[stat.field] }}
        </strong>
      </div>
    </div>

    <div class="mt-8 grid grid-cols-2 gap-5">
      <!-- 최근 회원 -->
      <div class="admin-card">
        <div class="mb-5 flex items-center justify-between">
          <h2 class="font-bold">최근 가입 회원</h2>

          <button
            type="button"
            class="text-sm text-violet-600"
            @click="emit('change-tab', 'users')"
          >
            전체 보기
          </button>
        </div>

        <div
          v-for="user in dashboard.recentUsers"
          :key="user.userId"
          class="flex justify-between border-b border-gray-100 py-3"
        >
          <div>
            <p class="font-medium">
              {{ user.nickname }}
            </p>

            <p class="text-xs text-gray-400">
              {{ user.loginId }}
            </p>
          </div>

          <span class="text-xs font-medium text-violet-600">
            {{ user.role }}
          </span>
        </div>
      </div>

      <!-- 최근 게시글 -->
      <div class="admin-card">
        <div class="mb-5 flex items-center justify-between">
          <h2 class="font-bold">최근 게시글</h2>

          <button
            type="button"
            class="text-sm text-violet-600"
            @click="emit('change-tab', 'posts')"
          >
            전체 보기
          </button>
        </div>

        <button
          v-for="post in dashboard.recentPosts"
          :key="post.postId"
          type="button"
          class="block w-full border-b border-gray-100 py-3 text-left"
          @click="goPostDetail(post.postId)"
        >
          <p class="truncate font-medium hover:text-violet-600">
            {{ post.title }}
          </p>

          <p class="mt-1 text-xs text-gray-400">
            {{ post.nickname }}
            ·
            {{ post.categoryName }}
            · 조회 {{ post.views }}
          </p>
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';

import { getAdminDashboard } from '@/api/admin';
import { usePostNavigation } from '@/composables/usePostNavigation';

const emit = defineEmits(['change-tab']);

const { goPostDetail } = usePostNavigation();

const stats = [
  { label: '전체 회원', field: 'userCount' },
  { label: '전체 게시글', field: 'postCount' },
  { label: '전체 댓글', field: 'commentCount' },
];

const dashboard = ref({
  userCount: 0,
  postCount: 0,
  commentCount: 0,
  recentUsers: [],
  recentPosts: [],
});

const fetchDashboard = async () => {
  try {
    dashboard.value = await getAdminDashboard();
  } catch (error) {
    console.error('관리자 대시보드 조회 실패', error);
  }
};

onMounted(() => {
  fetchDashboard();
});
</script>
