document.addEventListener('DOMContentLoaded', () => {
    const chatContainer = document.getElementById('chat-container');
    const inputForm = document.getElementById('input-form');
    const messageInput = document.getElementById('message-input');
    const sendBtn = document.getElementById('send-btn');

    const API_URL = 'http://localhost:8080/api/v1/chat/ask';

    inputForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const userMessage = messageInput.value.trim();
        if (!userMessage) return;

        appendMessage(userMessage, 'user');
        messageInput.value = '';
        toggleInput(true);

        const thinkingBubble = appendMessage('Thinking...', 'ai', true);

        try {
            const response = await fetch(API_URL, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ userMessage: userMessage }),
            });
            
            removeMessage(thinkingBubble);

            if (!response.ok) {
                const errorData = await response.json();
                const errorMessage = errorData.aiResponse || 'Service temporarily unavailable. Please try again.';
                appendMessage(errorMessage, 'ai-error');
            } else {
                const data = await response.json();
                appendMessage(data.aiResponse, 'ai');
            }

        } catch (error) {
            removeMessage(thinkingBubble);
            appendMessage('Network error. Could not connect to the service.', 'ai-error');
        } finally {
            toggleInput(false);
            messageInput.focus();
        }
    });

    function appendMessage(text, type, isThinking = false) {
        const messageBubble = document.createElement('article');
        let bubbleClass = 'message-bubble';

        if (type === 'user') {
            bubbleClass += ' user-message';
        } else if (type === 'ai') {
            bubbleClass += ' ai-message';
        } else if (type === 'ai-error') {
            bubbleClass += ' ai-message'; // Style errors like AI messages
        }
        
        if (isThinking) {
            bubbleClass += ' thinking-bubble';
        }

        messageBubble.className = bubbleClass;
        
        const content = document.createElement('p');
        content.textContent = text;
        messageBubble.appendChild(content);
        
        chatContainer.appendChild(messageBubble);
        scrollToBottom();
        return messageBubble;
    }
    
    function removeMessage(bubble) {
        if (bubble) {
            chatContainer.removeChild(bubble);
        }
    }

    function toggleInput(disabled) {
        messageInput.disabled = disabled;
        sendBtn.disabled = disabled;
    }

    function scrollToBottom() {
        chatContainer.scrollTop = chatContainer.scrollHeight;
    }
});
