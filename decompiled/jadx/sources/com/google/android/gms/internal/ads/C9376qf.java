package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9376qf {

    /* JADX INFO: renamed from: c */
    public static final Comparator f54940c = new Comparator() { // from class: com.google.android.gms.internal.ads.pf
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return Integer.compare(((C9376qf) obj).f54941a.f55580b, ((C9376qf) obj2).f54941a.f55580b);
        }
    };

    /* JADX INFO: renamed from: a */
    public final C9413rf f54941a;

    /* JADX INFO: renamed from: b */
    public final int f54942b;

    public /* synthetic */ C9376qf(C9413rf c9413rf, int i10, byte[] bArr) {
        this.f54941a = c9413rf;
        this.f54942b = i10;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9413rf m54680c() {
        return this.f54941a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int m54681d() {
        return this.f54942b;
    }
}
