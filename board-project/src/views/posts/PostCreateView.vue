<template>
  <div>
    <h2 class="text-2xl font-semibold text-gray-800 dark:text-gray-100">
      게시글 등록
    </h2>

    <hr class="my-6 border-gray-200 dark:border-gray-700" />

    <PostForm submit-label="등록" @submit="save" />
  </div>
</template>

<script setup>
import PostForm from '@/components/posts/PostForm.vue';
import { createPost } from '@/api/posts';
import { usePostNavigation } from '@/composables/usePostNavigation';

const { goPostList } = usePostNavigation();

const save = async form => {
  await createPost(form);

  goPostList();
};
</script>
