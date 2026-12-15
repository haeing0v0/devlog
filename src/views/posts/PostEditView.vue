<template>
  <div>
    <!-- 게시글이 존재할 때 -->
    <div v-if="post">
      <!-- 제목 -->
      <h2 class="text-2xl font-semibold text-gray-800 dark:text-gray-100">
        게시글 수정
      </h2>

      <!-- 구분선 -->
      <hr class="my-6 border-gray-200 dark:border-gray-700" />

      <!-- 게시글 수정 폼 -->
      <PostForm submit-label="수정" :initial-values="post" @submit="update" />
    </div>

    <!-- 게시글이 없을 때 -->
    <div v-else class="py-20 text-center">
      <i class="bi bi-exclamation-circle text-4xl text-gray-400"></i>

      <p class="mt-4 text-gray-500 dark:text-gray-400">
        존재하지 않는 게시글입니다.
      </p>

      <button type="button" class="btn btn-primary mt-6" @click="goList">
        목록으로
      </button>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import PostForm from '@/components/posts/PostForm.vue';

import { getPost, updatePost } from '@/api/posts';

const route = useRoute();
const router = useRouter();

const post = ref(null);

// URL 게시글 ID
const postId = computed(() => {
  return Number(route.params.id);
});

// 수정할 게시글 조회
const fetchPost = async () => {
  post.value = await getPost(postId.value);
};

onMounted(() => {
  fetchPost();
});

// 게시글 수정
const update = async form => {
  await updatePost(postId.value, form);

  router.push({
    name: 'PostDetail',
    params: {
      id: postId.value,
    },
  });
};

// 목록 이동
const goList = () => {
  router.push({
    name: 'PostList',
  });
};
</script>
