# Spring AI Gemini Embeddings Demo

This Spring Boot 3.5.x application teaches the basics of text embeddings and semantic similarity using Spring AI 1.1.5 and Google's Gemini embedding model, `text-embedding-004`.

## Tech Stack

- Java 21
- Spring Boot 3.5.x
- Spring AI 1.1.5
- Maven
- Google Gemini text embedding model: `gemini-embedding-2`

## How It Works

An embedding model turns text into a vector: a list of numbers that captures meaning. Texts with similar meanings usually produce vectors pointing in similar directions. This app compares those directions with cosine similarity.

A chat model generates text answers. An embedding model generates vectors. This application uses an embedding model because the goal is semantic comparison, not conversation.

## Run

Set your Gemini Developer API key first:

```bash
export GOOGLE_GENAI_API_KEY="your-api-key"
```

PowerShell:

```powershell
$env:GOOGLE_GENAI_API_KEY="your-api-key"
```

Start the app:

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

## Generate An Embedding

```bash
curl -X POST http://localhost:8080/api/embeddings \
  -H "Content-Type: application/json" \
  -d '{"text":"I love Java"}'
```

Sample output:

```json
{
  "text": "I love Java",
  "dimensions": 768,
  "embeddingPreview": [0.012345, -0.054321, 0.0321, 0.008912, -0.014567, 0.045678, -0.00321, 0.009876, 0.021234, -0.011111]
}
```

Only the first 10 vector values are returned so the response is easy to read.

## Compare Similar Text

```bash
curl -X POST http://localhost:8080/api/ai/embeddings/similarity \
  -H "Content-Type: application/json" \
  -d '{"text1":"I love Java","text2":"Java is my favorite programming language"}'
```

Sample output:

```json
{
  "text1": "I love Java",
  "text2": "Java is my favorite programming language",
  "similarity": 0.91
}
```

Expected result: high similarity because both sentences are about liking Java.

## Compare Unrelated Text

```bash
curl -X POST http://localhost:8080/api/ai/embeddings/similarity \
  -H "Content-Type: application/json" \
  -d '{"text1":"I love Java","text2":"Ferrari makes sports cars"}'
```

Sample output:

```json
{
  "text1": "I love Java",
  "text2": "Ferrari makes sports cars",
  "similarity": 0.18
}
```

Expected result: low similarity because the sentences are about different topics.

Actual vector values and similarity scores can vary as Google updates model serving behavior.

## Links

[![YouTube](https://img.shields.io/badge/YouTube-ByteAndBeyondWithUday-red?logo=youtube&logoColor=white&style=flat-square)](https://www.youtube.com/@ByteAndBeyondWithUday)
[![Postman](https://img.shields.io/badge/Postman-Collection-orange?logo=postman&style=flat-square)](https://www.postman.com/planetary-water-884580/workspace/uday-s-public-workspace/folder/1581944-765f7612-e18e-44a6-99bf-567ac63d1fc5?action=share&source=copy-link&creator=1581944)

