package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.InterfaceC16308m0;
import np.AbstractC16597j;
import np.C16608s;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class BaseResponse$$serializer implements InterfaceC16308m0<BaseResponse> {
    public static final BaseResponse$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        BaseResponse$$serializer baseResponse$$serializer = new BaseResponse$$serializer();
        INSTANCE = baseResponse$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.BaseResponse", baseResponse$$serializer, 2);
        c16285h2.m82291n("ret", true);
        c16285h2.m82291n("errMsg", true);
        descriptor = c16285h2;
    }

    private BaseResponse$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        return new InterfaceC14675b[]{C15114a.m78173t(C16354w0.f85579a), C15114a.m78173t(C16608s.f86354a)};
    }

    @Override // p399ip.InterfaceC14674a
    public final BaseResponse deserialize(InterfaceC15834e interfaceC15834e) {
        Integer num;
        AbstractC16597j abstractC16597j;
        int i10;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            num = (Integer) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16354w0.f85579a, null);
            abstractC16597j = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16608s.f86354a, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            num = null;
            AbstractC16597j abstractC16597j2 = null;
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
                    abstractC16597j2 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16608s.f86354a, abstractC16597j2);
                    i11 |= 2;
                }
            }
            abstractC16597j = abstractC16597j2;
            i10 = i11;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new BaseResponse(i10, num, abstractC16597j, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, BaseResponse baseResponse) {
        interfaceC15835f.getClass();
        baseResponse.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        BaseResponse.write$Self$WeChat_release(baseResponse, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
