HeartTalk
Safety-first mental health chatbot with rule-based NLP and optional LLM fallback 💬 HeartTalk

A Safety-First, State-Driven Mental Health Chat System

HeartTalk is a full-stack conversational system built to handle emotionally sensitive conversations with control, safety, and predictability.

Instead of relying blindly on large language models, HeartTalk uses a rule-first architecture where intent, emotional state, and conversation context explicitly drive every response. Optional LLM integration exists only as a fallback — never as the core logic.

This project focuses on how real conversational systems should be engineered, not just how they should sound.

🔍 Problem Statement

Most chatbots:

respond without understanding emotional context

fail to handle aggression or unsafe inputs

rely entirely on probabilistic LLM output

lack memory or conversation control

HeartTalk addresses these issues by introducing:

explicit conversation states

intent priority and safety overrides

deterministic response planning

🧠 How HeartTalk Thinks (At a High Level)

Every user message is processed through a structured pipeline:

User Input ↓ Intent Classification (rule-based) ↓ Mood Detection ↓ Conversation State Evaluation ↓ Safety & Priority Checks ↓ Response Planner ├─ Rule-based response └─ LLM fallback (optional)

No response is generated without passing through context, emotion, and safety checks.

🚦 Core Design Principles 1️⃣ Rule-First, Not LLM-First

LLMs are powerful but unpredictable. HeartTalk ensures that safety and emotional logic are always deterministic.

2️⃣ State > Scripts

Conversations are not linear scripts. HeartTalk uses a finite state machine (FSM) to prevent repetition, premature closure, and context loss.

3️⃣ Safety Overrides Everything

Aggressive or high-risk inputs override normal conversation flow and trigger controlled responses.

⚙️ Key Features 🧠 Intent Detection

Venting

Seeking support

Self-reflection

Aggression (priority override)

😌 Mood Detection

Sad

Anxious

Angry

Neutral

🔄 Conversation State Engine

Tracks conversation progress across messages

Prevents robotic or generic replies

🛡️ Safety-Aware Responses

Aggression never receives generic empathy

Designed for future crisis escalation workflows

🧩 Session-Based Memory

Conversation context stored per user

Enables personalization and analytics

🤖 Optional LLM Fallback

Gemini / OpenAI supported

Used only when rule confidence is low

System works fully without any LLM

🏗️ Technology Stack Backend

Java 21

Spring Boot

Spring Security (JWT)

JPA / Hibernate

PostgreSQL

Maven

Frontend

React (Vite)

Axios

Responsive chat interface

🔐 Security & Access Control

Stateless authentication using JWT

Protected APIs for all chat interactions

No secrets committed to source control

Environment-variable–based configuration

▶️ Running Locally Backend cd hearttalk-backend mvn clean mvn spring-boot:run

Frontend cd hearttalk-frontend npm install npm run dev

🧪 API Example POST /api/secure/chat Authorization: Bearer <JWT_TOKEN>

{ "message": "I feel overwhelmed" }

Response includes:

detected intent

detected mood

generated reply

💬 Sample Interaction User: hi Bot: Warm greeting

User: i feel lost Bot: Empathetic clarification

User: i don’t know what to do Bot: Supportive guidance

User: i feel angry Bot: Safety-aware response

The conversation never jumps stages or closes prematurely.

📈 Future Extensions

Crisis detection with helpline escalation

Emotion trend visualization

Conversation summaries

Personalized coping strategies

Multilingual support

Admin analytics dashboard

🎯 What This Project Shows

Strong backend system design

Finite state machines in real-world applications

Intent prioritization and safety handling

Secure API development

Hybrid rule-based + LLM architecture

This is not a demo chatbot — it’s a foundation.