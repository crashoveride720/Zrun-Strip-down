package com.iflytek.sparkchain.core.tts;

import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes4.dex */
public interface TTSCallbacks {
    void onError(TTS.TTSError tTSError, Object obj);

    default void onEvent(TTS.TTSEvent tTSEvent, Object obj) {
        Log.v("TTSCallbacks", "default   onEvent:" + tTSEvent.getPhoneme() + SystemInfoUtil.COMMA + tTSEvent.getType());
    }

    void onResult(TTS.TTSResult tTSResult, Object obj);
}
