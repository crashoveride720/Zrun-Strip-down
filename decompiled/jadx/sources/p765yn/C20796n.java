package p765yn;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.C15493b;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p490n6.C16412h0;
import p527oo.InterfaceC16999a;
import p614rp.C18254u0;
import p687vo.C19629r;
import to.C18910f;

/* JADX INFO: renamed from: yn.n */
/* JADX INFO: loaded from: classes5.dex */
public class C20796n extends C20792l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: yn.n$a */
    public static final class a<T> implements Iterable<T>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object[] f102016a;

        public a(Object[] objArr) {
            this.f102016a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C15493b.m79878a(this.f102016a);
        }
    }

    /* JADX INFO: renamed from: A */
    public static boolean m97659A(int[] iArr, int i10) {
        iArr.getClass();
        return m97673O(iArr, i10) >= 0;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m97660B(long[] jArr, long j10) {
        jArr.getClass();
        return m97674P(jArr, j10) >= 0;
    }

    /* JADX INFO: renamed from: C */
    public static <T> boolean m97661C(T[] tArr, T t10) {
        tArr.getClass();
        return m97675Q(tArr, t10) >= 0;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m97662D(short[] sArr, short s10) {
        sArr.getClass();
        return m97676R(sArr, s10) >= 0;
    }

    /* JADX INFO: renamed from: E */
    public static <T> List<T> m97663E(T[] tArr) {
        tArr.getClass();
        return (List) m97664F(tArr, new ArrayList());
    }

    /* JADX INFO: renamed from: F */
    public static final <C extends Collection<? super T>, T> C m97664F(T[] tArr, C c10) {
        tArr.getClass();
        c10.getClass();
        for (T t10 : tArr) {
            if (t10 != null) {
                c10.add(t10);
            }
        }
        return c10;
    }

    /* JADX INFO: renamed from: G */
    public static byte m97665G(byte[] bArr) {
        bArr.getClass();
        if (bArr.length != 0) {
            return bArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: H */
    public static C18910f m97666H(byte[] bArr) {
        bArr.getClass();
        return new C18910f(0, m97667I(bArr));
    }

    /* JADX INFO: renamed from: I */
    public static final int m97667I(byte[] bArr) {
        bArr.getClass();
        return bArr.length - 1;
    }

    /* JADX INFO: renamed from: J */
    public static int m97668J(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }

    /* JADX INFO: renamed from: K */
    public static <T> int m97669K(T[] tArr) {
        tArr.getClass();
        return tArr.length - 1;
    }

    /* JADX INFO: renamed from: L */
    public static <T> T m97670L(T[] tArr, int i10) {
        tArr.getClass();
        if (i10 < 0 || i10 >= tArr.length) {
            return null;
        }
        return tArr[i10];
    }

    /* JADX INFO: renamed from: M */
    public static final int m97671M(byte[] bArr, byte b10) {
        bArr.getClass();
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (b10 == bArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: N */
    public static final int m97672N(char[] cArr, char c10) {
        cArr.getClass();
        int length = cArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (c10 == cArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: O */
    public static final int m97673O(int[] iArr, int i10) {
        iArr.getClass();
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: P */
    public static final int m97674P(long[] jArr, long j10) {
        jArr.getClass();
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (j10 == jArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Q */
    public static <T> int m97675Q(T[] tArr, T t10) {
        tArr.getClass();
        int i10 = 0;
        if (t10 == null) {
            int length = tArr.length;
            while (i10 < length) {
                if (tArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i10 < length2) {
            if (C15526s.m79938b(t10, tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: R */
    public static final int m97676R(short[] sArr, short s10) {
        sArr.getClass();
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (s10 == sArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: S */
    public static final <A extends Appendable> A m97677S(byte[] bArr, A a10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super Byte, ? extends CharSequence> interfaceC16567l) throws IOException {
        bArr.getClass();
        a10.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        a10.append(charSequence2);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                a10.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (interfaceC16567l != null) {
                a10.append(interfaceC16567l.invoke(Byte.valueOf(b10)));
            } else {
                a10.append(String.valueOf((int) b10));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            a10.append(charSequence4);
        }
        a10.append(charSequence3);
        return a10;
    }

    /* JADX INFO: renamed from: T */
    public static final <A extends Appendable> A m97678T(int[] iArr, A a10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super Integer, ? extends CharSequence> interfaceC16567l) throws IOException {
        iArr.getClass();
        a10.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        a10.append(charSequence2);
        int i11 = 0;
        for (int i12 : iArr) {
            i11++;
            if (i11 > 1) {
                a10.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (interfaceC16567l != null) {
                a10.append(interfaceC16567l.invoke(Integer.valueOf(i12)));
            } else {
                a10.append(String.valueOf(i12));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            a10.append(charSequence4);
        }
        a10.append(charSequence3);
        return a10;
    }

    /* JADX INFO: renamed from: U */
    public static final <T, A extends Appendable> A m97679U(T[] tArr, A a10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super T, ? extends CharSequence> interfaceC16567l) throws IOException {
        tArr.getClass();
        a10.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        a10.append(charSequence2);
        int i11 = 0;
        for (T t10 : tArr) {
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

    /* JADX INFO: renamed from: W */
    public static final String m97681W(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super Byte, ? extends CharSequence> interfaceC16567l) {
        bArr.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) m97677S(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, interfaceC16567l)).toString();
    }

    /* JADX INFO: renamed from: X */
    public static final String m97682X(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super Integer, ? extends CharSequence> interfaceC16567l) {
        iArr.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) m97678T(iArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, interfaceC16567l)).toString();
    }

    /* JADX INFO: renamed from: Y */
    public static final <T> String m97683Y(T[] tArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l<? super T, ? extends CharSequence> interfaceC16567l) {
        tArr.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        return ((StringBuilder) m97679U(tArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, interfaceC16567l)).toString();
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ String m97684Z(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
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
        return m97681W(bArr, charSequence, charSequence2, charSequence3, i10, charSequence5, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ String m97685a0(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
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
        return m97682X(iArr, charSequence, charSequence2, charSequence3, i10, charSequence5, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ String m97686b0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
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
        return m97683Y(objArr, charSequence, charSequence2, charSequence3, i10, charSequence5, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: c0 */
    public static List<Integer> m97687c0(int[] iArr) {
        iArr.getClass();
        if (iArr.length == 0) {
            return C20803r.m97725l();
        }
        List<Integer> listM97696l0 = m97696l0(iArr);
        C20810y.m97753N(listM97696l0);
        return listM97696l0;
    }

    /* JADX INFO: renamed from: d0 */
    public static char m97688d0(char[] cArr) {
        cArr.getClass();
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        C16412h0.m82600a("Array has more than one element.");
        return (char) 0;
    }

    /* JADX INFO: renamed from: e0 */
    public static <T> T m97689e0(T[] tArr) {
        tArr.getClass();
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public static byte[] m97690f0(byte[] bArr, C18910f c18910f) {
        bArr.getClass();
        c18910f.getClass();
        return c18910f.isEmpty() ? new byte[0] : C20792l.m97624k(bArr, c18910f.m91887r().intValue(), c18910f.m91886q().intValue() + 1);
    }

    /* JADX INFO: renamed from: g0 */
    public static final <T> T[] m97691g0(T[] tArr, Comparator<? super T> comparator) {
        tArr.getClass();
        comparator.getClass();
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        C20792l.m97635v(tArr2, comparator);
        return tArr2;
    }

    /* JADX INFO: renamed from: h0 */
    public static <T> List<T> m97692h0(T[] tArr, Comparator<? super T> comparator) {
        tArr.getClass();
        comparator.getClass();
        return C20792l.m97616c(m97691g0(tArr, comparator));
    }

    /* JADX INFO: renamed from: i0 */
    public static <T> List<T> m97693i0(T[] tArr, int i10) {
        tArr.getClass();
        if (i10 < 0) {
            C18254u0.m88793a("Requested element count ", i10, " is less than zero.");
            return null;
        }
        if (i10 == 0) {
            return C20803r.m97725l();
        }
        if (i10 >= tArr.length) {
            return m97695k0(tArr);
        }
        if (i10 == 1) {
            return C20802q.m97718e(tArr[0]);
        }
        ArrayList arrayList = new ArrayList(i10);
        int i11 = 0;
        for (T t10 : tArr) {
            arrayList.add(t10);
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j0 */
    public static final <T, C extends Collection<? super T>> C m97694j0(T[] tArr, C c10) {
        tArr.getClass();
        c10.getClass();
        for (T t10 : tArr) {
            c10.add(t10);
        }
        return c10;
    }

    /* JADX INFO: renamed from: k0 */
    public static <T> List<T> m97695k0(T[] tArr) {
        tArr.getClass();
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? m97697m0(tArr) : C20802q.m97718e(tArr[0]);
        }
        return C20803r.m97725l();
    }

    /* JADX INFO: renamed from: l0 */
    public static final List<Integer> m97696l0(int[] iArr) {
        iArr.getClass();
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m0 */
    public static <T> List<T> m97697m0(T[] tArr) {
        tArr.getClass();
        return new ArrayList(C20803r.m97722i(tArr, false, 1, null));
    }

    /* JADX INFO: renamed from: n0 */
    public static <T> Set<T> m97698n0(T[] tArr) {
        tArr.getClass();
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) m97694j0(tArr, new LinkedHashSet(C20793l0.m97638d(tArr.length))) : C20797n0.m97707c(tArr[0]);
        }
        return C20799o0.m97709d();
    }

    /* JADX INFO: renamed from: o0 */
    public static <T> Iterable<C20781f0<T>> m97699o0(final T[] tArr) {
        tArr.getClass();
        return new C20783g0(new InterfaceC16556a() { // from class: yn.m
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C20796n.m97700p0(tArr);
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    public static final Iterator m97700p0(Object[] objArr) {
        return C15493b.m79878a(objArr);
    }

    /* JADX INFO: renamed from: x */
    public static <T> Iterable<T> m97702x(T[] tArr) {
        tArr.getClass();
        return tArr.length == 0 ? C20803r.m97725l() : new a(tArr);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m97703y(byte[] bArr, byte b10) {
        bArr.getClass();
        return m97671M(bArr, b10) >= 0;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m97704z(char[] cArr, char c10) {
        cArr.getClass();
        return m97672N(cArr, c10) >= 0;
    }
}
