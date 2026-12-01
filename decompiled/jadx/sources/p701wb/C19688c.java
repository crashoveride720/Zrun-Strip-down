package p701wb;

import android.media.MediaCodec;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: wb.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C19688c {

    /* JADX INFO: renamed from: a */
    public byte[] f98346a;

    /* JADX INFO: renamed from: b */
    public byte[] f98347b;

    /* JADX INFO: renamed from: c */
    public int f98348c;

    /* JADX INFO: renamed from: d */
    public int[] f98349d;

    /* JADX INFO: renamed from: e */
    public int[] f98350e;

    /* JADX INFO: renamed from: f */
    public int f98351f;

    /* JADX INFO: renamed from: g */
    public int f98352g;

    /* JADX INFO: renamed from: h */
    public int f98353h;

    /* JADX INFO: renamed from: i */
    public final MediaCodec.CryptoInfo f98354i;

    /* JADX INFO: renamed from: j */
    public final b f98355j;

    /* JADX INFO: renamed from: wb.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final MediaCodec.CryptoInfo f98356a;

        /* JADX INFO: renamed from: b */
        public final MediaCodec.CryptoInfo.Pattern f98357b;

        public b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f98356a = cryptoInfo;
            this.f98357b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m94181b(int i10, int i11) {
            this.f98357b.set(i10, i11);
            this.f98356a.setPattern(this.f98357b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19688c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f98354i = cryptoInfo;
        this.f98355j = C15703m0.f83822a >= 24 ? new b(cryptoInfo) : null;
    }

    /* JADX INFO: renamed from: a */
    public MediaCodec.CryptoInfo m94177a() {
        return this.f98354i;
    }

    /* JADX INFO: renamed from: b */
    public void m94178b(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f98349d == null) {
            int[] iArr = new int[1];
            this.f98349d = iArr;
            this.f98354i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f98349d;
        iArr2[0] = iArr2[0] + i10;
    }

    /* JADX INFO: renamed from: c */
    public void m94179c(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f98351f = i10;
        this.f98349d = iArr;
        this.f98350e = iArr2;
        this.f98347b = bArr;
        this.f98346a = bArr2;
        this.f98348c = i11;
        this.f98352g = i12;
        this.f98353h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f98354i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (C15703m0.f83822a >= 24) {
            ((b) C15678a.m80393e(this.f98355j)).m94181b(i12, i13);
        }
    }
}
