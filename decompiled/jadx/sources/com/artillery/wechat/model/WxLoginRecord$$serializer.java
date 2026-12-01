package com.artillery.wechat.model;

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
public /* synthetic */ class WxLoginRecord$$serializer implements InterfaceC16308m0<WxLoginRecord> {
    public static final WxLoginRecord$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        WxLoginRecord$$serializer wxLoginRecord$$serializer = new WxLoginRecord$$serializer();
        INSTANCE = wxLoginRecord$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.WxLoginRecord", wxLoginRecord$$serializer, 5);
        c16285h2.m82291n("wxid", false);
        c16285h2.m82291n("appId", false);
        c16285h2.m82291n("nickName", true);
        c16285h2.m82291n("headUrl", true);
        c16285h2.m82291n("isLoggedIn", true);
        descriptor = c16285h2;
    }

    private WxLoginRecord$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2, C16287i.f85485a};
    }

    @Override // p399ip.InterfaceC14674a
    public final WxLoginRecord deserialize(InterfaceC15834e interfaceC15834e) {
        String strMo80888H;
        String strMo80888H2;
        boolean zMo80912z;
        String str;
        String str2;
        int i10;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
            String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
            String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
            strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
            zMo80912z = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 4);
            str = strMo80888H4;
            str2 = strMo80888H3;
            i10 = 31;
        } else {
            strMo80888H = null;
            String strMo80888H5 = null;
            String strMo80888H6 = null;
            String strMo80888H7 = null;
            boolean z10 = true;
            boolean zMo80912z2 = false;
            int i11 = 0;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    i11 |= 1;
                } else if (iMo80945g == 1) {
                    strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    i11 |= 2;
                } else if (iMo80945g == 2) {
                    strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                    i11 |= 4;
                } else if (iMo80945g == 3) {
                    strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                    i11 |= 8;
                } else {
                    if (iMo80945g != 4) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    zMo80912z2 = interfaceC15832cMo80893c.mo80912z(interfaceC15559f, 4);
                    i11 |= 16;
                }
            }
            strMo80888H2 = strMo80888H5;
            zMo80912z = zMo80912z2;
            str = strMo80888H6;
            str2 = strMo80888H7;
            i10 = i11;
        }
        String str3 = strMo80888H;
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new WxLoginRecord(i10, str3, str2, str, strMo80888H2, zMo80912z, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, WxLoginRecord wxLoginRecord) {
        interfaceC15835f.getClass();
        wxLoginRecord.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        WxLoginRecord.write$Self$WeChat_release(wxLoginRecord, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
