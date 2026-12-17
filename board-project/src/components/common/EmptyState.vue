<template>
  <div class="py-20 text-center">
    <i :class="['bi', icon, 'text-4xl', iconClass]"></i>

    <p class="mt-4 text-gray-500 dark:text-gray-400">{{ message }}</p>

    <button
      v-if="actionLabel"
      type="button"
      class="btn btn-primary mt-6"
      @click="emit('action')"
    >
      {{ actionLabel }}
    </button>
  </div>
</template>

<script setup>
defineProps({
  message: {
    type: String,
    required: true,
  },
  icon: {
    type: String,
    default: 'bi-exclamation-circle',
  },
  iconClass: {
    type: String,
    default: 'text-gray-400',
  },
  actionLabel: {
    type: String,
    default: '',
  },
});

const emit = defineEmits(['action']);
</script>
