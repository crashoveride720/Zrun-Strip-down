package p630t1;

/* JADX INFO: renamed from: t1.d */
/* JADX INFO: loaded from: classes.dex */
public class C18590d<F, S> {

    /* JADX INFO: renamed from: a */
    public final F f94413a;

    /* JADX INFO: renamed from: b */
    public final S f94414b;

    public C18590d(F f10, S s10) {
        this.f94413a = f10;
        this.f94414b = s10;
    }

    /* JADX INFO: renamed from: a */
    public static <A, B> C18590d<A, B> m89998a(A a10, B b10) {
        return new C18590d<>(a10, b10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18590d)) {
            return false;
        }
        C18590d c18590d = (C18590d) obj;
        return C18589c.m89993a(c18590d.f94413a, this.f94413a) && C18589c.m89993a(c18590d.f94414b, this.f94414b);
    }

    public int hashCode() {
        F f10 = this.f94413a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f94414b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f94413a + " " + this.f94414b + "}";
    }
}
