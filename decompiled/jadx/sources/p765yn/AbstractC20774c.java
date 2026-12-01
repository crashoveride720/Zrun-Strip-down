package p765yn;

import java.util.Iterator;
import p490n6.C16412h0;
import p527oo.InterfaceC16999a;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: yn.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20774c<T> implements Iterator<T>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public int f101991a;

    /* JADX INFO: renamed from: b */
    public T f101992b;

    /* JADX INFO: renamed from: a */
    public abstract void mo78103a();

    /* JADX INFO: renamed from: b */
    public final void m97564b() {
        this.f101991a = 2;
    }

    /* JADX INFO: renamed from: c */
    public final void m97565c(T t10) {
        this.f101992b = t10;
        this.f101991a = 1;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m97566d() {
        this.f101991a = 3;
        mo78103a();
        return this.f101991a == 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f101991a;
        if (i10 == 0) {
            return m97566d();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        C16412h0.m82600a("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public T next() {
        int i10 = this.f101991a;
        if (i10 == 1) {
            this.f101991a = 0;
            return this.f101992b;
        }
        if (i10 == 2 || !m97566d()) {
            C18109a0.m88300a();
            return null;
        }
        this.f101991a = 0;
        return this.f101992b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
