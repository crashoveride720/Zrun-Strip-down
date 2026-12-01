package p720x4;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p567q2.C17549a0;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18633r0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.C18647z;
import p692w2.C19652f;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.p */
/* JADX INFO: loaded from: classes.dex */
public final class C20007p implements InterfaceC19977i {

    /* JADX INFO: renamed from: a */
    public final MediaCodec.BufferInfo f99294a;

    /* JADX INFO: renamed from: b */
    public final MediaFormat f99295b;

    /* JADX INFO: renamed from: c */
    public final C1072a f99296c;

    /* JADX INFO: renamed from: d */
    public final MediaCodec f99297d;

    /* JADX INFO: renamed from: e */
    public final Surface f99298e;

    /* JADX INFO: renamed from: f */
    public final int f99299f;

    /* JADX INFO: renamed from: g */
    public final boolean f99300g;

    /* JADX INFO: renamed from: h */
    public final boolean f99301h;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f99302i;

    /* JADX INFO: renamed from: j */
    public C1072a f99303j;

    /* JADX INFO: renamed from: k */
    public ByteBuffer f99304k;

    /* JADX INFO: renamed from: l */
    public int f99305l;

    /* JADX INFO: renamed from: m */
    public int f99306m;

    /* JADX INFO: renamed from: n */
    public boolean f99307n;

    /* JADX INFO: renamed from: o */
    public boolean f99308o;

    /* JADX INFO: renamed from: x4.p$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m94977a(MediaCodec mediaCodec) {
            return mediaCodec.getCanonicalName();
        }
    }

    public C20007p(Context context, C1072a c1072a, MediaFormat mediaFormat, String str, boolean z10, Surface surface) throws C20013q1 {
        Exception exc;
        MediaCodec mediaCodecCreateByCodecName;
        this.f99296c = c1072a;
        this.f99295b = mediaFormat;
        this.f99300g = z10;
        boolean zM85626o = C17549a0.m85626o((String) C18598a.m90016e(c1072a.f4704o));
        this.f99301h = zM85626o;
        this.f99294a = new MediaCodec.BufferInfo();
        this.f99305l = -1;
        this.f99306m = -1;
        this.f99302i = new AtomicBoolean();
        C19874l.m94508d(z10, zM85626o, "InputFormat", -9223372036854775807L, "%s", c1072a);
        boolean zM94970t = m94970t(mediaFormat);
        Surface surfaceCreateInputSurface = null;
        try {
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                m94967n(mediaCodecCreateByCodecName, mediaFormat, z10, surface);
                if (zM94970t) {
                    C18598a.m90013b(m94970t(mediaCodecCreateByCodecName.getInputFormat()), "Tone-mapping requested but not supported by the decoder.");
                }
                if (zM85626o && !z10) {
                    surfaceCreateInputSurface = mediaCodecCreateByCodecName.createInputSurface();
                }
                m94971w(mediaCodecCreateByCodecName);
                this.f99297d = mediaCodecCreateByCodecName;
                this.f99298e = surfaceCreateInputSurface;
                this.f99299f = C18643w0.m90400Z(context);
            } catch (Exception e10) {
                exc = e10;
                C18642w.m90338c("DefaultCodec", "MediaCodec error", exc);
                if (surfaceCreateInputSurface != null) {
                    surfaceCreateInputSurface.release();
                }
                if (mediaCodecCreateByCodecName != null) {
                    mediaCodecCreateByCodecName.release();
                }
                throw m94969p(mediaFormat, this.f99301h, z10, exc, ((exc instanceof IOException) || (exc instanceof MediaCodec.CodecException)) ? z10 ? 3001 : 4001 : exc instanceof IllegalArgumentException ? z10 ? 3003 : 4003 : 1001, str);
            }
        } catch (Exception e11) {
            exc = e11;
            mediaCodecCreateByCodecName = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m94967n(MediaCodec mediaCodec, MediaFormat mediaFormat, boolean z10, Surface surface) {
        C18633r0.m90317a("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, !z10 ? 1 : 0);
        C18633r0.m90318b();
    }

    /* JADX INFO: renamed from: o */
    public static C1072a m94968o(MediaFormat mediaFormat, boolean z10, C17593z c17593z) {
        C1072a c1072aM90477a = C18647z.m90477a(mediaFormat);
        C1072a.b bVarM5482r0 = c1072aM90477a.m5405b().m5482r0(c17593z);
        if (z10 && c1072aM90477a.f4681I == -1 && Objects.equals(c1072aM90477a.f4704o, "audio/raw")) {
            bVarM5482r0.m5483s0(2);
        }
        return bVarM5482r0.m5454P();
    }

