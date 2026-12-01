package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class DownloadVoiceResponse$$serializer implements InterfaceC16308m0<DownloadVoiceResponse> {
    public static final DownloadVoiceResponse$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        DownloadVoiceResponse$$serializer downloadVoiceResponse$$serializer = new DownloadVoiceResponse$$serializer();
        INSTANCE = downloadVoiceResponse$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.DownloadVoiceResponse", downloadVoiceResponse$$serializer, 1);
        c16285h2.m82291n("Data", false);
        descriptor = c16285h2;
    }

    private DownloadVoiceResponse$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        return new InterfaceC14675b[]{C15114a.m78173t(DownloadVoiceData$$serializer.INSTANCE)};
    }

    @Override // p399ip.InterfaceC14674a
    public final DownloadVoiceResponse deserialize(InterfaceC15834e interfaceC15834e) {
        DownloadVoiceData downloadVoiceData;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        int i10 = 1;
        if (interfaceC15832cMo80893c.mo80902o()) {
            downloadVoiceData = (DownloadVoiceData) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, DownloadVoiceData$$serializer.INSTANCE, null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            downloadVoiceData = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else {
                    if (iMo80945g != 0) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    downloadVoiceData = (DownloadVoiceData) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, DownloadVoiceData$$serializer.INSTANCE, downloadVoiceData);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new DownloadVoiceResponse(i10, downloadVoiceData, null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, DownloadVoiceResponse downloadVoiceResponse) {
        interfaceC15835f.getClass();
        downloadVoiceResponse.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        interfaceC15833dMo80921c.mo80914B(interfaceC15559f, 0, DownloadVoiceData$$serializer.INSTANCE, downloadVoiceResponse.Data);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
