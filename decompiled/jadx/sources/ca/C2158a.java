package ca;

import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.C15526s;
import ma.C15935b;
import ma.C15939f;
import ma.C15940g;
import ma.EnumC15937d;
import no.InterfaceC16567l;
import okhttp3.Call;
import p739xn.C20220e;
import p739xn.C20221e0;
import p765yn.C20796n;

/* JADX INFO: renamed from: ca.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C2158a {

    /* JADX INFO: renamed from: a */
    public static final C2158a f9800a = new C2158a();

    /* JADX INFO: renamed from: a */
    public static final boolean m9158a(Object obj) {
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        Iterator<WeakReference<Call>> it = C2159b.f9801a.m9172i().iterator();
        it.getClass();
        while (it.hasNext()) {
            Call call = it.next().get();
            if (call == null) {
                it.remove();
            } else if (C15526s.m79938b(obj, C15939f.m81434h(call.request()))) {
                call.cancel();
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m9159b(Object obj) {
        String str;
        String strM95599b;
        obj.getClass();
        C2159b c2159b = C2159b.f9801a;
        if (c2159b.m9166c()) {
            if (obj instanceof Throwable) {
                strM95599b = C20220e.m95599b((Throwable) obj);
            } else {
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                stackTrace.getClass();
                StackTraceElement stackTraceElement = (StackTraceElement) C20796n.m97670L(stackTrace, 1);
                if (stackTraceElement != null) {
                    str = " (" + stackTraceElement.getFileName() + ':' + stackTraceElement.getLineNumber() + ')';
                } else {
                    str = "";
                }
                strM95599b = obj + str;
            }
            Log.d(c2159b.m9173j(), strM95599b);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C15940g m9160c(String str, Object obj, InterfaceC16567l<? super C15940g, C20221e0> interfaceC16567l) {
        str.getClass();
        C15940g c15940g = new C15940g();
        c15940g.m81405u(str);
        c15940g.mo81404t(EnumC15937d.GET);
        c15940g.m81406v(obj);
        if (interfaceC16567l != null) {
            interfaceC16567l.invoke(c15940g);
        }
        return c15940g;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C15940g m9161d(String str, Object obj, InterfaceC16567l interfaceC16567l, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            interfaceC16567l = null;
        }
        return m9160c(str, obj, interfaceC16567l);
    }

    /* JADX INFO: renamed from: e */
    public static final C15935b m9162e(String str, Object obj, InterfaceC16567l<? super C15935b, C20221e0> interfaceC16567l) {
        str.getClass();
        C15935b c15935b = new C15935b();
        c15935b.m81405u(str);
        c15935b.mo81404t(EnumC15937d.POST);
        c15935b.m81406v(obj);
        if (interfaceC16567l != null) {
            interfaceC16567l.invoke(c15935b);
        }
        return c15935b;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ C15935b m9163f(String str, Object obj, InterfaceC16567l interfaceC16567l, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            interfaceC16567l = null;
        }
        return m9162e(str, obj, interfaceC16567l);
    }
}
