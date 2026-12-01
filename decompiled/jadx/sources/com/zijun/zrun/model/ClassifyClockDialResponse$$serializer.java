package com.zijun.zrun.model;

import java.util.List;
import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16287i;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ClassifyClockDialResponse$$serializer implements InterfaceC16308m0<ClassifyClockDialResponse> {
    public static final ClassifyClockDialResponse$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        ClassifyClockDialResponse$$serializer classifyClockDialResponse$$serializer = new ClassifyClockDialResponse$$serializer();
        INSTANCE = classifyClockDialResponse$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ClassifyClockDialResponse", classifyClockDialResponse$$serializer, 4);
        c16285h2.m82291n("code", false);
        c16285h2.m82291n("msg", false);
        c16285h2.m82291n("classify", true);
        c16285h2.m82291n("data", false);
        descriptor = c16285h2;
    }

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ClassifyClockDialResponse deserialize(InterfaceC15834e interfaceC15834e) {
        int i10;
        String str;
        String str2;
        Boolean bool;
        List list;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        InterfaceC20227i[] interfaceC20227iArr = ClassifyClockDialResponse.f69728e;
        String strMo80888H = null;
        if (interfaceC15832cMo80893c.mo80902o()) {
            String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
            String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
            Boolean bool2 = (Boolean) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, C16287i.f85485a, null);
            list = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 3, (InterfaceC14674a) interfaceC20227iArr[3].getValue(), null);
            str = strMo80888H2;
            bool = bool2;
            i10 = 15;
            str2 = strMo80888H3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String strMo80888H4 = null;
            Boolean bool3 = null;
            List list2 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    i11 |= 1;
                } else if (iMo80945g == 1) {
                    strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    i11 |= 2;
                } else if (iMo80945g == 2) {
                    bool3 = (Boolean) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, C16287i.f85485a, bool3);
                    i11 |= 4;
                } else {
                    if (iMo80945g != 3) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    list2 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 3, (InterfaceC14674a) interfaceC20227iArr[3].getValue(), list2);
                    i11 |= 8;
                }
            }
            i10 = i11;
            str = strMo80888H;
            str2 = strMo80888H4;
            bool = bool3;
            list = list2;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new ClassifyClockDialResponse(i10, str, str2, bool, list, null);
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void serialize(InterfaceC15835f interfaceC15835f, ClassifyClockDialResponse classifyClockDialResponse) {
        interfaceC15835f.getClass();
        classifyClockDialResponse.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        ClassifyClockDialResponse.m67076e(classifyClockDialResponse, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        InterfaceC20227i[] interfaceC20227iArr = ClassifyClockDialResponse.f69728e;
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{c16360x2, c16360x2, C15114a.m78173t(C16287i.f85485a), interfaceC20227iArr[3].getValue()};
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // mp.InterfaceC16308m0
    public InterfaceC14675b<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
