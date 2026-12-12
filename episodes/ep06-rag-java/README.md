# Ep 6 · RAG: giving the agent your knowledge

**Zero to AI Agent · Part 1: what is RAG (slides) · Part 2: Java lab 🚧 coming soon**

A phone on Amazon has 2,000 reviews, and you have one question: *"Does it heat up while gaming?"* The answer is in there somewhere. Send the AI nothing and it guesses. Send it everything and the context window overflows. **RAG (retrieval-augmented generation)** finds only the few reviews that matter and puts those into the context window.

📺 **Video (Part 1):** _link coming soon_ · 🖥️ **Slides:** [open in your browser](https://kagitha-dev.github.io/zero-to-ai-agent/episodes/ep06-rag-java/slides/ep06-rag-slides.html) · [source](slides/ep06-rag-slides.html)

## Part 1 · What is RAG

- Where an AI looks for answers: its training and the context window
- Why it hallucinates when the answer isn't in the window
- Why pasting everything doesn't work: every turn resends the whole chat, and the window overflows
- The idea: **Retrieve, Augment, Generate**
- **Embeddings:** GPS coordinates for meaning. Close numbers, close meaning
- Search by meaning vs keyword search
- The full architecture: chunks, embedding model, vector database
- Database vs RAG, and where RAG fits in an agent

Use the slides with → / click to step, ← to go back, **N** for speaker notes.

## Part 2 · Build it in Java (planned)

- Embed the reviews with an Ollama embedding model
- An in-memory vector store first, then **pgvector** or **Chroma**
- Top-k search by similarity, then answer with sources
- Plug it into the Ep 4 agent as one more tool: `search_reviews`

**Tools:** Java 17+, Maven, Ollama (an embedding model plus qwen3.5:4b), pgvector or Chroma

[← Ep 5](../ep05-mcp-java-sdk) · [Ep 7 →](../ep07-langchain4j-agent)
