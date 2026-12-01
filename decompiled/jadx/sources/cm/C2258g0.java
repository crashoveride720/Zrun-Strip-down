package cm;

import androidx.databinding.C0886a;

/* JADX INFO: renamed from: cm.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2258g0 extends C0886a {

    /* JADX INFO: renamed from: a */
    public final EnumC2289r f10128a;

    /* JADX INFO: renamed from: b */
    public int f10129b;

    public C2258g0(EnumC2289r enumC2289r, int i10) {
        enumC2289r.getClass();
        this.f10128a = enumC2289r;
        this.f10129b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m9439a() {
        return this.f10129b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2258g0)) {
            return false;
        }
        C2258g0 c2258g0 = (C2258g0) obj;
        return this.f10128a == c2258g0.f10128a && this.f10129b == c2258g0.f10129b;
    }

    public int hashCode() {
        return (this.f10128a.hashCode() * 31) + Integer.hashCode(this.f10129b);
    }

    public String toString() {
        return "HomeStressModel(type=" + this.f10128a + ", value=" + this.f10129b + ")";
    }
}
