package com.example.pdfchatbot.controller.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

	private static final String GEMINI_API_KEY = "";

	public String askGemini(String question) {
		try {
			String content = String.join("\n", PdfService.chunks.subList(0, Math.min(5, PdfService.chunks.size())));
			String prompt = "Based on the following PDF content, answer the question:\n" + content + "\n\nQuestion: "
					+ question;

			JSONObject payload = new JSONObject().put("contents", new JSONArray()
					.put(new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", prompt)))));

			String endpoint = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
					+ GEMINI_API_KEY;
			
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endpoint))
					.header("Content-Type", "application/json")
					.POST(HttpRequest.BodyPublishers.ofString(payload.toString())).build();

			HttpResponse<String> response = HttpClient.newHttpClient().send(request,
					HttpResponse.BodyHandlers.ofString());
			JSONObject jsonResponse = new JSONObject(response.body());
			return jsonResponse.getJSONArray("candidates").getJSONObject(0).getJSONObject("content")
					.getJSONArray("parts").getJSONObject(0).getString("text");

		} catch (Exception e) {
			return "Error querying Gemini: " + e.getMessage();
		}
	}
}
