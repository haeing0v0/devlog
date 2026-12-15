<template>
  <form @submit.prevent="submit">
    <!-- 카테고리 -->
    <div>
      <label for="category" class="form-label"> 카테고리 </label>

      <select id="category" v-model="form.category" class="form-input" required>
        <option value="" disabled>카테고리를 선택하세요</option>

        <option
          v-for="category in categories"
          :key="category.id"
          :value="category.id"
        >
          {{ category.name }}
        </option>
      </select>
    </div>

    <!-- 제목 -->
    <div class="mt-6">
      <label for="title" class="form-label"> 제목 </label>

      <input
        id="title"
        v-model="form.title"
        type="text"
        class="form-input"
        placeholder="제목을 입력하세요"
        required
      />
    </div>

    <!-- 내용 -->
    <div class="mt-6">
      <label for="content" class="form-label"> 내용 </label>

      <textarea
        id="content"
        v-model="form.content"
        rows="12"
        class="form-textarea"
        placeholder="내용을 입력하세요"
        required
      ></textarea>
    </div>

    <!-- 버튼 -->
    <div class="mt-6 flex justify-end gap-2">
      <button type="button" class="btn btn-secondary" @click="cancel">
        취소
      </button>

      <button type="submit" class="btn btn-primary">
        {{ submitLabel }}
      </button>
    </div>
  </form>
</template>

<script setup>
import { reactive } from 'vue';
import { useRouter } from 'vue-router';

import { categories } from '@/data/categories';

const props = defineProps({
  submitLabel: {
    type: String,
    default: '저장',
  },

  initialValues: {
    type: Object,
    default: () => ({
      category: '',
      title: '',
      content: '',
    }),
  },
});

const emit = defineEmits(['submit']);

const router = useRouter();

const form = reactive({
  category: props.initialValues.category ?? '',
  title: props.initialValues.title ?? '',
  content: props.initialValues.content ?? '',
});

const submit = () => {
  emit('submit', {
    category: form.category,
    title: form.title,
    content: form.content,
  });
};

const cancel = () => {
  router.back();
};
</script>
