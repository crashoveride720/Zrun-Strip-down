package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16287i;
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
public /* synthetic */ class LoginCheckBody$$serializer implements InterfaceC16308m0<LoginCheckBody> {
    public static final LoginCheckBody$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        LoginCheckBody$$serializer loginCheckBody$$serializer = new LoginCheckBody$$serializer();
        INSTANCE = loginCheckBody$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.LoginCheckBody", loginCheckBody$$serializer, 4);
        c16285h2.m82291n("appId", false);
        c16285h2.m82291n("uuid", false);
        c16285h2.m82291n("autoSliding", false);
        c16285h2.m82291n("proxyIp", true);
        descriptor = c16285h2;
    }

    private LoginCheckBody$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{c16360x2, c16360x2, C16287i.f85485a, C15114a.m78173t(c16360x2)};
    }

    @Override // p399ip.InterfaceC14674a
    public final LoginCheckBody deserialize(InterfaceC15834e interfaceC15834e) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            String strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
            String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
            boolean zMo80912z = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 2);
            str = strMo80888H;
            str3 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16360x2.f85588a, null);
            z10 = zMo80912z;
            str2 = strMo80888H2;
            i10 = 15;
        } else {
            boolean z11 = true;
            boolean zMo80912z2 = false;
            String strMo80888H3 = null;
            String strMo80888H4 = null;
            String str4 = null;
            int i11 = 0;
            while (z11) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z11 = false;
                } else if (iMo80945g == 0) {
                    strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    i11 |= 1;
                } else if (iMo80945g == 1) {
                    strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    i11 |= 2;
                } else if (iMo80945g == 2) {
                    zMo80912z2 = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 2);
                    i11 |= 4;
                } else {
                    if (iMo80945g != 3) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    str4 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16360x2.f85588a, str4);
                    i11 |= 8;
                }
            }
            z10 = zMo80912z2;
            i10 = i11;
            str = strMo80888H3;
            str2 = strMo80888H4;
            str3 = str4;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new LoginCheckBody(i10, str, str2, z10, str3, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, LoginCheckBody loginCheckBody) {
        interfaceC15835f.getClass();
        loginCheckBody.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        LoginCheckBody.write$Self$WeChat_release(loginCheckBody, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
