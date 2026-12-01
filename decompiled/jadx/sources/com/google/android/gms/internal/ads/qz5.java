package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class qz5 {

    /* JADX INFO: renamed from: a */
    public String f55269a;

    /* JADX INFO: renamed from: b */
    public Uri f55270b;

    /* JADX INFO: renamed from: c */
    public final C8801b f55271c = new C8801b();

    /* JADX INFO: renamed from: d */
    public final List f55272d;

    /* JADX INFO: renamed from: e */
    public final m94 f55273e;

    /* JADX INFO: renamed from: f */
    public final C8954f3 f55274f;

    /* JADX INFO: renamed from: g */
    public final C9256n7 f55275g;

    public qz5() {
        m94.m52735r();
        this.f55272d = Collections.EMPTY_LIST;
        this.f55273e = m94.m52735r();
        this.f55274f = new C8954f3();
        this.f55275g = C9256n7.f53149d;
    }

    /* JADX INFO: renamed from: a */
    public final qz5 m54901a(String str) {
        this.f55269a = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final qz5 m54902b(Uri uri) {
        this.f55270b = uri;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C9332p9 m54903c() {
        C9216m5 c9216m5;
        Uri uri = this.f55270b;
        byte[] bArr = null;
        if (uri != null) {
            c9216m5 = new C9216m5(uri, null, null, null, this.f55272d, null, this.f55273e, null, -9223372036854775807L, null);
        } else {
            c9216m5 = null;
        }
        String str = this.f55269a;
        if (str == null) {
            str = "";
        }
        return new C9332p9(str, new C8878d1(this.f55271c, null), c9216m5, new C9178l4(this.f55274f, bArr), C9447sc.f56334C, this.f55275g, null);
    }
}
