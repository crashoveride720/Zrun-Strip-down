package p567q2;

/* JADX INFO: renamed from: q2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C17558f {

    /* JADX INFO: renamed from: a */
    public final int f89439a;

    /* JADX INFO: renamed from: b */
    public final float f89440b;

    public C17558f(int i10, float f10) {
        this.f89439a = i10;
        this.f89440b = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17558f.class == obj.getClass()) {
            C17558f c17558f = (C17558f) obj;
            if (this.f89439a == c17558f.f89439a && Float.compare(c17558f.f89440b, this.f89440b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f89439a) * 31) + Float.floatToIntBits(this.f89440b);
    }
}
