package com.artillery.wechat.model;

import kp.InterfaceC15559f;
import mp.C16258c0;
import mp.C16285h2;
import mp.C16340s2;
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
public /* synthetic */ class WxLocationInfo$$serializer implements InterfaceC16308m0<WxLocationInfo> {
    public static final WxLocationInfo$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        WxLocationInfo$$serializer wxLocationInfo$$serializer = new WxLocationInfo$$serializer();
        INSTANCE = wxLocationInfo$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.WxLocationInfo", wxLocationInfo$$serializer, 7);
        c16285h2.m82291n("latitude", true);
        c16285h2.m82291n("longitude", true);
        c16285h2.m82291n("scale", true);
        c16285h2.m82291n("name", true);
        c16285h2.m82291n("address", true);
        c16285h2.m82291n("poiId", true);
        c16285h2.m82291n("cityName", true);
        descriptor = c16285h2;
    }

    private WxLocationInfo$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16258c0 c16258c0 = C16258c0.f85428a;
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{c16258c0, c16258c0, C16354w0.f85579a, c16360x2, c16360x2, c16360x2, c16360x2};
    }

    @Override // p399ip.InterfaceC14674a
    public final WxLocationInfo deserialize(InterfaceC15834e interfaceC15834e) {
        int iMo80894e;
        String strMo80888H;
        String str;
        String str2;
        String str3;
        int i10;
        double d10;
        double d11;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            double dMo80883C = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 0);
            double dMo80883C2 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 1);
            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
            String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
            String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
            String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
            strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
            str = strMo80888H4;
            str2 = strMo80888H2;
            str3 = strMo80888H3;
            i10 = 127;
            d10 = dMo80883C;
            d11 = dMo80883C2;
        } else {
            String strMo80888H5 = null;
            String strMo80888H6 = null;
            boolean z10 = true;
            int i11 = 0;
            double dMo80883C3 = 0.0d;
            double dMo80883C4 = 0.0d;
            String strMo80888H7 = null;
            String strMo80888H8 = null;
            iMo80894e = 0;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                switch (iMo80945g) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        dMo80883C3 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 0);
                        i11 |= 1;
                        break;
                    case 1:
                        dMo80883C4 = interfaceC15832cMo80893c.mo80883C(interfaceC15559f, 1);
                        i11 |= 2;
                        break;
                    case 2:
                        iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 2);
                        i11 |= 4;
                        break;
                    case 3:
                        strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                        i11 |= 8;
                        break;
                    case 4:
                        strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                        i11 |= 16;
                        break;
                    case 5:
                        strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                        i11 |= 32;
                        break;
                    case 6:
                        strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
                        i11 |= 64;
                        break;
                    default:
                        C14528d0.m75867a(iMo80945g);
                        return null;
                }
            }
            strMo80888H = strMo80888H7;
            str = strMo80888H8;
            str2 = strMo80888H5;
            str3 = strMo80888H6;
            i10 = i11;
            d10 = dMo80883C3;
            d11 = dMo80883C4;
        }
        int i12 = iMo80894e;
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new WxLocationInfo(i10, d10, d11, i12, str2, str3, str, strMo80888H, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, WxLocationInfo wxLocationInfo) {
        interfaceC15835f.getClass();
        wxLocationInfo.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        WxLocationInfo.write$Self$WeChat_release(wxLocationInfo, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
