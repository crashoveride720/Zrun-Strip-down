package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class cb5 implements pa5 {

    /* JADX INFO: renamed from: a */
    public final ra5 f45231a;

    /* JADX INFO: renamed from: b */
    public final String f45232b;

    /* JADX INFO: renamed from: c */
    public final Object[] f45233c;

    /* JADX INFO: renamed from: d */
    public final int f45234d;

    public cb5(ra5 ra5Var, String str, Object[] objArr) {
        this.f45231a = ra5Var;
        this.f45232b = str;
        this.f45233c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f45234d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f45234d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m47711a() {
        return this.f45232b;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m47712b() {
        return this.f45233c;
    }

    @Override // com.google.android.gms.internal.ads.pa5
    /* JADX INFO: renamed from: k */
    public final boolean mo47713k() {
        return (this.f45234d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.ads.pa5
    /* JADX INFO: renamed from: p */
    public final ra5 mo47714p() {
        return this.f45231a;
    }

    @Override // com.google.android.gms.internal.ads.pa5
    public final int zzc() {
        int i10 = this.f45234d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
