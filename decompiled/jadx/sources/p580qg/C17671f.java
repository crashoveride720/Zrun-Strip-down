package p580qg;

/* JADX INFO: renamed from: qg.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C17671f {

    /* JADX INFO: renamed from: a */
    public final int f90301a;

    /* JADX INFO: renamed from: b */
    public final int f90302b;

    /* JADX INFO: renamed from: a */
    public int m86237a() {
        return this.f90302b;
    }

    /* JADX INFO: renamed from: b */
    public int m86238b() {
        return this.f90301a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C17671f) {
            C17671f c17671f = (C17671f) obj;
            if (this.f90301a == c17671f.f90301a && this.f90302b == c17671f.f90302b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f90301a * 32713) + this.f90302b;
    }

    public String toString() {
        return this.f90301a + "x" + this.f90302b;
    }
}
