package p745y2;

/* JADX INFO: renamed from: y2.y3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20523y3 {

    /* JADX INFO: renamed from: c */
    public static final C20523y3 f101124c = new C20523y3(0, false);

    /* JADX INFO: renamed from: a */
    public final int f101125a;

    /* JADX INFO: renamed from: b */
    public final boolean f101126b;

    public C20523y3(int i10, boolean z10) {
        this.f101125a = i10;
        this.f101126b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20523y3.class == obj.getClass()) {
            C20523y3 c20523y3 = (C20523y3) obj;
            if (this.f101125a == c20523y3.f101125a && this.f101126b == c20523y3.f101126b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f101125a << 1) + (this.f101126b ? 1 : 0);
    }
}
