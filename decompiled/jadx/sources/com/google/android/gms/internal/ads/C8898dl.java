package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dl */
/* JADX INFO: loaded from: classes4.dex */
public final class C8898dl {

    /* JADX INFO: renamed from: a */
    public final int f46014a;

    /* JADX INFO: renamed from: b */
    public final List f46015b;

    /* JADX INFO: renamed from: c */
    public final int f46016c;

    /* JADX INFO: renamed from: d */
    public final InputStream f46017d;

    public C8898dl(int i10, List list, int i11, InputStream inputStream) {
        this.f46014a = i10;
        this.f46015b = list;
        this.f46016c = i11;
        this.f46017d = inputStream;
    }

    /* JADX INFO: renamed from: a */
    public final int m48262a() {
        return this.f46014a;
    }

    /* JADX INFO: renamed from: b */
    public final List m48263b() {
        return Collections.unmodifiableList(this.f46015b);
    }

    /* JADX INFO: renamed from: c */
    public final int m48264c() {
        return this.f46016c;
    }

    /* JADX INFO: renamed from: d */
    public final InputStream m48265d() {
        InputStream inputStream = this.f46017d;
        if (inputStream != null) {
            return inputStream;
        }
        return null;
    }
}
