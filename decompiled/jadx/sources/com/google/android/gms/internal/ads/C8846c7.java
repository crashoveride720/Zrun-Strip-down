package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.c7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8846c7 {

    /* JADX INFO: renamed from: a */
    public final C8958f7 f45161a;

    /* JADX INFO: renamed from: b */
    public final C8958f7 f45162b;

    public C8846c7(C8958f7 c8958f7, C8958f7 c8958f8) {
        this.f45161a = c8958f7;
        this.f45162b = c8958f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8846c7.class == obj.getClass()) {
            C8846c7 c8846c7 = (C8846c7) obj;
            if (this.f45161a.equals(c8846c7.f45161a) && this.f45162b.equals(c8846c7.f45162b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f45161a.hashCode() * 31) + this.f45162b.hashCode();
    }

    public final String toString() {
        C8958f7 c8958f7 = this.f45161a;
        C8958f7 c8958f8 = this.f45162b;
        String string = c8958f7.toString();
        String strConcat = c8958f7.equals(c8958f8) ? "" : ", ".concat(c8958f8.toString());
        StringBuilder sb2 = new StringBuilder(string.length() + 1 + strConcat.length() + 1);
        sb2.append("[");
        sb2.append(string);
        sb2.append(strConcat);
        sb2.append("]");
        return sb2.toString();
    }
}
