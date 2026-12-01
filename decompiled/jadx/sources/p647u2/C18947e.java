package p647u2;

import ng.C16472c;
import p567q2.C17593z;
import p631t2.C18598a;

/* JADX INFO: renamed from: u2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C18947e implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final float f96217a;

    /* JADX INFO: renamed from: b */
    public final float f96218b;

    public C18947e(float f10, float f11) {
        C18598a.m90013b(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f96217a = f10;
        this.f96218b = f11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18947e.class == obj.getClass()) {
            C18947e c18947e = (C18947e) obj;
            if (this.f96217a == c18947e.f96217a && this.f96218b == c18947e.f96218b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + C16472c.m82772a(this.f96217a)) * 31) + C16472c.m82772a(this.f96218b);
    }

    public String toString() {
        return "xyz: latitude=" + this.f96217a + ", longitude=" + this.f96218b;
    }
}
