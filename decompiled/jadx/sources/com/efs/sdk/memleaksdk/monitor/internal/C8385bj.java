package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bj */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C8385bj {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f40802a;

    static {
        int[] iArr = new int[C8384bi.b.values().length];
        f40802a = iArr;
        iArr[C8384bi.b.UNKNOWN.ordinal()] = 1;
        iArr[C8384bi.b.NOT_LEAKING.ordinal()] = 2;
        iArr[C8384bi.b.LEAKING.ordinal()] = 3;
    }
}
