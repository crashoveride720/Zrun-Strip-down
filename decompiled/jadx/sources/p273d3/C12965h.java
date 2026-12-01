package p273d3;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p631t2.C18598a;
import p631t2.C18643w0;
import p743y0.C20368f;

/* JADX INFO: renamed from: d3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C12965h extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    public final HandlerThread f73400b;

    /* JADX INFO: renamed from: c */
    public Handler f73401c;

    /* JADX INFO: renamed from: h */
    public MediaFormat f73406h;

    /* JADX INFO: renamed from: i */
    public MediaFormat f73407i;

    /* JADX INFO: renamed from: j */
    public MediaCodec.CodecException f73408j;

    /* JADX INFO: renamed from: k */
    public MediaCodec.CryptoException f73409k;

    /* JADX INFO: renamed from: l */
    public long f73410l;

    /* JADX INFO: renamed from: m */
    public boolean f73411m;

    /* JADX INFO: renamed from: n */
    public IllegalStateException f73412n;

    /* JADX INFO: renamed from: o */
    public InterfaceC12983q.c f73413o;

    /* JADX INFO: renamed from: a */
    public final Object f73399a = new Object();

    /* JADX INFO: renamed from: d */
    public final C20368f f73402d = new C20368f();

    /* JADX INFO: renamed from: e */
    public final C20368f f73403e = new C20368f();

    /* JADX INFO: renamed from: f */
    public final ArrayDeque<MediaCodec.BufferInfo> f73404f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g */
    public final ArrayDeque<MediaFormat> f73405g = new ArrayDeque<>();

    public C12965h(HandlerThread handlerThread) {
        this.f73400b = handlerThread;
    }

    /* JADX INFO: renamed from: b */
    public final void m70003b(MediaFormat mediaFormat) {
        this.f73403e.m96016a(-2);
        this.f73405g.add(mediaFormat);
    }

    /* JADX INFO: renamed from: c */
    public int m70004c() {
        synchronized (this.f73399a) {
            try {
                m70011j();
                int iM96020e = -1;
                if (m70010i()) {
                    return -1;
                }
                if (!this.f73402d.m96019d()) {
                    iM96020e = this.f73402d.m96020e();
                }
                return iM96020e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public int m70005d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f73399a) {
            try {
                m70011j();
                if (m70010i()) {
                    return -1;
                }
                if (this.f73403e.m96019d()) {
                    return -1;
                }
                int iM96020e = this.f73403e.m96020e();
                if (iM96020e >= 0) {
                    C18598a.m90020i(this.f73406h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f73404f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iM96020e == -2) {
                    this.f73406h = this.f73405g.remove();
                }
                return iM96020e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m70006e() {
        synchronized (this.f73399a) {
            this.f73410l++;
            ((Handler) C18643w0.m90423h(this.f73401c)).post(new Runnable() { // from class: d3.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f73398a.m70015n();
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m70007f() {
        if (!this.f73405g.isEmpty()) {
            this.f73407i = this.f73405g.getLast();
        }
        this.f73402d.m96017b();
        this.f73403e.m96017b();
        this.f73404f.clear();
        this.f73405g.clear();
    }

    /* JADX INFO: renamed from: g */
    public MediaFormat m70008g() {
        MediaFormat mediaFormat;
        synchronized (this.f73399a) {
            try {
                mediaFormat = this.f73406h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: h */
    public void m70009h(MediaCodec mediaCodec) {
        C18598a.m90018g(this.f73401c == null);
        this.f73400b.start();
        Handler handler = new Handler(this.f73400b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f73401c = handler;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m70010i() {
        return this.f73410l > 0 || this.f73411m;
    }

    /* JADX INFO: renamed from: j */
    public final void m70011j() {
        m70012k();
        m70014m();
        m70013l();
    }

    /* JADX INFO: renamed from: k */
    public final void m70012k() {
        IllegalStateException illegalStateException = this.f73412n;
        if (illegalStateException == null) {
            return;
        }
        this.f73412n = null;
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: l */
    public final void m70013l() {
        MediaCodec.CryptoException cryptoException = this.f73409k;
        if (cryptoException == null) {
            return;
        }
        this.f73409k = null;
        throw cryptoException;
    }

    /* JADX INFO: renamed from: m */
    public final void m70014m() {
        MediaCodec.CodecException codecException = this.f73408j;
        if (codecException == null) {
            return;
        }
        this.f73408j = null;
        throw codecException;
    }

    /* JADX INFO: renamed from: n */
    public final void m70015n() {
        synchronized (this.f73399a) {
            try {
                if (this.f73411m) {
                    return;
                }
                long j10 = this.f73410l - 1;
                this.f73410l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    m70016o(new IllegalStateException());
                } else {
                    m70007f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m70016o(IllegalStateException illegalStateException) {
        synchronized (this.f73399a) {
            this.f73412n = illegalStateException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f73399a) {
            this.f73409k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f73399a) {
            this.f73408j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f73399a) {
            try {
                this.f73402d.m96016a(i10);
                InterfaceC12983q.c cVar = this.f73413o;
                if (cVar != null) {
                    cVar.mo69948a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f73399a) {
            try {
                MediaFormat mediaFormat = this.f73407i;
                if (mediaFormat != null) {
                    m70003b(mediaFormat);
                    this.f73407i = null;
                }
                this.f73403e.m96016a(i10);
                this.f73404f.add(bufferInfo);
                InterfaceC12983q.c cVar = this.f73413o;
                if (cVar != null) {
                    cVar.mo69949b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f73399a) {
            m70003b(mediaFormat);
            this.f73407i = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m70017p(InterfaceC12983q.c cVar) {
        synchronized (this.f73399a) {
            this.f73413o = cVar;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m70018q() {
        synchronized (this.f73399a) {
            this.f73411m = true;
            this.f73400b.quit();
            m70007f();
        }
    }
}
