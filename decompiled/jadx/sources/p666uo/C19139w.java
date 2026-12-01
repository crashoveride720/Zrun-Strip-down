package p666uo;

import java.util.Iterator;
import p527oo.InterfaceC16999a;
import p614rp.C18208a1;
import p614rp.C18211b1;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: uo.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C19139w<T> implements InterfaceC19125i<T>, InterfaceC19119c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<T> f96927a;

    /* JADX INFO: renamed from: b */
    public final int f96928b;

    /* JADX INFO: renamed from: c */
    public final int f96929c;

    /* JADX INFO: renamed from: uo.w$a */
    public static final class a implements Iterator<T>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f96930a;

        /* JADX INFO: renamed from: b */
        public int f96931b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19139w<T> f96932c;

        public a(C19139w<T> c19139w) {
            this.f96932c = c19139w;
            this.f96930a = c19139w.f96927a.iterator();
        }

        /* JADX INFO: renamed from: a */
        private final void m92614a() {
            while (this.f96931b < this.f96932c.f96928b && this.f96930a.hasNext()) {
                this.f96930a.next();
                this.f96931b++;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m92614a();
            return this.f96931b < this.f96932c.f96929c && this.f96930a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m92614a();
            if (this.f96931b < this.f96932c.f96929c) {
                this.f96931b++;
                return this.f96930a.next();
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
    public C19139w(InterfaceC19125i<? extends T> interfaceC19125i, int i10, int i11) {
        interfaceC19125i.getClass();
        this.f96927a = interfaceC19125i;
        this.f96928b = i10;
        this.f96929c = i11;
        if (i10 < 0) {
            C18211b1.m88531a("startIndex should be non-negative, but is ", i10);
            throw null;
        }
        if (i11 < 0) {
            C18211b1.m88531a("endIndex should be non-negative, but is ", i11);
            throw null;
        }
        if (i11 >= i10) {
            return;
        }
        C18208a1.m88517a("endIndex should be not less than startIndex, but was ", i11, " < ", i10);
        throw null;
    }

    @Override // p666uo.InterfaceC19119c
    /* JADX INFO: renamed from: a */
    public InterfaceC19125i<T> mo92551a(int i10) {
        return i10 >= m92613f() ? C19134r.m92583i() : new C19139w(this.f96927a, this.f96928b + i10, this.f96929c);
    }

    @Override // p666uo.InterfaceC19119c
    /* JADX INFO: renamed from: b */
    public InterfaceC19125i<T> mo92552b(int i10) {
        if (i10 >= m92613f()) {
            return this;
        }
        InterfaceC19125i<T> interfaceC19125i = this.f96927a;
        int i11 = this.f96928b;
        return new C19139w(interfaceC19125i, i11, i10 + i11);
    }

    /* JADX INFO: renamed from: f */
    public final int m92613f() {
        return this.f96929c - this.f96928b;
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<T> iterator() {
        return new a(this);
    }
}
