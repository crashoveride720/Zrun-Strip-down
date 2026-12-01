package p314eo;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: eo.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13438i {

    /* JADX INFO: renamed from: a */
    public static final C13438i f75344a = new C13438i();

    /* JADX INFO: renamed from: b */
    public static final a f75345b = new a(null, null, null);

    /* JADX INFO: renamed from: c */
    public static a f75346c;

    /* JADX INFO: renamed from: eo.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f75347a;

        /* JADX INFO: renamed from: b */
        public final Method f75348b;

        /* JADX INFO: renamed from: c */
        public final Method f75349c;

        public a(Method method, Method method2, Method method3) {
            this.f75347a = method;
            this.f75348b = method2;
            this.f75349c = method3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m71972a(AbstractC13430a abstractC13430a) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), abstractC13430a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), abstractC13430a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f75346c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f75345b;
            f75346c = aVar2;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m71973b(AbstractC13430a abstractC13430a) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        abstractC13430a.getClass();
        a aVarM71972a = f75346c;
        if (aVarM71972a == null) {
            aVarM71972a = m71972a(abstractC13430a);
        }
        if (aVarM71972a != f75345b && (method = aVarM71972a.f75347a) != null && (objInvoke = method.invoke(abstractC13430a.getClass(), null)) != null && (method2 = aVarM71972a.f75348b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarM71972a.f75349c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
