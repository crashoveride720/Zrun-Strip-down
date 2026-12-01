package p692w2;

import android.media.MediaCodec;
import p631t2.C18598a;

/* JADX INFO: renamed from: w2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C19649c {

    /* JADX INFO: renamed from: a */
    public byte[] f98231a;

    /* JADX INFO: renamed from: b */
    public byte[] f98232b;

    /* JADX INFO: renamed from: c */
    public int f98233c;

    /* JADX INFO: renamed from: d */
    public int[] f98234d;

    /* JADX INFO: renamed from: e */
    public int[] f98235e;

    /* JADX INFO: renamed from: f */
    public int f98236f;

    /* JADX INFO: renamed from: g */
    public int f98237g;

    /* JADX INFO: renamed from: h */
    public int f98238h;

    /* JADX INFO: renamed from: i */
    public final MediaCodec.CryptoInfo f98239i;

    /* JADX INFO: renamed from: j */
    public final b f98240j;

    /* JADX INFO: renamed from: w2.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final MediaCodec.CryptoInfo f98241a;

        /* JADX INFO: renamed from: b */
        public final MediaCodec.CryptoInfo.Pattern f98242b;

        public b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f98241a = cryptoInfo;
            this.f98242b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m94054b(int i10, int i11) {
            this.f98242b.set(i10, i11);
            this.f98241a.setPattern(this.f98242b);
        }
    }

    public C19649c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f98239i = cryptoInfo;
        this.f98240j = new b(cryptoInfo);
    }

    /* JADX INFO: renamed from: a */
    public MediaCodec.CryptoInfo m94050a() {
        return this.f98239i;
    }

    /* JADX INFO: renamed from: b */
    public void m94051b(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f98234d == null) {
            int[] iArr = new int[1];
            this.f98234d = iArr;
            this.f98239i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f98234d;
        iArr2[0] = iArr2[0] + i10;
    }

    /* JADX INFO: renamed from: c */
    public void m94052c(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f98236f = i10;
        this.f98234d = iArr;
        this.f98235e = iArr2;
        this.f98232b = bArr;
        this.f98231a = bArr2;
        this.f98233c = i11;
        this.f98237g = i12;
        this.f98238h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f98239i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        ((b) C18598a.m90016e(this.f98240j)).m94054b(i12, i13);
    }
}
