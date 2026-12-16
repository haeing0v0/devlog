<template>
  <div class="fixed bottom-6 right-6 z-50">
    <!-- 채팅창 -->
    <div
      v-if="isOpen"
      class="mb-4 flex h-[650px] max-h-[80vh] w-[520px] max-w-[90vw] flex-col overflow-hidden rounded-2xl border border-gray-200 bg-white shadow-2xl dark:border-gray-700 dark:bg-gray-950"
    >
      <!-- 헤더 -->
      <div
        class="flex items-center justify-between bg-violet-600 px-4 py-3 text-white"
      >
        <div class="flex items-center gap-2">
          <i class="bi bi-robot text-xl"></i>

          <div>
            <p class="font-semibold">Devlog AI</p>
            <p class="text-xs text-violet-200">
              게시판 또는 개발 질문을 해보세요
            </p>
          </div>
        </div>

        <button
          type="button"
          class="text-xl hover:text-violet-200"
          @click="toggleChat"
        >
          <i class="bi bi-x-lg"></i>
        </button>
      </div>

      <!-- 메시지 영역 -->
      <div ref="chatBody" class="flex-1 space-y-4 overflow-y-auto p-4">
        <div
          v-for="(message, index) in messages"
          :key="index"
          class="flex"
          :class="message.role === 'user' ? 'justify-end' : 'justify-start'"
        >
          <!-- 사용자 메시지 -->
          <div
            v-if="message.role === 'user'"
            class="max-w-[80%] whitespace-pre-wrap rounded-2xl bg-violet-600 px-4 py-3 text-sm text-white"
          >
            {{ message.content }}
          </div>

          <!-- AI 메시지 -->
          <div
            v-else
            class="max-w-[95%] rounded-2xl bg-gray-100 px-4 py-3 text-sm text-gray-800 dark:bg-gray-800 dark:text-gray-200"
          >
            <div
              class="chat-markdown"
              v-html="renderMarkdown(message.content)"
              @click="handleMarkdownClick"
            ></div>
          </div>
        </div>

        <!-- 로딩 -->
        <div v-if="isLoading" class="flex justify-start">
          <div
            class="rounded-2xl bg-gray-100 px-4 py-3 text-sm text-gray-500 dark:bg-gray-800 dark:text-gray-400"
          >
            답변을 작성하고 있습니다...
          </div>
        </div>
      </div>

      <!-- 입력 영역 -->
      <form
        class="flex gap-2 border-t border-gray-200 p-3 dark:border-gray-700"
        @submit.prevent="submitMessage"
      >
        <input
          v-model="inputMessage"
          type="text"
          placeholder="질문을 입력하세요..."
          class="min-w-0 flex-1 rounded-xl border border-gray-300 bg-white px-3 py-2 text-sm outline-none focus:border-violet-500 dark:border-gray-600 dark:bg-gray-800 dark:text-white"
        />

        <button
          type="submit"
          class="flex h-10 w-10 items-center justify-center rounded-xl bg-violet-600 text-white hover:bg-violet-700 disabled:cursor-not-allowed disabled:opacity-50"
          :disabled="isLoading || !inputMessage.trim()"
        >
          <i class="bi bi-send"></i>
        </button>
      </form>
    </div>

    <!-- 플로팅 버튼 -->
    <div class="flex justify-end">
      <button
        v-if="!isOpen"
        type="button"
        class="flex h-14 w-14 items-center justify-center rounded-full bg-violet-600 text-2xl text-white shadow-lg transition hover:bg-violet-700 hover:shadow-xl"
        @click="toggleChat"
      >
        <i class="bi bi-chat-dots-fill"></i>
      </button>
    </div>
  </div>
</template>

