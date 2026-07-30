import os
from dotenv import load_dotenv
from langchain_google_genai import ChatGoogleGenerativeAI

# Load environment variables
load_dotenv()

# Create the Gemini LLM
llm = ChatGoogleGenerativeAI(
    model="gemini-3.5-flash",
    temperature=0
)

print("=== LangChain Basic Demo ===")

question = input("Enter your question: ")

response = llm.invoke(question)

print("\nAnswer:\n")
print(response.content[0]["text"])
print("hello")