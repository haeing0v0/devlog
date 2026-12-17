import client from './client';

export const sendMessage = (messages, currentPostId) =>
  client.post('/chat', {
    messages,
    currentPostId,
  });
