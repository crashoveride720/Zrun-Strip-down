package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.util.Encodable;
import p278d8.C13026c;

/* JADX INFO: loaded from: classes5.dex */
public class Composer {
    private final ByteArrayOutputStream bos = new ByteArrayOutputStream();

    private Composer() {
    }

    public static Composer compose() {
        return new Composer();
    }

    public Composer bool(boolean z10) {
        this.bos.write(z10 ? 1 : 0);
        return this;
    }

    public byte[] build() {
        return this.bos.toByteArray();
    }

    public Composer bytes(Encodable[] encodableArr) {
        try {
            for (Encodable encodable : encodableArr) {
                this.bos.write(encodable.getEncoded());
            }
            return this;
        } catch (Exception e10) {
            C13026c.m70180a(e10.getMessage(), e10);
            return null;
        }
    }

    public Composer pad(int i10, int i11) {
        while (i11 >= 0) {
            try {
                this.bos.write(i10);
                i11--;
            } catch (Exception e10) {
                C13026c.m70180a(e10.getMessage(), e10);
                return null;
            }
        }
        return this;
    }

    public Composer padUntil(int i10, int i11) {
        while (this.bos.size() < i11) {
            this.bos.write(i10);
        }
        return this;
    }

    public Composer u16str(int i10) {
        int i11 = i10 & 65535;
        this.bos.write((byte) (i11 >>> 8));
        this.bos.write((byte) i11);
        return this;
    }

    public Composer u32str(int i10) {
        this.bos.write((byte) (i10 >>> 24));
        this.bos.write((byte) (i10 >>> 16));
        this.bos.write((byte) (i10 >>> 8));
        this.bos.write((byte) i10);
        return this;
    }

    public Composer u64str(long j10) {
        u32str((int) (j10 >>> 32));
        u32str((int) j10);
        return this;
    }

    public Composer bytes(byte[] bArr) {
        try {
            this.bos.write(bArr);
            return this;
        } catch (Exception e10) {
            C13026c.m70180a(e10.getMessage(), e10);
            return null;
        }
    }

    public Composer bytes(byte[] bArr, int i10, int i11) {
        try {
            this.bos.write(bArr, i10, i11);
            return this;
        } catch (Exception e10) {
            C13026c.m70180a(e10.getMessage(), e10);
            return null;
        }
    }

    public Composer bytes(Encodable encodable) {
        try {
            this.bos.write(encodable.getEncoded());
            return this;
        } catch (Exception e10) {
            C13026c.m70180a(e10.getMessage(), e10);
            return null;
        }
    }

    public Composer bytes(byte[][] bArr) {
        try {
            for (byte[] bArr2 : bArr) {
                this.bos.write(bArr2);
            }
            return this;
        } catch (Exception e10) {
            C13026c.m70180a(e10.getMessage(), e10);
            return null;
        }
    }

    public Composer bytes(byte[][] bArr, int i10, int i11) {
        while (i10 != i11) {
            try {
                this.bos.write(bArr[i10]);
                i10++;
            } catch (Exception e10) {
                C13026c.m70180a(e10.getMessage(), e10);
                return null;
            }
        }
        return this;
    }
}
