# AI Learning — Calling AI Models from Java

Learning project: Java + Claude API — Aug 2026

## What SDK is used?
**Official Anthropic Java SDK** — anthropic-java
- No LangChain used here
- Direct, clean, minimal — best for learning
- LangChain4j will be used later for RAG + AI Agents

## Setup Steps

### Step 1 — Add your API Key
Open `src/main/java/com/demo/CallingAIModel.java`
Replace:
```java
private static final String API_KEY = "your-api-key-here";
```
With your key from console.anthropic.com

### Step 2 — Import in IntelliJ
- File → Open → select this folder
- Click "Load Maven Project"
- Wait for dependencies (~2 min)

### Step 3 — Run
Right click `CallingAIModel.java` → Run

## Learning Path (what comes next)
1. ✅ Call Claude API from Java (this project)
2. ⬜ Spring AI + Claude integration
3. ⬜ RAG — load PDF, answer questions
4. ⬜ MCP Server in Java
5. ⬜ AI Agents with LangChain4j
