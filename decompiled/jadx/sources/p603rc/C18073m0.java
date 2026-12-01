package p603rc;

import android.util.SparseArray;
import p456ld.C15678a;
import p456ld.InterfaceC15692h;

/* JADX INFO: renamed from: rc.m0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18073m0<V> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC15692h<V> f92935c;

    /* JADX INFO: renamed from: b */
    public final SparseArray<V> f92934b = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public int f92933a = -1;

    public C18073m0(InterfaceC15692h<V> interfaceC15692h) {
        this.f92935c = interfaceC15692h;
    }

    /* JADX INFO: renamed from: a */
    public void m88194a(int i10, V v10) {
        if (this.f92933a == -1) {
            C15678a.m80394f(this.f92934b.size() == 0);
            this.f92933a = 0;
        }
        if (this.f92934b.size() > 0) {
            SparseArray<V> sparseArray = this.f92934b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            C15678a.m80389a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                InterfaceC15692h<V> interfaceC15692h = this.f92935c;
                SparseArray<V> sparseArray2 = this.f92934b;
                interfaceC15692h.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f92934b.append(i10, v10);
    }

    /* JADX INFO: renamed from: b */
    public void m88195b() {
        for (int i10 = 0; i10 < this.f92934b.size(); i10++) {
            this.f92935c.accept(this.f92934b.valueAt(i10));
        }
        this.f92933a = -1;
        this.f92934b.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m88196c(int i10) {
        for (int size = this.f92934b.size() - 1; size >= 0 && i10 < this.f92934b.keyAt(size); size--) {
            this.f92935c.accept(this.f92934b.valueAt(size));
            this.f92934b.removeAt(size);
        }
        this.f92933a = this.f92934b.size() > 0 ? Math.min(this.f92933a, this.f92934b.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: d */
    public void m88197d(int i10) {
        int i11 = 0;
        while (i11 < this.f92934b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f92934b.keyAt(i12)) {
                return;
            }
            this.f92935c.accept(this.f92934b.valueAt(i11));
            this.f92934b.removeAt(i11);
            int i13 = this.f92933a;
            if (i13 > 0) {
                this.f92933a = i13 - 1;
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: e */
    public V m88198e(int i10) {
        if (this.f92933a == -1) {
            this.f92933a = 0;
        }
        while (true) {
            int i11 = this.f92933a;
            if (i11 <= 0 || i10 >= this.f92934b.keyAt(i11)) {
                break;
            }
            this.f92933a--;
        }
        while (this.f92933a < this.f92934b.size() - 1 && i10 >= this.f92934b.keyAt(this.f92933a + 1)) {
            this.f92933a++;
        }
        return this.f92934b.valueAt(this.f92933a);
    }

    /* JADX INFO: renamed from: f */
    public V m88199f() {
        SparseArray<V> sparseArray = this.f92934b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public boolean m88200g() {
        return this.f92934b.size() == 0;
    }
}
