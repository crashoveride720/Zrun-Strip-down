package p516oe;

/* JADX INFO: renamed from: oe.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C16798i<L> {

    /* JADX INFO: renamed from: a */
    public final L f87143a;

    /* JADX INFO: renamed from: b */
    public final String f87144b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16798i)) {
            return false;
        }
        C16798i c16798i = (C16798i) obj;
        return this.f87143a == c16798i.f87143a && this.f87144b.equals(c16798i.f87144b);
    }

    public int hashCode() {
        return (System.identityHashCode(this.f87143a) * 31) + this.f87144b.hashCode();
    }
}
