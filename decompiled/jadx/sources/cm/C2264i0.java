package cm;

import androidx.databinding.C0886a;

/* JADX INFO: renamed from: cm.i0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2264i0 extends C0886a {

    /* JADX INFO: renamed from: a */
    public final EnumC2289r f10150a;

    /* JADX INFO: renamed from: b */
    public int f10151b;

    public C2264i0(EnumC2289r enumC2289r, int i10) {
        enumC2289r.getClass();
        this.f10150a = enumC2289r;
        this.f10151b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m9453a() {
        return this.f10151b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2264i0)) {
            return false;
        }
        C2264i0 c2264i0 = (C2264i0) obj;
        return this.f10150a == c2264i0.f10150a && this.f10151b == c2264i0.f10151b;
    }

    public int hashCode() {
        return (this.f10150a.hashCode() * 31) + Integer.hashCode(this.f10151b);
    }

    public String toString() {
        return "HomeUricAcidModel(type=" + this.f10150a + ", value=" + this.f10151b + ")";
    }
}
