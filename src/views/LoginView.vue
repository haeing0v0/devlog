<template>
  <div class="mx-auto max-w-md">
    <div
      class="rounded-2xl border border-gray-200 bg-white p-8 shadow-sm dark:border-gray-700 dark:bg-gray-900"
    >
      <!-- 제목 -->
      <div class="mb-8 text-center">
        <h1 class="text-2xl font-bold text-gray-800 dark:text-gray-100">
          로그인
        </h1>

        <p class="mt-2 text-sm text-gray-500 dark:text-gray-400">
          Devlog에 로그인하세요.
        </p>
      </div>

      <!-- 로그인 폼 -->
      <form class="space-y-5" @submit.prevent="submit">
        <!-- 아이디 -->
        <div>
          <label for="loginId" class="form-label"> 아이디 </label>

          <input
            id="loginId"
            v-model="form.loginId"
            type="text"
            class="form-input"
            placeholder="아이디를 입력하세요."
            required
          />
        </div>

        <!-- 비밀번호 -->
        <div>
          <label for="password" class="form-label"> 비밀번호 </label>

          <input
            id="password"
            v-model="form.password"
            type="password"
            class="form-input"
            placeholder="비밀번호를 입력하세요."
            required
          />
        </div>

        <!-- 에러 메시지 -->
        <p v-if="errorMessage" class="text-sm text-red-500">
          {{ errorMessage }}
        </p>

        <!-- 로그인 버튼 -->
        <button type="submit" class="btn btn-primary btn-lg w-full">
          로그인
        </button>
      </form>
    </div>

    <!-- 회원가입 -->
    <div class="py-4 text-center text-sm text-gray-500 dark:text-gray-400">
      아직 계정이 없으신가요?

      <RouterLink
        :to="{ name: 'Signup' }"
        class="ml-1 font-medium text-violet-600 hover:text-violet-700"
      >
        회원가입
      </RouterLink>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue';
import { useRouter } from 'vue-router';

import { authStore } from '@/stores/auth';

const router = useRouter();

const form = reactive({
  loginId: '',
  password: '',
});

const errorMessage = ref('');

// 로그인
const submit = async () => {
  errorMessage.value = '';

  try {
    await authStore.login(form);

    router.push({
      name: 'PostList',
    });
  } catch (error) {
    errorMessage.value = error.response?.data || '로그인에 실패했습니다.';
  }
};
</script>
