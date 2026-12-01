package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class f13 extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    public final int f47282a;

    /* JADX INFO: renamed from: b */
    public final int f47283b;

    public f13(int i10, int i11) {
        String string;
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 46);
            sb2.append("Player stuck buffering and not loading for ");
            sb2.append(i11);
            sb2.append(" ms");
            string = sb2.toString();
        } else if (i10 == 1) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 47);
            sb3.append("Player stuck buffering with no progress for ");
            sb3.append(i11);
            sb3.append(" ms");
            string = sb3.toString();
        } else if (i10 == 2) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 45);
            sb4.append("Player stuck playing with no progress for ");
            sb4.append(i11);
            sb4.append(" ms");
            string = sb4.toString();
        } else if (i10 != 3) {
            StringBuilder sb5 = new StringBuilder(String.valueOf(i11).length() + 31);
            sb5.append("Player stuck suppressed for ");
            sb5.append(i11);
            sb5.append(" ms");
            string = sb5.toString();
        } else {
            StringBuilder sb6 = new StringBuilder(String.valueOf(i11).length() + 43);
            sb6.append("Player stuck playing without ending for ");
            sb6.append(i11);
            sb6.append(" ms");
            string = sb6.toString();
        }
        super(string);
        this.f47282a = i10;
        this.f47283b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f13.class == obj.getClass()) {
            f13 f13Var = (f13) obj;
            if (this.f47282a == f13Var.f47282a && this.f47283b == f13Var.f47283b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f47282a + 527) * 31) + this.f47283b;
    }
}
