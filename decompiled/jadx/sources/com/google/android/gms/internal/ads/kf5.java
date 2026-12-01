package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class kf5 extends jd5 {

    /* JADX INFO: renamed from: c */
    public final int f51364c;

    public kf5(int i10, String str, IOException iOException, Map map, z15 z15Var, byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 15);
        sb2.append("Response code: ");
        sb2.append(i10);
        super(sb2.toString(), iOException, z15Var, 2004, 1);
        this.f51364c = i10;
    }
}
