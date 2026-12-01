package com.zijun.voicelib.tts;

import bo.InterfaceC2014e;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p614rp.C18237m;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public interface ITtsEngine {
    static /* synthetic */ Object synthesize$default(ITtsEngine iTtsEngine, String str, TtsConfig ttsConfig, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: synthesize");
            return null;
        }
        if ((i10 & 2) != 0) {
            ttsConfig = null;
        }
        return iTtsEngine.synthesize(str, ttsConfig, interfaceC2014e);
    }

    default void clearAudioBuffer() {
    }

    InterfaceC2026d<TtsResult> getAudioFlow();

    InterfaceC2026d<TtsError> getErrorFlow();

    InterfaceC2041k0<TtsState> getStateFlow();

    void release();

    void stop();

    Object synthesize(String str, TtsConfig ttsConfig, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    Object synthesize(String str, TtsConfig ttsConfig, String str2, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    public static final class DefaultImpls {
        @Deprecated
        public static void clearAudioBuffer(ITtsEngine iTtsEngine) {
            ITtsEngine.super.clearAudioBuffer();
        }
    }

    static /* synthetic */ Object synthesize$default(ITtsEngine iTtsEngine, String str, TtsConfig ttsConfig, String str2, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: synthesize");
            return null;
        }
        if ((i10 & 2) != 0) {
            ttsConfig = null;
        }
        return iTtsEngine.synthesize(str, ttsConfig, str2, interfaceC2014e);
    }
}
