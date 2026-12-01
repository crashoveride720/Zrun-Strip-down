package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.InterfaceC11827cl;

/* JADX INFO: loaded from: classes3.dex */
public enum Gender implements InterfaceC11827cl {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);

    private final int value;

    Gender(int i10) {
        this.value = i10;
    }

    public static Gender findByValue(int i10) {
        if (i10 == 0) {
            return MALE;
        }
        if (i10 == 1) {
            return FEMALE;
        }
        if (i10 != 2) {
            return null;
        }
        return UNKNOWN;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11827cl
    public int getValue() {
        return this.value;
    }
}
