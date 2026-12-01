package com.baidu.p055ar.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface EasyAudioCallback {
    void onAudioFrameAvailable(ByteBuffer byteBuffer, int i10, long j10);

    void onAudioStart(boolean z10, AudioParams audioParams);

    void onAudioStop(boolean z10);
}
