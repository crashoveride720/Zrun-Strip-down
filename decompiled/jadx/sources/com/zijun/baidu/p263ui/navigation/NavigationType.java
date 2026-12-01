package com.zijun.baidu.p263ui.navigation;

import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: loaded from: classes5.dex */
public enum NavigationType {
    WALK(0),
    DRIVE(1),
    BIKE(3);

    private static final /* synthetic */ InterfaceC13781a $ENTRIES = C13782b.m73170a(values());
    private final int value;

    NavigationType(int i10) {
        this.value = i10;
    }

    public static InterfaceC13781a<NavigationType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
