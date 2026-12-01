package com.baidu.p233vi;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class AudioFilePlayer {

    /* JADX INFO: renamed from: a */
    private MediaPlayer f39501a = new MediaPlayer();

    private AudioFilePlayer() {
    }

    private native boolean onErrorOccured(long j10, int i10);

    private native void onPlayCompleted(long j10);
}
