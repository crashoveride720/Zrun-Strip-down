package p413jc;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.C3007c0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p456ld.C15678a;
import p456ld.C15690g;
import p456ld.C15703m0;
import p629t0.C18570g;
import p701wb.C19688c;

/* JADX INFO: renamed from: jc.e */
/* JADX INFO: loaded from: classes3.dex */
public class C14819e {

    /* JADX INFO: renamed from: g */
    public static final ArrayDeque<b> f80736g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h */
    public static final Object f80737h = new Object();

    /* JADX INFO: renamed from: a */
    public final MediaCodec f80738a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f80739b;

    /* JADX INFO: renamed from: c */
    public Handler f80740c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<RuntimeException> f80741d;

    /* JADX INFO: renamed from: e */
    public final C15690g f80742e;

    /* JADX INFO: renamed from: f */
    public boolean f80743f;

    /* JADX INFO: renamed from: jc.e$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C14819e.this.m76880f(message);
        }
    }

    /* JADX INFO: renamed from: jc.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f80745a;

        /* JADX INFO: renamed from: b */
        public int f80746b;

        /* JADX INFO: renamed from: c */
        public int f80747c;

        /* JADX INFO: renamed from: d */
        public final MediaCodec.CryptoInfo f80748d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e */
        public long f80749e;

        /* JADX INFO: renamed from: f */
        public int f80750f;

        /* JADX INFO: renamed from: a */
        public void m76891a(int i10, int i11, int i12, long j10, int i13) {
            this.f80745a = i10;
            this.f80746b = i11;
            this.f80747c = i12;
            this.f80749e = j10;
            this.f80750f = i13;
        }
    }

    public C14819e(MediaCodec mediaCodec, HandlerThread handlerThread, C15690g c15690g) {
        this.f80738a = mediaCodec;
        this.f80739b = handlerThread;
        this.f80742e = c15690g;
        this.f80741d = new AtomicReference<>();
    }

    /* JADX INFO: renamed from: c */
    public static void m76874c(C19688c c19688c, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c19688c.f98351f;
        cryptoInfo.numBytesOfClearData = m76876e(c19688c.f98349d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m76876e(c19688c.f98350e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C15678a.m80393e(m76875d(c19688c.f98347b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C15678a.m80393e(m76875d(c19688c.f98346a, cryptoInfo.iv));
        cryptoInfo.mode = c19688c.f98348c;
        if (C15703m0.f83822a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c19688c.f98352g, c19688c.f98353h));
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m76875d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m76876e(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: renamed from: k */
    public static b m76877k() {
        ArrayDeque<b> arrayDeque = f80736g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m76878o(b bVar) {
        ArrayDeque<b> arrayDeque = f80736g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76879b() throws InterruptedException {
        this.f80742e.m80505c();
        ((Handler) C15678a.m80393e(this.f80740c)).obtainMessage(2).sendToTarget();
        this.f80742e.m80503a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    /* JADX WARN: Code duplicated, block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final void m76880f(Message message) {
        b bVar;
        b bVar2;
        int i10 = message.what;
        if (i10 != 0) {
            if (i10 != 1) {
                bVar2 = null;
                if (i10 != 2) {
                    C18570g.m89983a(this.f80741d, null, new IllegalStateException(String.valueOf(i10)));
                } else {
                    this.f80742e.m80507e();
                }
            } else {
                bVar = (b) message.obj;
                m76882h(bVar.f80745a, bVar.f80746b, bVar.f80748d, bVar.f80749e, bVar.f80750f);
            }
            if (bVar2 != null) {
                m76878o(bVar2);
            }
        }
        bVar = (b) message.obj;
        m76881g(bVar.f80745a, bVar.f80746b, bVar.f80747c, bVar.f80749e, bVar.f80750f);
        bVar2 = bVar;
        if (bVar2 != null) {
            m76878o(bVar2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m76881g(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f80738a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            C18570g.m89983a(this.f80741d, null, e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m76882h(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f80737h) {
                this.f80738a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            C18570g.m89983a(this.f80741d, null, e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m76883i() {
        if (this.f80743f) {
            try {
                m76884j();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                C3007c0.m13286a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m76884j() throws InterruptedException {
        ((Handler) C15678a.m80393e(this.f80740c)).removeCallbacksAndMessages(null);
        m76879b();
    }

    /* JADX INFO: renamed from: l */
    public final void m76885l() {
        RuntimeException andSet = this.f80741d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m76886m(int i10, int i11, int i12, long j10, int i13) {
        m76885l();
        b bVarM76877k = m76877k();
        bVarM76877k.m76891a(i10, i11, i12, j10, i13);
        ((Handler) C15703m0.m80634j(this.f80740c)).obtainMessage(0, bVarM76877k).sendToTarget();
    }

    /* JADX INFO: renamed from: n */
    public void m76887n(int i10, int i11, C19688c c19688c, long j10, int i12) {
        m76885l();
        b bVarM76877k = m76877k();
        bVarM76877k.m76891a(i10, i11, 0, j10, i12);
        m76874c(c19688c, bVarM76877k.f80748d);
        ((Handler) C15703m0.m80634j(this.f80740c)).obtainMessage(1, bVarM76877k).sendToTarget();
    }

    /* JADX INFO: renamed from: p */
    public void m76888p() {
        if (this.f80743f) {
            m76883i();
            this.f80739b.quit();
        }
        this.f80743f = false;
    }

    /* JADX INFO: renamed from: q */
    public void m76889q() {
        if (this.f80743f) {
            return;
        }
        this.f80739b.start();
        this.f80740c = new a(this.f80739b.getLooper());
        this.f80743f = true;
    }

    /* JADX INFO: renamed from: r */
    public void m76890r() throws InterruptedException {
        m76879b();
    }

    public C14819e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C15690g());
    }
}
