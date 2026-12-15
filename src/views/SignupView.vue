<template>
  <div class="mx-auto max-w-md">
    <div
      class="rounded-2xl border border-gray-200 bg-white p-8 shadow-sm dark:border-gray-700 dark:bg-gray-900"
    >
      <!-- 제목 -->
      <div class="mb-8 text-center">
        <h1 class="text-2xl font-bold text-gray-800 dark:text-gray-100">
          회원가입
        </h1>

        <p class="mt-2 text-sm text-gray-500 dark:text-gray-400">
          Devlog 계정을 만들어보세요.
        </p>
      </div>

      <form class="space-y-5" @submit.prevent="submit">
        <!-- 아이디 -->
        <div>
          <label
            for="loginId"
            class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300"
          >
            아이디
          </label>

          <input
            id="loginId"
            v-model="form.loginId"
            type="text"
            class="w-full rounded-xl border border-gray-300 px-4 py-3 outline-none transition focus:border-violet-500 focus:ring-2 focus:ring-violet-200 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-100"
            placeholder="아이디를 입력하세요."
          />
        </div>

        <!-- 비밀번호 -->
        <div>
          <label
            for="password"
            class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300"
          >
            비밀번호
          </label>

          <input
            id="password"
            v-model="form.password"
            type="password"
            class="w-full rounded-xl border border-gray-300 px-4 py-3 outline-none transition focus:border-violet-500 focus:ring-2 focus:ring-violet-200 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-100"
            placeholder="비밀번호를 입력하세요."
          />
        </div>

        <!-- 비밀번호 확인 -->
        <div>
          <label
            for="passwordConfirm"
            class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300"
          >
            비밀번호 확인
          </label>

          <input
            id="passwordConfirm"
            v-model="passwordConfirm"
            type="password"
            class="w-full rounded-xl border border-gray-300 px-4 py-3 outline-none transition focus:border-violet-500 focus:ring-2 focus:ring-violet-200 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-100"
            placeholder="비밀번호를 다시 입력하세요."
          />
        </div>

        <!-- 닉네임 -->
        <div>
          <label
            for="nickname"
            class="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300"
          >
            닉네임
          </label>

          <input
            id="nickname"
            v-model="form.nickname"
            type="text"
            class="w-full rounded-xl border border-gray-300 px-4 py-3 outline-none transition focus:border-violet-500 focus:ring-2 focus:ring-violet-200 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-100"
            placeholder="닉네임을 입력하세요."
          />
        </div>

        <!-- 에러 메시지 -->
        <p v-if="errorMessage" class="text-sm text-red-500">
          {{ errorMessage }}
        </p>

        <!-- 회원가입 -->
        <button
          type="submit"
          class="w-full rounded-xl bg-violet-600 px-4 py-3 font-medium text-white transition hover:bg-violet-700"
        >
          회원가입
        </button>

        <!-- 로그인 -->
        <div class="text-center text-sm text-gray-500 dark:text-gray-400">
          이미 계정이 있으신가요?

          <RouterLink
            :to="{ name: 'Login' }"
            class="ml-1 font-medium text-violet-600 hover:text-violet-700"
          >
            로그인
          </RouterLink>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue';
import { useRouter } from 'vue-router';

import { signup } from '@/api/auth';

const router = useRouter();

const form = reactive({
  loginId: '',
  password: '',
  nickname: '',
});

const passwordConfirm = ref('');
const errorMessage = ref('');

// 회원가입
const submit = async () => {
  errorMessage.value = '';

  // 입력 확인
  if (!form.loginId || !form.password || !form.nickname) {
    errorMessage.value = '모든 항목을 입력해주세요.';
    return;
  }

  // 비밀번호 확인
  if (form.password !== passwordConfirm.value) {
    errorMessage.value = '비밀번호가 일치하지 않습니다.';
    return;
  }

  try {
    await signup(form);

    alert('회원가입이 완료되었습니다.');

    router.push({
      name: 'Login',
    });
  } catch (error) {
    errorMessage.value = error.response?.data || '회원가입에 실패했습니다.';
  }
};
</script>
