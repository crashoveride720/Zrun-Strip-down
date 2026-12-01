package com.baidu.tts.aop.ttslistener;

import com.baidu.tts.C8133x4;

/* JADX INFO: loaded from: classes3.dex */
public interface TtsListener {
    void onError(C8133x4 c8133x4);

    void onPlayFinished(C8133x4 c8133x4);

    void onPlayLipData(C8133x4 c8133x4);

    void onPlayProgressUpdate(C8133x4 c8133x4);

    void onPlayStart(C8133x4 c8133x4);

    void onSynthesizeDataArrived(C8133x4 c8133x4);

    void onSynthesizeFinished(C8133x4 c8133x4);

    void onSynthesizeStart(C8133x4 c8133x4);
}
