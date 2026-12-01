package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16284h1;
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
public /* synthetic */ class DownloadVoiceDataDetail$$serializer implements InterfaceC16308m0<DownloadVoiceDataDetail> {
    public static final DownloadVoiceDataDetail$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        DownloadVoiceDataDetail$$serializer downloadVoiceDataDetail$$serializer = new DownloadVoiceDataDetail$$serializer();
        INSTANCE = downloadVoiceDataDetail$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.DownloadVoiceDataDetail", downloadVoiceDataDetail$$serializer, 2);
        c16285h2.m82291n("iLen", false);
        c16285h2.m82291n("buffer", false);
        descriptor = c16285h2;
    }

    private DownloadVoiceDataDetail$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        return new InterfaceC14675b[]{C15114a.m78173t(C16284h1.f85469a), C15114a.m78173t(C16360x2.f85588a)};
    }

    @Override // p399ip.InterfaceC14674a
    public final DownloadVoiceDataDetail deserialize(InterfaceC15834e interfaceC15834e) {
        Long l10;
        String str;
        int i10;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        if (interfaceC15832cMo80893c.mo80902o()) {
            l10 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16284h1.f85469a, null);
            str = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16360x2.f85588a, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            l10 = null;
            String str2 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    l10 = (Long) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16284h1.f85469a, l10);
                    i11 |= 1;
                } else {
                    if (iMo80945g != 1) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    str2 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16360x2.f85588a, str2);
                    i11 |= 2;
                }
            }
            str = str2;
            i10 = i11;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new DownloadVoiceDataDetail(i10, l10, str, null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, DownloadVoiceDataDetail downloadVoiceDataDetail) {
        interfaceC15835f.getClass();
        downloadVoiceDataDetail.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        DownloadVoiceDataDetail.write$Self$WeChat_release(downloadVoiceDataDetail, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
