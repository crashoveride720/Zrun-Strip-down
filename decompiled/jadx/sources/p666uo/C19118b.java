package p666uo;

import java.util.Iterator;
import p527oo.InterfaceC16999a;
import p614rp.C18239n;

/* JADX INFO: renamed from: uo.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C19118b<T> implements InterfaceC19125i<T>, InterfaceC19119c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<T> f96890a;

    /* JADX INFO: renamed from: b */
    public final int f96891b;

    /* JADX INFO: renamed from: uo.b$a */
    public static final class a implements Iterator<T>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f96892a;

        /* JADX INFO: renamed from: b */
        public int f96893b;

        public a(C19118b<T> c19118b) {
            this.f96892a = c19118b.f96890a.iterator();
            this.f96893b = c19118b.f96891b;
        }

        /* JADX INFO: renamed from: a */
        public final void m92553a() {
            while (this.f96893b > 0 && this.f96892a.hasNext()) {
                this.f96892a.next();
                this.f96893b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m92553a();
            return this.f96892a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m92553a();
            return this.f96892a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19118b(InterfaceC19125i<? extends T> interfaceC19125i, int i10) {
        interfaceC19125i.getClass();
        this.f96890a = interfaceC19125i;
        this.f96891b = i10;
        if (i10 >= 0) {
            return;
        }
        C18239n.m88708a("count must be non-negative, but was ", i10, 46);
        throw null;
    }

    @Override // p666uo.InterfaceC19119c
    /* JADX INFO: renamed from: a */
    public InterfaceC19125i<T> mo92551a(int i10) {
        int i11 = this.f96891b + i10;
        return i11 < 0 ? new C19118b(this, i10) : new C19118b(this.f96890a, i11);
    }

    @Override // p666uo.InterfaceC19119c
    /* JADX INFO: renamed from: b */
    public InterfaceC19125i<T> mo92552b(int i10) {
        int i11 = this.f96891b;
        int i12 = i11 + i10;
        return i12 < 0 ? new C19140x(this, i10) : new C19139w(this.f96890a, i11, i12);
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<T> iterator() {
        return new a(this);
    }
}
