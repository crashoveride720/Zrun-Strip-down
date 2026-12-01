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
public /* synthetic */ class QueryQRData$$serializer implements InterfaceC16308m0<QueryQRData> {
    public static final QueryQRData$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        QueryQRData$$serializer queryQRData$$serializer = new QueryQRData$$serializer();
        INSTANCE = queryQRData$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.QueryQRData", queryQRData$$serializer, 5);
        c16285h2.m82291n("appId", true);
        c16285h2.m82291n("QrBase64", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"qrImgBase64", "qrCode"}));
        c16285h2.m82291n("Uuid", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"uuid"}));
        c16285h2.m82291n("QrUrl", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"qrData"}));
        c16285h2.m82291n("ExpiredTime", true);
        descriptor = c16285h2;
    }

    private QueryQRData$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2)};
    }

    @Override // p399ip.InterfaceC14674a
    public final QueryQRData deserialize(InterfaceC15834e interfaceC15834e) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        String str6 = null;
        if (interfaceC15832cMo80893c.mo80902o()) {
            C16360x2 c16360x2 = C16360x2.f85588a;
            String str7 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, c16360x2, null);
            String str8 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, c16360x2, null);
            String str9 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, c16360x2, null);
            String str10 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, c16360x2, null);
            str5 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, c16360x2, null);
            str4 = str10;
            i10 = 31;
            str3 = str9;
            str2 = str8;
            str = str7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    str6 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16360x2.f85588a, str6);
                    i11 |= 1;
                } else if (iMo80945g == 1) {
                    str11 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16360x2.f85588a, str11);
                    i11 |= 2;
                } else if (iMo80945g == 2) {
                    str12 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, C16360x2.f85588a, str12);
                    i11 |= 4;
                } else if (iMo80945g == 3) {
                    str13 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16360x2.f85588a, str13);
                    i11 |= 8;
                } else {
                    if (iMo80945g != 4) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    str14 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, C16360x2.f85588a, str14);
                    i11 |= 16;
                }
            }
            i10 = i11;
            str = str6;
            str2 = str11;
            str3 = str12;
            str4 = str13;
            str5 = str14;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new QueryQRData(i10, str, str2, str3, str4, str5, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, QueryQRData queryQRData) {
        interfaceC15835f.getClass();
        queryQRData.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        QueryQRData.write$Self$WeChat_release(queryQRData, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
