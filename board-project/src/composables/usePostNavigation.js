import { useRouter } from 'vue-router';

export const usePostNavigation = () => {
  const router = useRouter();

  const goPostList = () => router.push({ name: 'PostList' });

  const goPostDetail = postId =>
    router.push({ name: 'PostDetail', params: { id: postId } });

  const goPostEdit = postId =>
    router.push({ name: 'PostEdit', params: { id: postId } });

  return { goPostList, goPostDetail, goPostEdit };
};
