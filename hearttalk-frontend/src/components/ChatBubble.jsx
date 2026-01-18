export default function ChatBubble({ sender, text }) {
  const isUser = sender === "user";

  return (
    <div
      style={{
        display: "flex",
        justifyContent: isUser ? "flex-end" : "flex-start",
        marginBottom: "8px",
      }}
    >
      <div
        style={{
          maxWidth: "70%",
          padding: "10px 14px",
          borderRadius: "18px",
          background: isUser ? "#4f46e5" : "#e5e7eb",
          color: isUser ? "white" : "black",
        }}
      >
        {text}
      </div>
    </div>
  );
}
