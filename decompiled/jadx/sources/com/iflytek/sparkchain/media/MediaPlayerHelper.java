package com.iflytek.sparkchain.media;

import android.content.Context;
import com.iflytek.sparkchain.media.player.InterfaceC10792c;

/* JADX INFO: loaded from: classes4.dex */
public interface MediaPlayerHelper {
    void init(Context context, InterfaceC10792c interfaceC10792c);

    boolean isPlaying();

    void pause();

    void play();

    void release();

    void resume();

    void stop();
}
