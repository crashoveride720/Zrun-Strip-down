package p583qj;

import android.app.Application;
import android.content.Context;
import com.therouter.inject.RouterInject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16571p;
import p000a.TheRouterServiceProvideInjecter;
import p662uj.C19088b;
import p683vj.C19531e;
import p683vj.C19538l;
import p739xn.C20221e0;
import p761yj.C20688a;
import p761yj.C20689b;
import p761yj.C20690c;
import p761yj.C20691d;
import p787zj.InterfaceC21255a;
import sj.C18498b;

/* JADX INFO: renamed from: qj.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C17709h {

    /* JADX INFO: renamed from: b */
    public static boolean f90430b;

    /* JADX INFO: renamed from: a */
    public static final C17709h f90429a = new C17709h();

    /* JADX INFO: renamed from: c */
    public static final LinkedList<InterfaceC21255a> f90431c = new LinkedList<>();

    /* JADX INFO: renamed from: d */
    public static final RouterInject f90432d = new RouterInject();

    /* JADX INFO: renamed from: e */
    public static InterfaceC16571p<? super String, ? super String, C20221e0> f90433e = a.f90435f;

    /* JADX INFO: renamed from: f */
    public static final C18498b f90434f = new C18498b();

    /* JADX INFO: renamed from: qj.h$a */
    public static final class a extends AbstractC15528u implements InterfaceC16571p<String, String, C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final a f90435f = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: b */
        public final void m86347b(String str, String str2) {
            str.getClass();
            str2.getClass();
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ C20221e0 invoke(String str, String str2) {
            m86347b(str, str2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86334a(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(C17711j.f90440a);
        }
        LinkedList<InterfaceC21255a> linkedList = f90431c;
        linkedList.addFirst(new C20689b());
        linkedList.addFirst(new C20690c());
        linkedList.addFirst(new C20691d());
        linkedList.addFirst(new C20688a());
    }

    /* JADX INFO: renamed from: b */
    public static void m86335b(String str) {
        str.getClass();
        f90434f.m89762h(str).mo89780i();
    }

    /* JADX INFO: renamed from: c */
    public static final C19531e m86336c(String str) {
        return new C19531e(str);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> T m86337d(Class<T> cls, Object... objArr) {
        cls.getClass();
        objArr.getClass();
        return (T) f90432d.m63924d(cls, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC16571p<String, String, C20221e0> m86338f() {
        return f90433e;
    }

    /* JADX INFO: renamed from: g */
    public static final LinkedList<InterfaceC21255a> m86339g() {
        return f90431c;
    }

    /* JADX INFO: renamed from: h */
    public static final RouterInject m86340h() {
        return f90432d;
    }

    /* JADX INFO: renamed from: i */
    public static final void m86341i(Context context) {
        m86342j(context, true);
    }

    /* JADX INFO: renamed from: j */
    public static final void m86342j(final Context context, boolean z10) {
        if (C17710i.f90436a) {
            return;
        }
        C17710i.m86351d("init", "TheRouter init start!", null, 4, null);
        f90434f.m89757c(context);
        if (z10) {
            f90432d.m63922b(context);
        } else {
            f90432d.m63926f(context);
        }
        C19538l.m93769f(context);
        C17712k.m86364f(new Runnable() { // from class: qj.f
            @Override // java.lang.Runnable
            public final void run() {
                C17709h.m86334a(context);
            }
        });
        C17710i.m86351d("init", "TheRouter init finish!", null, 4, null);
        C17710i.f90436a = true;
    }

    /* JADX INFO: renamed from: k */
    public static final void m86343k(Object obj) throws IllegalAccessException, InvocationTargetException {
        TheRouterServiceProvideInjecter.m5b(obj);
        if (TheRouterServiceProvideInjecter.asm || obj == null) {
            return;
        }
        for (Map.Entry<Class<?>, Method> entry : C19088b.m92514b().entrySet()) {
            if (entry.getKey().isInstance(obj)) {
                entry.getValue().invoke(null, obj);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m86344l() {
        return f90430b;
    }

    /* JADX INFO: renamed from: m */
    public static final void m86345m(final String str) {
        str.getClass();
        C18498b c18498b = f90434f;
        if (c18498b.m89761g()) {
            c18498b.m89762h(str).mo89780i();
        } else {
            c18498b.m89756b(new Runnable() { // from class: qj.g
                @Override // java.lang.Runnable
                public final void run() {
                    C17709h.m86335b(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public final C18498b m86346e() {
        return f90434f;
    }
}
