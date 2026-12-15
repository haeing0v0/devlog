<template>
  <div
    class="min-h-screen bg-gray-50 transition-colors duration-300 dark:bg-gray-950"
  >
    <TheSidebar :collapsed="collapsed" @toggle="collapsed = !collapsed" />

    <main
      class="min-h-screen text-gray-800 transition-all duration-300 dark:text-gray-100"
      :class="collapsed ? 'ml-[76px]' : 'ml-[260px]'"
    >
      <div class="min-h-screen p-[7rem]">
        <RouterView />
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import TheSidebar from '@/layouts/TheSidebar.vue';

const collapsed = ref(false);
</script>
