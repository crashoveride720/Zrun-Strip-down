package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes4.dex */
public final class xv5 extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    public final HandlerThread f59922b;

    /* JADX INFO: renamed from: c */
    public Handler f59923c;

    /* JADX INFO: renamed from: h */
    public MediaFormat f59928h;

    /* JADX INFO: renamed from: i */
    public MediaFormat f59929i;

    /* JADX INFO: renamed from: j */
    public MediaCodec.CodecException f59930j;

    /* JADX INFO: renamed from: k */
    public MediaCodec.CryptoException f59931k;

    /* JADX INFO: renamed from: l */
    public long f59932l;

    /* JADX INFO: renamed from: m */
    public boolean f59933m;

    /* JADX INFO: renamed from: n */
    public IllegalStateException f59934n;

    /* JADX INFO: renamed from: o */
    public gw5 f59935o;

    /* JADX INFO: renamed from: a */
    public final Object f59921a = new Object();

    /* JADX INFO: renamed from: d */
    public final yo1 f59924d = new yo1();

    /* JADX INFO: renamed from: e */
    public final yo1 f59925e = new yo1();

    /* JADX INFO: renamed from: f */
    public final ArrayDeque f59926f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    public final ArrayDeque f59927g = new ArrayDeque();

    public xv5(HandlerThread handlerThread) {
        this.f59922b = handlerThread;
    }

    /* JADX INFO: renamed from: a */
    public final void m57999a(MediaCodec mediaCodec) {
        g64.m49637h(this.f59923c == null);
        HandlerThread handlerThread = this.f59922b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f59923c = handler;
    }

    /* JADX INFO: renamed from: b */
    public final void m58000b() {
        synchronized (this.f59921a) {
            this.f59933m = true;
            this.f59922b.quit();
            m58008j();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m58001c(Runnable runnable) {
        synchronized (this.f59921a) {
            m58011m();
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m58002d() {
        synchronized (this.f59921a) {
            try {
                m58011m();
                int iM58318b = -1;
                if (m58009k()) {
                    return -1;
                }
                yo1 yo1Var = this.f59924d;
                if (!yo1Var.m58320d()) {
                    iM58318b = yo1Var.m58318b();
                }
                return iM58318b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m58003e(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f59921a) {
            try {
                m58011m();
                if (m58009k()) {
                    return -1;
                }
                yo1 yo1Var = this.f59925e;
                if (yo1Var.m58320d()) {
                    return -1;
                }
                int iM58318b = yo1Var.m58318b();
                if (iM58318b >= 0) {
                    if (this.f59928h == null) {
                        throw null;
                    }
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f59926f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM58318b == -2) {
                    this.f59928h = (MediaFormat) this.f59927g.remove();
                    iM58318b = -2;
                }
                return iM58318b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final MediaFormat m58004f() {
        MediaFormat mediaFormat;
        synchronized (this.f59921a) {
            try {
                mediaFormat = this.f59928h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: g */
    public final void m58005g() {
        synchronized (this.f59921a) {
            this.f59932l++;
            Handler handler = this.f59923c;
            String str = m93.f52494a;
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.wv5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f59392a.m58007i();
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m58006h(gw5 gw5Var) {
        synchronized (this.f59921a) {
            this.f59935o = gw5Var;
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m58007i() {
        Object obj = this.f59921a;
        synchronized (obj) {
            try {
                if (this.f59933m) {
                    return;
                }
                long j10 = this.f59932l - 1;
                this.f59932l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 >= 0) {
                    m58008j();
                    return;
                }
                IllegalStateException illegalStateException = new IllegalStateException();
                synchronized (obj) {
                    this.f59934n = illegalStateException;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m58008j() {
        ArrayDeque arrayDeque = this.f59927g;
        if (!arrayDeque.isEmpty()) {
            this.f59929i = (MediaFormat) arrayDeque.getLast();
        }
        this.f59924d.m58319c();
        this.f59925e.m58319c();
        this.f59926f.clear();
        arrayDeque.clear();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m58009k() {
        return this.f59932l > 0 || this.f59933m;
    }

    /* JADX INFO: renamed from: l */
    public final void m58010l(MediaFormat mediaFormat) {
        this.f59925e.m58317a(-2);
        this.f59927g.add(mediaFormat);
    }

    /* JADX INFO: renamed from: m */
    public final void m58011m() {
        IllegalStateException illegalStateException = this.f59934n;
        if (illegalStateException != null) {
            this.f59934n = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.f59930j;
        if (codecException != null) {
            this.f59930j = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.f59931k;
        if (cryptoException == null) {
            return;
        }
        this.f59931k = null;
        throw cryptoException;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f59921a) {
            this.f59931k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f59921a) {
            this.f59930j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f59921a) {
            try {
                this.f59924d.m58317a(i10);
                gw5 gw5Var = this.f59935o;
                if (gw5Var != null) {
                    uw5 uw5Var = ((rw5) gw5Var).f55870a;
                    if (uw5Var.m56788u1() != null) {
                        uw5Var.m56788u1().mo50399k();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f59921a) {
            try {
                MediaFormat mediaFormat = this.f59929i;
                if (mediaFormat != null) {
                    m58010l(mediaFormat);
                    this.f59929i = null;
                }
                this.f59925e.m58317a(i10);
                this.f59926f.add(bufferInfo);
                gw5 gw5Var = this.f59935o;
                if (gw5Var != null) {
                    uw5 uw5Var = ((rw5) gw5Var).f55870a;
                    if (uw5Var.m56788u1() != null) {
                        uw5Var.m56788u1().mo50399k();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f59921a) {
            m58010l(mediaFormat);
            this.f59929i = null;
        }
    }
}
