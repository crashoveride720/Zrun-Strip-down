package p413jc;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.baidu.p055ar.C3007c0;
import java.nio.ByteBuffer;
import p416jg.InterfaceC14897t;
import p456ld.C15699k0;
import p701wb.C19688c;

/* JADX INFO: renamed from: jc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14816b implements InterfaceC14826l {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f80723a;

    /* JADX INFO: renamed from: b */
    public final C14821g f80724b;

    /* JADX INFO: renamed from: c */
    public final C14819e f80725c;

    /* JADX INFO: renamed from: d */
    public final boolean f80726d;

    /* JADX INFO: renamed from: e */
    public final boolean f80727e;

    /* JADX INFO: renamed from: f */
    public boolean f80728f;

    /* JADX INFO: renamed from: g */
    public int f80729g;

    public C14816b(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z10, boolean z11) {
        this.f80723a = mediaCodec;
        this.f80724b = new C14821g(handlerThread);
        this.f80725c = new C14819e(mediaCodec, handlerThread2);
        this.f80726d = z10;
        this.f80727e = z11;
        this.f80729g = 0;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m76846o(C14816b c14816b, InterfaceC14826l.c cVar, MediaCodec mediaCodec, long j10, long j11) {
        c14816b.getClass();
        cVar.mo76926a(c14816b, j10, j11);
    }

    /* JADX INFO: renamed from: s */
    public static String m76850s(int i10) {
        return m76852u(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: renamed from: t */
    public static String m76851t(int i10) {
        return m76852u(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* JADX INFO: renamed from: u */
    public static String m76852u(int i10, String str) {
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

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: a */
    public void mo76853a(final InterfaceC14826l.c cVar, Handler handler) {
        m76868w();
        this.f80723a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: jc.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                C14816b.m76846o(this.f80721a, cVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: b */
    public MediaFormat mo76854b() {
        return this.f80724b.m76898g();
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: c */
    public void mo76855c(int i10, int i11, int i12, long j10, int i13) {
        this.f80725c.m76886m(i10, i11, i12, j10, i13);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: d */
    public void mo76856d(Bundle bundle) {
        m76868w();
        this.f80723a.setParameters(bundle);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: e */
    public void mo76857e(int i10) {
        m76868w();
        this.f80723a.setVideoScalingMode(i10);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: f */
    public ByteBuffer mo76858f(int i10) {
        return this.f80723a.getInputBuffer(i10);
    }

    @Override // p413jc.InterfaceC14826l
    public void flush() {
        this.f80725c.m76883i();
        this.f80723a.flush();
        boolean z10 = this.f80727e;
        C14821g c14821g = this.f80724b;
        if (!z10) {
            c14821g.m76896e(this.f80723a);
        } else {
            c14821g.m76896e(null);
            this.f80723a.start();
        }
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: g */
    public void mo76859g(Surface surface) {
        m76868w();
        this.f80723a.setOutputSurface(surface);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: h */
    public void mo76860h(int i10, int i11, C19688c c19688c, long j10, int i12) {
        this.f80725c.m76887n(i10, i11, c19688c, j10, i12);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: i */
    public boolean mo76861i() {
        return false;
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: j */
    public void mo76862j(int i10, long j10) {
        this.f80723a.releaseOutputBuffer(i10, j10);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: k */
    public int mo76863k() {
        return this.f80724b.m76894c();
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: l */
    public int mo76864l(MediaCodec.BufferInfo bufferInfo) {
        return this.f80724b.m76895d(bufferInfo);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: m */
    public void mo76865m(int i10, boolean z10) {
        this.f80723a.releaseOutputBuffer(i10, z10);
    }

    @Override // p413jc.InterfaceC14826l
    /* JADX INFO: renamed from: n */
    public ByteBuffer mo76866n(int i10) {
        return this.f80723a.getOutputBuffer(i10);
    }

    @Override // p413jc.InterfaceC14826l
    public void release() {
        try {
            if (this.f80729g == 1) {
                this.f80725c.m76888p();
                this.f80724b.m76906o();
            }
            this.f80729g = 2;
        } finally {
            if (!this.f80728f) {
                this.f80723a.release();
                this.f80728f = true;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m76867v(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        this.f80724b.m76899h(this.f80723a);
        C15699k0.m80559a("configureCodec");
        this.f80723a.configure(mediaFormat, surface, mediaCrypto, i10);
        C15699k0.m80561c();
        this.f80725c.m76889q();
        C15699k0.m80559a("startCodec");
        this.f80723a.start();
        C15699k0.m80561c();
        this.f80729g = 1;
    }

    /* JADX INFO: renamed from: w */
    public final void m76868w() {
        if (this.f80726d) {
            try {
                this.f80725c.m76890r();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                C3007c0.m13286a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: jc.b$b */
    public static final class b implements InterfaceC14826l.b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC14897t<HandlerThread> f80730a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC14897t<HandlerThread> f80731b;

        /* JADX INFO: renamed from: c */
        public final boolean f80732c;

        /* JADX INFO: renamed from: d */
        public final boolean f80733d;

        public b(final int i10, boolean z10, boolean z11) {
            this(new InterfaceC14897t() { // from class: jc.c
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return C14816b.b.m76869b(i10);
                }
            }, new InterfaceC14897t() { // from class: jc.d
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return C14816b.b.m76870c(i10);
                }
            }, z10, z11);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ HandlerThread m76869b(int i10) {
            return new HandlerThread(C14816b.m76850s(i10));
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ HandlerThread m76870c(int i10) {
            return new HandlerThread(C14816b.m76851t(i10));
        }

        @Override // p413jc.InterfaceC14826l.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C14816b mo76871a(InterfaceC14826l.a aVar) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            String str = aVar.f80780a.f80788a;
            C14816b c14816b = null;
            try {
                String strValueOf = String.valueOf(str);
                C15699k0.m80559a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    C14816b c14816b2 = new C14816b(mediaCodecCreateByCodecName, this.f80730a.get(), this.f80731b.get(), this.f80732c, this.f80733d);
                    try {
                        C15699k0.m80561c();
                        c14816b2.m76867v(aVar.f80781b, aVar.f80783d, aVar.f80784e, aVar.f80785f);
                        return c14816b2;
                    } catch (Exception e10) {
                        exc = e10;
                        c14816b = c14816b2;
                        if (c14816b != null) {
                            c14816b.release();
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

        public b(InterfaceC14897t<HandlerThread> interfaceC14897t, InterfaceC14897t<HandlerThread> interfaceC14897t2, boolean z10, boolean z11) {
            this.f80730a = interfaceC14897t;
            this.f80731b = interfaceC14897t2;
            this.f80732c = z10;
            this.f80733d = z11;
        }
    }
}
