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
public /* synthetic */ class WxRedPacketInfo$$serializer implements InterfaceC16308m0<WxRedPacketInfo> {
    public static final WxRedPacketInfo$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        WxRedPacketInfo$$serializer wxRedPacketInfo$$serializer = new WxRedPacketInfo$$serializer();
        INSTANCE = wxRedPacketInfo$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.WxRedPacketInfo", wxRedPacketInfo$$serializer, 12);
        c16285h2.m82291n(MessageBundle.TITLE_ENTRY, true);
        c16285h2.m82291n("greeting", true);
        c16285h2.m82291n("receiverTitle", true);
        c16285h2.m82291n("senderTitle", true);
        c16285h2.m82291n("receiverDescription", true);
        c16285h2.m82291n("senderDescription", true);
        c16285h2.m82291n("sceneText", true);
        c16285h2.m82291n("sceneId", true);
        c16285h2.m82291n("innerType", true);
        c16285h2.m82291n("payMsgId", true);
        c16285h2.m82291n("nativeUrl", true);
        c16285h2.m82291n("invalidTime", true);
        descriptor = c16285h2;
    }

    private WxRedPacketInfo$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        C16354w0 c16354w0 = C16354w0.f85579a;
        return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16354w0, c16354w0, c16360x2, c16360x2, c16354w0};
    }

    @Override // p399ip.InterfaceC14674a
    public final WxRedPacketInfo deserialize(InterfaceC15834e interfaceC15834e) {
        String strMo80888H;
        int iMo80894e;
        String str;
        String str2;
        int i10;
        String str3;
        String str4;
        String str5;
        int i11;
        String str6;
        String str7;
        String str8;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        int i12 = 0;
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
            String strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 9);
            String strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 10);
            i12 = 4095;
            iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 11);
            str = strMo80888H9;
            str2 = strMo80888H8;
            i10 = iMo80894e2;
            str3 = strMo80888H7;
            str4 = strMo80888H6;
            str5 = strMo80888H4;
            i11 = iMo80894e3;
            str6 = strMo80888H5;
            str7 = strMo80888H3;
            str8 = strMo80888H2;
        } else {
            strMo80888H = null;
            String strMo80888H10 = null;
            String strMo80888H11 = null;
            String strMo80888H12 = null;
            String strMo80888H13 = null;
            String strMo80888H14 = null;
            String strMo80888H15 = null;
            String strMo80888H16 = null;
            String strMo80888H17 = null;
            boolean z10 = true;
            int iMo80894e4 = 0;
            int iMo80894e5 = 0;
            int iMo80894e6 = 0;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                switch (iMo80945g) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i12 |= 1;
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        break;
                    case 1:
                        strMo80888H17 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i12 |= 2;
                        break;
                    case 2:
                        strMo80888H16 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        i12 |= 4;
                        break;
                    case 3:
                        strMo80888H14 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                        i12 |= 8;
                        break;
                    case 4:
                        strMo80888H15 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                        i12 |= 16;
                        break;
                    case 5:
                        strMo80888H13 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                        i12 |= 32;
                        break;
                    case 6:
                        strMo80888H12 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
                        i12 |= 64;
                        break;
                    case 7:
                        iMo80894e5 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 7);
                        i12 |= 128;
                        break;
                    case 8:
                        iMo80894e6 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 8);
                        i12 |= 256;
                        break;
                    case 9:
                        strMo80888H11 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 9);
                        i12 |= 512;
                        break;
                    case 10:
                        strMo80888H10 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 10);
                        i12 |= 1024;
                        break;
                    case 11:
                        iMo80894e4 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 11);
                        i12 |= 2048;
                        break;
                    default:
                        C14528d0.m75867a(iMo80945g);
                        return null;
                }
            }
            iMo80894e = iMo80894e4;
            str = strMo80888H10;
            str2 = strMo80888H11;
            i10 = iMo80894e5;
            str3 = strMo80888H12;
            str4 = strMo80888H13;
            str5 = strMo80888H14;
            i11 = iMo80894e6;
            str6 = strMo80888H15;
            str7 = strMo80888H16;
            str8 = strMo80888H17;
        }
        String str9 = strMo80888H;
        int i13 = i12;
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new WxRedPacketInfo(i13, str9, str8, str7, str5, str6, str4, str3, i10, i11, str2, str, iMo80894e, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, WxRedPacketInfo wxRedPacketInfo) {
        interfaceC15835f.getClass();
        wxRedPacketInfo.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        WxRedPacketInfo.write$Self$WeChat_release(wxRedPacketInfo, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
