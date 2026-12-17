<template>
  <AuthCard
    title="로그인"
    description="Devlog에 로그인하세요."
    :error-message="errorMessage"
    @submit="submit"
  >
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

    <!-- 회원가입 -->
    <template #footer>
      <div class="py-4 text-center text-sm text-gray-500 dark:text-gray-400">
        아직 계정이 없으신가요?

        <RouterLink :to="{ name: 'Signup' }" class="auth-link">
          회원가입
        </RouterLink>
      </div>
    </template>
  </AuthCard>
</template>

<script setup>
import { reactive, ref } from 'vue';
import { getErrorMessage } from '@/api/client';
import AuthCard from '@/components/auth/AuthCard.vue';
import { usePostNavigation } from '@/composables/usePostNavigation';
import { authStore } from '@/stores/auth';

const { goPostList } = usePostNavigation();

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

    goPostList();
  } catch (error) {
    errorMessage.value = getErrorMessage(error, '로그인에 실패했습니다.');
  }
};
</script>
