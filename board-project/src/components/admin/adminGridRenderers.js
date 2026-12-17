export const renderActionButton = (label, danger = false) => {
  const button = document.createElement('button');
  button.type = 'button';
  button.textContent = label;
  button.className = danger
    ? 'text-xs font-medium text-red-500'
    : 'text-xs font-medium text-violet-600';

  return button;
};
