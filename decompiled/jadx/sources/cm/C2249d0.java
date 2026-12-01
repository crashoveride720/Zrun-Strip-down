package cm;

import androidx.databinding.C0886a;

/* JADX INFO: renamed from: cm.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2249d0 extends C0886a {

    /* JADX INFO: renamed from: a */
    public float f10079a;

    /* JADX INFO: renamed from: b */
    public float f10080b;

    /* JADX INFO: renamed from: c */
    public boolean f10081c;

    /* JADX INFO: renamed from: d */
    public boolean f10082d;

    public C2249d0(float f10, float f11, boolean z10, boolean z11) {
        this.f10079a = f10;
        this.f10080b = f11;
        this.f10081c = z10;
        this.f10082d = z11;
    }

    /* JADX INFO: renamed from: a */
    public final float m9391a() {
        return this.f10079a;
    }

    /* JADX INFO: renamed from: b */
    public final float m9392b() {
        return this.f10080b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9393e() {
        return this.f10081c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2249d0)) {
            return false;
        }
        C2249d0 c2249d0 = (C2249d0) obj;
        return Float.compare(this.f10079a, c2249d0.f10079a) == 0 && Float.compare(this.f10080b, c2249d0.f10080b) == 0 && this.f10081c == c2249d0.f10081c && this.f10082d == c2249d0.f10082d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9394f() {
        return this.f10082d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f10079a) * 31) + Float.hashCode(this.f10080b)) * 31) + Boolean.hashCode(this.f10081c)) * 31) + Boolean.hashCode(this.f10082d);
    }

    public String toString() {
        return "HomeBloodModel(bloodFat=" + this.f10079a + ", bloodSugar=" + this.f10080b + ", isSupportBloodFat=" + this.f10081c + ", isSupportBloodSugar=" + this.f10082d + ")";
    }
}
