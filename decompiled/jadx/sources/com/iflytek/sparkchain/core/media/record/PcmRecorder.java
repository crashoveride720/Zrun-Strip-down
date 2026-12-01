package com.iflytek.sparkchain.core.media.record;

import com.iflytek.sparkchain.core.media.speech.SpeechError;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class PcmRecorder extends com.iflytek.sparkchain.media.record.PcmRecorder {

    public interface PcmRecordListener {
        void onDecibel(int i10);

        void onError(SpeechError speechError);

        void onRecordBuffer(byte[] bArr, int i10, int i11);

        void onRecordReleased();

        void onRecordStarted(boolean z10);
    }

    public PcmRecorder(com.iflytek.sparkchain.media.record.PcmRecorder.Builder builder, PcmRecordListener pcmRecordListener) {
        super(builder, pcmRecordListener);
    }
}
