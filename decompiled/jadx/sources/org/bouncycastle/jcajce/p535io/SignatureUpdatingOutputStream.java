package org.bouncycastle.jcajce.p535io;

import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

/* JADX INFO: loaded from: classes5.dex */
class SignatureUpdatingOutputStream extends OutputStream {
    private Signature sig;

    public SignatureUpdatingOutputStream(Signature signature) {
        this.sig = signature;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        try {
            this.sig.update((byte) i10);
        } catch (SignatureException e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.sig.update(bArr);
        } catch (SignatureException e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.sig.update(bArr, i10, i11);
        } catch (SignatureException e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }
}
