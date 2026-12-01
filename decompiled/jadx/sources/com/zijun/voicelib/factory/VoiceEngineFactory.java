package com.zijun.voicelib.factory;

import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.voicelib.llm.ILlmEngine;
import com.zijun.voicelib.tts.ITtsEngine;

/* JADX INFO: loaded from: classes5.dex */
public interface VoiceEngineFactory {
    IAsrEngine createAsrEngine();

    ILlmEngine createLlmEngine();

    ITtsEngine createTtsEngine();
}
