package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bd */
/* JADX INFO: loaded from: classes4.dex */
public final class C8816bd implements InterfaceC9071i7 {

    /* JADX INFO: renamed from: a */
    public final int f44399a;

    /* JADX INFO: renamed from: b */
    public final bd4 f44400b;

    public C8816bd(int i10, int[] iArr) {
        this.f44399a = i10;
        this.f44400b = iArr != null ? bd4.m46926f(iArr) : bd4.m46921a();
    }

    public final String toString() {
        bd4 bd4Var = this.f44400b;
        ArrayList arrayList = new ArrayList(bd4Var.m46927g());
        for (int i10 = 0; i10 < bd4Var.m46927g(); i10++) {
            arrayList.add(m93.m52706a(bd4Var.m46928h(i10)));
        }
        String strM52706a = m93.m52706a(this.f44399a);
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder(strM52706a.length() + 37 + string.length() + 1);
        sb2.append("UnsupportedBrands{major=");
        sb2.append(strM52706a);
        sb2.append(", compatible=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }
}
