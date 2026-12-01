package com.baidu.p055ar;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.baidu.ar.ey */
/* JADX INFO: loaded from: classes.dex */
class C3116ey implements InterfaceC3113ev {
    private byte[] mData;

    @Override // com.baidu.p055ar.InterfaceC3113ev
    /* JADX INFO: renamed from: a */
    public void mo13663a(Charset charset) {
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    /* JADX INFO: renamed from: dI */
    public InputStream[] mo13664dI() {
        byte[] bArr = this.mData;
        return (bArr == null || bArr.length <= 0) ? new InputStream[0] : new InputStream[]{new ByteArrayInputStream(this.mData)};
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    public String getContentType() {
        return null;
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    public int getSize() {
        byte[] bArr = this.mData;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public void setData(byte[] bArr) {
        this.mData = bArr;
    }
}
