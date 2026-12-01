package com.google.android.gms.internal.consent_sdk;

import com.baidu.p057b.C3582i;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.jh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9935jh {

    /* JADX INFO: renamed from: c */
    public static final C9935jh f61873c = new C9935jh();

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f61875b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final InterfaceC10035oh f61874a = new C10134tg();

    /* JADX INFO: renamed from: a */
    public static C9935jh m59134a() {
        return f61873c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC10015nh m59135b(Class cls) {
        Charset charset = C9833eg.f61743a;
        if (cls == null) {
            C3582i.m15514a("messageType");
            return null;
        }
        ConcurrentMap concurrentMap = this.f61875b;
        InterfaceC10015nh interfaceC10015nhMo59230a = (InterfaceC10015nh) concurrentMap.get(cls);
        if (interfaceC10015nhMo59230a == null) {
            interfaceC10015nhMo59230a = this.f61874a.mo59230a(cls);
            InterfaceC10015nh interfaceC10015nh = (InterfaceC10015nh) concurrentMap.putIfAbsent(cls, interfaceC10015nhMo59230a);
            if (interfaceC10015nh != null) {
                return interfaceC10015nh;
            }
        }
        return interfaceC10015nhMo59230a;
    }
}
