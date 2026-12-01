package p413jc;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import p456ld.C15678a;
import p456ld.C15699k0;
import p456ld.C15703m0;
import p701wb.C19688c;

/* JADX INFO: renamed from: jc.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C14838x implements InterfaceC14826l {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f80888a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer[] f80889b;

    /* JADX INFO: renamed from: c */
    public ByteBuffer[] f80890c;

    /* JADX INFO: renamed from: jc.x$b */
    public static class b implements InterfaceC14826l.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [jc.x$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // p413jc.InterfaceC14826l.b
        /* JADX INFO: renamed from: a */
        public InterfaceC14826l mo76871a(InterfaceC14826l.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM77092b = m77092b(aVar);
                try {
                    C15699k0.m80559a("configureCodec");
                    mediaCodecM77092b.configure(aVar.f80781b, aVar.f80783d, aVar.f80784e, aVar.f80785f);
                    C15699k0.m80561c();
                    C15699k0.m80559a("startCodec");
                    mediaCodecM77092b.start();
                    C15699k0.m80561c();
                    return new C14838x(mediaCodecM77092b);
                } catch (IOException | RuntimeException e10) {
                    e = e10;
                    mediaCodec = mediaCodecM77092b;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (RuntimeException e12) {
                e = e12;
            }
        }

        /* JADX INFO: renamed from: b */
        public MediaCodec m77092b(InterfaceC14826l.a aVar) throws IOException {
            C15678a.m80393e(aVar.f80780a);
            String str = aVar.f80780a.f80788a;
            String strValueOf = String.valueOf(str);
            C15699k0.m80559a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            C15699k0.m80561c();
            return mediaCodecCreateByCodecName;
        }
    }

    public C14838x(MediaCodec mediaCodec) {
        this.f80888a = mediaCodec;
        if (C15703m0.f83822a < 21) {
            this.f80889b = mediaCodec.getInputBuffers();
            this.f80890c = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m77091o(C14838x c14838x, InterfaceC14826l.c cVar, MediaCodec mediaCodec, long j10, long j11) {
        c14838x.getClass();
        cVar.mo76926a(c14838x, j10, j11);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: a */
    public void mo76853a(final InterfaceC14826l.c cVar, Handler handler) {
        this.f80888a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: jc.w
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                C14838x.m77091o(this.f80886a, cVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: b */
    public MediaFormat mo76854b() {
        return this.f80888a.getOutputFormat();
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: c */
    public void mo76855c(int i10, int i11, int i12, long j10, int i13) {
        this.f80888a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: d */
    public void mo76856d(Bundle bundle) {
        this.f80888a.setParameters(bundle);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: e */
    public void mo76857e(int i10) {
        this.f80888a.setVideoScalingMode(i10);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: f */
    public ByteBuffer mo76858f(int i10) {
        return C15703m0.f83822a >= 21 ? this.f80888a.getInputBuffer(i10) : ((ByteBuffer[]) C15703m0.m80634j(this.f80889b))[i10];
    }

    @Override // p413jc.InterfaceC14826l
    public void flush() {
        this.f80888a.flush();
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: g */
    public void mo76859g(Surface surface) {
        this.f80888a.setOutputSurface(surface);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: h */
    public void mo76860h(int i10, int i11, C19688c c19688c, long j10, int i12) {
        this.f80888a.queueSecureInputBuffer(i10, i11, c19688c.m94177a(), j10, i12);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: i */
    public boolean mo76861i() {
        return false;
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: j */
    public void mo76862j(int i10, long j10) {
        this.f80888a.releaseOutputBuffer(i10, j10);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: k */
    public int mo76863k() {
        return this.f80888a.dequeueInputBuffer(0L);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: l */
    public int mo76864l(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f80888a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && C15703m0.f83822a < 21) {
                this.f80890c = this.f80888a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: m */
    public void mo76865m(int i10, boolean z10) {
        this.f80888a.releaseOutputBuffer(i10, z10);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: n */
    public ByteBuffer mo76866n(int i10) {
        return C15703m0.f83822a >= 21 ? this.f80888a.getOutputBuffer(i10) : ((ByteBuffer[]) C15703m0.m80634j(this.f80890c))[i10];
    }

    @Override // p413jc.InterfaceC14826l
    public void release() {
        this.f80889b = null;
        this.f80890c = null;
        this.f80888a.release();
    }
}
