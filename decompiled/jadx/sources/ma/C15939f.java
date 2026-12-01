package ma;

import ca.C2159b;
import ga.InterfaceC13928a;
import kotlin.reflect.InterfaceC15546l;
import okhttp3.Request;
import pa.C17434c;
import pa.C17435d;
import pa.C17436e;
import pa.C17437f;
import pa.C17438g;
import pa.C17440i;
import pa.C17441j;
import pa.C17442k;

/* JADX INFO: renamed from: ma.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C15939f {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC13928a m81427a(Request request) {
        request.getClass();
        InterfaceC13928a interfaceC13928a = (InterfaceC13928a) request.tag(InterfaceC13928a.class);
        return interfaceC13928a == null ? C2159b.f9801a.m9165b() : interfaceC13928a;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m81428b(Request request) {
        request.getClass();
        C17434c c17434c = (C17434c) request.tag(C17434c.class);
        return c17434c != null && c17434c.m85263d();
    }

    /* JADX INFO: renamed from: c */
    public static final String m81429c(Request request) {
        request.getClass();
        C17435d c17435d = (C17435d) request.tag(C17435d.class);
        String strM85270g = c17435d != null ? c17435d.m85270g() : null;
        if (strM85270g != null) {
            return strM85270g;
        }
        String absolutePath = C2159b.f9801a.m9164a().getFilesDir().getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    /* JADX INFO: renamed from: d */
    public static final String m81430d(Request request) {
        request.getClass();
        C17437f c17437f = (C17437f) request.tag(C17437f.class);
        String strM85280f = c17437f != null ? c17437f.m85280f() : null;
        if (strM85280f == null) {
            return null;
        }
        return strM85280f;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m81431e(Request request) {
        request.getClass();
        C17438g c17438g = (C17438g) request.tag(C17438g.class);
        return c17438g != null && c17438g.m85284d();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m81432f(Request request) {
        request.getClass();
        C17436e c17436e = (C17436e) request.tag(C17436e.class);
        return c17436e != null && c17436e.m85274d();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m81433g(Request request) {
        request.getClass();
        C17440i c17440i = (C17440i) request.tag(C17440i.class);
        return c17440i != null && c17440i.m85293f();
    }

    /* JADX INFO: renamed from: h */
    public static final Object m81434h(Request request) {
        request.getClass();
        C17441j c17441j = (C17441j) request.tag(C17441j.class);
        Object objM85299f = c17441j != null ? c17441j.m85299f() : null;
        if (objM85299f == null) {
            return null;
        }
        return objM85299f;
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC15546l m81435i(Request request) {
        request.getClass();
        C17442k c17442k = (C17442k) request.tag(C17442k.class);
        InterfaceC15546l interfaceC15546lM85305f = c17442k != null ? c17442k.m85305f() : null;
        if (interfaceC15546lM85305f == null) {
            return null;
        }
        return interfaceC15546lM85305f;
    }
}
