package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16285h2;
import mp.C16287i;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class WrapResult$$serializer implements InterfaceC16308m0<WrapResult> {
    public static final WrapResult$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        WrapResult$$serializer wrapResult$$serializer = new WrapResult$$serializer();
        INSTANCE = wrapResult$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.WrapResult", wrapResult$$serializer, 5);
        c16285h2.m82291n("code", false);
        c16285h2.m82291n("success", false);
        c16285h2.m82291n("data", false);
        c16285h2.m82291n("message", false);
        c16285h2.m82291n("timestamp", false);
        descriptor = c16285h2;
    }

    private WrapResult$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        InterfaceC14675b<?> interfaceC14675bM78173t = C15114a.m78173t(C16287i.f85485a);
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{C16354w0.f85579a, interfaceC14675bM78173t, C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C16284h1.f85469a};
    }

    @Override // p399ip.InterfaceC14674a
    public final WrapResult deserialize(InterfaceC15834e interfaceC15834e) {
        int iMo80894e;
        int i10;
        long jMo80896h;
        Boolean bool;
        String str;
        String str2;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 0);
            Boolean bool2 = (Boolean) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16287i.f85485a, null);
            C16360x2 c16360x2 = C16360x2.f85588a;
            String str3 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, c16360x2, null);
            str2 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, c16360x2, null);
            i10 = 31;
            str = str3;
            bool = bool2;
            jMo80896h = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 4);
        } else {
            long jMo80896h2 = 0;
            boolean z10 = true;
            iMo80894e = 0;
            Boolean bool3 = null;
            String str4 = null;
            String str5 = null;
            int i11 = 0;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 0);
                    i11 |= 1;
                } else if (iMo80945g == 1) {
                    bool3 = (Boolean) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16287i.f85485a, bool3);
                    i11 |= 2;
                } else if (iMo80945g == 2) {
                    str4 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, C16360x2.f85588a, str4);
                    i11 |= 4;
                } else if (iMo80945g == 3) {
                    str5 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16360x2.f85588a, str5);
                    i11 |= 8;
                } else {
                    if (iMo80945g != 4) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    jMo80896h2 = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 4);
                    i11 |= 16;
                }
            }
            i10 = i11;
            jMo80896h = jMo80896h2;
            bool = bool3;
            str = str4;
            str2 = str5;
        }
        int i12 = iMo80894e;
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new WrapResult(i10, i12, bool, str, str2, jMo80896h, null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, WrapResult wrapResult) {
        interfaceC15835f.getClass();
        wrapResult.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        WrapResult.write$Self$WeChat_release(wrapResult, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
