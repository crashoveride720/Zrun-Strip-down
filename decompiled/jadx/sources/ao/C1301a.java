package ao;

import java.util.Comparator;
import no.InterfaceC16567l;
import p490n6.C16412h0;

/* JADX INFO: renamed from: ao.a */
/* JADX INFO: loaded from: classes5.dex */
public class C1301a {
    /* JADX INFO: renamed from: a */
    public static <T extends Comparable<?>> int m6936a(T t10, T t11) {
        if (t10 == t11) {
            return 0;
        }
        if (t10 == null) {
            return -1;
        }
        if (t11 == null) {
            return 1;
        }
        return t10.compareTo(t11);
    }

    /* JADX INFO: renamed from: b */
    public static <T> int m6937b(T t10, T t11, InterfaceC16567l<? super T, ? extends Comparable<?>>... interfaceC16567lArr) {
        interfaceC16567lArr.getClass();
        if (interfaceC16567lArr.length > 0) {
            return m6938c(t10, t11, interfaceC16567lArr);
        }
        C16412h0.m82600a("Failed requirement.");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> int m6938c(T t10, T t11, InterfaceC16567l<? super T, ? extends Comparable<?>>[] interfaceC16567lArr) {
        for (InterfaceC16567l<? super T, ? extends Comparable<?>> interfaceC16567l : interfaceC16567lArr) {
            int iM6936a = m6936a(interfaceC16567l.invoke(t10), interfaceC16567l.invoke(t11));
            if (iM6936a != 0) {
                return iM6936a;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static <T extends Comparable<? super T>> Comparator<T> m6939d() {
        C1302b c1302b = C1302b.f6139a;
        c1302b.getClass();
        return c1302b;
    }
}
