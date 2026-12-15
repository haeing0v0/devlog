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
      <!-- 게시글 버튼 -->
      <div class="flex items-center justify-between">
        <!-- 목록 -->
        <button type="button" class="btn btn-secondary" @click="goList">
          <i class="bi bi-list-ul mr-1"></i>
          목록
        </button>

        <!-- 수정 / 삭제 -->
        <div v-if="isAuthor" class="flex gap-2">
          <button type="button" class="btn btn-secondary" @click="goEdit">
            <i class="bi bi-pencil mr-1"></i>
            수정
          </button>

          <button type="button" class="btn btn-danger" @click="remove">
            <i class="bi bi-trash mr-1"></i>
            삭제
          </button>
        </div>
      </div>

      <!-- 댓글 -->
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
          <textarea
            v-model="commentContent"
            rows="3"
            maxlength="1000"
            class="w-full resize-none rounded-xl border border-gray-300 px-4 py-3 text-sm outline-none transition focus:border-violet-500 focus:ring-2 focus:ring-violet-200 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-100"
            placeholder="댓글을 입력하세요."
          ></textarea>

          <div class="mt-3 flex items-center justify-between">
            <span class="text-xs text-gray-400">
              {{ commentContent.length }} / 1000
            </span>

            <button type="button" class="btn btn-primary" @click="addComment">
              댓글 작성
            </button>
          </div>
        </div>

        <!-- 로그인하지 않은 경우 -->
        <div
          v-else
          class="mb-8 rounded-xl bg-gray-50 p-5 text-center text-sm text-gray-500 dark:bg-gray-800 dark:text-gray-400"
        >
          댓글을 작성하려면

          <RouterLink
            :to="{ name: 'Login' }"
            class="ml-1 font-medium text-violet-600 hover:text-violet-700"
          >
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
          <div
            v-for="comment in comments"
            :key="comment.commentId"
            class="py-5"
          >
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
              <textarea
                v-model="editingContent"
                rows="3"
                maxlength="1000"
                class="w-full resize-none rounded-xl border border-gray-300 px-4 py-3 text-sm outline-none transition focus:border-violet-500 focus:ring-2 focus:ring-violet-200 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-100"
              ></textarea>

              <div class="mt-3 flex items-center justify-between">
                <span class="text-xs text-gray-400">
                  {{ editingContent.length }} / 1000
                </span>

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
              </div>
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

import { getPost, deletePost } from '@/api/posts';
import {
  getComments,
  createComment,
  updateComment,
  deleteComment,
} from '@/api/comments';

import { categories } from '@/data/categories';
import { authStore } from '@/stores/auth';

const route = useRoute();
const router = useRouter();

const post = ref(null);

// 댓글 목록
const comments = ref([]);

// 댓글 작성 내용
const commentContent = ref('');

// 수정 중인 댓글 ID
const editingCommentId = ref(null);

// 수정 중인 댓글 내용
const editingContent = ref('');

// URL 게시글 ID
const postId = computed(() => {
  return Number(route.params.id);
});

// 게시글 상세 조회
const fetchPost = async () => {
  const data = await getPost(postId.value);

  post.value = {
    ...data,
    id: data.postId,
  };
};

// 댓글 목록 조회
const fetchComments = async () => {
  comments.value = await getComments(postId.value);
};

// 화면 진입
onMounted(() => {
  fetchPost();
  fetchComments();
});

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

// 현재 로그인 사용자가 댓글 작성자인지 확인
const isCommentAuthor = comment => {
  if (!authStore.user) {
    return false;
  }

  return comment.userId === authStore.user.userId;
};

// 목록 이동
const goList = () => {
  router.push({
    name: 'PostList',
  });
};

// 수정 페이지 이동
const goEdit = () => {
  router.push({
    name: 'PostEdit',
    params: {
      id: post.value.id,
    },
  });
};

// 게시글 삭제
const remove = async () => {
  const confirmed = window.confirm('게시글을 삭제하시겠습니까?');

  if (!confirmed) {
    return;
  }

  await deletePost(postId.value);

  router.push({
    name: 'PostList',
  });
};

// 댓글 작성
const addComment = async () => {
  // 로그인 확인
  if (!authStore.user) {
    router.push({
      name: 'Login',
    });

    return;
  }

  // 빈 댓글 방지
  if (!commentContent.value.trim()) {
    return;
  }

  await createComment(postId.value, {
    content: commentContent.value.trim(),
  });

  // 입력창 초기화
  commentContent.value = '';

  // 댓글 목록 다시 조회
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
  // 빈 댓글 방지
  if (!editingContent.value.trim()) {
    return;
  }

  await updateComment(commentId, {
    content: editingContent.value.trim(),
  });

  // 수정 상태 초기화
  editingCommentId.value = null;
  editingContent.value = '';

  // 댓글 목록 다시 조회
  await fetchComments();
};

// 댓글 삭제
const removeComment = async commentId => {
  const confirmed = window.confirm('댓글을 삭제하시겠습니까?');

  if (!confirmed) {
    return;
  }

  await deleteComment(commentId);

  // 댓글 목록 다시 조회
  await fetchComments();
};
</script>
