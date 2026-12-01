package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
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
public /* synthetic */ class MsgData$$serializer implements InterfaceC16308m0<MsgData> {
    public static final MsgData$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        MsgData$$serializer msgData$$serializer = new MsgData$$serializer();
        INSTANCE = msgData$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.MsgData", msgData$$serializer, 12);
        c16285h2.m82291n("MsgId", true);
        c16285h2.m82291n("FromUserName", true);
        c16285h2.m82291n("ToUserName", true);
        c16285h2.m82291n("MsgType", true);
        c16285h2.m82291n("Content", true);
        c16285h2.m82291n("MsgSeq", true);
        c16285h2.m82291n("PushContent", true);
        c16285h2.m82291n("NewMsgId", true);
        c16285h2.m82291n("CreateTime", true);
        c16285h2.m82291n("EventType", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"eventType"}));
        c16285h2.m82291n("UserName", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"userName"}));
        c16285h2.m82291n("NickName", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"nickName"}));
        descriptor = c16285h2;
    }

    private MsgData$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16284h1 c16284h1 = C16284h1.f85469a;
        InterfaceC14675b<?> interfaceC14675bM78173t = C15114a.m78173t(c16284h1);
        DataStr$$serializer dataStr$$serializer = DataStr$$serializer.INSTANCE;
        InterfaceC14675b<?> interfaceC14675bM78173t2 = C15114a.m78173t(dataStr$$serializer);
        InterfaceC14675b<?> interfaceC14675bM78173t3 = C15114a.m78173t(dataStr$$serializer);
        InterfaceC14675b<?> interfaceC14675bM78173t4 = C15114a.m78173t(C16354w0.f85579a);
        InterfaceC14675b<?> interfaceC14675bM78173t5 = C15114a.m78173t(dataStr$$serializer);
        InterfaceC14675b<?> interfaceC14675bM78173t6 = C15114a.m78173t(c16284h1);
        InterfaceC14675b<?> interfaceC14675bM78173t7 = C15114a.m78173t(C16360x2.f85588a);
        InterfaceC14675b<?> interfaceC14675bM78173t8 = C15114a.m78173t(c16284h1);
        InterfaceC14675b<?> interfaceC14675bM78173t9 = C15114a.m78173t(c16284h1);
        C16608s c16608s = C16608s.f86354a;
        return new InterfaceC14675b[]{interfaceC14675bM78173t, interfaceC14675bM78173t2, interfaceC14675bM78173t3, interfaceC14675bM78173t4, interfaceC14675bM78173t5, interfaceC14675bM78173t6, interfaceC14675bM78173t7, interfaceC14675bM78173t8, interfaceC14675bM78173t9, C15114a.m78173t(c16608s), C15114a.m78173t(c16608s), C15114a.m78173t(c16608s)};
    }

    @Override // p399ip.InterfaceC14674a
    public final MsgData deserialize(InterfaceC15834e interfaceC15834e) {
        DataStr dataStr;
        DataStr dataStr2;
        AbstractC16597j abstractC16597j;
        AbstractC16597j abstractC16597j2;
        Long l10;
        String str;
        AbstractC16597j abstractC16597j3;
        Long l11;
        Long l12;
        DataStr dataStr3;
        Integer num;
        Long l13;
        int i10;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        char c10 = '\t';
        Long l14 = null;
        if (interfaceC15832cMo80893c.mo80902o()) {
            C16284h1 c16284h1 = C16284h1.f85469a;
            Long l15 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, c16284h1, null);
            DataStr$$serializer dataStr$$serializer = DataStr$$serializer.INSTANCE;
            DataStr dataStr4 = (DataStr) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, dataStr$$serializer, null);
            DataStr dataStr5 = (DataStr) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, dataStr$$serializer, null);
            Integer num2 = (Integer) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16354w0.f85579a, null);
            DataStr dataStr6 = (DataStr) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, dataStr$$serializer, null);
            Long l16 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 5, c16284h1, null);
            String str2 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 6, C16360x2.f85588a, null);
            Long l17 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 7, c16284h1, null);
            Long l18 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 8, c16284h1, null);
            C16608s c16608s = C16608s.f86354a;
            AbstractC16597j abstractC16597j4 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 9, c16608s, null);
            AbstractC16597j abstractC16597j5 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 10, c16608s, null);
            l10 = l18;
            dataStr3 = dataStr6;
            num = num2;
            abstractC16597j2 = abstractC16597j4;
            l11 = l17;
            str = str2;
            l12 = l16;
            abstractC16597j3 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 11, c16608s, null);
            abstractC16597j = abstractC16597j5;
            i10 = 4095;
            dataStr2 = dataStr5;
            dataStr = dataStr4;
            l13 = l15;
        } else {
            boolean z10 = true;
            int i11 = 0;
            DataStr dataStr7 = null;
            DataStr dataStr8 = null;
            AbstractC16597j abstractC16597j6 = null;
            AbstractC16597j abstractC16597j7 = null;
            Long l19 = null;
            String str3 = null;
            AbstractC16597j abstractC16597j8 = null;
            Long l20 = null;
            Long l21 = null;
            DataStr dataStr9 = null;
            Integer num3 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                switch (iMo80945g) {
                    case -1:
                        z10 = false;
                        i11 = i11;
                        break;
                    case 0:
                        l14 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16284h1.f85469a, l14);
                        i11 |= 1;
                        c10 = '\t';
                        break;
                    case 1:
                        dataStr7 = (DataStr) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, DataStr$$serializer.INSTANCE, dataStr7);
                        i11 |= 2;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 2:
                        dataStr8 = (DataStr) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, DataStr$$serializer.INSTANCE, dataStr8);
                        i11 |= 4;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 3:
                        num3 = (Integer) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16354w0.f85579a, num3);
                        i11 |= 8;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 4:
                        dataStr9 = (DataStr) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, DataStr$$serializer.INSTANCE, dataStr9);
                        i11 |= 16;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 5:
                        l21 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 5, C16284h1.f85469a, l21);
                        i11 |= 32;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 6:
                        str3 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 6, C16360x2.f85588a, str3);
                        i11 |= 64;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 7:
                        l20 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 7, C16284h1.f85469a, l20);
                        i11 |= 128;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 8:
                        l19 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 8, C16284h1.f85469a, l19);
                        i11 |= 256;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 9:
                        abstractC16597j7 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 9, C16608s.f86354a, abstractC16597j7);
                        i11 |= 512;
                        c10 = '\t';
                        l14 = l14;
                        break;
                    case 10:
                        abstractC16597j6 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 10, C16608s.f86354a, abstractC16597j6);
                        i11 |= 1024;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    case 11:
                        abstractC16597j8 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 11, C16608s.f86354a, abstractC16597j8);
                        i11 |= 2048;
                        l14 = l14;
                        c10 = '\t';
                        break;
                    default:
                        C14528d0.m75867a(iMo80945g);
                        return null;
                }
            }
            dataStr = dataStr7;
            dataStr2 = dataStr8;
            abstractC16597j = abstractC16597j6;
            abstractC16597j2 = abstractC16597j7;
            l10 = l19;
            str = str3;
            abstractC16597j3 = abstractC16597j8;
            l11 = l20;
            l12 = l21;
            dataStr3 = dataStr9;
            num = num3;
            l13 = l14;
            i10 = i11;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new MsgData(i10, l13, dataStr, dataStr2, num, dataStr3, l12, str, l11, l10, abstractC16597j2, abstractC16597j, abstractC16597j3, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, MsgData msgData) {
        interfaceC15835f.getClass();
        msgData.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        MsgData.write$Self$WeChat_release(msgData, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
