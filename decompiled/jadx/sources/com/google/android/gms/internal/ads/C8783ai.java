package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ai */
/* JADX INFO: loaded from: classes4.dex */
public final class C8783ai {

    /* JADX INFO: renamed from: a */
    public final int f42771a;

    /* JADX INFO: renamed from: b */
    public final String f42772b;

    /* JADX INFO: renamed from: c */
    public final int f42773c;

    /* JADX INFO: renamed from: d */
    public final List f42774d;

    /* JADX INFO: renamed from: e */
    public final byte[] f42775e;

    public C8783ai(int i10, String str, int i11, List list, byte[] bArr) {
        this.f42771a = i10;
        this.f42772b = str;
        this.f42773c = i11;
        this.f42774d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
        this.f42775e = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final int m46267a() {
        int i10 = this.f42773c;
        if (i10 != 2) {
            return i10 != 3 ? 0 : 512;
        }
        return 2048;
    }
}
