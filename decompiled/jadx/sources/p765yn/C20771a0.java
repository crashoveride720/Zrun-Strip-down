package p765yn;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p490n6.C16412h0;
import p614rp.C18254u0;
import p666uo.InterfaceC19125i;
import p687vo.C19629r;
import p739xn.C20232n;
import p739xn.C20238t;
import to.C18912h;

/* JADX INFO: renamed from: yn.a0 */
/* JADX INFO: loaded from: classes5.dex */
public class C20771a0 extends C20810y {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: yn.a0$a */
    public static final class a<T> implements InterfaceC19125i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterable f101989a;

        public a(Iterable iterable) {
            this.f101989a = iterable;
        }

        @Override // p666uo.InterfaceC19125i
        public Iterator<T> iterator() {
            return this.f101989a.iterator();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static final <T, C extends Collection<? super T>> C m97512A0(Iterable<? extends T> iterable, C c10) {
        iterable.getClass();
        c10.getClass();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c10.add(it.next());
        }
        return c10;
    }

    /* JADX INFO: renamed from: B0 */
    public static <T> HashSet<T> m97513B0(Iterable<? extends T> iterable) {
        iterable.getClass();
        return (HashSet) m97512A0(iterable, new HashSet(C20793l0.m97638d(C20804s.m97735v(iterable, 12))));
    }

