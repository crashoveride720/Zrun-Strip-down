package p679vb;

/* JADX INFO: renamed from: vb.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C19317v {

    /* JADX INFO: renamed from: a */
    public final int f97637a;

    /* JADX INFO: renamed from: b */
    public final float f97638b;

    public C19317v(int i10, float f10) {
        this.f97637a = i10;
        this.f97638b = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C19317v.class == obj.getClass()) {
            C19317v c19317v = (C19317v) obj;
            if (this.f97637a == c19317v.f97637a && Float.compare(c19317v.f97638b, this.f97638b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f97637a) * 31) + Float.floatToIntBits(this.f97638b);
    }
}
