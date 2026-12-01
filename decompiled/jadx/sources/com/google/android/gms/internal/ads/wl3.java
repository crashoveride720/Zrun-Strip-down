package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wl3 extends cm3 {

    /* JADX INFO: renamed from: b */
    public final String f59168b;

    /* JADX INFO: renamed from: c */
    public final int f59169c;

    /* JADX INFO: renamed from: d */
    public final int f59170d;

    public /* synthetic */ wl3(String str, boolean z10, int i10, tl3 tl3Var, int i11, byte[] bArr) {
        this.f59168b = str;
        this.f59169c = i10;
        this.f59170d = i11;
    }

    @Override // com.google.android.gms.internal.ads.cm3
    /* JADX INFO: renamed from: a */
    public final String mo47856a() {
        return this.f59168b;
    }

    @Override // com.google.android.gms.internal.ads.cm3
    /* JADX INFO: renamed from: b */
    public final boolean mo47857b() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.cm3
    /* JADX INFO: renamed from: c */
    public final tl3 mo47858c() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.cm3
    /* JADX INFO: renamed from: d */
    public final int mo47859d() {
        return this.f59169c;
    }

    @Override // com.google.android.gms.internal.ads.cm3
    /* JADX INFO: renamed from: e */
    public final int mo47860e() {
        return this.f59170d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cm3) {
            cm3 cm3Var = (cm3) obj;
            if (this.f59168b.equals(cm3Var.mo47856a())) {
                cm3Var.mo47857b();
                int i10 = this.f59169c;
                int iMo47859d = cm3Var.mo47859d();
                if (i10 == 0) {
                    throw null;
                }
                if (i10 == iMo47859d) {
                    cm3Var.mo47858c();
                    int i11 = this.f59170d;
                    int iMo47860e = cm3Var.mo47860e();
                    if (i11 == 0) {
                        throw null;
                    }
                    if (iMo47860e == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f59168b.hashCode() ^ 1000003;
        int i10 = this.f59169c;
        if (i10 == 0) {
            throw null;
        }
        int i11 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i10;
        if (this.f59170d != 0) {
            return (i11 * (-721379959)) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        String str;
        int i10 = this.f59169c;
        if (i10 == 1) {
            str = "ALL_CHECKS";
        } else if (i10 == 2) {
            str = "SKIP_COMPLIANCE_CHECK";
        } else if (i10 != 3) {
            str = i10 != 4 ? "null" : "NO_CHECKS";
        } else {
            str = "SKIP_SECURITY_CHECK";
        }
        String str2 = this.f59170d == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.f59168b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 73 + str.length() + 52 + str2.length() + 1);
        sb2.append("FileComplianceOptions{fileOwner=");
        sb2.append(str3);
        sb2.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb2.append(str);
        sb2.append(", multipleProductIdGroupsResolver=null, filePurpose=");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }
}
