package com.zijun.voicelib.init;

import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: loaded from: classes5.dex */
public enum InitState {
    NOT_INITIALIZED,
    INITIALIZING,
    INITIALIZED,
    ERROR;

    private static final /* synthetic */ InterfaceC13781a $ENTRIES = C13782b.m73170a(values());

    public static InterfaceC13781a<InitState> getEntries() {
        return $ENTRIES;
    }
}
