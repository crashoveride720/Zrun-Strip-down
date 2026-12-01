package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.m5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9216m5 {

    /* JADX INFO: renamed from: a */
    public final Uri f52437a;

    /* JADX INFO: renamed from: b */
    public final String f52438b;

    /* JADX INFO: renamed from: c */
    public final List f52439c;

    /* JADX INFO: renamed from: d */
    public final String f52440d;

    /* JADX INFO: renamed from: e */
    public final m94 f52441e;

    /* JADX INFO: renamed from: f */
    public final Object f52442f;

    /* JADX INFO: renamed from: g */
    public final long f52443g;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public /* synthetic */ C9216m5(Uri uri, String str, C8953f2 c8953f2, py5 py5Var, List list, String str2, m94 m94Var, Object obj, long j10, byte[] bArr) {
        this.f52437a = uri;
        ArrayList arrayList = C9676yh.f60253a;
        this.f52438b = null;
        this.f52439c = list;
        this.f52440d = null;
        this.f52441e = m94Var;
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        if (m94Var.size() > 0) {
            throw null;
        }
        i94Var.m50656j();
        this.f52442f = null;
        this.f52443g = -9223372036854775807L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9216m5)) {
            return false;
        }
        C9216m5 c9216m5 = (C9216m5) obj;
        return this.f52437a.equals(c9216m5.f52437a) && this.f52439c.equals(c9216m5.f52439c) && this.f52441e.equals(c9216m5.f52441e);
    }

    public final int hashCode() {
        return (int) ((((long) (((((this.f52437a.hashCode() * 923521) + this.f52439c.hashCode()) * 961) + this.f52441e.hashCode()) * 31)) * 31) - Long.MAX_VALUE);
    }
}
