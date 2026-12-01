package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class x05 {

    /* JADX INFO: renamed from: a */
    public Uri f59466a;

    /* JADX INFO: renamed from: b */
    public Map f59467b;

    /* JADX INFO: renamed from: c */
    public long f59468c;

    /* JADX INFO: renamed from: d */
    public final long f59469d;

    /* JADX INFO: renamed from: e */
    public int f59470e;

    public /* synthetic */ x05(z15 z15Var, byte[] bArr) {
        this.f59466a = z15Var.f60662a;
        this.f59467b = z15Var.f60665d;
        this.f59468c = z15Var.f60666e;
        this.f59469d = z15Var.f60667f;
        this.f59470e = z15Var.f60668g;
    }

    /* JADX INFO: renamed from: a */
    public final x05 m57670a(Uri uri) {
        this.f59466a = uri;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final x05 m57671b(Map map) {
        this.f59467b = map;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final x05 m57672c(long j10) {
        this.f59468c = j10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final x05 m57673d(int i10) {
        this.f59470e = 6;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final z15 m57674e() {
        g64.m49639j(this.f59466a, "The uri must be set.");
        return new z15(this.f59466a, 0L, 1, null, this.f59467b, this.f59468c, this.f59469d, null, this.f59470e, null, null);
    }

    public x05() {
        this.f59467b = Collections.EMPTY_MAP;
        this.f59469d = -1L;
    }
}
