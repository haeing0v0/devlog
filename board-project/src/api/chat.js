import axios from 'axios';

export const sendMessage = async (messages, currentPostId) => {
  const response = await axios.post('/api/chat', {
    messages,
    currentPostId,
  });

  return response.data;
};
