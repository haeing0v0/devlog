<template>
  <div>
    <!-- 페이지 헤더 -->
    <div class="mb-8 flex items-end justify-between">
      <div>
        <div class="flex items-center gap-3">
          <i
            v-if="currentCategory && !keyword"
            :class="['bi text-xl text-violet-500', currentCategory.icon]"
          ></i>

          <i v-if="keyword" class="bi bi-search text-xl text-violet-500"></i>

          <h1 class="text-2xl font-bold text-gray-800 dark:text-gray-100">
            {{ pageTitle }}
          </h1>
        </div>

        <p class="mt-2 text-sm text-gray-500 dark:text-gray-400">
          {{ pageDescription }}
        </p>
      </div>

      <!-- 글쓰기 -->
      <RouterLink to="/posts/create" class="btn btn-primary">
        <i class="bi bi-pencil-square mr-2"></i>
        글쓰기
      </RouterLink>
    </div>

    <!-- 게시글 수 -->
    <div class="mb-4 text-sm text-gray-500 dark:text-gray-400">
      총

      <strong class="text-violet-600 dark:text-violet-400">
        {{ filteredPosts.length }}
      </strong>

      개의 게시글
    </div>

    <!-- 게시글 목록 -->
    <PostTable
      v-if="filteredPosts.length > 0"
      :posts="filteredPosts"
      @row-click="goPostDetail"
    />

    <!-- 검색 결과 없음 -->
    <div v-else class="py-20 text-center">
      <i class="bi bi-search text-4xl text-gray-300 dark:text-gray-600"></i>

      <p class="mt-4 text-gray-500 dark:text-gray-400">검색 결과가 없습니다.</p>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';

import PostTable from '@/components/posts/PostTable.vue';

import { getPosts } from '@/api/posts';
import { categories } from '@/data/categories';

const route = useRoute();
const router = useRouter();

const posts = ref([]);

const fetchPosts = async () => {
  const data = await getPosts();

  posts.value = data.map(post => ({
    ...post,

    // 실제 게시글 ID
    id: post.postId,
  }));
};

onMounted(() => {
  fetchPosts();
});

// URL 카테고리
const categoryId = computed(() => {
  return route.params.category;
});

// URL 검색어
const keyword = computed(() => {
  return route.query.keyword?.trim().toLowerCase() ?? '';
});

// 현재 카테고리
const currentCategory = computed(() => {
  return categories.find(category => category.id === categoryId.value);
});

// 페이지 제목
const pageTitle = computed(() => {
  if (keyword.value) {
    return `'${route.query.keyword}' 검색 결과`;
  }

  return currentCategory.value?.name ?? '전체 글';
});

// 페이지 설명
const pageDescription = computed(() => {
  if (keyword.value) {
    return '검색어와 관련된 게시글을 확인할 수 있습니다.';
  }

  return (
    currentCategory.value?.description ??
    '모든 카테고리의 게시글을 확인할 수 있습니다.'
  );
});

// 게시글 필터링
const filteredPosts = computed(() => {
  let filtered = posts.value;

  // 카테고리 필터링
  if (categoryId.value) {
    filtered = filtered.filter(post => post.category === categoryId.value);
  }

  // 검색어 필터링
  if (keyword.value) {
    filtered = filtered.filter(post => {
      const title = post.title.toLowerCase();
      const content = post.content.toLowerCase();
      const author = post.author.toLowerCase();

      return (
        title.includes(keyword.value) ||
        content.includes(keyword.value) ||
        author.includes(keyword.value)
      );
    });
  }

  // 현재 목록을 기준으로 게시글 번호 생성
  return filtered.map((post, index) => ({
    ...post,
    number: filtered.length - index,
  }));
});

// 게시글 상세 이동
const goPostDetail = post => {
  router.push({
    name: 'PostDetail',
    params: {
      id: post.id,
    },
  });
};
</script>
