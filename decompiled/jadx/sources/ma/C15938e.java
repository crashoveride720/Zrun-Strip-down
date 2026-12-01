package ma;

import ga.InterfaceC13928a;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.reflect.InterfaceC15546l;
import okhttp3.OkHttpUtils;
import okhttp3.Request;
import p391ia.AbstractC14578c;
import pa.C17439h;
import pa.C17441j;
import pa.C17442k;

/* JADX INFO: renamed from: ma.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C15938e {
    /* JADX INFO: renamed from: a */
    public static final ConcurrentLinkedQueue<AbstractC14578c> m81422a(Request.Builder builder) {
        builder.getClass();
        Object obj = m81426e(builder).get(C17439h.class);
        if (!(obj instanceof C17439h)) {
            obj = null;
        }
        C17439h c17439h = (C17439h) obj;
        if (c17439h != null) {
            return c17439h;
        }
        C17439h c17439h2 = new C17439h();
        builder.tag(C17439h.class, c17439h2);
        return c17439h2;
    }

    /* JADX INFO: renamed from: b */
    public static final Request.Builder m81423b(Request.Builder builder, InterfaceC13928a interfaceC13928a) {
        builder.getClass();
        interfaceC13928a.getClass();
        builder.tag(InterfaceC13928a.class, interfaceC13928a);
        return builder;
    }

    /* JADX INFO: renamed from: c */
    public static final void m81424c(Request.Builder builder, Object obj) {
        builder.getClass();
        Object objM85295b = obj != null ? C17441j.m85295b(obj) : null;
        builder.tag(C17441j.class, objM85295b != null ? C17441j.m85294a(objM85295b) : null);
    }

    /* JADX INFO: renamed from: d */
    public static final void m81425d(Request.Builder builder, InterfaceC15546l interfaceC15546l) {
        builder.getClass();
        InterfaceC15546l interfaceC15546lM85301b = interfaceC15546l != null ? C17442k.m85301b(interfaceC15546l) : null;
        builder.tag(C17442k.class, interfaceC15546lM85301b != null ? C17442k.m85300a(interfaceC15546lM85301b) : null);
    }

    /* JADX INFO: renamed from: e */
    public static final Map<Class<?>, Object> m81426e(Request.Builder builder) {
        builder.getClass();
        Map<Class<?>, Object> mapTags = OkHttpUtils.tags(builder);
        mapTags.getClass();
        return mapTags;
    }
}
