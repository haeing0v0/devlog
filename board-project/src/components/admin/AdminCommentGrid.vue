<template>
  <AdminGrid
    v-model:keyword="keyword"
    entity-name="댓글"
    description="Devlog에 등록된 댓글을 관리합니다."
    search-placeholder="댓글 내용 또는 작성자"
    :row-data="rows"
    :column-defs="columnDefs"
    :is-loading="isLoading"
    @search="fetchRows"
    @cell-clicked="onCellClicked"
  />
</template>

<script setup>
import { deleteAdminComment, getAdminComments } from '@/api/admin';
import AdminGrid from '@/components/admin/AdminGrid.vue';
import { renderActionButton } from '@/components/admin/adminGridRenderers';
import { useAdminGrid } from '@/composables/useAdminGrid';
import { usePostNavigation } from '@/composables/usePostNavigation';

const { goPostDetail } = usePostNavigation();

const { rows, keyword, isLoading, fetchRows, runAction } = useAdminGrid(
  getAdminComments,
  '댓글',
);

// 댓글 컬럼
const columnDefs = [
  {
    headerName: '번호',
    field: 'commentId',
    width: 90,
  },
  {
    headerName: '댓글',
    field: 'content',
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
    headerName: '원본 게시글',
    field: 'postTitle',
    flex: 2,
    minWidth: 220,
  },
  {
    headerName: '작성일',
    field: 'createdAt',
    width: 180,
  },
  {
    headerName: '게시글',
    colId: 'post',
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

  // 원본 게시글 이동
  if (columnId === 'post') {
    goPostDetail(event.data.postId);

    return;
  }

  // 댓글 삭제
  if (columnId === 'delete') {
    removeComment(event.data);
  }
};

// 댓글 삭제
const removeComment = comment => {
  return runAction({
    confirmMessage:
      '이 댓글을 삭제하시겠습니까?\n삭제된 댓글은 복구할 수 없습니다.',
    actionName: '댓글 삭제',
    action: () => deleteAdminComment(comment.commentId),
  });
};
</script>
