package p742y;

/* JADX INFO: renamed from: y.f */
/* JADX INFO: loaded from: classes.dex */
public final class C20293f extends AbstractC20348v.a {

    /* JADX INFO: renamed from: a */
    public final int f100117a;

    /* JADX INFO: renamed from: b */
    public final Throwable f100118b;

    public C20293f(int i10, Throwable th2) {
        this.f100117a = i10;
        this.f100118b = th2;
    }

    @Override // p742y.AbstractC20348v.a
    /* JADX INFO: renamed from: c */
    public Throwable mo95764c() {
        return this.f100118b;
    }

    @Override // p742y.AbstractC20348v.a
    /* JADX INFO: renamed from: d */
    public int mo95765d() {
        return this.f100117a;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20348v.a) {
            AbstractC20348v.a aVar = (AbstractC20348v.a) obj;
            if (this.f100117a == aVar.mo95765d() && ((th2 = this.f100118b) != null ? th2.equals(aVar.mo95764c()) : aVar.mo95764c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.f100117a ^ 1000003) * 1000003;
        Throwable th2 = this.f100118b;
        return i10 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f100117a + ", cause=" + this.f100118b + "}";
    }
}
