import { onMounted, ref } from 'vue';
import { getErrorMessage } from '@/api/client';

export const useAdminGrid = (fetchList, entityName) => {
  const rows = ref([]);
  const keyword = ref('');
  const isLoading = ref(false);
  let latestRequestId = 0;

  // 목록 조회 및 검색
  const fetchRows = async () => {
    const requestId = ++latestRequestId;
    isLoading.value = true;

    try {
      const data = await fetchList(keyword.value.trim());

      // 가장 최근 조회 결과만 반영
      if (requestId === latestRequestId) {
        rows.value = data;
      }
    } catch (error) {
      console.error(`${entityName} 목록 조회 실패`, error);
    } finally {
      if (requestId === latestRequestId) {
        isLoading.value = false;
      }
    }
  };

  // 관리 작업 확인 및 처리
  const runAction = async ({ confirmMessage, actionName, action }) => {
    if (!window.confirm(confirmMessage)) {
      return;
    }

    try {
      await action();
      await fetchRows();
    } catch (error) {
      console.error(`${actionName} 실패`, error);
      window.alert(getErrorMessage(error, `${actionName}에 실패했습니다.`));
    }
  };

  onMounted(fetchRows);

  return { rows, keyword, isLoading, fetchRows, runAction };
};
