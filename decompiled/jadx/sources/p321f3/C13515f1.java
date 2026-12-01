package p321f3;

import android.util.SparseArray;
import p631t2.C18598a;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: f3.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C13515f1<V> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC18624n<V> f75682c;

    /* JADX INFO: renamed from: b */
    public final SparseArray<V> f75681b = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public int f75680a = -1;

    public C13515f1(InterfaceC18624n<V> interfaceC18624n) {
        this.f75682c = interfaceC18624n;
    }

    /* JADX INFO: renamed from: a */
    public void m72350a(int i10, V v10) {
        if (this.f75680a == -1) {
            C18598a.m90018g(this.f75681b.size() == 0);
            this.f75680a = 0;
        }
        if (this.f75681b.size() > 0) {
            SparseArray<V> sparseArray = this.f75681b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            C18598a.m90012a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                InterfaceC18624n<V> interfaceC18624n = this.f75682c;
                SparseArray<V> sparseArray2 = this.f75681b;
                interfaceC18624n.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f75681b.append(i10, v10);
    }

    /* JADX INFO: renamed from: b */
    public void m72351b() {
        for (int i10 = 0; i10 < this.f75681b.size(); i10++) {
            this.f75682c.accept(this.f75681b.valueAt(i10));
        }
        this.f75680a = -1;
        this.f75681b.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m72352c(int i10) {
        for (int size = this.f75681b.size() - 1; size >= 0 && i10 < this.f75681b.keyAt(size); size--) {
            this.f75682c.accept(this.f75681b.valueAt(size));
            this.f75681b.removeAt(size);
        }
        this.f75680a = this.f75681b.size() > 0 ? Math.min(this.f75680a, this.f75681b.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: d */
    public void m72353d(int i10) {
        int i11 = 0;
        while (i11 < this.f75681b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f75681b.keyAt(i12)) {
                return;
            }
            this.f75682c.accept(this.f75681b.valueAt(i11));
            this.f75681b.removeAt(i11);
            int i13 = this.f75680a;
            if (i13 > 0) {
                this.f75680a = i13 - 1;
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: e */
    public V m72354e(int i10) {
        if (this.f75680a == -1) {
            this.f75680a = 0;
        }
        while (true) {
            int i11 = this.f75680a;
            if (i11 <= 0 || i10 >= this.f75681b.keyAt(i11)) {
                break;
            }
            this.f75680a--;
        }
        while (this.f75680a < this.f75681b.size() - 1 && i10 >= this.f75681b.keyAt(this.f75680a + 1)) {
            this.f75680a++;
        }
        return this.f75681b.valueAt(this.f75680a);
    }

    /* JADX INFO: renamed from: f */
    public V m72355f() {
        SparseArray<V> sparseArray = this.f75681b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public boolean m72356g() {
        return this.f75681b.size() == 0;
    }
}
