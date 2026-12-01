package com.baidu.p055ar;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.bp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2995bp {
    void onAudioFrameAvailable(ByteBuffer byteBuffer, int i10, long j10);

    void onAudioRelease();

    void onAudioSetup(boolean z10);

    void onAudioStart(boolean z10);

    void onAudioStop(boolean z10);
}
