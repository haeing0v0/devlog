<template>
  <textarea
    v-model="content"
    rows="3"
    :maxlength="maxLength"
    class="w-full resize-none rounded-xl border border-gray-300 px-4 py-3 text-sm outline-none transition focus:border-violet-500 focus:ring-2 focus:ring-violet-200 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-100"
    :placeholder="placeholder"
  ></textarea>

  <div class="mt-3 flex items-center justify-between">
    <span class="text-xs text-gray-400">
      {{ modelValue.length }} / {{ maxLength }}
    </span>

    <slot />
  </div>
</template>

<script setup>
import { computed } from 'vue';

const props = defineProps({
  modelValue: {
    type: String,
    required: true,
  },
  placeholder: {
    type: String,
    default: '',
  },
});

const emit = defineEmits(['update:modelValue']);

const maxLength = 1000;
const content = computed({
  get: () => props.modelValue,
  set: value => emit('update:modelValue', value),
});
</script>
