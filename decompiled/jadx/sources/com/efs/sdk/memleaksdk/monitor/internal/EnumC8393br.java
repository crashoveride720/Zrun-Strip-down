package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.ArrayList;
import java.util.Map;
import p739xn.C20238t;
import p765yn.C20795m0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.br */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8393br {
    BOOLEAN(4, 1),
    CHAR(5, 2),
    FLOAT(6, 4),
    DOUBLE(7, 8),
    BYTE(8, 1),
    SHORT(9, 2),
    INT(10, 4),
    LONG(11, 8);


    /* JADX INFO: renamed from: k */
    public static final a f40851k = new a(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: m */
    private static final Map<Integer, Integer> f40853m;

    /* JADX INFO: renamed from: n */
    private static final Map<Integer, EnumC8393br> f40854n;

    /* JADX INFO: renamed from: i */
    public final int f40855i;

    /* JADX INFO: renamed from: j */
    public final int f40856j;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC8393br[] enumC8393brArrValues = values();
        ArrayList arrayList = new ArrayList(enumC8393brArrValues.length);
        for (EnumC8393br enumC8393br : enumC8393brArrValues) {
            arrayList.add(C20238t.m95628a(Integer.valueOf(enumC8393br.f40855i), Integer.valueOf(enumC8393br.f40856j)));
        }
        f40853m = C20795m0.m97653s(arrayList);
        EnumC8393br[] enumC8393brArrValues2 = values();
        ArrayList arrayList2 = new ArrayList(enumC8393brArrValues2.length);
        for (EnumC8393br enumC8393br2 : enumC8393brArrValues2) {
            arrayList2.add(C20238t.m95628a(Integer.valueOf(enumC8393br2.f40855i), enumC8393br2));
        }
        f40854n = C20795m0.m97653s(arrayList2);
    }

    EnumC8393br(int i10, int i11) {
        this.f40855i = i10;
        this.f40856j = i11;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.br$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }
}
