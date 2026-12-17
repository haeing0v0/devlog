<template>
  <div>
    <!-- 게시글이 존재할 때 -->
    <div v-if="post">
      <!-- 카테고리 -->
      <div class="mb-4">
        <RouterLink
          :to="`/posts/category/${post.category}`"
          class="inline-flex items-center gap-2 text-sm font-medium text-violet-600 hover:text-violet-700 dark:text-violet-400 dark:hover:text-violet-300"
        >
          <i v-if="category" :class="['bi', category.icon]"></i>

          {{ category?.name }}
        </RouterLink>
      </div>

      <!-- 제목 -->
      <h1 class="text-3xl font-bold text-gray-900 dark:text-gray-100">
        {{ post.title }}
      </h1>

      <!-- 게시글 정보 -->
      <div
        class="mt-4 flex items-center gap-4 text-sm text-gray-500 dark:text-gray-400"
      >
        <!-- 작성자 -->
        <div class="flex items-center gap-1">
          <i class="bi bi-person"></i>
          <span>{{ post.author }}</span>
        </div>

        <!-- 작성일 -->
        <div class="flex items-center gap-1">
          <i class="bi bi-calendar3"></i>
          <span>{{ post.createdAt }}</span>
        </div>

        <!-- 조회수 -->
        <div class="flex items-center gap-1">
          <i class="bi bi-eye"></i>
          <span>{{ post.views }}</span>
        </div>
      </div>

      <!-- 구분선 -->
      <hr class="my-8 border-gray-200 dark:border-gray-700" />

      <!-- 게시글 내용 -->
      <div
        class="whitespace-pre-wrap leading-8 text-gray-700 dark:text-gray-300"
      >
        {{ post.content }}
      </div>

      <!-- 구분선 -->
      <hr class="my-8 border-gray-200 dark:border-gray-700" />

      <!-- 게시글 버튼 -->
      <div class="flex items-center justify-between">
        <!-- 목록 -->
        <button type="button" class="btn btn-secondary" @click="goPostList">
          <i class="bi bi-list-ul mr-1"></i>
          목록
        </button>

        <!-- 수정 / 삭제 -->
        <div v-if="isAuthor" class="flex gap-2">
          <button
            type="button"
            class="btn btn-secondary"
            @click="goPostEdit(post.postId)"
          >
            <i class="bi bi-pencil mr-1"></i>
            수정
          </button>

          <button type="button" class="btn btn-danger" @click="remove">
            <i class="bi bi-trash mr-1"></i>
            삭제
          </button>
        </div>
      </div>

      <PostComments :key="post.postId" :post-id="post.postId" />
    </div>

    <!-- 게시글이 없을 때 -->
    <EmptyState
      v-else
      message="존재하지 않는 게시글입니다."
      action-label="목록으로"
      @action="goPostList"
    />
  </div>
</template>

<script setup>
import { computed, ref, watch } from 'vue';
import { useRoute } from 'vue-router';

import { getPost, deletePost } from '@/api/posts';
import PostComments from '@/components/comments/PostComments.vue';
import EmptyState from '@/components/common/EmptyState.vue';
import { usePostNavigation } from '@/composables/usePostNavigation';
import { categories } from '@/data/categories';
import { authStore } from '@/stores/auth';

const route = useRoute();
const { goPostList, goPostEdit } = usePostNavigation();

const post = ref(null);
const postId = computed(() => Number(route.params.id));
let latestRequestId = 0;

// 게시글 상세 조회
const fetchPost = async () => {
  const requestId = ++latestRequestId;
  const data = await getPost(postId.value);

  if (requestId === latestRequestId) {
    post.value = data;
  }
};

watch(postId, fetchPost, { immediate: true });

// 카테고리 찾기
const category = computed(() => {
  if (!post.value) {
    return null;
  }

  return categories.find(item => item.id === post.value.category);
});

// 현재 로그인 사용자가 게시글 작성자인지 확인
const isAuthor = computed(() => {
  if (!post.value || !authStore.user) {
    return false;
  }

  return post.value.userId === authStore.user.userId;
});

// 게시글 삭제
const remove = async () => {
  if (!window.confirm('게시글을 삭제하시겠습니까?')) {
    return;
  }

  await deletePost(post.value.postId);
  goPostList();
};
</script>
