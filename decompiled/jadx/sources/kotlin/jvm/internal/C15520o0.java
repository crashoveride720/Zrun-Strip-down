package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import no.InterfaceC16556a;
import no.InterfaceC16557b;
import no.InterfaceC16558c;
import no.InterfaceC16559d;
import no.InterfaceC16560e;
import no.InterfaceC16561f;
import no.InterfaceC16562g;
import no.InterfaceC16563h;
import no.InterfaceC16564i;
import no.InterfaceC16565j;
import no.InterfaceC16566k;
import no.InterfaceC16567l;
import no.InterfaceC16568m;
import no.InterfaceC16569n;
import no.InterfaceC16570o;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import no.InterfaceC16573r;
import no.InterfaceC16574s;
import no.InterfaceC16575t;
import no.InterfaceC16576u;
import no.InterfaceC16577v;
import no.InterfaceC16578w;
import p527oo.InterfaceC16999a;
import p527oo.InterfaceC17000b;
import p527oo.InterfaceC17001c;
import p527oo.InterfaceC17002d;
import p527oo.InterfaceC17003e;
import p739xn.InterfaceC20222f;

/* JADX INFO: renamed from: kotlin.jvm.internal.o0 */
/* JADX INFO: loaded from: classes5.dex */
public class C15520o0 {
    /* JADX INFO: renamed from: a */
    public static Collection m79912a(Object obj) {
        if ((obj instanceof InterfaceC16999a) && !(obj instanceof InterfaceC17000b)) {
            m79926o(obj, "kotlin.collections.MutableCollection");
        }
        return m79917f(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Iterable m79913b(Object obj) {
        if ((obj instanceof InterfaceC16999a) && !(obj instanceof InterfaceC17001c)) {
            m79926o(obj, "kotlin.collections.MutableIterable");
        }
        return m79918g(obj);
    }

    /* JADX INFO: renamed from: c */
    public static List m79914c(Object obj) {
        if ((obj instanceof InterfaceC16999a) && !(obj instanceof InterfaceC17002d)) {
            m79926o(obj, "kotlin.collections.MutableList");
        }
        return m79919h(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Map m79915d(Object obj) {
        if ((obj instanceof InterfaceC16999a) && !(obj instanceof InterfaceC17003e)) {
            m79926o(obj, "kotlin.collections.MutableMap");
        }
        return m79920i(obj);
    }

    /* JADX INFO: renamed from: e */
    public static Object m79916e(Object obj, int i10) {
        if (obj != null && !m79922k(obj, i10)) {
            m79926o(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Collection m79917f(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw m79925n(e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Iterable m79918g(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw m79925n(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static List m79919h(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw m79925n(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Map m79920i(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw m79925n(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m79921j(Object obj) {
        if (obj instanceof InterfaceC15517n) {
            return ((InterfaceC15517n) obj).getArity();
        }
        if (obj instanceof InterfaceC16556a) {
            return 0;
        }
        if (obj instanceof InterfaceC16567l) {
            return 1;
        }
        if (obj instanceof InterfaceC16571p) {
            return 2;
        }
        if (obj instanceof InterfaceC16572q) {
            return 3;
        }
        if (obj instanceof InterfaceC16573r) {
            return 4;
        }
        if (obj instanceof InterfaceC16574s) {
            return 5;
        }
        if (obj instanceof InterfaceC16575t) {
            return 6;
        }
        if (obj instanceof InterfaceC16576u) {
            return 7;
        }
        if (obj instanceof InterfaceC16577v) {
            return 8;
        }
        if (obj instanceof InterfaceC16578w) {
            return 9;
        }
        if (obj instanceof InterfaceC16557b) {
            return 10;
        }
        if (obj instanceof InterfaceC16558c) {
            return 11;
        }
        if (obj instanceof InterfaceC16559d) {
            return 12;
        }
        if (obj instanceof InterfaceC16560e) {
            return 13;
        }
        if (obj instanceof InterfaceC16561f) {
            return 14;
        }
        if (obj instanceof InterfaceC16562g) {
            return 15;
        }
        if (obj instanceof InterfaceC16563h) {
            return 16;
        }
        if (obj instanceof InterfaceC16564i) {
            return 17;
        }
        if (obj instanceof InterfaceC16565j) {
            return 18;
        }
        if (obj instanceof InterfaceC16566k) {
            return 19;
        }
        if (obj instanceof InterfaceC16568m) {
            return 20;
        }
        if (obj instanceof InterfaceC16569n) {
            return 21;
        }
        return obj instanceof InterfaceC16570o ? 22 : -1;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m79922k(Object obj, int i10) {
        return (obj instanceof InterfaceC20222f) && m79921j(obj) == i10;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m79923l(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof InterfaceC16999a) || (obj instanceof InterfaceC17002d);
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static <T extends Throwable> T m79924m(T t10) {
        return (T) C15526s.m79943g(t10, C15520o0.class.getName());
    }

    /* JADX INFO: renamed from: n */
    public static ClassCastException m79925n(ClassCastException classCastException) {
        throw ((ClassCastException) m79924m(classCastException));
    }

    /* JADX INFO: renamed from: o */
    public static void m79926o(Object obj, String str) {
        m79927p((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* JADX INFO: renamed from: p */
    public static void m79927p(String str) {
        throw m79925n(new ClassCastException(str));
    }
}
