package p273d3;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import p416jg.InterfaceC14897t;
import p567q2.C17549a0;
import p631t2.C18633r0;
import p692w2.C19649c;

/* JADX INFO: renamed from: d3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12955c implements InterfaceC12983q {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f73370a;

    /* JADX INFO: renamed from: b */
    public final C12965h f73371b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12985r f73372c;

    /* JADX INFO: renamed from: d */
    public final C12979o f73373d;

    /* JADX INFO: renamed from: e */
    public boolean f73374e;

    /* JADX INFO: renamed from: f */
    public int f73375f;

    public C12955c(MediaCodec mediaCodec, HandlerThread handlerThread, InterfaceC12985r interfaceC12985r, C12979o c12979o) {
        this.f73370a = mediaCodec;
        this.f73371b = new C12965h(handlerThread);
        this.f73372c = interfaceC12985r;
        this.f73373d = c12979o;
        this.f73375f = 0;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m69951a(C12955c c12955c, InterfaceC12983q.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        c12955c.getClass();
        dVar.mo70079a(c12955c, j10, j11);
    }

    /* JADX INFO: renamed from: u */
    public static String m69955u(int i10) {
        return m69957w(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: renamed from: v */
    public static String m69956v(int i10) {
        return m69957w(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* JADX INFO: renamed from: w */
    public static String m69957w(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: b */
    public MediaFormat mo69958b() {
        return this.f73371b.m70008g();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: c */
    public void mo69959c(int i10, int i11, int i12, long j10, int i13) {
        this.f73372c.mo69990c(i10, i11, i12, j10, i13);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: d */
    public void mo69960d(Bundle bundle) {
        this.f73372c.mo69991d(bundle);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: e */
    public void mo69961e(int i10) {
        this.f73370a.setVideoScalingMode(i10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: f */
    public ByteBuffer mo69962f(int i10) {
        return this.f73370a.getInputBuffer(i10);
    }

    @Override // p273d3.InterfaceC12983q
    public void flush() {
        this.f73372c.flush();
        this.f73370a.flush();
        this.f73371b.m70006e();
        this.f73370a.start();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: g */
    public void mo69963g(Surface surface) {
        this.f73370a.setOutputSurface(surface);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: h */
    public void mo69964h(int i10, int i11, C19649c c19649c, long j10, int i12) {
        this.f73372c.mo69993h(i10, i11, c19649c, j10, i12);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: i */
    public boolean mo69965i() {
        return false;
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: j */
    public void mo69966j(int i10, long j10) {
        this.f73370a.releaseOutputBuffer(i10, j10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: k */
    public int mo69967k() {
        this.f73372c.mo69989a();
        return this.f73371b.m70004c();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: l */
    public int mo69968l(MediaCodec.BufferInfo bufferInfo) {
        this.f73372c.mo69989a();
        return this.f73371b.m70005d(bufferInfo);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: m */
    public void mo69969m(int i10, boolean z10) {
        this.f73370a.releaseOutputBuffer(i10, z10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: n */
    public ByteBuffer mo69970n(int i10) {
        return this.f73370a.getOutputBuffer(i10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: o */
    public void mo69971o() {
        this.f73370a.detachOutputSurface();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: p */
    public boolean mo69972p(InterfaceC12983q.c cVar) {
        this.f73371b.m70017p(cVar);
        return true;
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: q */
    public void mo69973q(final InterfaceC12983q.d dVar, Handler handler) {
        this.f73370a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: d3.b
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                C12955c.m69951a(this.f73368a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // p273d3.InterfaceC12983q
    public void release() {
        C12979o c12979o;
        C12979o c12979o2;
        try {
            if (this.f73375f == 1) {
                this.f73372c.shutdown();
                this.f73371b.m70018q();
            }
            this.f73375f = 2;
            if (this.f73374e) {
                return;
            }
            try {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30 && i10 < 33) {
                    this.f73370a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (c12979o2 = this.f73373d) != null) {
                    c12979o2.m70037d(this.f73370a);
                }
                this.f73370a.release();
                this.f73374e = true;
            }
        } catch (Throwable th2) {
            if (!this.f73374e) {
                try {
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 30 && i11 < 33) {
                        this.f73370a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (c12979o = this.f73373d) != null) {
                        c12979o.m70037d(this.f73370a);
                    }
                    this.f73370a.release();
                    this.f73374e = true;
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m69974x(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        C12979o c12979o;
        this.f73371b.m70009h(this.f73370a);
        C18633r0.m90317a("configureCodec");
        this.f73370a.configure(mediaFormat, surface, mediaCrypto, i10);
        C18633r0.m90318b();
        this.f73372c.start();
        C18633r0.m90317a("startCodec");
        this.f73370a.start();
        C18633r0.m90318b();
        if (Build.VERSION.SDK_INT >= 35 && (c12979o = this.f73373d) != null) {
            c12979o.m70035b(this.f73370a);
        }
        this.f73375f = 1;
    }

    /* JADX INFO: renamed from: d3.c$b */
    public static final class b implements InterfaceC12983q.b {

        /* JADX INFO: renamed from: b */
        public final InterfaceC14897t<HandlerThread> f73376b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC14897t<HandlerThread> f73377c;

        /* JADX INFO: renamed from: d */
        public boolean f73378d;

        public b(final int i10) {
            this(new InterfaceC14897t() { // from class: d3.d
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return C12955c.b.m69976d(i10);
                }
            }, new InterfaceC14897t() { // from class: d3.e
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return C12955c.b.m69975c(i10);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ HandlerThread m69975c(int i10) {
            return new HandlerThread(C12955c.m69956v(i10));
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ HandlerThread m69976d(int i10) {
            return new HandlerThread(C12955c.m69955u(i10));
        }

        /* JADX INFO: renamed from: g */
        public static boolean m69977g(C1072a c1072a) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 34) {
                return false;
            }
            return i10 >= 35 || C17549a0.m85626o(c1072a.f4704o);
        }

        @Override // p273d3.InterfaceC12983q.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C12955c mo69978b(InterfaceC12983q.a aVar) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            InterfaceC12985r c12961f;
            int i10;
            String str = aVar.f73439a.f73452a;
            C12955c c12955c = null;
            try {
                C18633r0.m90317a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (this.f73378d && m69977g(aVar.f73441c)) {
                        c12961f = new C12986r0(mediaCodecCreateByCodecName);
                        i10 = 4;
                    } else {
                        c12961f = new C12961f(mediaCodecCreateByCodecName, this.f73377c.get());
                        i10 = 0;
                    }
                    C12955c c12955c2 = new C12955c(mediaCodecCreateByCodecName, this.f73376b.get(), c12961f, aVar.f73444f);
                    try {
                        C18633r0.m90318b();
                        Surface surface = aVar.f73442d;
                        if (surface == null && aVar.f73439a.f73462k && Build.VERSION.SDK_INT >= 35) {
                            i10 |= 8;
                        }
                        c12955c2.m69974x(aVar.f73440b, surface, aVar.f73443e, i10);
                        return c12955c2;
                    } catch (Exception e10) {
                        exc = e10;
                        c12955c = c12955c2;
                        if (c12955c != null) {
                            c12955c.release();
                            throw exc;
                        }
                        if (mediaCodecCreateByCodecName == null) {
                            throw exc;
                        }
                        mediaCodecCreateByCodecName.release();
                        throw exc;
                    }
                } catch (Exception e11) {
                    exc = e11;
                }
            } catch (Exception e12) {
                exc = e12;
                mediaCodecCreateByCodecName = null;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m69980f(boolean z10) {
            this.f73378d = z10;
        }

        public b(InterfaceC14897t<HandlerThread> interfaceC14897t, InterfaceC14897t<HandlerThread> interfaceC14897t2) {
            this.f73376b = interfaceC14897t;
            this.f73377c = interfaceC14897t2;
            this.f73378d = false;
        }
    }
}
