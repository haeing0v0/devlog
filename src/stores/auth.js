import { reactive } from 'vue';

import { getMe, login as loginApi, logout as logoutApi } from '@/api/auth';

export const authStore = reactive({
  user: null, //현재 로그인 사용자
  initialized: false, //최초 로그인 상태 확인 여부

  // 현재 로그인 사용자 조회
  async fetchMe() {
    try {
      this.user = await getMe();
    } catch (error) {
      this.user = null;
    }
  },

  // 로그인
  async login(form) {
    const user = await loginApi(form);

    this.user = user;

    return user;
  },

  // 로그아웃
  async logout() {
    await logoutApi();

    this.user = null;
  },
});
