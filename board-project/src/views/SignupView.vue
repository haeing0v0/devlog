<template>
  <AuthCard
    title="회원가입"
    description="Devlog 계정을 만들어보세요."
    :error-message="errorMessage"
    submit-class="w-full rounded-xl bg-violet-600 px-4 py-3 font-medium text-white transition hover:bg-violet-700"
    @submit="submit"
  >
    <!-- 아이디 -->
    <div>
      <label for="loginId" class="form-label">아이디</label>

      <input
        id="loginId"
        v-model="form.loginId"
        type="text"
        class="auth-input"
        placeholder="아이디를 입력하세요."
      />
    </div>

    <!-- 비밀번호 -->
    <div>
      <label for="password" class="form-label">비밀번호</label>

      <input
        id="password"
        v-model="form.password"
        type="password"
        class="auth-input"
        placeholder="비밀번호를 입력하세요."
      />
    </div>

    <!-- 비밀번호 확인 -->
    <div>
      <label for="passwordConfirm" class="form-label">비밀번호 확인</label>

      <input
        id="passwordConfirm"
        v-model="passwordConfirm"
        type="password"
        class="auth-input"
        placeholder="비밀번호를 다시 입력하세요."
      />
    </div>

    <!-- 닉네임 -->
    <div>
      <label for="nickname" class="form-label">닉네임</label>

      <input
        id="nickname"
        v-model="form.nickname"
        type="text"
        class="auth-input"
        placeholder="닉네임을 입력하세요."
      />
    </div>

    <!-- 로그인 -->
    <template #form-footer>
      <div class="text-center text-sm text-gray-500 dark:text-gray-400">
        이미 계정이 있으신가요?

        <RouterLink :to="{ name: 'Login' }" class="auth-link"
          >로그인</RouterLink
        >
      </div>
    </template>
  </AuthCard>
</template>

<script setup>
import { reactive, ref } from 'vue';
import { useRouter } from 'vue-router';

import { signup } from '@/api/auth';
import { getErrorMessage } from '@/api/client';
import AuthCard from '@/components/auth/AuthCard.vue';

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
    errorMessage.value = getErrorMessage(error, '회원가입에 실패했습니다.');
  }
};
</script>
