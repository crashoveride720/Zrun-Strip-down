package com.artillery.wechat.model;

import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import org.bouncycastle.i18n.MessageBundle;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class WxTransferInfo$$serializer implements InterfaceC16308m0<WxTransferInfo> {
    public static final WxTransferInfo$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        WxTransferInfo$$serializer wxTransferInfo$$serializer = new WxTransferInfo$$serializer();
        INSTANCE = wxTransferInfo$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.WxTransferInfo", wxTransferInfo$$serializer, 11);
        c16285h2.m82291n(MessageBundle.TITLE_ENTRY, true);
        c16285h2.m82291n("amountText", true);
        c16285h2.m82291n("transactionId", true);
        c16285h2.m82291n("transferId", true);
        c16285h2.m82291n("memo", true);
        c16285h2.m82291n("receiverWxid", true);
        c16285h2.m82291n("payerWxid", true);
        c16285h2.m82291n("paySubtype", true);
        c16285h2.m82291n("invalidTime", true);
        c16285h2.m82291n("beginTransferTime", true);
        c16285h2.m82291n("effectiveDays", true);
        descriptor = c16285h2;
    }

    private WxTransferInfo$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        C16354w0 c16354w0 = C16354w0.f85579a;
        return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16354w0, c16354w0, c16354w0, c16354w0};
    }

    @Override // p399ip.InterfaceC14674a
    public final WxTransferInfo deserialize(InterfaceC15834e interfaceC15834e) {
        String strMo80888H;
        int iMo80894e;
        int i10;
        int i11;
        String str;
        String str2;
        String str3;
        int i12;
        String str4;
        String str5;
        String str6;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        int i13 = 0;
        if (interfaceC15832cMo80893c.mo80902o()) {
            strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
            String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
            String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
            String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
            String strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
            String strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
            String strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
            int iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 7);
            int iMo80894e3 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 8);
            int iMo80894e4 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 9);
            i13 = 2047;
            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 10);
            i10 = iMo80894e4;
            i11 = iMo80894e2;
            str = strMo80888H7;
            str2 = strMo80888H6;
            str3 = strMo80888H4;
            i12 = iMo80894e3;
            str4 = strMo80888H5;
            str5 = strMo80888H3;
            str6 = strMo80888H2;
        } else {
            strMo80888H = null;
            String strMo80888H8 = null;
            String strMo80888H9 = null;
            String strMo80888H10 = null;
            String strMo80888H11 = null;
            String strMo80888H12 = null;
            String strMo80888H13 = null;
            boolean z10 = true;
            int iMo80894e5 = 0;
            int iMo80894e6 = 0;
            int iMo80894e7 = 0;
            int iMo80894e8 = 0;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                switch (iMo80945g) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i13 |= 1;
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        break;
                    case 1:
                        strMo80888H13 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i13 |= 2;
                        break;
                    case 2:
                        strMo80888H12 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        i13 |= 4;
                        break;
                    case 3:
                        strMo80888H10 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                        i13 |= 8;
                        break;
                    case 4:
                        strMo80888H11 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                        i13 |= 16;
                        break;
                    case 5:
                        strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                        i13 |= 32;
                        break;
                    case 6:
                        strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
                        i13 |= 64;
                        break;
                    case 7:
                        iMo80894e7 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 7);
                        i13 |= 128;
                        break;
                    case 8:
                        iMo80894e8 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 8);
                        i13 |= 256;
                        break;
                    case 9:
                        iMo80894e6 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 9);
                        i13 |= 512;
                        break;
                    case 10:
                        iMo80894e5 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 10);
                        i13 |= 1024;
                        break;
                    default:
                        C14528d0.m75867a(iMo80945g);
                        return null;
                }
            }
            iMo80894e = iMo80894e5;
            i10 = iMo80894e6;
            i11 = iMo80894e7;
            str = strMo80888H8;
            str2 = strMo80888H9;
            str3 = strMo80888H10;
            i12 = iMo80894e8;
            str4 = strMo80888H11;
            str5 = strMo80888H12;
            str6 = strMo80888H13;
        }
        String str7 = strMo80888H;
        int i14 = i13;
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new WxTransferInfo(i14, str7, str6, str5, str3, str4, str2, str, i11, i12, i10, iMo80894e, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, WxTransferInfo wxTransferInfo) {
        interfaceC15835f.getClass();
        wxTransferInfo.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        WxTransferInfo.write$Self$WeChat_release(wxTransferInfo, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
