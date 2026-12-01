package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16284h1;
import mp.C16285h2;
import mp.C16340s2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class SectionBody$$serializer implements InterfaceC16308m0<SectionBody> {
    public static final SectionBody$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        SectionBody$$serializer sectionBody$$serializer = new SectionBody$$serializer();
        INSTANCE = sectionBody$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.SectionBody", sectionBody$$serializer, 2);
        c16285h2.m82291n("DataLen", true);
        c16285h2.m82291n("StartPos", true);
        descriptor = c16285h2;
    }

    private SectionBody$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16284h1 c16284h1 = C16284h1.f85469a;
        return new InterfaceC14675b[]{C15114a.m78173t(c16284h1), C15114a.m78173t(c16284h1)};
    }

    @Override // p399ip.InterfaceC14674a
    public final SectionBody deserialize(InterfaceC15834e interfaceC15834e) {
        Long l10;
        int i10;
        Long l11;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            C16284h1 c16284h1 = C16284h1.f85469a;
            l11 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, c16284h1, null);
            l10 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, c16284h1, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            l10 = null;
            Long l12 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    l12 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16284h1.f85469a, l12);
                    i11 |= 1;
                } else {
                    if (iMo80945g != 1) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    l10 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16284h1.f85469a, l10);
                    i11 |= 2;
                }
            }
            i10 = i11;
            l11 = l12;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new SectionBody(i10, l11, l10, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, SectionBody sectionBody) {
        interfaceC15835f.getClass();
        sectionBody.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        SectionBody.write$Self$WeChat_release(sectionBody, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
