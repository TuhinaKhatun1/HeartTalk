import { useState } from "react";
import ChatBubble from "../components/ChatBubble";
import MessageInput from "../components/MessageInput";

export default function Chat() {
  const [messages, setMessages] = useState([
    { sender: "bot", text: "Hi, I’m HeartTalk. I’m here to listen 💙" },
  ]);

  const handleSend = (text) => {
    setMessages((prev) => [
      ...prev,
      { sender: "user", text },
      { sender: "bot", text: "I hear you. Tell me more." },
    ]);
  };

  return (
    <div style={styles.wrapper}>
      <div style={styles.card}>
        <h2 style={styles.title}>HeartTalk Chat</h2>

        <div style={styles.chatArea}>
          {messages.map((m, i) => (
            <ChatBubble key={i} sender={m.sender} text={m.text} />
          ))}
        </div>

        <MessageInput onSend={handleSend} />
      </div>
    </div>
  );
}

const styles = {
  wrapper: {
    width: "100%",
    display: "flex",
    justifyContent: "center",
  },
  card: {
    width: "420px",
    height: "600px",
    background: "#ffffff",
    borderRadius: "16px",
    boxShadow: "0 10px 30px rgba(0,0,0,0.1)",
    display: "flex",
    flexDirection: "column",
    padding: "16px",
  },
  title: {
    textAlign: "center",
    marginBottom: "10px",
  },
  chatArea: {
    flex: 1,
    overflowY: "auto",
    padding: "10px",
  },
};
