package kotlin.jvm.internal;

import java.util.Collections;
import kotlin.reflect.C15548n;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15540f;
import kotlin.reflect.InterfaceC15541g;
import kotlin.reflect.InterfaceC15542h;
import kotlin.reflect.InterfaceC15543i;
import kotlin.reflect.InterfaceC15544j;
import kotlin.reflect.InterfaceC15546l;

/* JADX INFO: renamed from: kotlin.jvm.internal.k0 */
/* JADX INFO: loaded from: classes5.dex */
public class C15512k0 {

    /* JADX INFO: renamed from: a */
    public static final C15514l0 f83337a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15538d[] f83338b;

    static {
        C15514l0 c15514l0 = null;
        try {
            c15514l0 = (C15514l0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c15514l0 == null) {
            c15514l0 = new C15514l0();
        }
        f83337a = c15514l0;
        f83338b = new InterfaceC15538d[0];
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15541g m79892a(C15519o c15519o) {
        return f83337a.m79903a(c15519o);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC15538d m79893b(Class cls) {
        return f83337a.m79904b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15540f m79894c(Class cls) {
        return f83337a.m79905c(cls, "");
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC15542h m79895d(AbstractC15531x abstractC15531x) {
        return f83337a.m79906d(abstractC15531x);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC15546l m79896e(Class cls) {
        return f83337a.m79911i(m79893b(cls), Collections.EMPTY_LIST, true);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC15543i m79897f(AbstractC15494b0 abstractC15494b0) {
        return f83337a.m79907e(abstractC15494b0);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC15544j m79898g(AbstractC15498d0 abstractC15498d0) {
        return f83337a.m79908f(abstractC15498d0);
    }

    /* JADX INFO: renamed from: h */
    public static String m79899h(InterfaceC15517n interfaceC15517n) {
        return f83337a.m79909g(interfaceC15517n);
    }

    /* JADX INFO: renamed from: i */
    public static String m79900i(AbstractC15528u abstractC15528u) {
        return f83337a.m79910h(abstractC15528u);
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC15546l m79901j(Class cls) {
        return f83337a.m79911i(m79893b(cls), Collections.EMPTY_LIST, false);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC15546l m79902k(Class cls, C15548n c15548n) {
        return f83337a.m79911i(m79893b(cls), Collections.singletonList(c15548n), false);
    }
}
