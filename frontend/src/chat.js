import { BACKEND_URL } from "./api";

export class ChatService {
    constructor(baseUrl = BACKEND_URL, fetchRequest = (...args) => globalThis.fetch(...args)) {
        this.url = `${baseUrl.replace(/\/$/, "")}/api/ai/chat`;
        this.fetchRequest = fetchRequest;
        this.messages = [];
    }

    async send(text) {
        const userMessage = { role: "user", content: text };
        const response = await this.fetchRequest(this.url, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ messages: [...this.messages, userMessage] })
        });

        if (!response.ok) throw new Error(`HTTP ${response.status}`);

        const data = await response.json();
        if (!Array.isArray(data.messages) || data.messages.length === 0 ||
            data.messages.some(message => !message || typeof message.role !== "string") ||
            data.messages.at(-1).role !== "assistant") {
            throw new Error("Ongeldig antwoord van de server");
        }

        this.messages.push(userMessage, ...data.messages);
        return data.messages;
    }
}

export function setupChat({ form, input, sendButton, messages, status }, service = new ChatService(), onResponse = async () => {}) {
    let pending = false;

    function appendMessage(text, role) {
        const element = document.createElement("div");
        element.className = `chat-message chat-message-${role}`;
        element.textContent = text;
        messages.appendChild(element);
        messages.scrollTop = messages.scrollHeight;
        return element;
    }

    form.addEventListener("submit", async event => {
        event.preventDefault();
        const text = input.value.trim();
        if (!text || pending) return;

        pending = true;
        sendButton.disabled = true;
        input.disabled = true;
        status.textContent = "Bezig met antwoorden...";
        const userElement = appendMessage(text, "user");
        input.value = "";

        try {
            const response = await service.send(text);
            for (const message of response) {
                if (message.role === "assistant") {
                    if (message.content) appendMessage(message.content, "assistant");
                }
            }
            status.textContent = "";
            try {
                await onResponse();
            } catch (error) {
                status.textContent = "Gebouwen konden niet worden vernieuwd.";
                console.error("Refreshing buildings failed:", error);
            }
        } catch (error) {
            status.textContent = "Geen antwoord ontvangen. Controleer de kaart voordat je het opnieuw probeert.";
            input.value = text;
            userElement.remove();
            console.error("Chat request failed:", error);
            try {
                await onResponse();
            } catch (refreshError) {
                status.textContent = "Geen antwoord ontvangen en gebouwen konden niet worden vernieuwd.";
                console.error("Refreshing buildings failed:", refreshError);
            }
        } finally {
            pending = false;
            sendButton.disabled = false;
            input.disabled = false;
            input.focus();
        }
    });
}
