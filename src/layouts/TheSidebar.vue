<template>
  <aside
    class="fixed left-0 top-0 z-50 flex h-screen flex-col border-r border-gray-200 bg-white p-3 shadow-sm transition-all duration-300 dark:border-gray-700 dark:bg-gray-900"
    :class="collapsed ? 'w-[76px]' : 'w-[260px]'"
  >
    <!-- Header -->
    <div class="flex flex-col">
      <!-- 접힌 상태 펼치기 -->
      <div v-if="collapsed" class="flex h-10 items-center justify-center">
        <button
          type="button"
          class="flex h-9 w-9 items-center justify-center rounded-lg text-gray-400 transition hover:bg-gray-100 hover:text-gray-700 dark:hover:bg-gray-800 dark:hover:text-gray-200"
          title="메뉴 펼치기"
          @click="toggleSidebar"
        >
          <i class="bi bi-chevron-right"></i>
        </button>
      </div>

      <!-- Logo -->
      <div v-if="!collapsed" class="flex h-14 items-center">
        <RouterLink
          to="/"
          class="flex min-w-0 items-center gap-3 overflow-hidden"
        >
          <div
            class="flex h-10 w-10 shrink-0 items-center justify-center rounded-xl bg-violet-600 text-white"
          >
            <i class="bi bi-chat-square-text-fill text-lg"></i>
          </div>

          <span
            class="whitespace-nowrap text-lg font-bold text-gray-800 dark:text-gray-100"
          >
            Devlog
          </span>
        </RouterLink>

        <!-- Sidebar 접기 -->
        <button
          type="button"
          class="ml-auto flex h-8 w-8 items-center justify-center rounded-lg text-gray-400 transition hover:bg-gray-100 hover:text-gray-700 dark:hover:bg-gray-800 dark:hover:text-gray-200"
          title="메뉴 접기"
          @click="toggleSidebar"
        >
          <i class="bi bi-chevron-left"></i>
        </button>
      </div>
    </div>

    <!-- Search -->
    <div class="mt-3">
      <form @submit.prevent="search">
        <div
          class="flex h-11 items-center rounded-xl bg-gray-100 text-gray-400 transition-colors dark:bg-gray-800 dark:text-gray-400"
          :class="collapsed ? 'justify-center px-0' : 'px-3'"
        >
          <i class="bi bi-search shrink-0"></i>

          <input
            v-if="!collapsed"
            v-model="keyword"
            type="text"
            placeholder="게시글 검색"
            class="ml-3 w-full bg-transparent text-sm text-gray-700 outline-none placeholder:text-gray-400 dark:text-gray-200 dark:placeholder:text-gray-500"
          />
        </div>
      </form>
    </div>

    <!-- Navigation -->
    <nav
      class="mt-4 flex flex-1 flex-col gap-1 overflow-y-auto overflow-x-hidden"
    >
      <!-- 전체 글 -->
      <RouterLink
        to="/posts"
        class="sidebar-item"
        :class="[
          { 'justify-center px-0': collapsed },
          { 'sidebar-active': route.path === '/posts' },
        ]"
        title="전체 글"
      >
        <i class="bi bi-list-ul text-lg"></i>

        <span v-if="!collapsed">전체 글</span>
      </RouterLink>

      <!-- 글쓰기 -->
      <RouterLink
        to="/posts/create"
        class="sidebar-item"
        :class="{ 'justify-center px-0': collapsed }"
        title="글쓰기"
      >
        <i class="bi bi-pencil-square text-lg"></i>

        <span v-if="!collapsed">글쓰기</span>
      </RouterLink>

      <!-- 펼쳐진 상태 -->
      <template v-if="!collapsed">
        <div class="my-3 border-t border-gray-100 dark:border-gray-700"></div>

        <span
          class="px-3 py-2 text-xs font-semibold uppercase tracking-wider text-gray-400 dark:text-gray-500"
        >
          Categories
        </span>

        <RouterLink
          v-for="category in categories"
          :key="category.id"
          :to="`/posts/category/${category.id}`"
          class="sidebar-item"
          :title="category.name"
        >
          <i :class="['bi', category.icon, 'text-base']"></i>

          <span>
            {{ category.name }}
          </span>
        </RouterLink>
      </template>

      <!-- 접힌 상태 -->
      <template v-else>
        <div
          class="mx-2 my-3 border-t border-gray-100 dark:border-gray-700"
        ></div>

        <RouterLink
          v-for="category in categories"
          :key="category.id"
          :to="`/posts/category/${category.id}`"
          class="sidebar-item justify-center px-0"
          :title="category.name"
        >
          <i :class="['bi', category.icon, 'text-lg']"></i>
        </RouterLink>
      </template>
    </nav>

    <!-- Bottom -->
    <div class="mt-3 border-t border-gray-100 pt-3 dark:border-gray-700">
      <!-- Dark Mode -->
      <button
        type="button"
        class="sidebar-item"
        :class="{ 'justify-center px-0': collapsed }"
        :title="isDark ? '라이트 모드' : '다크 모드'"
        @click="toggleDarkMode"
      >
        <i class="bi text-lg" :class="isDark ? 'bi-sun' : 'bi-moon'"></i>

        <span v-if="!collapsed">
          {{ isDark ? '라이트 모드' : '다크 모드' }}
        </span>
      </button>

      <!-- 로그인 상태 -->
      <div
        v-if="authStore.user"
        class="mt-2 flex h-12 items-center rounded-xl transition hover:bg-gray-50 dark:hover:bg-gray-800"
        :class="collapsed ? 'justify-center' : 'px-2'"
      >
        <!-- 프로필 이미지 -->
        <div
          class="flex h-10 w-10 shrink-0 items-center justify-center rounded-full bg-violet-600 text-white"
        >
          <i class="bi bi-person"></i>
        </div>

        <!-- 사용자 정보 -->
        <div v-if="!collapsed" class="ml-3 flex min-w-0 flex-1 flex-col">
          <strong class="truncate text-sm text-gray-700 dark:text-gray-200">
            {{ authStore.user.nickname }}
          </strong>

          <span class="truncate text-xs text-gray-400">
            {{ authStore.user.loginId }}
          </span>
        </div>

        <!-- Logout -->
        <button
          v-if="!collapsed"
          type="button"
          class="ml-auto flex h-8 w-8 items-center justify-center rounded-lg text-gray-400 transition hover:bg-gray-100 hover:text-gray-700 dark:hover:bg-gray-800 dark:hover:text-gray-200"
          title="로그아웃"
          @click="handleLogout"
        >
          <i class="bi bi-box-arrow-right"></i>
        </button>
      </div>

      <!-- 로그인하지 않은 상태 -->
      <RouterLink
        v-else
        :to="{ name: 'Login' }"
        class="mt-2 flex h-11 w-full items-center rounded-xl bg-violet-600 text-sm font-medium text-white transition hover:bg-violet-700"
        :class="collapsed ? 'justify-center px-0' : 'justify-center gap-2 px-3'"
        title="로그인"
      >
        <i class="bi bi-box-arrow-in-right text-lg"></i>

        <span v-if="!collapsed">로그인</span>
      </RouterLink>
    </div>
  </aside>
