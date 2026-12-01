package p273d3;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import p631t2.C18598a;
import p631t2.C18633r0;
import p692w2.C19649c;

/* JADX INFO: renamed from: d3.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12984q0 implements InterfaceC12983q {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f73446a;

    /* JADX INFO: renamed from: b */
    public final C12979o f73447b;

    /* JADX INFO: renamed from: d3.q0$b */
    public static class b implements InterfaceC12983q.b {
        /* JADX WARN: Code duplicated, block: B:22:0x0045  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [d3.q0$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // p273d3.InterfaceC12983q.b
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: b */
        public InterfaceC12983q mo69978b(InterfaceC12983q.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM70081c = m70081c(aVar);
                try {
                    C18633r0.m90317a("configureCodec");
                    Surface surface = aVar.f73442d;
                    mediaCodecM70081c.configure(aVar.f73440b, surface, aVar.f73443e, (surface == null && aVar.f73439a.f73462k && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    C18633r0.m90318b();
                    C18633r0.m90317a("startCodec");
                    mediaCodecM70081c.start();
                    C18633r0.m90318b();
                    return new C12984q0(mediaCodecM70081c, aVar.f73444f);
                } catch (IOException e10) {
                    e = e10;
                    mediaCodec = mediaCodecM70081c;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                } catch (RuntimeException e11) {
                    e = e11;
                    mediaCodec = mediaCodecM70081c;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e12) {
                e = e12;
            } catch (RuntimeException e13) {
                e = e13;
            }
        }

        /* JADX INFO: renamed from: c */
        public MediaCodec m70081c(InterfaceC12983q.a aVar) throws IOException {
            C18598a.m90016e(aVar.f73439a);
            String str = aVar.f73439a.f73452a;
            C18633r0.m90317a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            C18633r0.m90318b();
            return mediaCodecCreateByCodecName;
        }
    }

    public C12984q0(MediaCodec mediaCodec, C12979o c12979o) {
        this.f73446a = mediaCodec;
        this.f73447b = c12979o;
        if (Build.VERSION.SDK_INT < 35 || c12979o == null) {
            return;
        }
        c12979o.m70035b(mediaCodec);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m70080a(C12984q0 c12984q0, InterfaceC12983q.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        c12984q0.getClass();
        dVar.mo70079a(c12984q0, j10, j11);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: b */
    public MediaFormat mo69958b() {
        return this.f73446a.getOutputFormat();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: c */
    public void mo69959c(int i10, int i11, int i12, long j10, int i13) {
        this.f73446a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: d */
    public void mo69960d(Bundle bundle) {
        this.f73446a.setParameters(bundle);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: e */
    public void mo69961e(int i10) {
        this.f73446a.setVideoScalingMode(i10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: f */
    public ByteBuffer mo69962f(int i10) {
        return this.f73446a.getInputBuffer(i10);
    }

    @Override // p273d3.InterfaceC12983q
    public void flush() {
        this.f73446a.flush();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: g */
    public void mo69963g(Surface surface) {
        this.f73446a.setOutputSurface(surface);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: h */
    public void mo69964h(int i10, int i11, C19649c c19649c, long j10, int i12) {
        this.f73446a.queueSecureInputBuffer(i10, i11, c19649c.m94050a(), j10, i12);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: i */
    public boolean mo69965i() {
        return false;
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: j */
    public void mo69966j(int i10, long j10) {
        this.f73446a.releaseOutputBuffer(i10, j10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: k */
    public int mo69967k() {
        return this.f73446a.dequeueInputBuffer(0L);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: l */
    public int mo69968l(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f73446a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: m */
    public void mo69969m(int i10, boolean z10) {
        this.f73446a.releaseOutputBuffer(i10, z10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: n */
    public ByteBuffer mo69970n(int i10) {
        return this.f73446a.getOutputBuffer(i10);
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: o */
    public void mo69971o() {
        this.f73446a.detachOutputSurface();
    }

    @Override // p273d3.InterfaceC12983q
    /* JADX INFO: renamed from: q */
    public void mo69973q(final InterfaceC12983q.d dVar, Handler handler) {
        this.f73446a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: d3.p0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                C12984q0.m70080a(this.f73437a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // p273d3.InterfaceC12983q
    public void release() {
        C12979o c12979o;
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && i10 < 33) {
                this.f73446a.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (c12979o = this.f73447b) != null) {
                c12979o.m70037d(this.f73446a);
            }
            this.f73446a.release();
        }
    }
}
