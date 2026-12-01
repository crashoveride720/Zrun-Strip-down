package com.zijun.voicelib.player;

import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: loaded from: classes5.dex */
public enum PlayerState {
    IDLE,
    PLAYING,
    PAUSED,
    STOPPED,
    COMPLETED,
    ERROR;

    private static final /* synthetic */ InterfaceC13781a $ENTRIES = C13782b.m73170a(values());

    public static InterfaceC13781a<PlayerState> getEntries() {
        return $ENTRIES;
    }
}