    /* JADX INFO: renamed from: p */
    public static C20013q1 m94969p(MediaFormat mediaFormat, boolean z10, boolean z11, Exception exc, int i10, String str) {
        return C20013q1.m95011c(exc, i10, new C20013q1.a(mediaFormat.toString(), z10, z11, str));
    }

    /* JADX INFO: renamed from: t */
    public static boolean m94970t(MediaFormat mediaFormat) {
        return Build.VERSION.SDK_INT >= 31 && C18647z.m90483g(mediaFormat, "color-transfer-request", 0) == 3;
    }

    /* JADX INFO: renamed from: w */
    public static void m94971w(MediaCodec mediaCodec) {
        C18633r0.m90317a("startCodec");
        mediaCodec.start();
        C18633r0.m90318b();
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: a */
    public boolean mo94823a() {
        return this.f99308o && this.f99306m == -1;
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: b */
    public C1072a mo94824b() throws C20013q1 {
        m94975u(false);
        return this.f99303j;
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: c */
    public C1072a mo94825c() throws C20013q1 {
        try {
            return m94968o(this.f99297d.getInputFormat(), this.f99300g, this.f99296c.f4701l);
        } catch (RuntimeException e10) {
            C18642w.m90338c("DefaultCodec", "MediaCodec error", e10);
            throw m94972q(e10);
        }
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: d */
    public Surface mo94826d() {
        return (Surface) C18598a.m90020i(this.f99298e);
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: e */
    public void mo94827e(C19652f c19652f) throws C20013q1 {
        int iPosition;
        int iRemaining;
        int i10;
        int i11;
        int i12;
        long j10;
        boolean z10 = true;
        C18598a.m90019h(!this.f99307n, "Input buffer can not be queued after the input stream has ended.");
        ByteBuffer byteBuffer = c19652f.f98245d;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            iPosition = 0;
            iRemaining = 0;
        } else {
            iPosition = c19652f.f98245d.position();
            iRemaining = c19652f.f98245d.remaining();
        }
        long j11 = c19652f.f98247f;
        if (c19652f.m94044l()) {
            this.f99307n = true;
            m94973r("InputEnded", Long.MIN_VALUE);
            if (this.f99300g) {
                ByteBuffer byteBuffer2 = c19652f.f98245d;
                if (byteBuffer2 != null && byteBuffer2.hasRemaining()) {
                    z10 = false;
                }
                C18598a.m90018g(z10);
                j11 = 0;
                i10 = 0;
                i12 = 0;
            } else {
                i10 = iPosition;
                i12 = iRemaining;
            }
            j10 = j11;
            i11 = 4;
        } else {
            i10 = iPosition;
            i11 = 0;
            i12 = iRemaining;
            j10 = j11;
        }
        try {
            this.f99297d.queueInputBuffer(this.f99305l, i10, i12, j10, i11);
            m94974s("AcceptedInput", j10, "bytes=%s", Integer.valueOf(i12));
            this.f99305l = -1;
            c19652f.f98245d = null;
        } catch (RuntimeException e10) {
            C18642w.m90338c("DefaultCodec", "MediaCodec error", e10);
            throw m94972q(e10);
        }
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: f */
    public boolean mo94828f(C19652f c19652f) throws C20013q1 {
        if (this.f99307n) {
            return false;
        }
        if (this.f99305l < 0) {
            try {
                int iDequeueInputBuffer = this.f99297d.dequeueInputBuffer(0L);
                this.f99305l = iDequeueInputBuffer;
                if (iDequeueInputBuffer < 0) {
                    return false;
                }
                try {
                    c19652f.f98245d = this.f99297d.getInputBuffer(iDequeueInputBuffer);
                    c19652f.mo9047f();
                } catch (RuntimeException e10) {
                    C18642w.m90338c("DefaultCodec", "MediaCodec error", e10);
                    throw m94972q(e10);
                }
            } catch (RuntimeException e11) {
                C18642w.m90338c("DefaultCodec", "MediaCodec error", e11);
                throw m94972q(e11);
            }
        }
        C18598a.m90016e(c19652f.f98245d);
        return true;
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: g */
    public void mo94829g(long j10) throws C20013q1 {
        m94976v(true, j10);
    }

    @Override // p720x4.InterfaceC19977i
    public String getName() {
        int i10 = Build.VERSION.SDK_INT;
        MediaCodec mediaCodec = this.f99297d;
        return i10 >= 29 ? a.m94977a(mediaCodec) : mediaCodec.getName();
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: h */
    public MediaCodec.BufferInfo mo94830h() throws C20013q1 {
        if (m94975u(false)) {
            return this.f99294a;
        }
        return null;
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: i */
    public void mo94831i(boolean z10) throws C20013q1 {
        m94976v(z10, ((MediaCodec.BufferInfo) C18598a.m90020i(this.f99294a)).presentationTimeUs);
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: j */
    public void mo94832j() throws C20013q1 {
        if (!this.f99302i.get()) {
            try {
                Thread.sleep(30L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        m94973r("InputEnded", Long.MIN_VALUE);
        try {
            this.f99297d.signalEndOfInputStream();
        } catch (RuntimeException e10) {
            C18642w.m90338c("DefaultCodec", "MediaCodec error", e10);
            throw m94972q(e10);
        }
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: k */
    public ByteBuffer mo94833k() throws C20013q1 {
        if (!m94975u(true)) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = this.f99294a;
        m94974s("ProducedOutput", bufferInfo.presentationTimeUs, "bytesOutput=%s", Integer.valueOf(bufferInfo.size));
        return this.f99304k;
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: l */
    public int mo94834l() {
        return this.f99299f;
    }

    @Override // p720x4.InterfaceC19977i
    /* JADX INFO: renamed from: m */
    public C1072a mo94835m() {
        return this.f99296c;
    }

    /* JADX INFO: renamed from: q */
    public final C20013q1 m94972q(Exception exc) {
        MediaFormat mediaFormat = this.f99295b;
        boolean z10 = this.f99301h;
        boolean z11 = this.f99300g;
        return m94969p(mediaFormat, z10, z11, exc, z11 ? 3002 : 4002, getName());
    }

    /* JADX INFO: renamed from: r */
    public final void m94973r(String str, long j10) {
        m94974s(str, j10, "", new Object[0]);
    }

    @Override // p720x4.InterfaceC19977i
    public void release() {
        this.f99304k = null;
        Surface surface = this.f99298e;
        if (surface != null) {
            surface.release();
        }
        this.f99297d.release();
    }

    /* JADX INFO: renamed from: s */
    public final void m94974s(String str, long j10, String str2, Object... objArr) {
        C19874l.m94508d(this.f99300g, this.f99301h, str, j10, str2, objArr);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m94975u(boolean z10) throws C20013q1 {
        if (this.f99306m >= 0) {
            return true;
        }
        if (this.f99308o) {
            return false;
        }
        try {
            int iDequeueOutputBuffer = this.f99297d.dequeueOutputBuffer(this.f99294a, 0L);
            this.f99306m = iDequeueOutputBuffer;
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -2) {
                    this.f99303j = m94968o(this.f99297d.getOutputFormat(), this.f99300g, this.f99296c.f4701l);
                    if (this.f99300g && Objects.equals(this.f99296c.f4704o, "audio/raw")) {
                        this.f99303j = this.f99303j.m5405b().m5458T(this.f99296c.f4679G).m5483s0(this.f99296c.f4681I).m5454P();
                    }
                    if (!this.f99300g && this.f99301h) {
                        this.f99302i.set(true);
                    }
                    m94974s("OutputFormat", this.f99294a.presentationTimeUs, "%s", this.f99303j);
                }
                return false;
            }
            if ((this.f99294a.flags & 4) != 0) {
                this.f99308o = true;
                m94973r("OutputEnded", Long.MIN_VALUE);
                MediaCodec.BufferInfo bufferInfo = this.f99294a;
                if (bufferInfo.size == 0) {
                    mo94831i(false);
                    return false;
                }
                bufferInfo.flags &= -5;
            }
            if ((this.f99294a.flags & 2) != 0) {
                mo94831i(false);
                return false;
            }
            if (z10) {
                try {
                    ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(this.f99297d.getOutputBuffer(this.f99306m));
                    this.f99304k = byteBuffer;
                    byteBuffer.position(this.f99294a.offset);
                    ByteBuffer byteBuffer2 = this.f99304k;
                    MediaCodec.BufferInfo bufferInfo2 = this.f99294a;
                    byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                } catch (RuntimeException e10) {
                    C18642w.m90338c("DefaultCodec", "MediaCodec error", e10);
                    throw m94972q(e10);
                }
            }
            return true;
        } catch (RuntimeException e11) {
            C18642w.m90338c("DefaultCodec", "MediaCodec error", e11);
            throw m94972q(e11);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m94976v(boolean z10, long j10) throws C20013q1 {
        this.f99304k = null;
        MediaCodec mediaCodec = this.f99297d;
        try {
            if (z10) {
                mediaCodec.releaseOutputBuffer(this.f99306m, 1000 * j10);
                m94973r("ProducedOutput", j10);
            } else {
                mediaCodec.releaseOutputBuffer(this.f99306m, false);
            }
            this.f99306m = -1;
        } catch (RuntimeException e10) {
            C18642w.m90338c("DefaultCodec", "MediaCodec error", e10);
            throw m94972q(e10);
        }
    }
}
