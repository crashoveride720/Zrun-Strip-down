package com.baidu.tts.client;

/* JADX INFO: loaded from: classes3.dex */
public interface SpeechSynthesizerListener {
    void onError(String str, SpeechError speechError);

    void onLipDataArrived(String str, byte[] bArr);

    void onSpeechFinish(String str);

    void onSpeechProgressChanged(String str, int i10);

    void onSpeechStart(String str);

    void onSynthesizeDataArrived(String str, byte[] bArr, int i10, int i11);

    void onSynthesizeFinish(String str);

    void onSynthesizeStart(String str);
}
