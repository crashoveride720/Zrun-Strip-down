package pl;

import p467lq.C15836a;
import p610rk.InterfaceC18154c;
import p610rk.InterfaceC18155d;

/* JADX INFO: renamed from: pl.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C17472a {

    /* JADX INFO: renamed from: a */
    public static final C17472a f89091a = new C17472a();

    /* JADX INFO: renamed from: a */
    public final InterfaceC18154c m85424a() {
        InterfaceC18154c interfaceC18154c = null;
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                contextClassLoader = C17472a.class.getClassLoader();
            }
            Object objNewInstance = Class.forName("com.zijun.baidu.location.BaiduSportLocationSource", true, contextClassLoader).getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.zijun.navigation.api.ISportLocationSource");
            }
            interfaceC18154c = (InterfaceC18154c) objNewInstance;
            if (interfaceC18154c != null) {
                C15836a.f84054a.m80962q("SportLocationCompat").mo80953a("使用百度运动定位源", new Object[0]);
                return interfaceC18154c;
            }
            C15836a.f84054a.m80962q("SportLocationCompat").mo80959n("百度定位源加载失败，降级系统定位", new Object[0]);
            return new C17475d();
        } catch (Throwable th2) {
            C15836a.f84054a.m80962q("SportLocationCompat").mo80955c(th2, "加载 com.zijun.baidu.location.BaiduSportLocationSource 失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC18155d m85425b() {
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                contextClassLoader = C17472a.class.getClassLoader();
            }
            Object objNewInstance = Class.forName("nk.c", true, contextClassLoader).getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance != null) {
                return (InterfaceC18155d) objNewInstance;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.zijun.navigation.api.ISportMapController");
        } catch (Throwable th2) {
            C15836a.f84054a.m80962q("SportLocationCompat").mo80955c(th2, "加载 com.zijun.baidu.ui.sport.BaiduSportMapController 失败", new Object[0]);
            return null;
        }
    }
}
