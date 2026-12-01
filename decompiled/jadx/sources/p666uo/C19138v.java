package p666uo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p527oo.InterfaceC16999a;
import p614rp.C18254u0;
import p687vo.C19629r;
import p765yn.C20781f0;
import p765yn.C20802q;
import p765yn.C20803r;

/* JADX INFO: renamed from: uo.v */
/* JADX INFO: loaded from: classes5.dex */
public class C19138v extends C19135s {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: uo.v$a */
    public static final class a<T> implements Iterable<T>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC19125i f96926a;

        public a(InterfaceC19125i interfaceC19125i) {
            this.f96926a = interfaceC19125i;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f96926a.iterator();
        }
    }

    /* JADX INFO: renamed from: A */
    public static final Object m92593A(C20781f0 c20781f0) {
        c20781f0.getClass();
        return c20781f0.m97594b();
    }

    /* JADX INFO: renamed from: B */
    public static <T> T m92594B(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        Iterator<? extends T> it = interfaceC19125i.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static final <T, A extends Appendable> A m92595C(InterfaceC19125i<? extends T> interfaceC19125i, A a10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super T, ? extends CharSequence> interfaceC16567l) throws IOException {
        interfaceC19125i.getClass();
        a10.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        a10.append(charSequence2);
        int i11 = 0;
        for (T t10 : interfaceC19125i) {
            i11++;
            if (i11 > 1) {
                a10.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            C19629r.m93992a(a10, t10, interfaceC16567l);
        }
        if (i10 >= 0 && i11 > i10) {
            a10.append(charSequence4);
        }
        a10.append(charSequence3);
        return a10;
    }

    /* JADX INFO: renamed from: D */
    public static final <T> String m92596D(InterfaceC19125i<? extends T> interfaceC19125i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super T, ? extends CharSequence> interfaceC16567l) {
        interfaceC19125i.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) m92595C(interfaceC19125i, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, interfaceC16567l)).toString();
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ String m92597E(InterfaceC19125i interfaceC19125i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            interfaceC16567l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC16567l interfaceC16567l2 = interfaceC16567l;
        return m92596D(interfaceC19125i, charSequence, charSequence2, charSequence3, i10, charSequence5, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: F */
    public static <T> T m92598F(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        Iterator<? extends T> it = interfaceC19125i.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: G */
    public static <T, R> InterfaceC19125i<R> m92599G(InterfaceC19125i<? extends T> interfaceC19125i, InterfaceC16567l<? super T, ? extends R> interfaceC16567l) {
        interfaceC19125i.getClass();
        interfaceC16567l.getClass();
        return new C19141y(interfaceC19125i, interfaceC16567l);
    }

    /* JADX INFO: renamed from: H */
    public static <T> InterfaceC19125i<T> m92600H(InterfaceC19125i<? extends T> interfaceC19125i, int i10) {
        interfaceC19125i.getClass();
        if (i10 < 0) {
            C18254u0.m88793a("Requested element count ", i10, " is less than zero.");
            return null;
        }
        if (i10 == 0) {
            return C19134r.m92583i();
        }
        return interfaceC19125i instanceof InterfaceC19119c ? ((InterfaceC19119c) interfaceC19125i).mo92552b(i10) : new C19140x(interfaceC19125i, i10);
    }

    /* JADX INFO: renamed from: I */
    public static <T> List<T> m92601I(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        Iterator<? extends T> it = interfaceC19125i.iterator();
        if (!it.hasNext()) {
            return C20803r.m97725l();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C20802q.m97718e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public static <T> Iterable<T> m92604u(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        return new a(interfaceC19125i);
    }

    /* JADX INFO: renamed from: v */
    public static <T> int m92605v(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        Iterator<? extends T> it = interfaceC19125i.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                C20803r.m97733t();
            }
        }
        return i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public static <T> InterfaceC19125i<T> m92606w(InterfaceC19125i<? extends T> interfaceC19125i, int i10) {
        interfaceC19125i.getClass();
        if (i10 < 0) {
            C18254u0.m88793a("Requested element count ", i10, " is less than zero.");
            return null;
        }
        if (i10 == 0) {
            return interfaceC19125i;
        }
        return interfaceC19125i instanceof InterfaceC19119c ? ((InterfaceC19119c) interfaceC19125i).mo92551a(i10) : new C19118b(interfaceC19125i, i10);
    }

    /* JADX INFO: renamed from: x */
    public static <T> InterfaceC19125i<T> m92607x(InterfaceC19125i<? extends T> interfaceC19125i, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        interfaceC19125i.getClass();
        interfaceC16567l.getClass();
        return new C19121e(interfaceC19125i, true, interfaceC16567l);
    }

    /* JADX INFO: renamed from: y */
    public static <T> InterfaceC19125i<T> m92608y(InterfaceC19125i<? extends T> interfaceC19125i, final InterfaceC16571p<? super Integer, ? super T, Boolean> interfaceC16571p) {
        interfaceC19125i.getClass();
        interfaceC16571p.getClass();
        return new C19141y(new C19121e(new C19124h(interfaceC19125i), true, new InterfaceC16567l() { // from class: uo.t
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C19138v.m92609z(interfaceC16571p, (C20781f0) obj));
            }
        }), new InterfaceC16567l() { // from class: uo.u
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19138v.m92593A((C20781f0) obj);
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m92609z(InterfaceC16571p interfaceC16571p, C20781f0 c20781f0) {
        c20781f0.getClass();
        return ((Boolean) interfaceC16571p.invoke(Integer.valueOf(c20781f0.m97593a()), c20781f0.m97594b())).booleanValue();
    }
}