<script setup>
import DOMPurify from 'dompurify';
import { marked } from 'marked';
import { nextTick, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import { sendMessage } from '@/api/chat';

const route = useRoute();
const router = useRouter();

const isOpen = ref(false);
const inputMessage = ref('');
const isLoading = ref(false);
const chatBody = ref(null);

const messages = ref([
  {
    role: 'assistant',
    content:
      '안녕하세요! Devlog AI입니다. 게시판 또는 개발 관련 질문을 해보세요.',
  },
]);

const toggleChat = () => {
  isOpen.value = !isOpen.value;
};

const renderMarkdown = content => {
  const html = marked.parse(content);

  return DOMPurify.sanitize(html);
};

// AI 답변의 링크 클릭 처리
const handleMarkdownClick = event => {
  // 실제 클릭한 요소에서 가장 가까운 a 태그 찾기
  const link = event.target.closest('a');

  // 링크가 아니면 아무것도 하지 않음
  if (!link) {
    return;
  }

  const href = link.getAttribute('href');

  // href가 없으면 아무것도 하지 않음
  if (!href) {
    return;
  }

  // Devlog 내부 게시글 링크인 경우
  if (href.startsWith('/posts/')) {
    // 브라우저 기본 페이지 이동 방지
    event.preventDefault();

    // Vue Router로 이동
    router.push(href);
  }
};

const scrollToBottom = async () => {
  await nextTick();

  if (chatBody.value) {
    chatBody.value.scrollTop = chatBody.value.scrollHeight;
  }
};

const submitMessage = async () => {
  const message = inputMessage.value.trim();

  if (!message || isLoading.value) {
    return;
  }

  messages.value.push({
    role: 'user',
    content: message,
  });

  inputMessage.value = '';

  await scrollToBottom();

  try {
    isLoading.value = true;

    // 현재 게시글 상세 페이지라면 postId 가져오기
    const currentPostId =
      route.path.startsWith('/posts/') && route.params.id
        ? Number(route.params.id)
        : null;

    // 첫 번째 기본 AI 인사말을 제외하고 최근 메시지 10개만 가져오기
    const recentMessages = messages.value.slice(1).slice(-10);

    const response = await sendMessage(recentMessages, currentPostId);

    messages.value.push({
      role: 'assistant',
      content: response.message,
    });
  } catch (error) {
    console.error(error);

    messages.value.push({
      role: 'assistant',
      content: '답변을 가져오는 중 오류가 발생했습니다.',
    });
  } finally {
    isLoading.value = false;

    await scrollToBottom();
  }
};
</script>

<style scoped>
.chat-markdown {
  min-width: 0;
  line-height: 1.6;
  overflow-wrap: anywhere;
}

/* 문단 */
.chat-markdown :deep(p) {
  margin-bottom: 0.5rem;
}

.chat-markdown :deep(p:last-child) {
  margin-bottom: 0;
}

/* 제목 */
.chat-markdown :deep(h1),
.chat-markdown :deep(h2),
.chat-markdown :deep(h3) {
  margin-top: 1rem;
  margin-bottom: 0.5rem;
  font-weight: 700;
}

.chat-markdown :deep(h1) {
  font-size: 1.25rem;
}

.chat-markdown :deep(h2) {
  font-size: 1.125rem;
}

.chat-markdown :deep(h3) {
  font-size: 1rem;
}

/* 리스트 */
.chat-markdown :deep(ul) {
  margin: 0.5rem 0;
  padding-left: 1.25rem;
  list-style-type: disc;
}

.chat-markdown :deep(ol) {
  margin: 0.5rem 0;
  padding-left: 1.25rem;
  list-style-type: decimal;
}

.chat-markdown :deep(li) {
  margin-bottom: 0.25rem;
}

/* 강조 */
.chat-markdown :deep(strong) {
  font-weight: 700;
}

/* 인라인 코드 */
.chat-markdown :deep(code) {
  border-radius: 0.25rem;
  background: #e5e7eb;
  padding: 0.15rem 0.35rem;
  font-size: 0.8rem;
  color: #7c3aed;
}

.dark .chat-markdown :deep(code) {
  background: #374151;
  color: #c4b5fd;
}

/* 코드 블록 */
.chat-markdown :deep(pre) {
  margin: 0.75rem 0;
  overflow-x: auto;
  border-radius: 0.5rem;
  background: #111827;
  padding: 0.75rem;
}

.chat-markdown :deep(pre code) {
  background: transparent;
  padding: 0;
  color: #f9fafb;
}

/* 표 */
.chat-markdown :deep(table) {
  width: 100%;
  margin: 0.75rem 0;
  border-collapse: collapse;
  font-size: 0.8rem;
}

.chat-markdown :deep(th),
.chat-markdown :deep(td) {
  border: 1px solid #d1d5db;
  padding: 0.5rem;
  text-align: left;
  vertical-align: top;
}

.chat-markdown :deep(th) {
  background: #f3f4f6;
  font-weight: 700;
}

.dark .chat-markdown :deep(th),
.dark .chat-markdown :deep(td) {
  border-color: #4b5563;
}

.dark .chat-markdown :deep(th) {
  background: #1f2937;
}

/* 인용문 */
.chat-markdown :deep(blockquote) {
  margin: 0.75rem 0;
  border-left: 3px solid #8b5cf6;
  padding-left: 0.75rem;
  color: #6b7280;
}

.dark .chat-markdown :deep(blockquote) {
  color: #9ca3af;
}

/* 링크 */
.chat-markdown :deep(a) {
  color: #7c3aed;
  font-weight: 600;
  text-decoration: underline;
  cursor: pointer;
}

.chat-markdown :deep(a:hover) {
  color: #6d28d9;
}

.dark .chat-markdown :deep(a) {
  color: #a78bfa;
}

.dark .chat-markdown :deep(a:hover) {
  color: #c4b5fd;
}
</style>
