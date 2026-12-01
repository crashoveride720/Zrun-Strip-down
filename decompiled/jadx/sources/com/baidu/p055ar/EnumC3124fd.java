package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.fd */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3124fd {
    WORLD(0),
    RELATIVE(1);


    /* JADX INFO: renamed from: st */
    private int f14856st;

    EnumC3124fd(int i10) {
        this.f14856st = i10;
    }

    /* JADX INFO: renamed from: A */
    public static EnumC3124fd m13695A(int i10) {
        for (EnumC3124fd enumC3124fd : values()) {
            if (enumC3124fd.getTypeValue() == i10) {
                return enumC3124fd;
            }
        }
        return null;
    }

    public int getTypeValue() {
        return this.f14856st;
    }
}
