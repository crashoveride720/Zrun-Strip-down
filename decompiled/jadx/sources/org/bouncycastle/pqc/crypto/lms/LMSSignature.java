package org.bouncycastle.pqc.crypto.lms;

import com.baidu.p055ar.C2968b0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.p541io.Streams;

/* JADX INFO: loaded from: classes5.dex */
class LMSSignature implements Encodable {
    private final LMOtsSignature otsSignature;
    private final LMSigParameters parameter;

    /* JADX INFO: renamed from: q */
    private final int f88512q;

    /* JADX INFO: renamed from: y */
    private final byte[][] f88513y;

    public LMSSignature(int i10, LMOtsSignature lMOtsSignature, LMSigParameters lMSigParameters, byte[][] bArr) {
        this.f88512q = i10;
        this.otsSignature = lMOtsSignature;
        this.parameter = lMSigParameters;
        this.f88513y = bArr;
    }

    public static LMSSignature getInstance(Object obj) throws Throwable {
        if (obj instanceof LMSSignature) {
            return (LMSSignature) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i10 = dataInputStream.readInt();
            LMOtsSignature lMOtsSignature = LMOtsSignature.getInstance(obj);
            LMSigParameters parametersForType = LMSigParameters.getParametersForType(dataInputStream.readInt());
            int h10 = parametersForType.getH();
            byte[][] bArr = new byte[h10][];
            for (int i11 = 0; i11 < h10; i11++) {
                byte[] bArr2 = new byte[parametersForType.getM()];
                bArr[i11] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new LMSSignature(i10, lMOtsSignature, parametersForType, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return getInstance(Streams.readAll((InputStream) obj));
            }
            C2968b0.m13077a("cannot parse ", obj);
            return null;
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                LMSSignature lMSSignature = getInstance(dataInputStream3);
                dataInputStream3.close();
                return lMSSignature;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LMSSignature lMSSignature = (LMSSignature) obj;
        if (this.f88512q != lMSSignature.f88512q) {
            return false;
        }
        LMOtsSignature lMOtsSignature = this.otsSignature;
        LMOtsSignature lMOtsSignature2 = lMSSignature.otsSignature;
        if (lMOtsSignature == null ? lMOtsSignature2 != null : !lMOtsSignature.equals(lMOtsSignature2)) {
            return false;
        }
        LMSigParameters lMSigParameters = this.parameter;
        LMSigParameters lMSigParameters2 = lMSSignature.parameter;
        if (lMSigParameters == null ? lMSigParameters2 == null : lMSigParameters.equals(lMSigParameters2)) {
            return Arrays.deepEquals(this.f88513y, lMSSignature.f88513y);
        }
        return false;
    }

    @Override // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
        return Composer.compose().u32str(this.f88512q).bytes(this.otsSignature.getEncoded()).u32str(this.parameter.getType()).bytes(this.f88513y).build();
    }

    public LMOtsSignature getOtsSignature() {
        return this.otsSignature;
    }

    public LMSigParameters getParameter() {
        return this.parameter;
    }

    public int getQ() {
        return this.f88512q;
    }

    public byte[][] getY() {
        return this.f88513y;
    }

    public int hashCode() {
        int i10 = this.f88512q * 31;
        LMOtsSignature lMOtsSignature = this.otsSignature;
        int iHashCode = (i10 + (lMOtsSignature != null ? lMOtsSignature.hashCode() : 0)) * 31;
        LMSigParameters lMSigParameters = this.parameter;
        return ((iHashCode + (lMSigParameters != null ? lMSigParameters.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.f88513y);
    }
}
