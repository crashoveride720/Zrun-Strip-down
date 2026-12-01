package com.zijun.voicelib.iflytek.tts;

import android.os.Handler;
import android.util.Log;
import com.iflytek.sparkchain.core.tts.TTS;
import com.iflytek.sparkchain.core.tts.TTSCallbacks;
import com.zijun.voicelib.tts.TtsError;
import com.zijun.voicelib.tts.TtsResult;
import com.zijun.voicelib.tts.TtsState;
import java.util.Arrays;
import p020ap.C1315k;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainTtsEngine$ttsCallbacks$1 implements TTSCallbacks {
    final /* synthetic */ SparkChainTtsEngine this$0;

    public SparkChainTtsEngine$ttsCallbacks$1(SparkChainTtsEngine sparkChainTtsEngine) {
        this.this$0 = sparkChainTtsEngine;
    }

    /* JADX INFO: renamed from: a */
    public static void m66861a(SparkChainTtsEngine sparkChainTtsEngine, int i10, String str, String str2) {
        sparkChainTtsEngine._stateFlow.setValue(TtsState.ERROR);
        sparkChainTtsEngine._errorFlow.mo8667b(new TtsError(i10, str, str2));
    }

    @Override // com.iflytek.sparkchain.core.tts.TTSCallbacks
    public void onError(TTS.TTSError tTSError, Object obj) {
        if (tTSError == null) {
            return;
        }
        final int code = tTSError.getCode();
        final String errMsg = tTSError.getErrMsg();
        if (errMsg == null) {
            errMsg = "Unknown TTS error";
        }
        final String sid = tTSError.getSid();
        Handler handler = this.this$0.workerHandler;
        final SparkChainTtsEngine sparkChainTtsEngine = this.this$0;
        handler.post(new Runnable() { // from class: com.zijun.voicelib.iflytek.tts.a
            @Override // java.lang.Runnable
            public final void run() {
                SparkChainTtsEngine$ttsCallbacks$1.m66861a(sparkChainTtsEngine, code, errMsg, sid);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    @Override // com.iflytek.sparkchain.core.tts.TTSCallbacks
    public void onResult(TTS.TTSResult tTSResult, Object obj) {
        byte[] bArrCopyOf;
        if (tTSResult == null) {
            return;
        }
        byte[] data = tTSResult.getData();
        if (data == null) {
            bArrCopyOf = new byte[0];
        } else {
            if (data.length == 0) {
                bArrCopyOf = new byte[0];
            } else {
                bArrCopyOf = Arrays.copyOf(data, data.length);
            }
        }
        boolean z10 = tTSResult.getStatus() == 2;
        Object objMo7021a = this.this$0.audioChannel.mo7021a(new TtsResult(bArrCopyOf, tTSResult.getSeq(), z10, tTSResult.getSid()));
        if (C1315k.m7113i(objMo7021a)) {
            Throwable thM7109e = C1315k.m7109e(objMo7021a);
            Log.e("SparkChainTtsEngine", "Failed to send audio data to channel: " + (thM7109e != null ? thM7109e.getMessage() : null));
        }
        if (z10) {
            this.this$0._stateFlow.setValue(TtsState.COMPLETED);
        }
    }
}
