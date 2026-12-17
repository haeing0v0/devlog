<template>
  <AdminGrid
    v-model:keyword="keyword"
    entity-name="회원"
    description="Devlog에 가입한 회원을 관리합니다."
    search-placeholder="아이디 또는 닉네임"
    count-unit="명"
    :row-data="rows"
    :column-defs="columnDefs"
    :is-loading="isLoading"
    :animate-rows="true"
    @search="fetchRows"
    @cell-clicked="onCellClicked"
  />
</template>

<script setup>
import { getAdminUsers, updateAdminUserRole } from '@/api/admin';
import AdminGrid from '@/components/admin/AdminGrid.vue';
import { renderActionButton } from '@/components/admin/adminGridRenderers';
import { useAdminGrid } from '@/composables/useAdminGrid';
import { authStore } from '@/stores/auth';

const { rows, keyword, isLoading, fetchRows, runAction } = useAdminGrid(
  getAdminUsers,
  '회원',
);

// 컬럼 설정
const columnDefs = [
  {
    headerName: '번호',
    field: 'userId',
    width: 90,
  },
  {
    headerName: '로그인 ID',
    field: 'loginId',
    flex: 1,
    minWidth: 150,
  },
  {
    headerName: '닉네임',
    field: 'nickname',
    flex: 1,
    minWidth: 150,
  },
  {
    headerName: '권한',
    field: 'role',
    width: 120,
  },
  {
    headerName: '가입일',
    field: 'createdAt',
    width: 180,
  },
  {
    headerName: '관리',
    colId: 'manage',
    width: 160,
    sortable: false,
    resizable: false,
    cellRenderer: params => {
      if (params.data.userId === authStore.user?.userId) {
        return '<span class="text-xs text-gray-400">본인 계정</span>';
      }

      const label =
        params.data.role === 'USER' ? '관리자로 변경' : '일반 회원으로 변경';

      return renderActionButton(label);
    },
  },
];

// AG Grid 셀 클릭
const onCellClicked = event => {
  if (event.column.getColId() !== 'manage') {
    return;
  }

  const user = event.data;

  // 본인 계정
  if (user.userId === authStore.user?.userId) {
    return;
  }

  changeUserRole(user);
};

// 회원 권한 변경
const changeUserRole = user => {
  const newRole = user.role === 'ADMIN' ? 'USER' : 'ADMIN';

  return runAction({
    confirmMessage: `${user.nickname}님의 권한을 ${newRole}(으)로 변경하시겠습니까?`,
    actionName: '회원 권한 변경',
    action: () => updateAdminUserRole(user.userId, newRole),
  });
};
</script>