    /* JADX INFO: renamed from: C0 */
    public static int[] m97514C0(Collection<Integer> collection) {
        collection.getClass();
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: D0 */
    public static <T> List<T> m97515D0(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return C20803r.m97731r(m97516E0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C20803r.m97725l();
        }
        if (size != 1) {
            return m97517F0(collection);
        }
        return C20802q.m97718e(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: E0 */
    public static final <T> List<T> m97516E0(Iterable<? extends T> iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? m97517F0((Collection) iterable) : (List) m97512A0(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: F0 */
    public static <T> List<T> m97517F0(Collection<? extends T> collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: G0 */
    public static <T> Set<T> m97518G0(Iterable<? extends T> iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m97512A0(iterable, new LinkedHashSet());
    }

    /* JADX INFO: renamed from: H0 */
    public static <T> Set<T> m97519H0(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return C20799o0.m97710e((Set) m97512A0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C20799o0.m97709d();
        }
        if (size != 1) {
            return (Set) m97512A0(iterable, new LinkedHashSet(C20793l0.m97638d(collection.size())));
        }
        return C20797n0.m97707c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: I0 */
    public static <T> Iterable<C20781f0<T>> m97520I0(final Iterable<? extends T> iterable) {
        iterable.getClass();
        return new C20783g0(new InterfaceC16556a() { // from class: yn.z
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C20771a0.m97521J0(iterable);
            }
        });
    }

    /* JADX INFO: renamed from: J0 */
    public static final Iterator m97521J0(Iterable iterable) {
        return iterable.iterator();
    }

    /* JADX INFO: renamed from: K0 */
    public static <T, R> List<C20232n<T, R>> m97522K0(Iterable<? extends T> iterable, Iterable<? extends R> iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C20804s.m97735v(iterable, 10), C20804s.m97735v(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(C20238t.m95628a(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public static <T> InterfaceC19125i<T> m97524P(Iterable<? extends T> iterable) {
        iterable.getClass();
        return new a(iterable);
    }

    /* JADX INFO: renamed from: Q */
    public static <T> boolean m97525Q(Iterable<? extends T> iterable, T t10) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t10);
        }
        return m97536b0(iterable, t10) >= 0;
    }

    /* JADX INFO: renamed from: R */
    public static <T> List<T> m97526R(Iterable<? extends T> iterable) {
        iterable.getClass();
        return m97515D0(m97518G0(iterable));
    }

    /* JADX INFO: renamed from: S */
    public static <T> List<T> m97527S(Iterable<? extends T> iterable, int i10) {
        ArrayList arrayList;
        iterable.getClass();
        if (i10 < 0) {
            C18254u0.m88793a("Requested element count ", i10, " is less than zero.");
            return null;
        }
        if (i10 == 0) {
            return m97515D0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i10;
            if (size <= 0) {
                return C20803r.m97725l();
            }
            if (size == 1) {
                return C20802q.m97718e(m97543i0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i10 < size2) {
                        arrayList.add(list.get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (T t10 : iterable) {
            if (i11 >= i10) {
                arrayList.add(t10);
            } else {
                i11++;
            }
        }
        return C20803r.m97731r(arrayList);
    }

    /* JADX INFO: renamed from: T */
    public static <T> List<T> m97528T(List<? extends T> list, int i10) {
        list.getClass();
        if (i10 >= 0) {
            return m97557w0(list, C18912h.m91892d(list.size() - i10, 0));
        }
        C18254u0.m88793a("Requested element count ", i10, " is less than zero.");
        return null;
    }

    /* JADX INFO: renamed from: U */
    public static <T> List<T> m97529U(Iterable<? extends T> iterable) {
        iterable.getClass();
        return (List) m97530V(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: V */
    public static final <C extends Collection<? super T>, T> C m97530V(Iterable<? extends T> iterable, C c10) {
        iterable.getClass();
        c10.getClass();
        for (T t10 : iterable) {
            if (t10 != null) {
                c10.add(t10);
            }
        }
        return c10;
    }

    /* JADX INFO: renamed from: W */
    public static <T> T m97531W(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return (T) m97532X((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: X */
    public static <T> T m97532X(List<? extends T> list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: Y */
    public static <T> T m97533Y(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public static <T> T m97534Z(List<? extends T> list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: a0 */
    public static <T> T m97535a0(List<? extends T> list, int i10) {
        list.getClass();
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    /* JADX INFO: renamed from: b0 */
    public static final <T> int m97536b0(Iterable<? extends T> iterable, T t10) {
        iterable.getClass();
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t10);
        }
        int i10 = 0;
        for (T t11 : iterable) {
            if (i10 < 0) {
                C20803r.m97734u();
            }
            if (C15526s.m79938b(t10, t11)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> int m97537c0(List<? extends T> list, T t10) {
        list.getClass();
        return list.indexOf(t10);
    }

    /* JADX INFO: renamed from: d0 */
    public static <T> Set<T> m97538d0(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Set<T> setM97518G0 = m97518G0(iterable);
        C20808w.m97751L(setM97518G0, iterable2);
        return setM97518G0;
    }

    /* JADX INFO: renamed from: e0 */
    public static final <T, A extends Appendable> A m97539e0(Iterable<? extends T> iterable, A a10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super T, ? extends CharSequence> interfaceC16567l) throws IOException {
        iterable.getClass();
        a10.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        a10.append(charSequence2);
        int i11 = 0;
        for (T t10 : iterable) {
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

    /* JADX INFO: renamed from: g0 */
    public static final <T> String m97541g0(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super T, ? extends CharSequence> interfaceC16567l) {
        iterable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) m97539e0(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, interfaceC16567l)).toString();
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ String m97542h0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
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
        return m97541g0(iterable, charSequence, charSequence2, charSequence3, i10, charSequence5, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: i0 */
    public static final <T> T m97543i0(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return (T) m97544j0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: j0 */
    public static <T> T m97544j0(List<? extends T> list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C20803r.m97727n(list));
    }

    /* JADX INFO: renamed from: k0 */
    public static <T> T m97545k0(List<? extends T> list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: l0 */
    public static <T extends Comparable<? super T>> T m97546l0(Iterable<? extends T> iterable) {
        iterable.getClass();
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX INFO: renamed from: m0 */
    public static <T extends Comparable<? super T>> T m97547m0(Iterable<? extends T> iterable) {
        iterable.getClass();
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX INFO: renamed from: n0 */
    public static <T> List<T> m97548n0(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C20808w.m97740A(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: o0 */
    public static <T> List<T> m97549o0(Collection<? extends T> collection, T t10) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t10);
        return arrayList;
    }

    /* JADX INFO: renamed from: p0 */
    public static <T> List<T> m97550p0(Iterable<? extends T> iterable) {
        iterable.getClass();
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m97515D0(iterable);
        }
        List<T> listM97516E0 = m97516E0(iterable);
        C20810y.m97753N(listM97516E0);
        return listM97516E0;
    }

    /* JADX INFO: renamed from: q0 */
    public static <T> T m97551q0(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return (T) m97552r0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        C16412h0.m82600a("Collection has more than one element.");
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public static <T> T m97552r0(List<? extends T> list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        C16412h0.m82600a("List has more than one element.");
        return null;
    }

    /* JADX INFO: renamed from: s0 */
    public static <T> T m97553s0(List<? extends T> list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public static <T extends Comparable<? super T>> List<T> m97554t0(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List<T> listM97516E0 = m97516E0(iterable);
            C20807v.m97738y(listM97516E0);
            return listM97516E0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m97515D0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        C20792l.m97634u((Comparable[]) array);
        return C20792l.m97616c(array);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u0 */
    public static <T> List<T> m97555u0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        iterable.getClass();
        comparator.getClass();
        if (!(iterable instanceof Collection)) {
            List<T> listM97516E0 = m97516E0(iterable);
            C20807v.m97739z(listM97516E0, comparator);
            return listM97516E0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m97515D0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C20792l.m97635v(array, comparator);
        return C20792l.m97616c(array);
    }

    /* JADX INFO: renamed from: v0 */
    public static int m97556v0(Iterable<Integer> iterable) {
        iterable.getClass();
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: w0 */
    public static <T> List<T> m97557w0(Iterable<? extends T> iterable, int i10) {
        iterable.getClass();
        if (i10 < 0) {
            C18254u0.m88793a("Requested element count ", i10, " is less than zero.");
            return null;
        }
        if (i10 == 0) {
            return C20803r.m97725l();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return m97515D0(iterable);
            }
            if (i10 == 1) {
                return C20802q.m97718e(m97531W(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator<? extends T> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return C20803r.m97731r(arrayList);
    }

    /* JADX INFO: renamed from: x0 */
    public static <T> List<T> m97558x0(List<? extends T> list, int i10) {
        list.getClass();
        if (i10 < 0) {
            C18254u0.m88793a("Requested element count ", i10, " is less than zero.");
            return null;
        }
        if (i10 == 0) {
            return C20803r.m97725l();
        }
        int size = list.size();
        if (i10 >= size) {
            return m97515D0(list);
        }
        if (i10 == 1) {
            return C20802q.m97718e(m97544j0(list));
        }
        ArrayList arrayList = new ArrayList(i10);
        if (list instanceof RandomAccess) {
            for (int i11 = size - i10; i11 < size; i11++) {
                arrayList.add(list.get(i11));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i10);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean[] m97559y0(Collection<Boolean> collection) {
        collection.getClass();
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zArr[i10] = it.next().booleanValue();
            i10++;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: z0 */
    public static byte[] m97560z0(Collection<Byte> collection) {
        collection.getClass();
        byte[] bArr = new byte[collection.size()];
        Iterator<Byte> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            bArr[i10] = it.next().byteValue();
            i10++;
        }
        return bArr;
    }
}
