package p666uo;

import java.util.Iterator;
import no.InterfaceC16567l;
import p527oo.InterfaceC16999a;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: uo.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C19121e<T> implements InterfaceC19125i<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<T> f96895a;

    /* JADX INFO: renamed from: b */
    public final boolean f96896b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16567l<T, Boolean> f96897c;

    /* JADX INFO: renamed from: uo.e$a */
    public static final class a implements Iterator<T>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f96898a;

        /* JADX INFO: renamed from: b */
        public int f96899b = -1;

        /* JADX INFO: renamed from: c */
        public T f96900c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19121e<T> f96901d;

        public a(C19121e<T> c19121e) {
            this.f96901d = c19121e;
            this.f96898a = c19121e.f96895a.iterator();
        }

        /* JADX INFO: renamed from: a */
        public final void m92559a() {
            while (this.f96898a.hasNext()) {
                T next = this.f96898a.next();
                if (((Boolean) this.f96901d.f96897c.invoke(next)).booleanValue() == this.f96901d.f96896b) {
                    this.f96900c = next;
                    this.f96899b = 1;
                    return;
                }
            }
            this.f96899b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f96899b == -1) {
                m92559a();
            }
            return this.f96899b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f96899b == -1) {
                m92559a();
            }
            if (this.f96899b == 0) {
                C18109a0.m88300a();
                return null;
            }
            T t10 = this.f96900c;
            this.f96900c = null;
            this.f96899b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19121e(InterfaceC19125i<? extends T> interfaceC19125i, boolean z10, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        interfaceC19125i.getClass();
        interfaceC16567l.getClass();
        this.f96895a = interfaceC19125i;
        this.f96896b = z10;
        this.f96897c = interfaceC16567l;
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<T> iterator() {
        return new a(this);
    }
}
