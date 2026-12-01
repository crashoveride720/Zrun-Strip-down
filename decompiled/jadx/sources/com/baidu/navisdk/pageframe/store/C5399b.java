package com.baidu.navisdk.pageframe.store;

import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.pageframe.store.data.AbstractC5402a;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pageframe.store.p134i.InterfaceC5405a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pageframe.store.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5399b implements InterfaceC5405a<AbstractC5402a>, InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, AbstractC5402a> f26385a = new HashMap<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public <T extends AbstractC5402a> T m25958a(String str, Class<T> cls, boolean z10) {
        T t10;
        str.getClass();
        cls.getClass();
        m25959b(cls);
        T t11 = (T) this.f26385a.get(str);
        if (t11 != null && cls.isInstance(t11)) {
            return t11;
        }
        synchronized (this.f26385a) {
            t10 = (T) this.f26385a.get(str);
            if (t10 == null && z10) {
                try {
                    T tNewInstance = cls.newInstance();
                    try {
                        HashMap<String, AbstractC5402a> map = this.f26385a;
                        tNewInstance.getClass();
                        map.put(str, tNewInstance);
                        t10 = tNewInstance;
                    } catch (Exception e10) {
                        e = e10;
                        t10 = tNewInstance;
                        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                        if (enumC7268i.m38120d()) {
                            e.printStackTrace();
                            enumC7268i.m38108a("get: " + str, e);
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public final void m25959b(Class<?> cls) {
        cls.getClass();
        if (C5403b.class.isAssignableFrom(cls)) {
            return;
        }
        C5401d.m25960a(cls.getCanonicalName(), " must RGOriginalBaseVM subclass");
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        synchronized (this.f26385a) {
            this.f26385a.clear();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pageframe.store.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.p134i.InterfaceC5405a
    /* JADX INFO: renamed from: a */
    public <T extends AbstractC5402a> T mo25952a(Class<T> cls) {
        cls.getClass();
        return (T) m25957a("RGBaseVMStore.DefaultKeyPre:" + cls.getCanonicalName(), cls);
    }

    /* JADX INFO: renamed from: a */
    public <T extends AbstractC5402a> T m25957a(String str, Class<T> cls) {
        str.getClass();
        cls.getClass();
        T t10 = (T) m25958a(str, cls, true);
        t10.getClass();
        return t10;
    }
}
