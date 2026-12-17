import { createRouter, createWebHistory } from 'vue-router';

import LoginView from '@/views/LoginView.vue';
import SignupView from '@/views/SignupView.vue';

import PostListView from '@/views/posts/PostListView.vue';
import PostDetailView from '@/views/posts/PostDetailView.vue';
import PostCreateView from '@/views/posts/PostCreateView.vue';
import PostEditView from '@/views/posts/PostEditView.vue';
import AdminView from '@/views/admin/AdminView.vue';

import { authStore } from '@/stores/auth';

const routes = [
  {
    path: '/',
    redirect: '/posts',
  },

  // 로그인
  {
    path: '/login',
    name: 'Login',
    component: LoginView,
    meta: {
      guestOnly: true,
    },
  },

  // 회원가입
  {
    path: '/signup',
    name: 'Signup',
    component: SignupView,
    meta: {
      guestOnly: true,
    },
  },

  // 게시글 목록
  {
    path: '/posts',
    name: 'PostList',
    component: PostListView,
  },

  // 게시글 작성
  {
    path: '/posts/create',
    name: 'PostCreate',
    component: PostCreateView,
    meta: {
      requiresAuth: true,
    },
  },

  // 카테고리별 게시글
  {
    path: '/posts/category/:category',
    name: 'PostCategory',
    component: PostListView,
  },

  // 게시글 수정
  {
    path: '/posts/:id/edit',
    name: 'PostEdit',
    component: PostEditView,
    meta: {
      requiresAuth: true,
    },
  },

  // 게시글 상세
  {
    path: '/posts/:id',
    name: 'PostDetail',
    component: PostDetailView,
  },

  // 관리자
  {
    path: '/admin',
    name: 'Admin',
    component: AdminView,
    meta: {
      requiresAuth: true,
      requiresAdmin: true,
    },
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

// 페이지 접근 권한 확인
router.beforeEach(async to => {
  // 최초 한 번만 서버 세션 확인
  if (!authStore.initialized) {
    await authStore.fetchMe();
  }

  // 로그인이 필요한 페이지
  if (to.meta.requiresAuth && !authStore.user) {
    return {
      name: 'Login',
    };
  }

  // 관리자 권한이 필요한 페이지
  if (to.meta.requiresAdmin && authStore.user?.role !== 'ADMIN') {
    return {
      name: 'PostList',
    };
  }

  // 로그인한 사용자는 로그인 / 회원가입 페이지 접근 불가
  if (to.meta.guestOnly && authStore.user) {
    return {
      name: 'PostList',
    };
  }
});

export default router;
