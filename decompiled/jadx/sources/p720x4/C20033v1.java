package p720x4;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C1072a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.Locale;
import kg.AbstractC15407z;
import p567q2.C17549a0;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18616j;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.C18647z;
import p647u2.C18947e;
import p694w4.C19657a;
import p694w4.C19659c;
import p694w4.InterfaceC19658b;

/* JADX INFO: renamed from: x4.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20033v1 implements InterfaceC19658b {

    /* JADX INFO: renamed from: h */
    public static final String f99478h = "android.media:" + Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: i */
    public static final AbstractC15407z<String> f99479i = m95110m();

    /* JADX INFO: renamed from: j */
    public static final AbstractC15407z<String> f99480j = AbstractC15407z.m79722F("audio/mp4a-latm", "audio/3gpp", "audio/amr-wb");

    /* JADX INFO: renamed from: a */
    public final MediaMuxer f99481a;

    /* JADX INFO: renamed from: b */
    public final long f99482b;

    /* JADX INFO: renamed from: c */
    public final SparseArray<Long> f99483c;

    /* JADX INFO: renamed from: d */
    public final SparseArray<Long> f99484d;

    /* JADX INFO: renamed from: e */
    public int f99485e;

    /* JADX INFO: renamed from: f */
    public boolean f99486f;

    /* JADX INFO: renamed from: g */
    public boolean f99487g;

    /* JADX INFO: renamed from: x4.v1$b */
    public static final class b implements InterfaceC19658b.a {

        /* JADX INFO: renamed from: a */
        public long f99488a = -9223372036854775807L;

        @Override // p694w4.InterfaceC19658b.a
        /* JADX INFO: renamed from: a */
        public AbstractC15407z<String> mo94079a(int i10) {
            if (i10 == 2) {
                return C20033v1.f99479i;
            }
            return i10 == 1 ? C20033v1.f99480j : AbstractC15407z.m79719C();
        }

        @Override // p694w4.InterfaceC19658b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C20033v1 mo94081c(String str) throws C19659c {
            try {
                return new C20033v1(new MediaMuxer(str, 0), this.f99488a);
            } catch (IOException e10) {
                throw new C19659c("Error creating muxer", e10);
            }
        }
    }

    public C20033v1(MediaMuxer mediaMuxer, long j10) {
        this.f99481a = mediaMuxer;
        this.f99482b = j10;
        this.f99483c = new SparseArray<>();
        this.f99484d = new SparseArray<>();
        this.f99485e = -1;
    }

    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: D */
    public static void m95105D(MediaMuxer mediaMuxer) {
        try {
            mediaMuxer.stop();
        } catch (RuntimeException e10) {
            if (Build.VERSION.SDK_INT < 30) {
                try {
                    Field declaredField = MediaMuxer.class.getDeclaredField("MUXER_STATE_STOPPED");
                    declaredField.setAccessible(true);
                    Integer num = (Integer) C18643w0.m90423h((Integer) declaredField.get(mediaMuxer));
                    num.intValue();
                    Field declaredField2 = MediaMuxer.class.getDeclaredField("mState");
                    declaredField2.setAccessible(true);
                    declaredField2.set(mediaMuxer, num);
                } catch (Exception unused) {
                }
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m95108k(C1072a c1072a) {
        if (c1072a.f4700k != null) {
            return ((Integer) ((Pair) C18598a.m90016e(C18616j.m90166v(c1072a))).second).intValue();
        }
        int iMax = Integer.max(c1072a.f4711v, c1072a.f4712w);
        C18598a.m90018g(iMax <= 7680);
        float f10 = c1072a.f4711v * c1072a.f4712w * c1072a.f4715z;
        if (iMax <= 1280) {
            return f10 <= 2.21184E7f ? 1 : 2;
        }
        if (iMax <= 1920 && f10 <= 4.97664E7f) {
            return 4;
        }
        if (iMax <= 2560 && f10 <= 6.2208E7f) {
            return 8;
        }
        if (iMax > 3840) {
            if (iMax <= 7680) {
                return f10 <= 9.95328E8f ? 1024 : 2048;
            }
            return -1;
        }
        if (f10 <= 1.24416E8f) {
            return 16;
        }
        if (f10 <= 1.990656E8f) {
            return 32;
        }
        if (f10 <= 2.48832E8f) {
            return 64;
        }
        if (f10 <= 3.981312E8f) {
            return 128;
        }
        return f10 <= 4.97664E8f ? 256 : 512;
    }

    /* JADX INFO: renamed from: l */
    public static int m95109l() {
        return 256;
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC15407z<String> m95110m() {
        AbstractC15407z.a aVarM79744j = new AbstractC15407z.a().m79744j("video/avc", "video/3gpp", "video/mp4v-es");
        aVarM79744j.mo79454a("video/hevc");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            aVarM79744j.mo79454a("video/dolby-vision");
        }
        if (i10 >= 34) {
            aVarM79744j.mo79454a("video/av01");
        }
        if (i10 >= 36) {
            aVarM79744j.mo79454a("video/apv");
        }
        return aVarM79744j.m79747m();
    }

    @Override // p694w4.InterfaceC19658b
    /* JADX INFO: renamed from: O0 */
    public void mo94076O0(int i10, ByteBuffer byteBuffer, C19657a c19657a) throws C19659c {
        long j10 = c19657a.f98273a;
        long j11 = this.f99482b;
        if (j11 != -9223372036854775807L && i10 == this.f99485e && j10 > j11) {
            C18642w.m90344i("FrameworkMuxer", String.format(Locale.US, "Skipped sample with presentation time (%d) > video duration (%d)", Long.valueOf(j10), Long.valueOf(this.f99482b)));
            return;
        }
        if (!this.f99486f) {
            if (Build.VERSION.SDK_INT < 30 && j10 < 0) {
                this.f99484d.put(i10, Long.valueOf(-j10));
            }
            m95111n();
        }
        long jLongValue = this.f99484d.get(i10, 0L).longValue();
        long j12 = j10 + jLongValue;
        boolean z10 = true;
        C18598a.m90019h(true, "Samples not in presentation order (" + j12 + " < " + (C18643w0.m90440p(this.f99483c, i10) ? this.f99483c.get(i10).longValue() : 0L) + ") unsupported on this API version");
        this.f99483c.put(i10, Long.valueOf(j12));
        if (jLongValue != 0 && j12 < 0) {
            z10 = false;
        }
        C18598a.m90019h(z10, String.format(Locale.US, "Sample presentation time (%d) < first sample presentation time (%d). Ensure the first sample has the smallest timestamp when using the negative PTS workaround.", Long.valueOf(j12 - jLongValue), Long.valueOf(-jLongValue)));
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(byteBuffer.position(), c19657a.f98274b, j12, C19961e3.m94734e(c19657a.f98275c));
        try {
            this.f99481a.writeSampleData(i10, byteBuffer, bufferInfo);
        } catch (RuntimeException e10) {
            throw new C19659c("Failed to write sample for presentationTimeUs=" + j12 + ", size=" + c19657a.f98274b, e10);
        }
    }

    @Override // p694w4.InterfaceC19658b, java.lang.AutoCloseable
    public void close() throws C19659c {
        if (this.f99487g) {
            return;
        }
        if (!this.f99486f) {
            m95111n();
        }
        long j10 = this.f99482b;
        if (j10 != -9223372036854775807L && this.f99485e != -1) {
            mo94076O0(this.f99485e, ByteBuffer.allocateDirect(0), new C19657a(j10, 0, 4));
        }
        this.f99486f = false;
        try {
            try {
                m95105D(this.f99481a);
                this.f99481a.release();
                this.f99487g = true;
            } catch (RuntimeException e10) {
                throw new C19659c("Failed to stop the MediaMuxer", e10);
            }
        } catch (Throwable th2) {
            this.f99481a.release();
            this.f99487g = true;
            throw th2;
        }
    }

    @Override // p694w4.InterfaceC19658b
    /* JADX INFO: renamed from: k1 */
    public int mo94077k1(C1072a c1072a) throws C19659c {
        MediaFormat mediaFormatCreateAudioFormat;
        String str = (String) C18598a.m90016e(c1072a.f4704o);
        boolean zM85626o = C17549a0.m85626o(str);
        if (zM85626o) {
            mediaFormatCreateAudioFormat = MediaFormat.createVideoFormat(str, c1072a.f4711v, c1072a.f4712w);
            C18647z.m90490n(mediaFormatCreateAudioFormat, c1072a.f4677E);
            if (str.equals("video/dolby-vision") && Build.VERSION.SDK_INT >= 33) {
                mediaFormatCreateAudioFormat.setInteger("profile", m95109l());
                mediaFormatCreateAudioFormat.setInteger(MapBundleKey.MapObjKey.OBJ_LEVEL, m95108k(c1072a));
            }
            try {
                this.f99481a.setOrientationHint(c1072a.f4673A);
            } catch (RuntimeException e10) {
                throw new C19659c("Failed to set orientation hint with rotationDegrees=" + c1072a.f4673A, e10);
            }
        } else {
            mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, c1072a.f4680H, c1072a.f4679G);
            C18647z.m90495s(mediaFormatCreateAudioFormat, C11807bt.f67003N, c1072a.f4693d);
        }
        C18647z.m90497u(mediaFormatCreateAudioFormat, c1072a.f4707r);
        try {
            int iAddTrack = this.f99481a.addTrack(mediaFormatCreateAudioFormat);
            if (zM85626o) {
                this.f99485e = iAddTrack;
            }
            return iAddTrack;
        } catch (RuntimeException e11) {
            throw new C19659c("Failed to add track with format=" + c1072a, e11);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m95111n() throws C19659c {
        try {
            this.f99481a.start();
            this.f99486f = true;
        } catch (RuntimeException e10) {
            throw new C19659c("Failed to start the muxer", e10);
        }
    }

    @Override // p694w4.InterfaceC19658b
    /* JADX INFO: renamed from: n0 */
    public void mo94078n0(C17593z.a aVar) {
        if (aVar instanceof C18947e) {
            C18947e c18947e = (C18947e) aVar;
            this.f99481a.setLocation(c18947e.f96217a, c18947e.f96218b);
        }
    }
}
