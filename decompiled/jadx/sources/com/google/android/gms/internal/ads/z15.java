package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class z15 {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f60661h = 0;

    /* JADX INFO: renamed from: a */
    public final Uri f60662a;

    /* JADX INFO: renamed from: b */
    public final int f60663b;

    /* JADX INFO: renamed from: c */
    public final byte[] f60664c;

    /* JADX INFO: renamed from: d */
    public final Map f60665d;

    /* JADX INFO: renamed from: e */
    public final long f60666e;

    /* JADX INFO: renamed from: f */
    public final long f60667f;

    /* JADX INFO: renamed from: g */
    public final int f60668g;

    static {
        C9371qa.m54641b("media3.datasource");
    }

    public z15(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        boolean z10 = false;
        boolean z11 = j11 >= 0;
        g64.m49630a(z11);
        g64.m49630a(z11);
        if (j12 > 0) {
            z10 = true;
        } else if (j12 == -1) {
            j12 = -1;
            z10 = true;
        }
        g64.m49630a(z10);
        uri.getClass();
        this.f60662a = uri;
        this.f60663b = 1;
        this.f60664c = null;
        this.f60665d = Collections.unmodifiableMap(new HashMap(map));
        this.f60666e = j11;
        this.f60667f = j12;
        this.f60668g = i11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m58463a(int i10) {
        return (this.f60668g & i10) == i10;
    }

    /* JADX INFO: renamed from: b */
    public final x05 m58464b() {
        return new x05(this, null);
    }

    public final String toString() {
        String string = this.f60662a.toString();
        int length = string.length();
        long j10 = this.f60666e;
        int length2 = String.valueOf(j10).length();
        long j11 = this.f60667f;
        int length3 = String.valueOf(j11).length();
        int i10 = this.f60668g;
        StringBuilder sb2 = new StringBuilder(length + 15 + length2 + 2 + length3 + 8 + String.valueOf(i10).length() + 1);
        sb2.append("DataSpec[GET ");
        sb2.append(string);
        sb2.append(", ");
        sb2.append(j10);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(", null, ");
        sb2.append(i10);
        sb2.append("]");
        return sb2.toString();
    }

    public /* synthetic */ z15(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj, byte[] bArr2) {
        this(uri, 0L, 1, null, map, j11, j12, null, i11, null);
    }

    @Deprecated
    public z15(Uri uri, long j10, long j11, String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j10, j11, null, 0, null);
    }
}
