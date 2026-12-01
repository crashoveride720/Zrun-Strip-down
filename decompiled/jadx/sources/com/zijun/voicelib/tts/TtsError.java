package com.zijun.voicelib.tts;

import com.zijun.voicelib.common.VoiceError;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes5.dex */
public final class TtsError extends VoiceError {
    public /* synthetic */ TtsError(int i10, String str, String str2, int i11, C15509j c15509j) {
        this(i10, str, (i11 & 4) != 0 ? null : str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TtsError(int i10, String str, String str2) {
        super(i10, str, str2);
        str.getClass();
    }
}
