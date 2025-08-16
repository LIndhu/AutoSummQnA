# pdf-gemini-chatbot
# 🤖 AI-Powered PDF Chatbot

A Java & Spring Boot-based chatbot that lets users ask natural language questions about PDF documents. It leverages the Gemini Large Language Model (LLM) via API integration to understand and respond intelligently based on the PDF content.

## 🛠 Tech Stack

- **Java 17**
- **Spring Boot**
- **Gemini API (LLM by Google)**
- **Apache PDFBox** for PDF parsing
- **RESTful API** architecture

---

## 🚀 Features

- Upload PDF files and ask questions about their content
- Natural language understanding using Gemini LLM
- Efficient document chunking for improved prompt accuracy
- Prompt engineering to retain context and optimize LLM responses
- RESTful backend for seamless integration

---

## 📂 How It Works

1. **PDF Upload**: The user uploads a PDF file via REST endpoint.
2. **Parsing & Chunking**: The backend uses PDFBox to extract text and splits it into manageable chunks.
3. **Prompt Construction**: Relevant chunks are selected and structured into a well-engineered prompt.
4. **Gemini API Call**: The prompt is sent to the Gemini API to generate a context-aware answer.
5. **Response**: The user receives an answer based on the content of the uploaded PDF.

---

## 🧠 Prompt Engineering Strategy

To ensure high-quality responses:
- Extracted content is broken into logical sections or paragraphs
- Only relevant chunks (based on query similarity or keyword matching) are passed to the Gemini model
- System and user prompts are structured to give clear instructions to the LLM

---

## 📦 API Endpoints

| Method | Endpoint        | Description                     |
|--------|-----------------|---------------------------------|
| POST   | `/pdf`          | Upload a PDF file               |
| POST   | `/ask`          | Ask a question about the PDF    |

> Note: The system stores the parsed content temporarily for each session.

---

## ✅ Prerequisites

- Java 17+
- Maven or Gradle
- Gemini API Key (from Google AI Studio)

---

## ⚙️ Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/ai-pdf-chatbot.git
   cd ai-pdf-chatbot
