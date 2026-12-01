package com.baidu.p055ar;

import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.SSLParameters;

/* JADX INFO: renamed from: com.baidu.ar.ds */
/* JADX INFO: loaded from: classes.dex */
public class C3077ds extends AbstractRunnableC3397nx {

    /* JADX INFO: renamed from: pQ */
    private InterfaceC3079du f14700pQ;

    public C3077ds(URI uri) {
        super(uri);
    }

    @Override // com.baidu.p055ar.AbstractRunnableC3397nx
    /* JADX INFO: renamed from: a */
    public void mo13549a(ByteBuffer byteBuffer) {
        String string;
        super.mo13549a(byteBuffer);
        try {
            string = StandardCharsets.UTF_8.newDecoder().decode(byteBuffer.asReadOnlyBuffer()).toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            string = "";
        }
        InterfaceC3079du interfaceC3079du = this.f14700pQ;
        if (interfaceC3079du != null) {
            interfaceC3079du.mo13559al(string);
        }
    }

    @Override // com.baidu.p055ar.AbstractRunnableC3397nx
    /* JADX INFO: renamed from: al */
    public void mo13551al(String str) {
        InterfaceC3079du interfaceC3079du = this.f14700pQ;
        if (interfaceC3079du != null) {
            interfaceC3079du.mo13559al(str);
        }
    }

    @Override // com.baidu.p055ar.AbstractRunnableC3397nx
    /* JADX INFO: renamed from: b */
    public void mo13552b(Exception exc) {
        InterfaceC3079du interfaceC3079du = this.f14700pQ;
        if (interfaceC3079du != null) {
            interfaceC3079du.onError(1001, exc != null ? exc.getMessage() : "");
        }
    }

    public void release() {
        this.f14700pQ = null;
    }

    /* JADX INFO: renamed from: a */
    public void m13547a(InterfaceC3079du interfaceC3079du) {
        this.f14700pQ = interfaceC3079du;
    }

    @Override // com.baidu.p055ar.AbstractRunnableC3397nx
    /* JADX INFO: renamed from: a */
    public void mo13548a(InterfaceC3435ph interfaceC3435ph) {
        InterfaceC3079du interfaceC3079du = this.f14700pQ;
        if (interfaceC3079du != null) {
            interfaceC3079du.onOpen();
        }
    }

    @Override // com.baidu.p055ar.AbstractRunnableC3397nx
    /* JADX INFO: renamed from: a */
    public void mo13546a(int i10, String str, boolean z10) {
        InterfaceC3079du interfaceC3079du = this.f14700pQ;
        if (interfaceC3079du != null) {
            interfaceC3079du.mo13558a(i10, str, z10);
        }
    }

    @Override // com.baidu.p055ar.AbstractRunnableC3397nx
    /* JADX INFO: renamed from: a */
    public void mo13550a(SSLParameters sSLParameters) {
    }
}
