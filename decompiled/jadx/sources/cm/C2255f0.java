package cm;

import androidx.databinding.C0886a;

/* JADX INFO: renamed from: cm.f0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2255f0 extends C0886a {

    /* JADX INFO: renamed from: a */
    public final EnumC2289r f10095a;

    /* JADX INFO: renamed from: b */
    public float f10096b;

    public C2255f0(EnumC2289r enumC2289r, float f10) {
        enumC2289r.getClass();
        this.f10095a = enumC2289r;
        this.f10096b = f10;
    }

    /* JADX INFO: renamed from: a */
    public final float m9404a() {
        return this.f10096b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2255f0)) {
            return false;
        }
        C2255f0 c2255f0 = (C2255f0) obj;
        return this.f10095a == c2255f0.f10095a && Float.compare(this.f10096b, c2255f0.f10096b) == 0;
    }

    public int hashCode() {
        return (this.f10095a.hashCode() * 31) + Float.hashCode(this.f10096b);
    }

    public String toString() {
        return "HomeMetModel(type=" + this.f10095a + ", value=" + this.f10096b + ")";
    }
}
