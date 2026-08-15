package com.demo.factory;

/**
 * AIModelConfig — Single place to configure everything. ✅ TO SWITCH PROVIDER — change only this file. Nothing else in the codebase needs to change.
 */
public class AIModelConfig {

   // ── Change provider here ─────────────────────────────────────────────
   public static final AIModelProvider PROVIDER = AIModelProvider.GEMINI;

   // ── Change API key here ──────────────────────────────────────────────
   public static final String API_KEY = System.getenv( "GEMINI_API_KEY" );

   // ── Change model name here ───────────────────────────────────────────
   public static final String MODEL_NAME = "gemini-3.6-flash";

   // ── Examples when switching providers ───────────────────────────────
   // GEMINI  → PROVIDER = AIModelProvider.GEMINI,  MODEL_NAME = "gemini-3.6-flash"
   // CLAUDE  → PROVIDER = AIModelProvider.CLAUDE,  MODEL_NAME = "claude-sonnet-4-6"
   // OPENAI  → PROVIDER = AIModelProvider.OPENAI,  MODEL_NAME = "gpt-4o"
   // ────────────────────────────────────────────────────────────────────
}
