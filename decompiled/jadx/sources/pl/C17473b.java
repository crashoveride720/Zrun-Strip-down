package pl;

import java.lang.reflect.Constructor;
import kotlin.jvm.internal.C15509j;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p467lq.C15836a;
import p610rk.C18158g;
import p610rk.InterfaceC18153b;
import p610rk.InterfaceC18157f;

/* JADX INFO: renamed from: pl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C17473b implements InterfaceC18153b {

    /* JADX INFO: renamed from: c */
    public static final a f89092c = new a(null);

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC18153b f89093a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f89094b;

    /* JADX INFO: renamed from: a */
    public final InterfaceC18153b m85426a() {
        InterfaceC18153b interfaceC18153b;
        String str;
        InterfaceC18153b interfaceC18153b2;
        if (this.f89093a != null) {
            return this.f89093a;
        }
        if (this.f89094b) {
            return null;
        }
        synchronized (this) {
            if (this.f89093a != null) {
                return this.f89093a;
            }
            this.f89094b = true;
            try {
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                ClassLoader classLoader = C17473b.class.getClassLoader();
                ClassLoader classLoader2 = contextClassLoader == null ? classLoader : contextClassLoader;
                C15836a.a aVar = C15836a.f84054a;
                try {
                    try {
                        str = "BaiduLocationProvider 类不存在: ";
                        try {
                            aVar.m80962q("StubLocationProvider").mo80953a("尝试加载 BaiduLocationProvider...", new Object[0]);
                            aVar.m80962q("StubLocationProvider").mo80953a("ContextClassLoader: " + contextClassLoader, new Object[0]);
                            aVar.m80962q("StubLocationProvider").mo80953a("FallbackClassLoader: " + classLoader, new Object[0]);
                            aVar.m80962q("StubLocationProvider").mo80953a("Using ClassLoader: " + classLoader2, new Object[0]);
                            Class<?> cls = Class.forName("com.zijun.baidu.location.BaiduLocationProvider", true, classLoader2);
                            aVar.m80962q("StubLocationProvider").mo80953a("Class loaded: ".concat(cls.getName()), new Object[0]);
                            interfaceC18153b = null;
                            try {
                                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
                                aVar.m80962q("StubLocationProvider").mo80953a("Constructor obtained", new Object[0]);
                                interfaceC18153b = null;
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                InterfaceC18153b interfaceC18153b3 = (InterfaceC18153b) objNewInstance;
                                this.f89093a = interfaceC18153b3;
                                aVar.m80962q("StubLocationProvider").mo80953a("成功加载 BaiduLocationProvider", new Object[0]);
                                interfaceC18153b2 = interfaceC18153b3;
                            } catch (ClassNotFoundException e10) {
                                e = e10;
                                C15836a.a aVar2 = C15836a.f84054a;
                                aVar2.m80962q("StubLocationProvider").mo80954b(str + e.getMessage(), new Object[0]);
                                aVar2.m80962q("StubLocationProvider").mo80954b("这可能意味着 baidu 模块未被正确打包到 APK 中", new Object[0]);
                                interfaceC18153b2 = interfaceC18153b;
                            } catch (NoClassDefFoundError e11) {
                                e = e11;
                                C15836a.a aVar3 = C15836a.f84054a;
                                aVar3.m80962q("StubLocationProvider").mo80954b("BaiduLocationProvider 类定义未找到: " + e.getMessage(), new Object[0]);
                                aVar3.m80962q("StubLocationProvider").mo80954b("这可能是由于 baidu 模块的依赖类未找到", new Object[0]);
                                interfaceC18153b2 = interfaceC18153b;
                            } catch (Error e12) {
                                e = e12;
                                C15836a.f84054a.m80962q("StubLocationProvider").mo80954b("加载 BaiduLocationProvider 发生严重错误: " + e.getClass().getSimpleName() + " - " + e.getMessage(), new Object[0]);
                                interfaceC18153b2 = interfaceC18153b;
                            } catch (Exception e13) {
                                e = e13;
                                C15836a.f84054a.m80962q("StubLocationProvider").mo80955c(e, "加载 BaiduLocationProvider 失败: ".concat(e.getClass().getSimpleName()), new Object[0]);
                                interfaceC18153b2 = interfaceC18153b;
                            }
                        } catch (ClassNotFoundException e14) {
                            e = e14;
                            interfaceC18153b = null;
                            C15836a.a aVar4 = C15836a.f84054a;
                            aVar4.m80962q("StubLocationProvider").mo80954b(str + e.getMessage(), new Object[0]);
                            aVar4.m80962q("StubLocationProvider").mo80954b("这可能意味着 baidu 模块未被正确打包到 APK 中", new Object[0]);
                            interfaceC18153b2 = interfaceC18153b;
                            return interfaceC18153b2;
                        }
                    } catch (ClassNotFoundException e15) {
                        e = e15;
                        str = "BaiduLocationProvider 类不存在: ";
                    }
                } catch (Error e16) {
                    e = e16;
                    interfaceC18153b = null;
                } catch (Exception e17) {
                    e = e17;
                    interfaceC18153b = null;
                } catch (NoClassDefFoundError e18) {
                    e = e18;
                    interfaceC18153b = null;
                }
            } catch (ClassNotFoundException e19) {
                e = e19;
                str = "BaiduLocationProvider 类不存在: ";
                interfaceC18153b = null;
            } catch (Error e20) {
                e = e20;
                interfaceC18153b = null;
            } catch (Exception e21) {
                e = e21;
                interfaceC18153b = null;
            } catch (NoClassDefFoundError e22) {
                e = e22;
                interfaceC18153b = null;
            }
            return interfaceC18153b2;
        }
    }

    @Override // p610rk.InterfaceC18153b
    public boolean isAvailable() {
        InterfaceC18153b interfaceC18153bM85426a = m85426a();
        boolean zIsAvailable = interfaceC18153bM85426a != null ? interfaceC18153bM85426a.isAvailable() : false;
        C15836a.f84054a.m80962q("StubLocationProvider").mo80953a("HAS_BAIDU=true，delegate=" + interfaceC18153bM85426a + ", available=" + zIsAvailable, new Object[0]);
        return zIsAvailable;
    }

    @Override // p610rk.InterfaceC18153b
    public void requestLocation(InterfaceC18157f interfaceC18157f) {
        interfaceC18157f.getClass();
        InterfaceC18153b interfaceC18153bM85426a = m85426a();
        if (interfaceC18153bM85426a != null) {
            C15836a.f84054a.m80962q("StubLocationProvider").mo80953a("委托给百度定位实现: ".concat(interfaceC18153bM85426a.getClass().getSimpleName()), new Object[0]);
            interfaceC18153bM85426a.requestLocation(interfaceC18157f);
        } else {
            C15836a.f84054a.m80962q("StubLocationProvider").mo80954b("百度定位模块未正确加载", new Object[0]);
            interfaceC18157f.mo67323a(new C18158g(false, 0.0d, 0.0d, 0.0d, null, null, 0, "百度定位模块未正确加载", WebSocketProtocol.PAYLOAD_SHORT, null));
        }
    }

    /* JADX INFO: renamed from: pl.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
