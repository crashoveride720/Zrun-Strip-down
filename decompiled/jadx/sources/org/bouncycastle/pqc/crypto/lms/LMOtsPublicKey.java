package org.bouncycastle.pqc.crypto.lms;

import com.baidu.p055ar.C2968b0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.p541io.Streams;

/* JADX INFO: loaded from: classes5.dex */
class LMOtsPublicKey implements Encodable {

    /* JADX INFO: renamed from: I */
    private final byte[] f88501I;

    /* JADX INFO: renamed from: K */
    private final byte[] f88502K;
    private final LMOtsParameters parameter;

    /* JADX INFO: renamed from: q */
    private final int f88503q;

    public LMOtsPublicKey(LMOtsParameters lMOtsParameters, byte[] bArr, int i10, byte[] bArr2) {
        this.parameter = lMOtsParameters;
        this.f88501I = bArr;
        this.f88503q = i10;
        this.f88502K = bArr2;
    }

    public static LMOtsPublicKey getInstance(Object obj) throws Exception {
        if (obj instanceof LMOtsPublicKey) {
            return (LMOtsPublicKey) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            LMOtsParameters parametersForType = LMOtsParameters.getParametersForType(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            int i10 = dataInputStream.readInt();
            byte[] bArr2 = new byte[parametersForType.getN()];
            dataInputStream.readFully(bArr2);
            return new LMOtsPublicKey(parametersForType, bArr, i10, bArr2);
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
                LMOtsPublicKey lMOtsPublicKey = getInstance(dataInputStream3);
                dataInputStream3.close();
                return lMOtsPublicKey;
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

    public LMSContext createOtsContext(LMSSignature lMSSignature) {
        Digest digest = DigestUtil.getDigest(this.parameter.getDigestOID());
        LmsUtils.byteArray(this.f88501I, digest);
        LmsUtils.u32str(this.f88503q, digest);
        LmsUtils.u16str((short) -32383, digest);
        LmsUtils.byteArray(lMSSignature.getOtsSignature().getC(), digest);
        return new LMSContext(this, lMSSignature, digest);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LMOtsPublicKey lMOtsPublicKey = (LMOtsPublicKey) obj;
        if (this.f88503q != lMOtsPublicKey.f88503q) {
            return false;
        }
        LMOtsParameters lMOtsParameters = this.parameter;
        LMOtsParameters lMOtsParameters2 = lMOtsPublicKey.parameter;
        if (lMOtsParameters == null ? lMOtsParameters2 != null : !lMOtsParameters.equals(lMOtsParameters2)) {
            return false;
        }
        if (Arrays.equals(this.f88501I, lMOtsPublicKey.f88501I)) {
            return Arrays.equals(this.f88502K, lMOtsPublicKey.f88502K);
        }
        return false;
    }

    @Override // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
        return Composer.compose().u32str(this.parameter.getType()).bytes(this.f88501I).u32str(this.f88503q).bytes(this.f88502K).build();
    }

    public byte[] getI() {
        return this.f88501I;
    }

    public byte[] getK() {
        return this.f88502K;
    }

    public LMOtsParameters getParameter() {
        return this.parameter;
    }

    public int getQ() {
        return this.f88503q;
    }

    public int hashCode() {
        LMOtsParameters lMOtsParameters = this.parameter;
        return ((((((lMOtsParameters != null ? lMOtsParameters.hashCode() : 0) * 31) + Arrays.hashCode(this.f88501I)) * 31) + this.f88503q) * 31) + Arrays.hashCode(this.f88502K);
    }

    public LMSContext createOtsContext(LMOtsSignature lMOtsSignature) {
        Digest digest = DigestUtil.getDigest(this.parameter.getDigestOID());
        LmsUtils.byteArray(this.f88501I, digest);
        LmsUtils.u32str(this.f88503q, digest);
        LmsUtils.u16str((short) -32383, digest);
        LmsUtils.byteArray(lMOtsSignature.getC(), digest);
        return new LMSContext(this, lMOtsSignature, digest);
    }
}
