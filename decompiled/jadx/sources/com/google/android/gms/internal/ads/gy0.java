package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public final class gy0 {

    /* JADX INFO: renamed from: a */
    public final int f48883a;

    /* JADX INFO: renamed from: b */
    public final int f48884b;

    /* JADX INFO: renamed from: c */
    public final int f48885c;

    public gy0(int i10, int i11, int i12) {
        this.f48883a = i10;
        this.f48885c = i11;
        this.f48884b = i12;
    }

    /* JADX INFO: renamed from: a */
    public static gy0 m50091a(zzr zzrVar) {
        if (zzrVar.zzd) {
            return new gy0(3, 0, 0);
        }
        if (zzrVar.zzi) {
            return new gy0(2, 0, 0);
        }
        return zzrVar.zzh ? new gy0(0, 0, 0) : new gy0(1, zzrVar.zzf, zzrVar.zzc);
    }

    /* JADX INFO: renamed from: b */
    public static gy0 m50092b() {
        return new gy0(0, 0, 0);
    }

    /* JADX INFO: renamed from: c */
    public static gy0 m50093c(int i10, int i11) {
        return new gy0(1, i10, i11);
    }

    /* JADX INFO: renamed from: d */
    public static gy0 m50094d() {
        return new gy0(4, 0, 0);
    }

    /* JADX INFO: renamed from: e */
    public static gy0 m50095e() {
        return new gy0(5, 0, 0);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m50096f() {
        return this.f48883a == 2;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m50097g() {
        return this.f48883a == 3;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m50098h() {
        return this.f48883a == 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m50099i() {
        return this.f48883a == 4;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m50100j() {
        return this.f48883a == 5;
    }
}
