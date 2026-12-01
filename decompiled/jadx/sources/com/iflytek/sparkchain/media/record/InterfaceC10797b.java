package com.iflytek.sparkchain.media.record;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: renamed from: com.iflytek.sparkchain.media.record.b */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10797b {
    void onBuffer(byte[] bArr, int i10, int i11);

    void onDecibel(int i10);

    void onError(SpeechError speechError);

    void onRelease();

    void onStart(boolean z10);
}
