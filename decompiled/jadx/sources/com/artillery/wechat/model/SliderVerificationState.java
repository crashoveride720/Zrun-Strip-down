package com.artillery.wechat.model;

import androidx.annotation.Keep;
import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: loaded from: classes.dex */
@Keep
public enum SliderVerificationState {
    IDLE,
    REQUIRED,
    SHOWING,
    COMPLETED,
    DISMISSED,
    FAILED;

    private static final /* synthetic */ InterfaceC13781a $ENTRIES = C13782b.m73170a(values());

    public static InterfaceC13781a<SliderVerificationState> getEntries() {
        return $ENTRIES;
    }
}
