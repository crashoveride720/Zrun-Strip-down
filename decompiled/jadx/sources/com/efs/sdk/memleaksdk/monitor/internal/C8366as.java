package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.as */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C8366as {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f40585a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f40586b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f40587c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int[] f40588d;

    static {
        int[] iArr = new int[C8384bi.b.values().length];
        f40585a = iArr;
        C8384bi.b bVar = C8384bi.b.LEAKING;
        iArr[bVar.ordinal()] = 1;
        C8384bi.b bVar2 = C8384bi.b.UNKNOWN;
        iArr[bVar2.ordinal()] = 2;
        C8384bi.b bVar3 = C8384bi.b.NOT_LEAKING;
        iArr[bVar3.ordinal()] = 3;
        int[] iArr2 = new int[C8384bi.b.values().length];
        f40586b = iArr2;
        iArr2[bVar.ordinal()] = 1;
        iArr2[bVar2.ordinal()] = 2;
        iArr2[bVar3.ordinal()] = 3;
        int[] iArr3 = new int[C8384bi.b.values().length];
        f40587c = iArr3;
        iArr3[bVar2.ordinal()] = 1;
        iArr3[bVar3.ordinal()] = 2;
        iArr3[bVar.ordinal()] = 3;
        int[] iArr4 = new int[C8384bi.b.values().length];
        f40588d = iArr4;
        iArr4[bVar2.ordinal()] = 1;
        iArr4[bVar.ordinal()] = 2;
        iArr4[bVar3.ordinal()] = 3;
    }
}
