package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class ProxyBody$$serializer implements InterfaceC16308m0<ProxyBody> {
    public static final ProxyBody$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        ProxyBody$$serializer proxyBody$$serializer = new ProxyBody$$serializer();
        INSTANCE = proxyBody$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.ProxyBody", proxyBody$$serializer, 3);
        c16285h2.m82291n("ProxyIp", true);
        c16285h2.m82291n("ProxyPassword", true);
        c16285h2.m82291n("ProxyUser", true);
        descriptor = c16285h2;
    }

    private ProxyBody$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2)};
    }

    @Override // p399ip.InterfaceC14674a
    public final ProxyBody deserialize(InterfaceC15834e interfaceC15834e) {
        int i10;
        String str;
        String str2;
        String str3;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        String str4 = null;
        if (interfaceC15832cMo80893c.mo80902o()) {
            C16360x2 c16360x2 = C16360x2.f85588a;
            String str5 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, c16360x2, null);
            String str6 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, c16360x2, null);
            str3 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, c16360x2, null);
            i10 = 7;
            str2 = str6;
            str = str5;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String str7 = null;
            String str8 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    str4 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16360x2.f85588a, str4);
                    i11 |= 1;
                } else if (iMo80945g == 1) {
                    str7 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16360x2.f85588a, str7);
                    i11 |= 2;
                } else {
                    if (iMo80945g != 2) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    str8 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, C16360x2.f85588a, str8);
                    i11 |= 4;
                }
            }
            i10 = i11;
            str = str4;
            str2 = str7;
            str3 = str8;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new ProxyBody(i10, str, str2, str3, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, ProxyBody proxyBody) {
        interfaceC15835f.getClass();
        proxyBody.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        ProxyBody.write$Self$WeChat_release(proxyBody, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
