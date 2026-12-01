package com.artillery.wechat;

import iq.C14699c;
import iq.InterfaceC14698b;
import java.lang.reflect.Type;
import okhttp3.Call;
import okhttp3.Response;
import p792zp.InterfaceC21380a;

/* JADX INFO: renamed from: com.artillery.wechat.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2743a implements InterfaceC21380a {
    /* JADX INFO: renamed from: a */
    public final Object m11766a(Type type) {
        type.getClass();
        InterfaceC14698b interfaceC14698bM76350b = C14699c.m76350b(type);
        interfaceC14698bM76350b.getClass();
        return m11764a(interfaceC14698bM76350b);
    }

    /* JADX INFO: renamed from: b */
    public final String m11768b() {
        return (String) m11765a(String.class);
    }

    @Override // p792zp.InterfaceC21380a
    public abstract /* synthetic */ Call newCall();

    public abstract /* synthetic */ InterfaceC21380a tag(Class cls, Object obj);

    /* JADX INFO: renamed from: a */
    public final Object m11764a(InterfaceC14698b interfaceC14698b) {
        interfaceC14698b.getClass();
        return interfaceC14698b.mo76348a(m11767a());
    }

    /* JADX INFO: renamed from: a */
    public final Response m11767a() {
        return newCall().execute();
    }

    /* JADX INFO: renamed from: a */
    public final Object m11765a(Class cls) {
        cls.getClass();
        return m11766a((Type) cls);
    }
}
