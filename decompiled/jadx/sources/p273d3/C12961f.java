package p273d3;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.C3007c0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p629t0.C18570g;
import p631t2.C18598a;
import p631t2.C18620l;
import p631t2.C18643w0;
import p692w2.C19649c;

/* JADX INFO: renamed from: d3.f */
/* JADX INFO: loaded from: classes.dex */
public class C12961f implements InterfaceC12985r {

    /* JADX INFO: renamed from: g */
    public static final ArrayDeque<b> f73383g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h */
    public static final Object f73384h = new Object();

    /* JADX INFO: renamed from: a */
    public final MediaCodec f73385a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f73386b;

    /* JADX INFO: renamed from: c */
    public Handler f73387c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<RuntimeException> f73388d;

    /* JADX INFO: renamed from: e */
    public final C18620l f73389e;

    /* JADX INFO: renamed from: f */
    public boolean f73390f;

    /* JADX INFO: renamed from: d3.f$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C12961f.this.m69994j(message);
        }
    }

    /* JADX INFO: renamed from: d3.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f73392a;

        /* JADX INFO: renamed from: b */
        public int f73393b;

        /* JADX INFO: renamed from: c */
        public int f73394c;

        /* JADX INFO: renamed from: d */
        public final MediaCodec.CryptoInfo f73395d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e */
        public long f73396e;

        /* JADX INFO: renamed from: f */
        public int f73397f;

        /* JADX INFO: renamed from: a */
        public void m69999a(int i10, int i11, int i12, long j10, int i13) {
            this.f73392a = i10;
            this.f73393b = i11;
            this.f73394c = i12;
            this.f73396e = j10;
            this.f73397f = i13;
        }
    }

    public C12961f(MediaCodec mediaCodec, HandlerThread handlerThread, C18620l c18620l) {
        this.f73385a = mediaCodec;
        this.f73386b = handlerThread;
        this.f73389e = c18620l;
        this.f73388d = new AtomicReference<>();
    }

    /* JADX INFO: renamed from: f */
    public static void m69984f(C19649c c19649c, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c19649c.f98236f;
        cryptoInfo.numBytesOfClearData = m69986i(c19649c.f98234d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m69986i(c19649c.f98235e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C18598a.m90016e(m69985g(c19649c.f98232b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C18598a.m90016e(m69985g(c19649c.f98231a, cryptoInfo.iv));
        cryptoInfo.mode = c19649c.f98233c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c19649c.f98237g, c19649c.f98238h));
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m69985g(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: i */
    public static int[] m69986i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: renamed from: o */
    public static b m69987o() {
        ArrayDeque<b> arrayDeque = f73383g;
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

    /* JADX INFO: renamed from: p */
    public static void m69988p(b bVar) {
        ArrayDeque<b> arrayDeque = f73383g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: a */
    public void mo69989a() {
        RuntimeException andSet = this.f73388d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: c */
    public void mo69990c(int i10, int i11, int i12, long j10, int i13) {
        mo69989a();
        b bVarM69987o = m69987o();
        bVarM69987o.m69999a(i10, i11, i12, j10, i13);
        ((Handler) C18643w0.m90423h(this.f73387c)).obtainMessage(1, bVarM69987o).sendToTarget();
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: d */
    public void mo69991d(Bundle bundle) {
        mo69989a();
        ((Handler) C18643w0.m90423h(this.f73387c)).obtainMessage(4, bundle).sendToTarget();
    }

    /* JADX INFO: renamed from: e */
    public final void m69992e() throws InterruptedException {
        this.f73389e.m90182d();
        ((Handler) C18598a.m90016e(this.f73387c)).obtainMessage(3).sendToTarget();
        this.f73389e.m90179a();
    }

    @Override // p273d3.InterfaceC12985r
    public void flush() {
        if (this.f73390f) {
            try {
                m69998n();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                C3007c0.m13286a(e10);
            }
        }
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: h */
    public void mo69993h(int i10, int i11, C19649c c19649c, long j10, int i12) {
        mo69989a();
        b bVarM69987o = m69987o();
        bVarM69987o.m69999a(i10, i11, 0, j10, i12);
        m69984f(c19649c, bVarM69987o.f73395d);
        ((Handler) C18643w0.m90423h(this.f73387c)).obtainMessage(2, bVarM69987o).sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public final void m69994j(Message message) {
        b bVar;
        b bVar2;
        int i10 = message.what;
        if (i10 != 1) {
            if (i10 != 2) {
                bVar2 = null;
                if (i10 == 3) {
                    this.f73389e.m90184f();
                } else if (i10 != 4) {
                    C18570g.m89983a(this.f73388d, null, new IllegalStateException(String.valueOf(i10)));
                } else {
                    m69997m((Bundle) message.obj);
                }
            } else {
                bVar = (b) message.obj;
                m69996l(bVar.f73392a, bVar.f73393b, bVar.f73395d, bVar.f73396e, bVar.f73397f);
            }
            if (bVar2 != null) {
                m69988p(bVar2);
            }
        }
        bVar = (b) message.obj;
        m69995k(bVar.f73392a, bVar.f73393b, bVar.f73394c, bVar.f73396e, bVar.f73397f);
        bVar2 = bVar;
        if (bVar2 != null) {
            m69988p(bVar2);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m69995k(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f73385a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            C18570g.m89983a(this.f73388d, null, e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m69996l(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f73384h) {
                this.f73385a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            C18570g.m89983a(this.f73388d, null, e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m69997m(Bundle bundle) {
        try {
            this.f73385a.setParameters(bundle);
        } catch (RuntimeException e10) {
            C18570g.m89983a(this.f73388d, null, e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m69998n() throws InterruptedException {
        ((Handler) C18598a.m90016e(this.f73387c)).removeCallbacksAndMessages(null);
        m69992e();
    }

    @Override // p273d3.InterfaceC12985r
    public void shutdown() {
        if (this.f73390f) {
            flush();
            this.f73386b.quit();
        }
        this.f73390f = false;
    }

    @Override // p273d3.InterfaceC12985r
    public void start() {
        if (this.f73390f) {
            return;
        }
        this.f73386b.start();
        this.f73387c = new a(this.f73386b.getLooper());
        this.f73390f = true;
    }

    public C12961f(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C18620l());
    }
}
