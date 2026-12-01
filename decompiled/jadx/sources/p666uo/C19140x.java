package p666uo;

import java.util.Iterator;
import p527oo.InterfaceC16999a;
import p614rp.C18239n;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: uo.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C19140x<T> implements InterfaceC19125i<T>, InterfaceC19119c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<T> f96933a;

    /* JADX INFO: renamed from: b */
    public final int f96934b;

    /* JADX INFO: renamed from: uo.x$a */
    public static final class a implements Iterator<T>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public int f96935a;

        /* JADX INFO: renamed from: b */
        public final Iterator<T> f96936b;

        public a(C19140x<T> c19140x) {
            this.f96935a = c19140x.f96934b;
            this.f96936b = c19140x.f96933a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f96935a > 0 && this.f96936b.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            int i10 = this.f96935a;
            if (i10 != 0) {
                this.f96935a = i10 - 1;
                return this.f96936b.next();
            }
            C18109a0.m88300a();
            return null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19140x(InterfaceC19125i<? extends T> interfaceC19125i, int i10) {
        interfaceC19125i.getClass();
        this.f96933a = interfaceC19125i;
        this.f96934b = i10;
        if (i10 >= 0) {
            return;
        }
        C18239n.m88708a("count must be non-negative, but was ", i10, 46);
        throw null;
    }

    @Override // p666uo.InterfaceC19119c
    /* JADX INFO: renamed from: a */
    public InterfaceC19125i<T> mo92551a(int i10) {
        int i11 = this.f96934b;
        return i10 >= i11 ? C19134r.m92583i() : new C19139w(this.f96933a, i10, i11);
    }

    @Override // p666uo.InterfaceC19119c
    /* JADX INFO: renamed from: b */
    public InterfaceC19125i<T> mo92552b(int i10) {
        return i10 >= this.f96934b ? this : new C19140x(this.f96933a, i10);
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<T> iterator() {
        return new a(this);
    }
}
