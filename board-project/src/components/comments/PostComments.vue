<template>
  <section class="mt-10 border-t border-gray-200 pt-8 dark:border-gray-700">
    <!-- 댓글 제목 -->
    <div class="mb-6 flex items-center gap-2">
      <i class="bi bi-chat-dots text-violet-600"></i>

      <h2 class="text-lg font-semibold text-gray-800 dark:text-gray-100">
        댓글
      </h2>

      <span class="text-sm text-gray-400">
        {{ comments.length }}
      </span>
    </div>

    <!-- 댓글 작성 -->
    <div
      v-if="authStore.user"
      class="mb-8 rounded-xl border border-gray-200 p-4 dark:border-gray-700"
    >
      <!-- 작성자 -->
      <div
        class="mb-3 flex items-center gap-2 text-sm font-medium text-gray-700 dark:text-gray-300"
      >
        <i class="bi bi-person-circle text-violet-600"></i>
        {{ authStore.user.nickname }}
      </div>

      <!-- 댓글 입력 -->
      <CommentForm v-model="commentContent" placeholder="댓글을 입력하세요.">
        <button type="button" class="btn btn-primary" @click="addComment">
          댓글 작성
        </button>
      </CommentForm>
    </div>

    <!-- 로그인하지 않은 경우 -->
    <div
      v-else
      class="mb-8 rounded-xl bg-gray-50 p-5 text-center text-sm text-gray-500 dark:bg-gray-800 dark:text-gray-400"
    >
      댓글을 작성하려면

      <RouterLink :to="{ name: 'Login' }" class="auth-link">
        로그인
      </RouterLink>

      해주세요.
    </div>

    <!-- 댓글 없음 -->
    <div
      v-if="comments.length === 0"
      class="py-10 text-center text-sm text-gray-400"
    >
      <i class="bi bi-chat-square-text text-3xl"></i>

      <p class="mt-3">아직 작성된 댓글이 없습니다.</p>
    </div>

    <!-- 댓글 목록 -->
    <div v-else class="divide-y divide-gray-200 dark:divide-gray-700">
      <div v-for="comment in comments" :key="comment.commentId" class="py-5">
        <!-- 댓글 상단 -->
        <div class="mb-3 flex items-center">
          <!-- 작성자 -->
          <div>
            <div class="flex items-center gap-2">
              <i class="bi bi-person-circle text-gray-400"></i>

              <strong class="text-sm text-gray-800 dark:text-gray-200">
                {{ comment.author }}
              </strong>
            </div>

            <span class="mt-1 block text-xs text-gray-400">
              {{ comment.createdAt }}

              <span v-if="comment.updatedAt"> · 수정됨 </span>
            </span>
          </div>

          <!-- 본인 댓글 수정 / 삭제 -->
          <div v-if="isCommentAuthor(comment)" class="ml-auto flex gap-3">
            <button
              v-if="editingCommentId !== comment.commentId"
              type="button"
              class="btn-text"
              @click="startEditComment(comment)"
            >
              수정
            </button>

            <button
              type="button"
              class="btn-text-danger"
              @click="removeComment(comment.commentId)"
            >
              삭제
            </button>
          </div>
        </div>

        <!-- 댓글 수정 모드 -->
        <div v-if="editingCommentId === comment.commentId">
          <CommentForm v-model="editingContent">
            <div class="flex gap-2">
              <button
                type="button"
                class="btn-text-danger"
                @click="cancelEditComment"
              >
                취소
              </button>

              <button
                type="button"
                class="btn btn-primary btn-sm"
                @click="editComment(comment.commentId)"
              >
                저장
              </button>
            </div>
          </CommentForm>
        </div>

        <!-- 일반 댓글 -->
        <p
          v-else
          class="whitespace-pre-wrap text-sm leading-6 text-gray-700 dark:text-gray-300"
        >
          {{ comment.content }}
        </p>
      </div>
    </div>
  </section>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';

import {
  getComments,
  createComment,
  updateComment,
  deleteComment,
} from '@/api/comments';
import CommentForm from '@/components/comments/CommentForm.vue';
import { authStore } from '@/stores/auth';

const props = defineProps({
  postId: {
    type: Number,
    required: true,
  },
});

const router = useRouter();

const comments = ref([]);
const commentContent = ref('');
const editingCommentId = ref(null);
const editingContent = ref('');
let latestRequestId = 0;

// 댓글 목록 조회
const fetchComments = async () => {
  const requestId = ++latestRequestId;
  const data = await getComments(props.postId);

  if (requestId === latestRequestId) {
    comments.value = data;
  }
};

onMounted(fetchComments);

// 현재 로그인 사용자가 댓글 작성자인지 확인
const isCommentAuthor = comment => {
  if (!authStore.user) {
    return false;
  }

  return comment.userId === authStore.user.userId;
};

// 댓글 작성
const addComment = async () => {
  if (!authStore.user) {
    router.push({ name: 'Login' });
    return;
  }

  const content = commentContent.value.trim();

  if (!content) {
    return;
  }

  await createComment(props.postId, { content });

  commentContent.value = '';
  await fetchComments();
};

// 댓글 수정 시작
const startEditComment = comment => {
  editingCommentId.value = comment.commentId;
  editingContent.value = comment.content;
};

// 댓글 수정 취소
const cancelEditComment = () => {
  editingCommentId.value = null;
  editingContent.value = '';
};

// 댓글 수정
const editComment = async commentId => {
  const content = editingContent.value.trim();

  if (!content) {
    return;
  }

  await updateComment(commentId, { content });

  cancelEditComment();
  await fetchComments();
};

// 댓글 삭제
const removeComment = async commentId => {
  if (!window.confirm('댓글을 삭제하시겠습니까?')) {
    return;
  }

  await deleteComment(commentId);
  await fetchComments();
};
</script>