</template>

<script setup>
import { ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { authStore } from '@/stores/auth';
import { categories } from '@/data/categories';

defineProps({
  collapsed: {
    type: Boolean,
    default: false,
  },
});

const emit = defineEmits(['toggle']);

const route = useRoute();
const router = useRouter();

// 현재 로그인 사용자
const user = ref(null);

// 검색어
const keyword = ref('');

// 다크모드
const isDark = ref(localStorage.getItem('theme') === 'dark');

// 로그아웃
const handleLogout = async () => {
  try {
    await authStore.logout();

    user.value = null;

    router.push({
      name: 'Login',
    });
  } catch (error) {
    console.error('로그아웃 실패', error);
  }
};

// 저장된 다크모드 적용
if (isDark.value) {
  document.documentElement.classList.add('dark');
}

// 다크모드 변경
const toggleDarkMode = () => {
  isDark.value = !isDark.value;

  document.documentElement.classList.toggle('dark', isDark.value);

  localStorage.setItem('theme', isDark.value ? 'dark' : 'light');
};

// Sidebar 접기 / 펼치기
const toggleSidebar = () => {
  emit('toggle');
};

// 검색
const search = () => {
  const value = keyword.value.trim();

  if (!value) {
    return;
  }

  router.push({
    path: '/posts',
    query: {
      keyword: value,
    },
  });
};
</script>

<style scoped>
.sidebar-item {
  @apply flex h-11 w-full shrink-0 items-center gap-3 rounded-xl px-3
    text-sm text-gray-600 transition duration-200
    hover:bg-violet-50 hover:text-violet-600
    dark:text-gray-300 dark:hover:bg-gray-800
    dark:hover:text-violet-400;
}

/* 현재 선택된 메뉴 */
.sidebar-item.router-link-exact-active,
.sidebar-active {
  @apply bg-violet-100 font-semibold text-violet-600
    dark:bg-violet-500/20 dark:text-violet-400;
}
</style>
