package p005a4;

import java.util.Objects;

/* JADX INFO: renamed from: a4.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0138o extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f552b;

    /* JADX INFO: renamed from: c */
    public final String f553c;

    public C0138o(String str, String str2, String str3) {
        super(str);
        this.f552b = str2;
        this.f553c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0138o.class == obj.getClass()) {
            C0138o c0138o = (C0138o) obj;
            if (this.f537a.equals(c0138o.f537a) && Objects.equals(this.f552b, c0138o.f552b) && Objects.equals(this.f553c, c0138o.f553c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f537a.hashCode()) * 31;
        String str = this.f552b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f553c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p005a4.AbstractC0132i
    public String toString() {
        return this.f537a + ": url=" + this.f553c;
    }
}
