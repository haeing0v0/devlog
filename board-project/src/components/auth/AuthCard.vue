<template>
  <div class="mx-auto max-w-md">
    <div
      class="rounded-2xl border border-gray-200 bg-white p-8 shadow-sm dark:border-gray-700 dark:bg-gray-900"
    >
      <div class="mb-8 text-center">
        <h1 class="text-2xl font-bold text-gray-800 dark:text-gray-100">
          {{ title }}
        </h1>

        <p class="mt-2 text-sm text-gray-500 dark:text-gray-400">
          {{ description }}
        </p>
      </div>

      <form class="space-y-5" @submit.prevent="emit('submit')">
        <slot />

        <p v-if="errorMessage" class="text-sm text-red-500">
          {{ errorMessage }}
        </p>

        <button type="submit" :class="submitClass">{{ title }}</button>

        <slot name="form-footer" />
      </form>
    </div>

    <slot name="footer" />
  </div>
</template>

<script setup>
defineProps({
  title: {
    type: String,
    required: true,
  },
  description: {
    type: String,
    required: true,
  },
  errorMessage: {
    type: String,
    default: '',
  },
  submitClass: {
    type: String,
    default: 'btn btn-primary btn-lg w-full',
  },
});

const emit = defineEmits(['submit']);
</script>
