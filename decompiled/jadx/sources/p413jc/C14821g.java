package p413jc;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: jc.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C14821g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    public final HandlerThread f80754b;

    /* JADX INFO: renamed from: c */
    public Handler f80755c;

    /* JADX INFO: renamed from: h */
    public MediaFormat f80760h;

    /* JADX INFO: renamed from: i */
    public MediaFormat f80761i;

    /* JADX INFO: renamed from: j */
    public MediaCodec.CodecException f80762j;

    /* JADX INFO: renamed from: k */
    public long f80763k;

    /* JADX INFO: renamed from: l */
    public boolean f80764l;

    /* JADX INFO: renamed from: m */
    public IllegalStateException f80765m;

    /* JADX INFO: renamed from: a */
    public final Object f80753a = new Object();

    /* JADX INFO: renamed from: d */
    public final C14825k f80756d = new C14825k();

    /* JADX INFO: renamed from: e */
    public final C14825k f80757e = new C14825k();

    /* JADX INFO: renamed from: f */
    public final ArrayDeque<MediaCodec.BufferInfo> f80758f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g */
    public final ArrayDeque<MediaFormat> f80759g = new ArrayDeque<>();

    public C14821g(HandlerThread handlerThread) {
        this.f80754b = handlerThread;
    }

    /* JADX INFO: renamed from: b */
    public final void m76893b(MediaFormat mediaFormat) {
        this.f80757e.m76919a(-2);
        this.f80759g.add(mediaFormat);
    }

    /* JADX INFO: renamed from: c */
    public int m76894c() {
        synchronized (this.f80753a) {
            try {
                int iM76923e = -1;
                if (m76900i()) {
                    return -1;
                }
                m76901j();
                if (!this.f80756d.m76922d()) {
                    iM76923e = this.f80756d.m76923e();
                }
                return iM76923e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public int m76895d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f80753a) {
            try {
                if (m76900i()) {
                    return -1;
                }
                m76901j();
                if (this.f80757e.m76922d()) {
                    return -1;
                }
                int iM76923e = this.f80757e.m76923e();
                if (iM76923e >= 0) {
                    C15678a.m80396h(this.f80760h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f80758f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iM76923e == -2) {
                    this.f80760h = this.f80759g.remove();
                }
                return iM76923e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m76896e(final MediaCodec mediaCodec) {
        synchronized (this.f80753a) {
            this.f80763k++;
            ((Handler) C15703m0.m80634j(this.f80755c)).post(new Runnable() { // from class: jc.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80751a.m76904m(mediaCodec);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m76897f() {
        if (!this.f80759g.isEmpty()) {
            this.f80761i = this.f80759g.getLast();
        }
        this.f80756d.m76920b();
        this.f80757e.m76920b();
        this.f80758f.clear();
        this.f80759g.clear();
        this.f80762j = null;
    }

    /* JADX INFO: renamed from: g */
    public MediaFormat m76898g() {
        MediaFormat mediaFormat;
        synchronized (this.f80753a) {
            try {
                mediaFormat = this.f80760h;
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
    public void m76899h(MediaCodec mediaCodec) {
        C15678a.m80394f(this.f80755c == null);
        this.f80754b.start();
        Handler handler = new Handler(this.f80754b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f80755c = handler;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m76900i() {
        return this.f80763k > 0 || this.f80764l;
    }

    /* JADX INFO: renamed from: j */
    public final void m76901j() {
        m76902k();
        m76903l();
    }

    /* JADX INFO: renamed from: k */
    public final void m76902k() {
        IllegalStateException illegalStateException = this.f80765m;
        if (illegalStateException == null) {
            return;
        }
        this.f80765m = null;
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: l */
    public final void m76903l() {
        MediaCodec.CodecException codecException = this.f80762j;
        if (codecException == null) {
            return;
        }
        this.f80762j = null;
        throw codecException;
    }

    /* JADX INFO: renamed from: m */
    public final void m76904m(MediaCodec mediaCodec) {
        synchronized (this.f80753a) {
            try {
                if (this.f80764l) {
                    return;
                }
                long j10 = this.f80763k - 1;
                this.f80763k = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    m76905n(new IllegalStateException());
                    return;
                }
                m76897f();
                if (mediaCodec != null) {
                    try {
                        try {
                            mediaCodec.start();
                        } catch (IllegalStateException e10) {
                            m76905n(e10);
                        }
                    } catch (Exception e11) {
                        m76905n(new IllegalStateException(e11));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m76905n(IllegalStateException illegalStateException) {
        synchronized (this.f80753a) {
            this.f80765m = illegalStateException;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m76906o() {
        synchronized (this.f80753a) {
            this.f80764l = true;
            this.f80754b.quit();
            m76897f();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f80753a) {
            this.f80762j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f80753a) {
            this.f80756d.m76919a(i10);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f80753a) {
            try {
                MediaFormat mediaFormat = this.f80761i;
                if (mediaFormat != null) {
                    m76893b(mediaFormat);
                    this.f80761i = null;
                }
                this.f80757e.m76919a(i10);
                this.f80758f.add(bufferInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f80753a) {
            m76893b(mediaFormat);
            this.f80761i = null;
        }
    }
}
