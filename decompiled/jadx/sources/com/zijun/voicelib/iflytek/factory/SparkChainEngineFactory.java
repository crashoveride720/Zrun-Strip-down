package com.zijun.voicelib.iflytek.factory;

import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.voicelib.factory.VoiceEngineFactory;
import com.zijun.voicelib.iflytek.asr.SparkChainAsrEngine;
import com.zijun.voicelib.iflytek.asr.SparkChainRtAsrEngine;
import com.zijun.voicelib.iflytek.llm.SparkChainLlmEngine;
import com.zijun.voicelib.iflytek.translation.SparkChainTranslateEngine;
import com.zijun.voicelib.iflytek.tts.SparkChainTtsEngine;
import com.zijun.voicelib.llm.ILlmEngine;
import com.zijun.voicelib.tts.ITtsEngine;
import kotlin.jvm.internal.C15509j;
import p508o6.C16666h;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainEngineFactory implements VoiceEngineFactory {
    private AsrType asrType;
    private final String rtAsrApiKey;

    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AsrType.values().length];
            try {
                iArr[AsrType.IAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AsrType.RTASR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SparkChainEngineFactory(String str) {
        str.getClass();
        this.rtAsrApiKey = str;
        this.asrType = AsrType.IAT;
    }

    @Override // com.zijun.voicelib.factory.VoiceEngineFactory
    public IAsrEngine createAsrEngine() {
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.asrType.ordinal()];
        if (i10 == 1) {
            return new SparkChainAsrEngine();
        }
        if (i10 == 2) {
            return new SparkChainRtAsrEngine(this.rtAsrApiKey);
        }
        C16666h.m83504a();
        return null;
    }

    @Override // com.zijun.voicelib.factory.VoiceEngineFactory
    public ILlmEngine createLlmEngine() {
        return new SparkChainLlmEngine();
    }

    public final SparkChainTranslateEngine createTranslateEngine() {
        return new SparkChainTranslateEngine();
    }

    @Override // com.zijun.voicelib.factory.VoiceEngineFactory
    public ITtsEngine createTtsEngine() {
        return new SparkChainTtsEngine();
    }

    public final SparkChainEngineFactory setAsrType(AsrType asrType) {
        asrType.getClass();
        this.asrType = asrType;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SparkChainEngineFactory() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ SparkChainEngineFactory(String str, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str);
    }
}
