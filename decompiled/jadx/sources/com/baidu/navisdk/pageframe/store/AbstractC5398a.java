package com.baidu.navisdk.pageframe.store;

import com.baidu.navisdk.pageframe.store.data.C5404c;
import com.baidu.navisdk.pageframe.store.p134i.InterfaceC5406b;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pageframe.store.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5398a<C extends C7246a> implements InterfaceC5406b<C> {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, C5404c<C>> f26383a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private C f26384b;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public <T extends C5404c<C>> T m25954a(String str, Class<T> cls, boolean z10) {
        C5404c<C> c5404c;
        str.getClass();
        cls.getClass();
        mo25956b(cls);
        C5404c<C> c5404c2 = this.f26383a.get(str);
        if (c5404c2 != null && cls.isInstance(c5404c2)) {
            return c5404c2;
        }
        synchronized (this.f26383a) {
            try {
                c5404c = this.f26383a.get(str);
                if (c5404c == null && z10) {
                    try {
                        T tNewInstance = cls.newInstance();
                        if (tNewInstance != null) {
                            try {
                                tNewInstance.mo25965a(this.f26384b);
                            } catch (Exception e10) {
                                e = e10;
                                c5404c = tNewInstance;
                                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                                if (enumC7268i.m38120d()) {
                                    e.printStackTrace();
                                    enumC7268i.m38108a("get: " + str, e);
                                }
                            }
                        }
                        HashMap<String, C5404c<C>> map = this.f26383a;
                        tNewInstance.getClass();
                        map.put(str, (C5404c<C>) tNewInstance);
                        tNewInstance.mo25966b();
                        c5404c = tNewInstance;
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c5404c;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo25956b(Class<?> cls);

    /* JADX INFO: renamed from: com.baidu.navisdk.pageframe.store.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.p134i.InterfaceC5405a
    /* JADX INFO: renamed from: a */
    public <T extends C5404c<C>> T mo25952a(Class<T> cls) {
        cls.getClass();
        return (T) m25953a("RGBaseVMStore.DefaultKeyPre:" + cls.getCanonicalName(), cls);
    }

    /* JADX INFO: renamed from: a */
    public <T extends C5404c<C>> T m25953a(String str, Class<T> cls) {
        str.getClass();
        cls.getClass();
        T t10 = (T) m25954a(str, cls, true);
        t10.getClass();
        return t10;
    }

    @Override // com.baidu.navisdk.pageframe.store.p134i.InterfaceC5406b
    /* JADX INFO: renamed from: a */
    public void mo25955a(C c10) {
        this.f26384b = c10;
    }
}
