package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ll4 extends wi4 {

    /* JADX INFO: renamed from: a */
    public final kl4 f52074a;

    /* JADX INFO: renamed from: b */
    public final String f52075b;

    /* JADX INFO: renamed from: c */
    public final jl4 f52076c;

    /* JADX INFO: renamed from: d */
    public final wi4 f52077d;

    public /* synthetic */ ll4(kl4 kl4Var, String str, jl4 jl4Var, wi4 wi4Var, byte[] bArr) {
        this.f52074a = kl4Var;
        this.f52075b = str;
        this.f52076c = jl4Var;
        this.f52077d = wi4Var;
    }

    @Override // com.google.android.gms.internal.ads.yh4
    /* JADX INFO: renamed from: a */
    public final boolean mo46318a() {
        return this.f52074a != kl4.f51476c;
    }

    /* JADX INFO: renamed from: b */
    public final String m52351b() {
        return this.f52075b;
    }

    /* JADX INFO: renamed from: c */
    public final kl4 m52352c() {
        return this.f52074a;
    }

    /* JADX INFO: renamed from: d */
    public final wi4 m52353d() {
        return this.f52077d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ll4)) {
            return false;
        }
        ll4 ll4Var = (ll4) obj;
        return ll4Var.f52076c.equals(this.f52076c) && ll4Var.f52077d.equals(this.f52077d) && ll4Var.f52075b.equals(this.f52075b) && ll4Var.f52074a.equals(this.f52074a);
    }

    public final int hashCode() {
        return Objects.hash(ll4.class, this.f52075b, this.f52076c, this.f52077d, this.f52074a);
    }

    public final String toString() {
        kl4 kl4Var = this.f52074a;
        wi4 wi4Var = this.f52077d;
        String strValueOf = String.valueOf(this.f52076c);
        String strValueOf2 = String.valueOf(wi4Var);
        String strValueOf3 = String.valueOf(kl4Var);
        String str = this.f52075b;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        StringBuilder sb2 = new StringBuilder(length + 64 + length2 + 27 + strValueOf2.length() + 11 + strValueOf3.length() + 1);
        sb2.append("LegacyKmsEnvelopeAead Parameters (kekUri: ");
        sb2.append(str);
        sb2.append(", dekParsingStrategy: ");
        sb2.append(strValueOf);
        sb2.append(", dekParametersForNewKeys: ");
        sb2.append(strValueOf2);
        sb2.append(", variant: ");
        sb2.append(strValueOf3);
        sb2.append(")");
        return sb2.toString();
    }
}
