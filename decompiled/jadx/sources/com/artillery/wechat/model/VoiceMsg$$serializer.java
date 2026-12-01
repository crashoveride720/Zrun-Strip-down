package com.artillery.wechat.model;

import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class VoiceMsg$$serializer implements InterfaceC16308m0<VoiceMsg> {
    public static final VoiceMsg$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        VoiceMsg$$serializer voiceMsg$$serializer = new VoiceMsg$$serializer();
        INSTANCE = voiceMsg$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.VoiceMsg", voiceMsg$$serializer, 12);
        c16285h2.m82291n("endFlag", false);
        c16285h2.m82291n("cancelFlag", false);
        c16285h2.m82291n("forwardFlag", false);
        c16285h2.m82291n("voiceFormat", false);
        c16285h2.m82291n("voiceLength", false);
        c16285h2.m82291n("length", false);
        c16285h2.m82291n("bufId", false);
        c16285h2.m82291n("aesKey", false);
        c16285h2.m82291n("voiceUrl", false);
        c16285h2.m82291n("voiceMd5", false);
        c16285h2.m82291n("clientMsgId", false);
        c16285h2.m82291n("fromUserName", false);
        descriptor = c16285h2;
    }

    private VoiceMsg$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2};
    }

    @Override // p399ip.InterfaceC14674a
    public final VoiceMsg deserialize(InterfaceC15834e interfaceC15834e) {
        String strMo80888H;
        String strMo80888H2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        int i10 = 0;
        if (interfaceC15832cMo80893c.mo80902o()) {
            strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
            String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
            String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
            String strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
            String strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
            String strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
            String strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
            String strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 7);
            String strMo80888H10 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 8);
            String strMo80888H11 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 9);
            String strMo80888H12 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 10);
            i10 = 4095;
            strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 11);
            str = strMo80888H12;
            str2 = strMo80888H11;
            str3 = strMo80888H9;
            str4 = strMo80888H8;
            str5 = strMo80888H7;
            str6 = strMo80888H5;
            str7 = strMo80888H10;
            str8 = strMo80888H6;
            str9 = strMo80888H4;
            str10 = strMo80888H3;
        } else {
            strMo80888H = null;
            String strMo80888H13 = null;
            String strMo80888H14 = null;
            String strMo80888H15 = null;
            String strMo80888H16 = null;
            String strMo80888H17 = null;
            String strMo80888H18 = null;
            String strMo80888H19 = null;
            String strMo80888H20 = null;
            String strMo80888H21 = null;
            String strMo80888H22 = null;
            String strMo80888H23 = null;
            boolean z10 = true;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                switch (iMo80945g) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i10 |= 1;
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        break;
                    case 1:
                        strMo80888H23 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i10 |= 2;
                        break;
                    case 2:
                        strMo80888H22 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        i10 |= 4;
                        break;
                    case 3:
                        strMo80888H19 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                        i10 |= 8;
                        break;
                    case 4:
                        strMo80888H21 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                        i10 |= 16;
                        break;
                    case 5:
                        strMo80888H18 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                        i10 |= 32;
                        break;
                    case 6:
                        strMo80888H17 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
                        i10 |= 64;
                        break;
                    case 7:
                        strMo80888H16 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 7);
                        i10 |= 128;
                        break;
                    case 8:
                        strMo80888H20 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 8);
                        i10 |= 256;
                        break;
                    case 9:
                        strMo80888H15 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 9);
                        i10 |= 512;
                        break;
                    case 10:
                        strMo80888H14 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 10);
                        i10 |= 1024;
                        break;
                    case 11:
                        strMo80888H13 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 11);
                        i10 |= 2048;
                        break;
                    default:
                        C14528d0.m75867a(iMo80945g);
                        return null;
                }
            }
            strMo80888H2 = strMo80888H13;
            str = strMo80888H14;
            str2 = strMo80888H15;
            str3 = strMo80888H16;
            str4 = strMo80888H17;
            str5 = strMo80888H18;
            str6 = strMo80888H19;
            str7 = strMo80888H20;
            str8 = strMo80888H21;
            str9 = strMo80888H22;
            str10 = strMo80888H23;
        }
        String str11 = strMo80888H;
        int i11 = i10;
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new VoiceMsg(i11, str11, str10, str9, str6, str8, str5, str4, str3, str7, str2, str, strMo80888H2, null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, VoiceMsg voiceMsg) {
        interfaceC15835f.getClass();
        voiceMsg.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        VoiceMsg.write$Self$WeChat_release(voiceMsg, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
