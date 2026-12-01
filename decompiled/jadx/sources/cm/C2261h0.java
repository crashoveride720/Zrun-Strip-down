package cm;

import androidx.databinding.C0886a;

/* JADX INFO: renamed from: cm.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2261h0 extends C0886a {

    /* JADX INFO: renamed from: a */
    public final EnumC2289r f10134a;

    /* JADX INFO: renamed from: b */
    public float f10135b;

    public C2261h0(EnumC2289r enumC2289r, float f10) {
        enumC2289r.getClass();
        this.f10134a = enumC2289r;
        this.f10135b = f10;
    }

    /* JADX INFO: renamed from: a */
    public final float m9444a() {
        return this.f10135b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2261h0)) {
            return false;
        }
        C2261h0 c2261h0 = (C2261h0) obj;
        return this.f10134a == c2261h0.f10134a && Float.compare(this.f10135b, c2261h0.f10135b) == 0;
    }

    public int hashCode() {
        return (this.f10134a.hashCode() * 31) + Float.hashCode(this.f10135b);
    }

    public String toString() {
        return "HomeTempModel(type=" + this.f10134a + ", value=" + this.f10135b + ")";
    }
}
