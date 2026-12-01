package p373hh;

/* JADX INFO: renamed from: hh.b */
/* JADX INFO: loaded from: classes4.dex */
public class C14368b {

    /* JADX INFO: renamed from: a */
    public final int f79053a;

    /* JADX INFO: renamed from: b */
    public final int f79054b;

    public C14368b(int i10, int i11) {
        this.f79053a = i10;
        this.f79054b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m75135a() {
        return this.f79054b;
    }

    /* JADX INFO: renamed from: b */
    public final int m75136b() {
        return this.f79053a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C14368b)) {
            return false;
        }
        C14368b c14368b = (C14368b) obj;
        return this.f79053a == c14368b.f79053a && this.f79054b == c14368b.f79054b;
    }

    public final int hashCode() {
        return this.f79053a ^ this.f79054b;
    }

    public final String toString() {
        return this.f79053a + "(" + this.f79054b + ')';
    }
}
