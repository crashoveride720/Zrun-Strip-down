package p666uo;

import java.util.Iterator;
import no.InterfaceC16556a;
import no.InterfaceC16567l;

/* JADX INFO: renamed from: uo.r */
/* JADX INFO: loaded from: classes5.dex */
public class C19134r extends C19129m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: uo.r$a */
    public static final class a<T> implements InterfaceC19125i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterator f96924a;

        public a(Iterator it) {
            this.f96924a = it;
        }

        @Override // p666uo.InterfaceC19125i
        public Iterator<T> iterator() {
            return this.f96924a;
        }
    }

    /* JADX INFO: renamed from: g */
    public static <T> InterfaceC19125i<T> m92581g(Iterator<? extends T> it) {
        it.getClass();
        return m92582h(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static <T> InterfaceC19125i<T> m92582h(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        return interfaceC19125i instanceof C19117a ? interfaceC19125i : new C19117a(interfaceC19125i);
    }

    /* JADX INFO: renamed from: i */
    public static final <T> InterfaceC19125i<T> m92583i() {
        return C19120d.f96894a;
    }

    /* JADX INFO: renamed from: j */
    public static <T> InterfaceC19125i<T> m92584j(InterfaceC19125i<? extends InterfaceC19125i<? extends T>> interfaceC19125i) {
        interfaceC19125i.getClass();
        return m92585k(interfaceC19125i, new InterfaceC16567l() { // from class: uo.p
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19134r.m92586l((InterfaceC19125i) obj);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static final <T, R> InterfaceC19125i<R> m92585k(InterfaceC19125i<? extends T> interfaceC19125i, InterfaceC16567l<? super T, ? extends Iterator<? extends R>> interfaceC16567l) {
        return interfaceC19125i instanceof C19141y ? ((C19141y) interfaceC19125i).m92619e(interfaceC16567l) : new C19122f(interfaceC19125i, new InterfaceC16567l() { // from class: uo.q
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19134r.m92587m(obj);
            }
        }, interfaceC16567l);
    }

    /* JADX INFO: renamed from: l */
    public static final Iterator m92586l(InterfaceC19125i interfaceC19125i) {
        interfaceC19125i.getClass();
        return interfaceC19125i.iterator();
    }

    /* JADX INFO: renamed from: m */
    public static final Object m92587m(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: n */
    public static <T> InterfaceC19125i<T> m92588n(final T t10, InterfaceC16567l<? super T, ? extends T> interfaceC16567l) {
        interfaceC16567l.getClass();
        return t10 == null ? C19120d.f96894a : new C19123g(new InterfaceC16556a() { // from class: uo.n
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C19134r.m92592r(t10);
            }
        }, interfaceC16567l);
    }

    /* JADX INFO: renamed from: o */
    public static <T> InterfaceC19125i<T> m92589o(final InterfaceC16556a<? extends T> interfaceC16556a) {
        interfaceC16556a.getClass();
        return m92582h(new C19123g(interfaceC16556a, new InterfaceC16567l() { // from class: uo.o
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19134r.m92591q(interfaceC16556a, obj);
            }
        }));
    }

    /* JADX INFO: renamed from: p */
    public static <T> InterfaceC19125i<T> m92590p(InterfaceC16556a<? extends T> interfaceC16556a, InterfaceC16567l<? super T, ? extends T> interfaceC16567l) {
        interfaceC16556a.getClass();
        interfaceC16567l.getClass();
        return new C19123g(interfaceC16556a, interfaceC16567l);
    }

    /* JADX INFO: renamed from: q */
    public static final Object m92591q(InterfaceC16556a interfaceC16556a, Object obj) {
        obj.getClass();
        return interfaceC16556a.invoke();
    }

    /* JADX INFO: renamed from: r */
    public static final Object m92592r(Object obj) {
        return obj;
    }
}
