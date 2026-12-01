package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class LoginCheckDetailData$$serializer implements InterfaceC16308m0<LoginCheckDetailData> {
    public static final LoginCheckDetailData$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        LoginCheckDetailData$$serializer loginCheckDetailData$$serializer = new LoginCheckDetailData$$serializer();
        INSTANCE = loginCheckDetailData$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.LoginCheckDetailData", loginCheckDetailData$$serializer, 2);
        c16285h2.m82291n("status", true);
        c16285h2.m82291n("status_info", true);
        descriptor = c16285h2;
    }

    private LoginCheckDetailData$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        return new InterfaceC14675b[]{C15114a.m78173t(C16354w0.f85579a), C15114a.m78173t(LoginCheckStatusInfo$$serializer.INSTANCE)};
    }

    @Override // p399ip.InterfaceC14674a
    public final LoginCheckDetailData deserialize(InterfaceC15834e interfaceC15834e) {
        Integer num;
        LoginCheckStatusInfo loginCheckStatusInfo;
        int i10;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            num = (Integer) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16354w0.f85579a, null);
            loginCheckStatusInfo = (LoginCheckStatusInfo) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, LoginCheckStatusInfo$$serializer.INSTANCE, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            num = null;
            LoginCheckStatusInfo loginCheckStatusInfo2 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    num = (Integer) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16354w0.f85579a, num);
                    i11 |= 1;
                } else {
                    if (iMo80945g != 1) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    loginCheckStatusInfo2 = (LoginCheckStatusInfo) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, LoginCheckStatusInfo$$serializer.INSTANCE, loginCheckStatusInfo2);
                    i11 |= 2;
                }
            }
            loginCheckStatusInfo = loginCheckStatusInfo2;
            i10 = i11;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new LoginCheckDetailData(i10, num, loginCheckStatusInfo, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, LoginCheckDetailData loginCheckDetailData) {
        interfaceC15835f.getClass();
        loginCheckDetailData.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        LoginCheckDetailData.write$Self$WeChat_release(loginCheckDetailData, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
