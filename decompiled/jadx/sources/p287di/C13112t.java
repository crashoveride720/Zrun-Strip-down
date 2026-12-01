package p287di;

/* JADX INFO: renamed from: di.t */
/* JADX INFO: loaded from: classes4.dex */
public class C13112t implements Comparable<C13112t> {

    /* JADX INFO: renamed from: a */
    public final int f73804a;

    /* JADX INFO: renamed from: b */
    public final int f73805b;

    public C13112t(int i10, int i11) {
        this.f73804a = i10;
        this.f73805b = i11;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C13112t c13112t) {
        int i10 = this.f73805b * this.f73804a;
        int i11 = c13112t.f73805b * c13112t.f73804a;
        if (i11 < i10) {
            return 1;
        }
        return i11 > i10 ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public C13112t m70475b() {
        return new C13112t(this.f73805b, this.f73804a);
    }

    /* JADX INFO: renamed from: c */
    public C13112t m70476c(C13112t c13112t) {
        int i10 = this.f73804a;
        int i11 = c13112t.f73805b;
        int i12 = i10 * i11;
        int i13 = c13112t.f73804a;
        int i14 = this.f73805b;
        return i12 <= i13 * i14 ? new C13112t(i13, (i14 * i13) / i10) : new C13112t((i10 * i11) / i14, i11);
    }

    /* JADX INFO: renamed from: d */
    public C13112t m70477d(C13112t c13112t) {
        int i10 = this.f73804a;
        int i11 = c13112t.f73805b;
        int i12 = i10 * i11;
        int i13 = c13112t.f73804a;
        int i14 = this.f73805b;
        return i12 >= i13 * i14 ? new C13112t(i13, (i14 * i13) / i10) : new C13112t((i10 * i11) / i14, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C13112t c13112t = (C13112t) obj;
            if (this.f73804a == c13112t.f73804a && this.f73805b == c13112t.f73805b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f73804a * 31) + this.f73805b;
    }

    public String toString() {
        return this.f73804a + "x" + this.f73805b;
    }
}
