package com.iflytek.sparkchain.media.player;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.c */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10792c {
    void onError(SpeechError speechError);

    void onPause();

    void onPercent(int i10, int i11, int i12);

    void onResume();

    void onStop();
}
