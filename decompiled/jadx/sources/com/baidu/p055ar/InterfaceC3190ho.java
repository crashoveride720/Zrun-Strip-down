package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.record.EncoderParams;
import com.baidu.p055ar.record.MovieRecorderCallback;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.ho */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3190ho {
    void onAudioFrameAvailable(ByteBuffer byteBuffer, int i10, long j10);

    void onVideoFrameAvailable(long j10);

    void startRecorder(Context context, EncoderParams encoderParams, MovieRecorderCallback movieRecorderCallback);

    void stopRecorder();
}
