<template>
  <AdminGrid
    v-model:keyword="keyword"
    entity-name="게시글"
    description="Devlog에 등록된 게시글을 관리합니다."
    search-placeholder="제목 또는 작성자"
    :row-data="rows"
    :column-defs="columnDefs"
    :is-loading="isLoading"
    @search="fetchRows"
    @cell-clicked="onCellClicked"
  />
</template>

<script setup>
import { deleteAdminPost, getAdminPosts } from '@/api/admin';
import AdminGrid from '@/components/admin/AdminGrid.vue';
import { renderActionButton } from '@/components/admin/adminGridRenderers';
import { useAdminGrid } from '@/composables/useAdminGrid';
import { usePostNavigation } from '@/composables/usePostNavigation';

const { goPostDetail } = usePostNavigation();

const { rows, keyword, isLoading, fetchRows, runAction } = useAdminGrid(
  getAdminPosts,
  '게시글',
);

// 게시글 컬럼
const columnDefs = [
  {
    headerName: '번호',
    field: 'postId',
    width: 90,
  },
  {
    headerName: '카테고리',
    field: 'categoryName',
    width: 140,
  },
  {
    headerName: '제목',
    field: 'title',
    flex: 2,
    minWidth: 250,
  },
  {
    headerName: '작성자',
    field: 'nickname',
    flex: 1,
    minWidth: 120,
  },
  {
    headerName: '로그인 ID',
    field: 'loginId',
    flex: 1,
    minWidth: 120,
  },
  {
    headerName: '조회수',
    field: 'views',
    width: 100,
  },
  {
    headerName: '작성일',
    field: 'createdAt',
    width: 180,
  },
  {
    headerName: '상세',
    colId: 'detail',
    width: 90,
    sortable: false,
    resizable: false,

    cellRenderer: () => renderActionButton('보기'),
  },
  {
    headerName: '관리',
    colId: 'delete',
    width: 90,
    sortable: false,
    resizable: false,

    cellRenderer: () => renderActionButton('삭제', true),
  },
];

// AG Grid 셀 클릭
const onCellClicked = event => {
  const columnId = event.column.getColId();

  if (columnId === 'detail') {
    goPostDetail(event.data.postId);

    return;
  }

  if (columnId === 'delete') {
    removePost(event.data);
  }
};

// 게시글 삭제
const removePost = post => {
  return runAction({
    confirmMessage: `"${post.title}" 게시글을 삭제하시겠습니까?\n삭제된 게시글은 복구할 수 없습니다.`,
    actionName: '게시글 삭제',
    action: () => deleteAdminPost(post.postId),
  });
};
</script>
