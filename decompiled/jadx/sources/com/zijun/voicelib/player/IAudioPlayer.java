package com.zijun.voicelib.player;

import bo.InterfaceC2014e;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public interface IAudioPlayer {
    InterfaceC2021a0<C20221e0> getCompletionFlow();

    InterfaceC2021a0<PlayerError> getErrorFlow();

    InterfaceC2041k0<PlayerState> getPlaybackState();

    void notifyStreamComplete();

    void playChunk(byte[] bArr);

    void release();

    Object stop(InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
