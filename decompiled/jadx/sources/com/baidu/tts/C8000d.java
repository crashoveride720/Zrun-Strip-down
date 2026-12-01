package com.baidu.tts;

import android.util.Log;
import com.baidu.tts.aop.ttslistener.TtsListener;

/* JADX INFO: renamed from: com.baidu.tts.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8000d implements InterfaceC8029h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8014f f38635a;

    public C8000d(C8014f c8014f) {
        this.f38635a = c8014f;
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayFinished(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38635a.f38784c;
        if (ttsListener != null) {
            try {
                ttsListener.onPlayFinished(c8133x4);
            } catch (Exception e10) {
                Log.e("TtsAdapter", "onPlayFinished exception e=" + e10.toString());
            }
        }
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayLipData(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38635a.f38784c;
        if (ttsListener != null) {
            ttsListener.onPlayLipData(c8133x4);
        }
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayProgressUpdate(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38635a.f38784c;
        if (ttsListener != null) {
            ttsListener.onPlayProgressUpdate(c8133x4);
        }
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayStart(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38635a.f38784c;
        if (ttsListener != null) {
            ttsListener.onPlayStart(c8133x4);
        }
    }
}
