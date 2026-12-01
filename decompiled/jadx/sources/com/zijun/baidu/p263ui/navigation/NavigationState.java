package com.zijun.baidu.p263ui.navigation;

import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: loaded from: classes5.dex */
public enum NavigationState {
    IDLE,
    PLANNING,
    READY,
    NAVIGATING,
    COMPLETED;

    private static final /* synthetic */ InterfaceC13781a $ENTRIES = C13782b.m73170a(values());

    public static InterfaceC13781a<NavigationState> getEntries() {
        return $ENTRIES;
    }
}
