package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u64 extends n54 {

    /* JADX INFO: renamed from: c */
    public final CharSequence f57795c;

    /* JADX INFO: renamed from: d */
    public final u54 f57796d;

    /* JADX INFO: renamed from: e */
    public final boolean f57797e;

    /* JADX INFO: renamed from: f */
    public int f57798f = 0;

    /* JADX INFO: renamed from: g */
    public int f57799g = Integer.MAX_VALUE;

    public u64(w64 w64Var, CharSequence charSequence) {
        this.f57796d = w64Var.m57270i();
        this.f57797e = w64Var.m57271j();
        this.f57795c = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.n54
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo53285a() {
        int iMo53292d;
        int i10 = this.f57798f;
        while (true) {
            int i11 = this.f57798f;
            if (i11 == -1) {
                m53286b();
                return null;
            }
            int iMo53291c = mo53291c(i11);
            if (iMo53291c == -1) {
                iMo53291c = this.f57795c.length();
                this.f57798f = -1;
                iMo53292d = -1;
            } else {
                iMo53292d = mo53292d(iMo53291c);
                this.f57798f = iMo53292d;
            }
            if (iMo53292d == i10) {
                int i12 = iMo53292d + 1;
                this.f57798f = i12;
                if (i12 > this.f57795c.length()) {
                    this.f57798f = -1;
                }
            } else {
                while (i10 < iMo53291c && this.f57796d.mo54594b(this.f57795c.charAt(i10))) {
                    i10++;
                }
                while (iMo53291c > i10) {
                    int i13 = iMo53291c - 1;
                    if (!this.f57796d.mo54594b(this.f57795c.charAt(i13))) {
                        break;
                    }
                    iMo53291c = i13;
                }
                if (!this.f57797e || i10 != iMo53291c) {
                    int i14 = this.f57799g;
                    if (i14 == 1) {
                        CharSequence charSequence = this.f57795c;
                        int length = charSequence.length();
                        this.f57798f = -1;
                        while (length > i10) {
                            int i15 = length - 1;
                            if (!this.f57796d.mo54594b(charSequence.charAt(i15))) {
                                break;
                            }
                            length = i15;
                        }
                        iMo53291c = length;
                    } else {
                        this.f57799g = i14 - 1;
                    }
                    return this.f57795c.subSequence(i10, iMo53291c).toString();
                }
                i10 = this.f57798f;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo53291c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract int mo53292d(int i10);
}
