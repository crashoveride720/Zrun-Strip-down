package kg;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import p416jg.C14892o;
import p416jg.InterfaceC14884g;
import p416jg.InterfaceC14893p;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: kg.i0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15369i0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kg.i0$a */
    public class a<T> extends AbstractC15393s<T> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Iterable f83022b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC14893p f83023c;

        public a(Iterable iterable, InterfaceC14893p interfaceC14893p) {
            this.f83022b = iterable;
            this.f83023c = interfaceC14893p;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C15372j0.m79535j(this.f83022b.iterator(), this.f83023c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kg.i0$b */
    public class b<T> extends AbstractC15393s<T> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Iterable f83024b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC14884g f83025c;

        public b(Iterable iterable, InterfaceC14884g interfaceC14884g) {
            this.f83024b = iterable;
            this.f83025c = interfaceC14884g;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C15372j0.m79547v(this.f83024b.iterator(), this.f83025c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m79508a(Iterable<T> iterable, InterfaceC14893p<? super T> interfaceC14893p) {
        return C15372j0.m79527b(iterable.iterator(), interfaceC14893p);
    }

    /* JADX INFO: renamed from: b */
    public static <E> Collection<E> m79509b(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : C15378l0.m79564g(iterable.iterator());
    }

    /* JADX INFO: renamed from: c */
    public static <T> Iterable<T> m79510c(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return AbstractC15393s.m79676e(iterable, iterable2);
    }

    /* JADX INFO: renamed from: d */
    public static <T> Iterable<T> m79511d(Iterable<T> iterable, InterfaceC14893p<? super T> interfaceC14893p) {
        C14892o.m77294l(iterable);
        C14892o.m77294l(interfaceC14893p);
        return new a(iterable, interfaceC14893p);
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m79512e(Iterable<? extends T> iterable, T t10) {
        return (T) C15372j0.m79538m(iterable.iterator(), t10);
    }

    /* JADX INFO: renamed from: f */
    public static <T> T m79513f(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) C15372j0.m79537l(iterable.iterator());
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return (T) m79514g(list);
        }
        C18109a0.m88300a();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static <T> T m79514g(List<T> list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: h */
    public static <T> T m79515h(Iterable<T> iterable) {
        return (T) C15372j0.m79539n(iterable.iterator());
    }

    /* JADX INFO: renamed from: i */
    public static <T> boolean m79516i(Iterable<T> iterable, InterfaceC14893p<? super T> interfaceC14893p) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m79517j((List) iterable, (InterfaceC14893p) C14892o.m77294l(interfaceC14893p)) : C15372j0.m79543r(iterable.iterator(), interfaceC14893p);
    }

    /* JADX INFO: renamed from: j */
    public static <T> boolean m79517j(List<T> list, InterfaceC14893p<? super T> interfaceC14893p) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size()) {
            T t10 = list.get(i10);
            if (!interfaceC14893p.apply(t10)) {
                if (i10 > i11) {
                    try {
                        list.set(i11, t10);
                    } catch (IllegalArgumentException unused) {
                        m79519l(list, interfaceC14893p, i11, i10);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m79519l(list, interfaceC14893p, i11, i10);
                        return true;
                    }
                }
                i11++;
            }
            i10++;
        }
        list.subList(i11, list.size()).clear();
        return i10 != i11;
    }

    /* JADX INFO: renamed from: k */
    public static int m79518k(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : C15372j0.m79545t(iterable.iterator());
    }

    /* JADX INFO: renamed from: l */
    public static <T> void m79519l(List<T> list, InterfaceC14893p<? super T> interfaceC14893p, int i10, int i11) {
        for (int size = list.size() - 1; size > i11; size--) {
            if (interfaceC14893p.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            list.remove(i12);
        }
    }

    /* JADX INFO: renamed from: m */
    public static Object[] m79520m(Iterable<?> iterable) {
        return m79509b(iterable).toArray();
    }

    /* JADX INFO: renamed from: n */
    public static <T> T[] m79521n(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) m79509b(iterable).toArray(tArr);
    }

    /* JADX INFO: renamed from: o */
    public static String m79522o(Iterable<?> iterable) {
        return C15372j0.m79546u(iterable.iterator());
    }

    /* JADX INFO: renamed from: p */
    public static <F, T> Iterable<T> m79523p(Iterable<F> iterable, InterfaceC14884g<? super F, ? extends T> interfaceC14884g) {
        C14892o.m77294l(iterable);
        C14892o.m77294l(interfaceC14884g);
        return new b(iterable, interfaceC14884g);
    }
}
