package p004a3;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C1072a;
import com.google.gson.C10590a;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kg.AbstractC15379l1;
import kg.AbstractC15407z;
import p472m3.C15861b;
import p472m3.C15863c;
import p472m3.C15870f0;
import p472m3.C15874h0;
import p472m3.C15887o;
import p472m3.C15895s;
import p567q2.C17549a0;
import p567q2.C17550b;
import p567q2.C17558f;
import p567q2.C17559f0;
import p593r2.C17978f;
import p593r2.C17985m;
import p593r2.C17989q;
import p593r2.InterfaceC17979g;
import p593r2.InterfaceC17980h;
import p614rp.C18246q0;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p745y2.InterfaceC20477q0;
import p771z2.C20942a4;

/* JADX INFO: renamed from: a3.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0103p0 implements InterfaceC0122z {

    /* JADX INFO: renamed from: q0 */
    public static boolean f322q0 = false;

    /* JADX INFO: renamed from: r0 */
    public static final Object f323r0 = new Object();

    /* JADX INFO: renamed from: s0 */
    public static ScheduledExecutorService f324s0;

    /* JADX INFO: renamed from: t0 */
    public static int f325t0;

    /* JADX INFO: renamed from: A */
    public C0079e f326A;

    /* JADX INFO: renamed from: B */
    public C0088i f327B;

    /* JADX INFO: renamed from: C */
    public l f328C;

    /* JADX INFO: renamed from: D */
    public C17550b f329D;

    /* JADX INFO: renamed from: E */
    public k f330E;

    /* JADX INFO: renamed from: F */
    public k f331F;

    /* JADX INFO: renamed from: G */
    public C17559f0 f332G;

    /* JADX INFO: renamed from: H */
    public boolean f333H;

    /* JADX INFO: renamed from: I */
    public ByteBuffer f334I;

    /* JADX INFO: renamed from: J */
    public int f335J;

    /* JADX INFO: renamed from: K */
    public long f336K;

    /* JADX INFO: renamed from: L */
    public long f337L;

    /* JADX INFO: renamed from: M */
    public long f338M;

    /* JADX INFO: renamed from: N */
    public long f339N;

    /* JADX INFO: renamed from: O */
    public int f340O;

    /* JADX INFO: renamed from: P */
    public boolean f341P;

    /* JADX INFO: renamed from: Q */
    public boolean f342Q;

    /* JADX INFO: renamed from: R */
    public long f343R;

    /* JADX INFO: renamed from: S */
    public float f344S;

    /* JADX INFO: renamed from: T */
    public ByteBuffer f345T;

    /* JADX INFO: renamed from: U */
    public int f346U;

    /* JADX INFO: renamed from: V */
    public ByteBuffer f347V;

    /* JADX INFO: renamed from: W */
    public boolean f348W;

    /* JADX INFO: renamed from: X */
    public boolean f349X;

    /* JADX INFO: renamed from: Y */
    public boolean f350Y;

    /* JADX INFO: renamed from: Z */
    public boolean f351Z;

    /* JADX INFO: renamed from: a */
    public final Context f352a;

    /* JADX INFO: renamed from: a0 */
    public boolean f353a0;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17980h f354b;

    /* JADX INFO: renamed from: b0 */
    public int f355b0;

    /* JADX INFO: renamed from: c */
    public final boolean f356c;

    /* JADX INFO: renamed from: c0 */
    public boolean f357c0;

    /* JADX INFO: renamed from: d */
    public final C0074c0 f358d;

    /* JADX INFO: renamed from: d0 */
    public C17558f f359d0;

    /* JADX INFO: renamed from: e */
    public final C0081e1 f360e;

    /* JADX INFO: renamed from: e0 */
    public C0090j f361e0;

    /* JADX INFO: renamed from: f */
    public final C17989q f362f;

    /* JADX INFO: renamed from: f0 */
    public boolean f363f0;

    /* JADX INFO: renamed from: g */
    public final C0078d1 f364g;

    /* JADX INFO: renamed from: g0 */
    public long f365g0;

    /* JADX INFO: renamed from: h */
    public final AbstractC15407z<InterfaceC17979g> f366h;

    /* JADX INFO: renamed from: h0 */
    public long f367h0;

    /* JADX INFO: renamed from: i */
    public final C0071b0 f368i;

    /* JADX INFO: renamed from: i0 */
    public boolean f369i0;

    /* JADX INFO: renamed from: j */
    public final ArrayDeque<k> f370j;

    /* JADX INFO: renamed from: j0 */
    public boolean f371j0;

    /* JADX INFO: renamed from: k */
    public final boolean f372k;

    /* JADX INFO: renamed from: k0 */
    public Looper f373k0;

    /* JADX INFO: renamed from: l */
    public int f374l;

    /* JADX INFO: renamed from: l0 */
    public long f375l0;

    /* JADX INFO: renamed from: m */
    public o f376m;

    /* JADX INFO: renamed from: m0 */
    public long f377m0;

    /* JADX INFO: renamed from: n */
    public final m<InterfaceC0122z.c> f378n;

    /* JADX INFO: renamed from: n0 */
    public Handler f379n0;

    /* JADX INFO: renamed from: o */
    public final m<InterfaceC0122z.f> f380o;

    /* JADX INFO: renamed from: o0 */
    public Context f381o0;

    /* JADX INFO: renamed from: p */
    public final e f382p;

    /* JADX INFO: renamed from: p0 */
    public boolean f383p0;

    /* JADX INFO: renamed from: q */
    public final d f384q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC20477q0.a f385r;

    /* JADX INFO: renamed from: s */
    public final f f386s;

    /* JADX INFO: renamed from: t */
    public final int f387t;

    /* JADX INFO: renamed from: u */
    public C20942a4 f388u;

    /* JADX INFO: renamed from: v */
    public InterfaceC0122z.d f389v;

    /* JADX INFO: renamed from: w */
    public h f390w;

    /* JADX INFO: renamed from: x */
    public h f391x;

    /* JADX INFO: renamed from: y */
    public C17978f f392y;

    /* JADX INFO: renamed from: z */
    public AudioTrack f393z;

    /* JADX INFO: renamed from: a3.p0$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static long m499a(AudioTrack audioTrack, h hVar) {
            return hVar.f409c == 0 ? hVar.m521d(audioTrack.getBufferSizeInFrames()) : C18643w0.m90397X0(audioTrack.getBufferSizeInFrames(), 1000000L, C0103p0.m425Y(hVar.f413g), RoundingMode.DOWN);
        }

        /* JADX INFO: renamed from: b */
        public static void m500b(AudioTrack audioTrack, C0090j c0090j) {
            audioTrack.setPreferredDevice(c0090j == null ? null : c0090j.f296a);
        }
    }

    /* JADX INFO: renamed from: a3.p0$c */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static void m501a(AudioTrack audioTrack, C20942a4 c20942a4) {
            LogSessionId logSessionIdM98145a = c20942a4.m98145a();
            if (logSessionIdM98145a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM98145a);
        }
    }

    /* JADX INFO: renamed from: a3.p0$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        C0092k mo379a(C1072a c1072a, C17550b c17550b);
    }

    /* JADX INFO: renamed from: a3.p0$e */
    public interface e {

        /* JADX INFO: renamed from: a */
        public static final e f394a = new C0115v0.a().m553h();

        /* JADX INFO: renamed from: a */
        int mo502a(int i10, int i11, int i12, int i13, int i14, int i15, double d10);
    }

    /* JADX INFO: renamed from: a3.p0$f */
    public interface f {

        /* JADX INFO: renamed from: a */
        public static final f f395a = new C0121y0();

        /* JADX INFO: renamed from: a */
        default int m503a(int i10) {
            return C18643w0.m90370K(i10);
        }

        /* JADX INFO: renamed from: b */
        AudioTrack mo504b(InterfaceC0122z.a aVar, C17550b c17550b, int i10, Context context);
    }

    /* JADX INFO: renamed from: a3.p0$g */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final Context f396a;

        /* JADX INFO: renamed from: c */
        public InterfaceC17980h f398c;

        /* JADX INFO: renamed from: d */
        public boolean f399d;

        /* JADX INFO: renamed from: e */
        public boolean f400e;

        /* JADX INFO: renamed from: f */
        public boolean f401f;

        /* JADX INFO: renamed from: i */
        public d f404i;

        /* JADX INFO: renamed from: k */
        public InterfaceC20477q0.a f406k;

        /* JADX INFO: renamed from: j */
        public boolean f405j = true;

        /* JADX INFO: renamed from: b */
        public C0079e f397b = C0079e.f263c;

        /* JADX INFO: renamed from: g */
        public e f402g = e.f394a;

        /* JADX INFO: renamed from: h */
        public f f403h = f.f395a;

        public g(Context context) {
            this.f396a = context;
        }

        /* JADX INFO: renamed from: k */
        public C0103p0 m515k() {
            C18598a.m90018g(!this.f401f);
            this.f401f = true;
            if (this.f398c == null) {
                this.f398c = new i(new InterfaceC17979g[0]);
            }
            if (this.f404i == null) {
                this.f404i = new C0080e0(this.f396a);
            }
            return new C0103p0(this);
        }

        /* JADX INFO: renamed from: l */
        public g m516l(boolean z10) {
            this.f400e = z10;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public g m517m(boolean z10) {
            this.f399d = z10;
            return this;
        }
    }

    /* JADX INFO: renamed from: a3.p0$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final C1072a f407a;

        /* JADX INFO: renamed from: b */
        public final int f408b;

        /* JADX INFO: renamed from: c */
        public final int f409c;

        /* JADX INFO: renamed from: d */
        public final int f410d;

        /* JADX INFO: renamed from: e */
        public final int f411e;

        /* JADX INFO: renamed from: f */
        public final int f412f;

        /* JADX INFO: renamed from: g */
        public final int f413g;

        /* JADX INFO: renamed from: h */
        public final int f414h;

        /* JADX INFO: renamed from: i */
        public final C17978f f415i;

        /* JADX INFO: renamed from: j */
        public final boolean f416j;

        /* JADX INFO: renamed from: k */
        public final boolean f417k;

        /* JADX INFO: renamed from: l */
        public final boolean f418l;

        public h(C1072a c1072a, int i10, int i11, int i12, int i13, int i14, int i15, int i16, C17978f c17978f, boolean z10, boolean z11, boolean z12) {
            this.f407a = c1072a;
            this.f408b = i10;
            this.f409c = i11;
            this.f410d = i12;
            this.f411e = i13;
            this.f412f = i14;
            this.f413g = i15;
            this.f414h = i16;
            this.f415i = c17978f;
            this.f416j = z10;
            this.f417k = z11;
            this.f418l = z12;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC0122z.a m518a() {
            return new InterfaceC0122z.a(this.f413g, this.f411e, this.f412f, this.f418l, this.f409c == 1, this.f414h);
        }

        /* JADX INFO: renamed from: b */
        public boolean m519b(h hVar) {
            return hVar.f409c == this.f409c && hVar.f413g == this.f413g && hVar.f411e == this.f411e && hVar.f412f == this.f412f && hVar.f410d == this.f410d && hVar.f416j == this.f416j && hVar.f417k == this.f417k;
        }

        /* JADX INFO: renamed from: c */
        public h m520c(int i10) {
            return new h(this.f407a, this.f408b, this.f409c, this.f410d, this.f411e, this.f412f, this.f413g, i10, this.f415i, this.f416j, this.f417k, this.f418l);
        }

        /* JADX INFO: renamed from: d */
        public long m521d(long j10) {
            return C18643w0.m90391U0(j10, this.f411e);
        }

        /* JADX INFO: renamed from: e */
        public long m522e(long j10) {
            return C18643w0.m90391U0(j10, this.f407a.f4680H);
        }

        /* JADX INFO: renamed from: f */
        public boolean m523f() {
            return this.f409c == 1;
        }
    }

    /* JADX INFO: renamed from: a3.p0$k */
    public static final class k {

        /* JADX INFO: renamed from: a */
        public final C17559f0 f422a;

        /* JADX INFO: renamed from: b */
        public final long f423b;

        /* JADX INFO: renamed from: c */
        public final long f424c;

        /* JADX INFO: renamed from: d */
        public long f425d;

        public k(C17559f0 c17559f0, long j10, long j11) {
            this.f422a = c17559f0;
            this.f423b = j10;
            this.f424c = j11;
        }
    }

    /* JADX INFO: renamed from: a3.p0$l */
    public static final class l {

        /* JADX INFO: renamed from: a */
        public final AudioTrack f426a;

        /* JADX INFO: renamed from: b */
        public final C0088i f427b;

        /* JADX INFO: renamed from: c */
        public AudioRouting.OnRoutingChangedListener f428c = new AudioRouting.OnRoutingChangedListener() { // from class: a3.r0
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f443a.m530b(audioRouting);
            }
        };

        public l(AudioTrack audioTrack, C0088i c0088i) {
            this.f426a = audioTrack;
            this.f427b = c0088i;
            audioTrack.addOnRoutingChangedListener(this.f428c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: renamed from: b */
        public final void m530b(AudioRouting audioRouting) {
            AudioDeviceInfo routedDevice;
            if (this.f428c == null || (routedDevice = audioRouting.getRoutedDevice()) == null) {
                return;
            }
            this.f427b.m404j(routedDevice);
        }

        /* JADX INFO: renamed from: c */
        public void m531c() {
            this.f426a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) C18598a.m90016e(this.f428c));
            this.f428c = null;
        }
    }

    /* JADX INFO: renamed from: a3.p0$m */
    public static final class m<T extends Exception> {

        /* JADX INFO: renamed from: a */
        public T f429a;

        /* JADX INFO: renamed from: b */
        public long f430b = -9223372036854775807L;

        /* JADX INFO: renamed from: c */
        public long f431c = -9223372036854775807L;

        /* JADX INFO: renamed from: a */
        public void m532a() {
            this.f429a = null;
            this.f430b = -9223372036854775807L;
            this.f431c = -9223372036854775807L;
        }

        /* JADX INFO: renamed from: b */
        public boolean m533b() {
            if (this.f429a == null) {
                return false;
            }
            return C0103p0.m427c0() || SystemClock.elapsedRealtime() < this.f431c;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        /* JADX INFO: renamed from: c */
        public void m534c(T t10) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f429a == null) {
                this.f429a = t10;
            }
            if (this.f430b == -9223372036854775807L && !C0103p0.m427c0()) {
                this.f430b = 200 + jElapsedRealtime;
            }
            long j10 = this.f430b;
            if (j10 == -9223372036854775807L || jElapsedRealtime < j10) {
                this.f431c = jElapsedRealtime + 50;
                return;
            }
            T t11 = this.f429a;
            if (t11 != t10) {
                t11.addSuppressed(t10);
            }
            T t12 = this.f429a;
            m532a();
            throw t12;
        }
    }

    /* JADX INFO: renamed from: a3.p0$n */
    public final class n implements C0071b0.a {
        public n() {
        }

        @Override // p004a3.C0071b0.a
        /* JADX INFO: renamed from: a */
        public void mo321a(int i10, long j10) {
            if (C0103p0.this.f389v != null) {
                C0103p0.this.f389v.mo601c(i10, j10, SystemClock.elapsedRealtime() - C0103p0.this.f367h0);
            }
        }

        @Override // p004a3.C0071b0.a
        /* JADX INFO: renamed from: b */
        public void mo322b(long j10) {
            if (C0103p0.this.f389v != null) {
                C0103p0.this.f389v.mo600b(j10);
            }
        }

        @Override // p004a3.C0071b0.a
        /* JADX INFO: renamed from: c */
        public void mo323c(long j10) {
            C18642w.m90344i("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // p004a3.C0071b0.a
        /* JADX INFO: renamed from: d */
        public void mo324d(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + C0103p0.this.m463Z() + ", " + C0103p0.this.m465a0();
            if (C0103p0.f322q0) {
                throw new j(str);
            }
            C18642w.m90344i("DefaultAudioSink", str);
        }

        @Override // p004a3.C0071b0.a
        /* JADX INFO: renamed from: e */
        public void mo325e(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + C0103p0.this.m463Z() + ", " + C0103p0.this.m465a0();
            if (C0103p0.f322q0) {
                throw new j(str);
            }
            C18642w.m90344i("DefaultAudioSink", str);
        }
    }

    /* JADX INFO: renamed from: a3.p0$o */
    public final class o {

        /* JADX INFO: renamed from: a */
        public final Handler f433a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b */
        public final AudioTrack$StreamEventCallback f434b;

        /* JADX INFO: renamed from: a3.p0$o$a */
        public class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0103p0 f436a;

            public a(C0103p0 c0103p0) {
                this.f436a = c0103p0;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                if (audioTrack.equals(C0103p0.this.f393z) && C0103p0.this.f389v != null && C0103p0.this.f351Z) {
                    C0103p0.this.f389v.mo603e();
                }
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(C0103p0.this.f393z)) {
                    C0103p0.this.f350Y = true;
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(C0103p0.this.f393z) && C0103p0.this.f389v != null && C0103p0.this.f351Z) {
                    C0103p0.this.f389v.mo603e();
                }
            }
        }

        public o() {
            this.f434b = new a(C0103p0.this);
        }

        /* JADX INFO: renamed from: a */
        public void m535a(AudioTrack audioTrack) {
            Handler handler = this.f433a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC0113u0(handler), this.f434b);
        }

        /* JADX INFO: renamed from: b */
        public void m536b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f434b);
            this.f433a.removeCallbacksAndMessages(null);
        }
    }

    public C0103p0(g gVar) {
        Context applicationContext = gVar.f396a == null ? null : gVar.f396a.getApplicationContext();
        this.f352a = applicationContext;
        this.f329D = C17550b.f89404h;
        this.f326A = applicationContext != null ? null : gVar.f397b;
        this.f354b = gVar.f398c;
        this.f356c = gVar.f399d;
        this.f372k = gVar.f400e;
        this.f374l = 0;
        this.f382p = gVar.f402g;
        this.f384q = (d) C18598a.m90016e(gVar.f404i);
        this.f368i = new C0071b0(new n());
        C0074c0 c0074c0 = new C0074c0();
        this.f358d = c0074c0;
        C0081e1 c0081e1 = new C0081e1();
        this.f360e = c0081e1;
        this.f362f = new C17989q();
        this.f364g = new C0078d1();
        this.f366h = AbstractC15407z.m79721E(c0081e1, c0074c0);
        this.f344S = 1.0f;
        this.f355b0 = 0;
        this.f359d0 = new C17558f(0, LlmConfig.TEMPERATURE_MIN);
        C17559f0 c17559f0 = C17559f0.f89441d;
        this.f331F = new k(c17559f0, 0L, 0L);
        this.f332G = c17559f0;
        this.f333H = false;
        this.f370j = new ArrayDeque<>();
        this.f378n = new m<>();
        this.f380o = new m<>();
        this.f385r = gVar.f406k;
        this.f386s = gVar.f403h;
        this.f387t = (Build.VERSION.SDK_INT < 34 || gVar.f396a == null) ? -1 : m422V(gVar.f396a);
        this.f383p0 = gVar.f405j;
    }

    /* JADX INFO: renamed from: U */
    public static int m421U(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        C18598a.m90018g(minBufferSize != -2);
        return minBufferSize;
    }

    /* JADX INFO: renamed from: V */
    public static int m422V(Context context) {
        int deviceId = context.getDeviceId();
        if (deviceId == 0 || deviceId == -1) {
            return -1;
        }
        return deviceId;
    }

    /* JADX INFO: renamed from: W */
    public static int m423W(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return C15874h0.m81210h(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM81197m = C15870f0.m81197m(C18643w0.m90376N(byteBuffer, byteBuffer.position()));
                    if (iM81197m != -1) {
                        return iM81197m;
                    }
                    C18246q0.m88765a();
                    return 0;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i10) {
                        case 14:
                            int iM81107b = C15861b.m81107b(byteBuffer);
                            if (iM81107b == -1) {
                                return 0;
                            }
                            return C15861b.m81114i(byteBuffer, iM81107b) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return C15863c.m81124f(byteBuffer);
                        case 18:
                            break;
                        default:
                            C10590a.m61652a("Unexpected audio encoding: ", i10);
                            return 0;
                    }
                    break;
            }
            return C15861b.m81110e(byteBuffer);
        }
        return C15887o.m81258f(byteBuffer);
    }

    /* JADX INFO: renamed from: X */
    public static String m424X(Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    /* JADX INFO: renamed from: Y */
    public static int m425Y(int i10) {
        int iM81295b = C15895s.m81295b(i10);
        C18598a.m90018g(iM81295b != -2147483647);
        return iM81295b;
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m427c0() {
        boolean z10;
        synchronized (f323r0) {
            z10 = f325t0 > 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m429e0(int i10) {
        return i10 == -6 || i10 == -32;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m430g(AudioTrack audioTrack, final InterfaceC0122z.d dVar, Handler handler, final InterfaceC0122z.a aVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: a3.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.mo607n(aVar);
                    }
                });
            }
            synchronized (f323r0) {
                try {
                    int i10 = f325t0 - 1;
                    f325t0 = i10;
                    if (i10 == 0) {
                        f324s0.shutdown();
                        f324s0 = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: a3.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.mo607n(aVar);
                    }
                });
            }
            synchronized (f323r0) {
                try {
                    int i11 = f325t0 - 1;
                    f325t0 = i11;
                    if (i11 == 0) {
                        f324s0.shutdown();
                        f324s0 = null;
                    }
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m431g0(AudioTrack audioTrack) {
        return Build.VERSION.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: renamed from: p0 */
    public static void m432p0(final AudioTrack audioTrack, final InterfaceC0122z.d dVar, final InterfaceC0122z.a aVar) {
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f323r0) {
            try {
                if (f324s0 == null) {
                    f324s0 = C18643w0.m90375M0("ExoPlayer:AudioTrackReleaseThread");
                }
                f325t0++;
                f324s0.schedule(new Runnable() { // from class: a3.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0103p0.m430g(audioTrack, dVar, handler, aVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public static int m442z0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    /* JADX INFO: renamed from: A */
    public final long m443A(long j10) {
        while (!this.f370j.isEmpty() && j10 >= this.f370j.getFirst().f424c) {
            this.f331F = this.f370j.remove();
        }
        k kVar = this.f331F;
        long j11 = j10 - kVar.f424c;
        long jM90403a0 = C18643w0.m90403a0(j11, kVar.f422a.f89444a);
        if (!this.f370j.isEmpty()) {
            k kVar2 = this.f331F;
            return kVar2.f423b + jM90403a0 + kVar2.f425d;
        }
        long jMo524a = this.f354b.mo524a(j11);
        k kVar3 = this.f331F;
        long j12 = kVar3.f423b + jMo524a;
        kVar3.f425d = jMo524a - jM90403a0;
        return j12;
    }

    /* JADX INFO: renamed from: A0 */
    public final int m444A0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: B */
    public void mo445B(C17559f0 c17559f0) {
        this.f332G = new C17559f0(C18643w0.m90434m(c17559f0.f89444a, 0.1f, 8.0f), C18643w0.m90434m(c17559f0.f89445b, 0.1f, 8.0f));
        if (m497y0()) {
            m491s0();
        } else {
            m490r0(c17559f0);
        }
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: C */
    public C0092k mo446C(C1072a c1072a) {
        return this.f369i0 ? C0092k.f297d : this.f384q.mo379a(c1072a, this.f329D);
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: D */
    public long mo447D() {
        if (m471f0()) {
            return b.m499a(this.f393z, this.f391x);
        }
        return -9223372036854775807L;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: E */
    public void mo448E(C17558f c17558f) {
        if (this.f359d0.equals(c17558f)) {
            return;
        }
        int i10 = c17558f.f89439a;
        float f10 = c17558f.f89440b;
        AudioTrack audioTrack = this.f393z;
        if (audioTrack != null) {
            if (this.f359d0.f89439a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f393z.setAuxEffectSendLevel(f10);
            }
        }
        this.f359d0 = c17558f;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: F */
    public void mo449F(int i10) {
        C18598a.m90018g(Build.VERSION.SDK_INT >= 29);
        this.f374l = i10;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: G */
    public void mo450G(C20942a4 c20942a4) {
        this.f388u = c20942a4;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: H */
    public void mo451H(C1072a c1072a, int i10, int[] iArr) throws InterfaceC0122z.b {
        C17978f c17978f;
        int i11;
        int i12;
        boolean z10;
        int iIntValue;
        int iIntValue2;
        boolean z11;
        int i13;
        int i14;
        int iMo502a;
        m479k0();
        int iM90418f0 = -1;
        if ("audio/raw".equals(c1072a.f4704o)) {
            C18598a.m90012a(C18643w0.m90457x0(c1072a.f4681I));
            iM90418f0 = C18643w0.m90418f0(c1072a.f4681I, c1072a.f4679G);
            AbstractC15407z.a aVar = new AbstractC15407z.a();
            aVar.m79745k(this.f366h);
            if (m496x0(c1072a.f4681I)) {
                aVar.mo79454a(this.f364g);
            } else {
                aVar.mo79454a(this.f362f);
                aVar.m79744j(this.f354b.mo525b());
            }
            C17978f c17978f2 = new C17978f(aVar.m79747m());
            if (c17978f2.equals(this.f392y)) {
                c17978f2 = this.f392y;
            }
            this.f360e.m388o(c1072a.f4682J, c1072a.f4683K);
            this.f358d.m334m(iArr);
            try {
                InterfaceC17979g.a aVarM87654a = c17978f2.m87654a(new InterfaceC17979g.a(c1072a));
                int i15 = aVarM87654a.f92269c;
                i11 = aVarM87654a.f92267a;
                int iM503a = this.f386s.m503a(aVarM87654a.f92268b);
                int iM90418f1 = C18643w0.m90418f0(i15, aVarM87654a.f92268b);
                i12 = 0;
                iIntValue = i15;
                iIntValue2 = iM503a;
                z11 = this.f372k;
                c17978f = c17978f2;
                i13 = iM90418f1;
                z10 = false;
            } catch (InterfaceC17979g.b e10) {
                throw new InterfaceC0122z.b(e10, c1072a);
            }
        } else {
            c17978f = new C17978f(AbstractC15407z.m79719C());
            i11 = c1072a.f4680H;
            C0092k c0092kMo446C = this.f374l != 0 ? mo446C(c1072a) : C0092k.f297d;
            if (this.f374l == 0 || !c0092kMo446C.f298a) {
                Pair<Integer, Integer> pairM367h = this.f326A.m367h(c1072a, this.f329D);
                if (pairM367h == null) {
                    throw new InterfaceC0122z.b("Unable to configure passthrough for: " + c1072a, c1072a);
                }
                i12 = 2;
                z10 = false;
                iIntValue = ((Integer) pairM367h.first).intValue();
                iIntValue2 = ((Integer) pairM367h.second).intValue();
                z11 = this.f372k;
            } else {
                int iM85616e = C17549a0.m85616e((String) C18598a.m90016e(c1072a.f4704o), c1072a.f4700k);
                int iM503a2 = this.f386s.m503a(c1072a.f4679G);
                z10 = c0092kMo446C.f299b;
                iIntValue = iM85616e;
                iIntValue2 = iM503a2;
                z11 = true;
                i12 = 1;
            }
            i13 = iM90418f0;
        }
        if (iIntValue == 0) {
            throw new InterfaceC0122z.b("Invalid output encoding (mode=" + i12 + ") for: " + c1072a, c1072a);
        }
        if (iIntValue2 == 0) {
            throw new InterfaceC0122z.b("Invalid output channel config (mode=" + i12 + ") for: " + c1072a, c1072a);
        }
        int i16 = c1072a.f4699j;
        if ("audio/vnd.dts.hd;profile=lbr".equals(c1072a.f4704o) && i16 == -1) {
            i16 = 768000;
        }
        int i17 = i16;
        if (i10 != 0) {
            iMo502a = i10;
            i14 = i11;
        } else {
            i14 = i11;
            iMo502a = this.f382p.mo502a(m421U(i11, iIntValue2, iIntValue), iIntValue, i12, i13 != -1 ? i13 : 1, i14, i17, z11 ? 8.0d : 1.0d);
        }
        this.f369i0 = false;
        boolean z12 = z10;
        int i18 = i12;
        h hVar = new h(c1072a, iM90418f0, i18, i13, i14, iIntValue2, iIntValue, iMo502a, c17978f, z11, z12, this.f363f0);
        if (m471f0()) {
            this.f390w = hVar;
        } else {
            this.f391x = hVar;
        }
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: I */
    public void mo452I(InterfaceC18614i interfaceC18614i) {
        this.f368i.m318w(interfaceC18614i);
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: J */
    public void mo453J(int i10, int i11) {
        h hVar;
        AudioTrack audioTrack = this.f393z;
        if (audioTrack == null || !m431g0(audioTrack) || (hVar = this.f391x) == null || !hVar.f417k) {
            return;
        }
        this.f393z.setOffloadDelayPadding(i10, i11);
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: K */
    public void mo454K(InterfaceC0122z.d dVar) {
        this.f389v = dVar;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: M */
    public void mo455M(C17550b c17550b) {
        if (this.f329D.equals(c17550b)) {
            return;
        }
        this.f329D = c17550b;
        if (this.f363f0) {
            return;
        }
        C0088i c0088i = this.f327B;
        if (c0088i != null) {
            c0088i.m403i(c17550b);
        }
        flush();
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: N */
    public int mo456N(C1072a c1072a) {
        m479k0();
        if (!"audio/raw".equals(c1072a.f4704o)) {
            return this.f326A.m368j(c1072a, this.f329D) ? 2 : 0;
        }
        boolean zM90457x0 = C18643w0.m90457x0(c1072a.f4681I);
        int i10 = c1072a.f4681I;
        if (zM90457x0) {
            return (i10 == 2 || (this.f356c && i10 == 4)) ? 2 : 1;
        }
        C18642w.m90344i("DefaultAudioSink", "Invalid PCM encoding: " + i10);
        return 0;
    }

    /* JADX INFO: renamed from: O */
    public final long m457O(long j10) {
        long jMo526c = this.f354b.mo526c();
        long jM521d = j10 + this.f391x.m521d(jMo526c);
        long j11 = this.f375l0;
        if (jMo526c > j11) {
            long jM521d2 = this.f391x.m521d(jMo526c - j11);
            this.f375l0 = jMo526c;
            m467b0(jM521d2);
        }
        return jM521d;
    }

    /* JADX INFO: renamed from: P */
    public final AudioTrack m458P(InterfaceC0122z.a aVar, C17550b c17550b, int i10, C1072a c1072a, Context context) throws InterfaceC0122z.c {
        try {
            AudioTrack audioTrackMo504b = this.f386s.mo504b(aVar, c17550b, i10, context);
            int state = audioTrackMo504b.getState();
            if (state == 1) {
                return audioTrackMo504b;
            }
            try {
                audioTrackMo504b.release();
            } catch (Exception unused) {
            }
            throw new InterfaceC0122z.c(state, aVar.f478b, aVar.f479c, aVar.f477a, aVar.f482f, c1072a, aVar.f481e, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e10) {
            throw new InterfaceC0122z.c(0, aVar.f478b, aVar.f479c, aVar.f477a, aVar.f482f, c1072a, aVar.f481e, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:38:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: Q */
    public final AudioTrack m459Q(h hVar) throws InterfaceC0122z.c {
        C0103p0 c0103p0;
        InterfaceC0122z.c cVar;
        InterfaceC0122z.d dVar;
        Context context;
        int i10;
        try {
            int i11 = this.f355b0;
            int i12 = this.f387t;
            if (i12 != -1) {
                try {
                    Context context2 = this.f352a;
                    if (context2 == null || Build.VERSION.SDK_INT < 34) {
                        i10 = i11;
                        context = null;
                    } else {
                        if (this.f381o0 == null) {
                            this.f381o0 = context2.createDeviceContext(i12);
                        }
                        context = this.f381o0;
                        i10 = 0;
                    }
                } catch (InterfaceC0122z.c e10) {
                    cVar = e10;
                    c0103p0 = this;
                    dVar = c0103p0.f389v;
                    if (dVar != null) {
                        throw cVar;
                    }
                    dVar.mo599a(cVar);
                    throw cVar;
                }
            } else {
                i10 = i11;
                context = null;
            }
            c0103p0 = this;
            try {
                AudioTrack audioTrackM458P = c0103p0.m458P(hVar.m518a(), this.f329D, i10, hVar.f407a, context);
                InterfaceC20477q0.a aVar = c0103p0.f385r;
                if (aVar == null) {
                    return audioTrackM458P;
                }
                aVar.m96550B(m431g0(audioTrackM458P));
                return audioTrackM458P;
            } catch (InterfaceC0122z.c e11) {
                e = e11;
                cVar = e;
                dVar = c0103p0.f389v;
                if (dVar != null) {
                    throw cVar;
                }
                dVar.mo599a(cVar);
                throw cVar;
            }
        } catch (InterfaceC0122z.c e12) {
            e = e12;
            c0103p0 = this;
        }
    }

    /* JADX INFO: renamed from: R */
    public final AudioTrack m460R() throws InterfaceC0122z.c {
        try {
            return m459Q((h) C18598a.m90016e(this.f391x));
        } catch (InterfaceC0122z.c e10) {
            h hVar = this.f391x;
            if (hVar.f414h > 1000000) {
                h hVarM520c = hVar.m520c(CrashStatKey.STATS_REPORT_FINISHED);
                try {
                    AudioTrack audioTrackM459Q = m459Q(hVarM520c);
                    this.f391x = hVarM520c;
                    return audioTrackM459Q;
                } catch (InterfaceC0122z.c e11) {
                    e10.addSuppressed(e11);
                    m473h0();
                    throw e10;
                }
            }
            m473h0();
            throw e10;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m461S(long j10) throws Exception {
        C0103p0 c0103p0;
        int iM442z0;
        InterfaceC0122z.d dVar;
        if (this.f347V == null || this.f380o.m533b()) {
            return;
        }
        int iRemaining = this.f347V.remaining();
        boolean z10 = false;
        if (this.f363f0) {
            C18598a.m90018g(j10 != -9223372036854775807L);
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f365g0;
            } else {
                this.f365g0 = j10;
            }
            c0103p0 = this;
            iM442z0 = c0103p0.m444A0(this.f393z, this.f347V, iRemaining, j10);
        } else {
            c0103p0 = this;
            iM442z0 = m442z0(c0103p0.f393z, c0103p0.f347V, iRemaining);
        }
        c0103p0.f367h0 = SystemClock.elapsedRealtime();
        if (iM442z0 < 0) {
            if (m429e0(iM442z0)) {
                if (m465a0() > 0) {
                    z10 = true;
                } else if (m431g0(c0103p0.f393z)) {
                    m473h0();
                    z10 = true;
                }
            }
            InterfaceC0122z.f fVar = new InterfaceC0122z.f(iM442z0, c0103p0.f391x.f407a, z10);
            InterfaceC0122z.d dVar2 = c0103p0.f389v;
            if (dVar2 != null) {
                dVar2.mo599a(fVar);
            }
            if (!fVar.f490b || c0103p0.f352a == null) {
                c0103p0.f380o.m534c(fVar);
                return;
            }
            C0079e c0079e = C0079e.f263c;
            c0103p0.f326A = c0079e;
            c0103p0.f327B.m401g(c0079e);
            throw fVar;
        }
        c0103p0.f380o.m532a();
        if (m431g0(c0103p0.f393z)) {
            if (c0103p0.f339N > 0) {
                c0103p0.f371j0 = false;
            }
            if (c0103p0.f351Z && (dVar = c0103p0.f389v) != null && iM442z0 < iRemaining && !c0103p0.f371j0) {
                dVar.mo605g();
            }
        }
        int i10 = c0103p0.f391x.f409c;
        if (i10 == 0) {
            c0103p0.f338M += (long) iM442z0;
        }
        if (iM442z0 == iRemaining) {
            if (i10 != 0) {
                C18598a.m90018g(c0103p0.f347V == c0103p0.f345T);
                c0103p0.f339N += ((long) c0103p0.f340O) * ((long) c0103p0.f346U);
            }
            c0103p0.f347V = null;
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m462T() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.f392y.m87660g()) {
            m461S(Long.MIN_VALUE);
            return this.f347V == null;
        }
        this.f392y.m87662i();
        m485n0(Long.MIN_VALUE);
        return this.f392y.m87659f() && ((byteBuffer = this.f347V) == null || !byteBuffer.hasRemaining());
    }

    /* JADX INFO: renamed from: Z */
    public final long m463Z() {
        h hVar = this.f391x;
        return hVar.f409c == 0 ? this.f336K / ((long) hVar.f408b) : this.f337L;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: a */
    public boolean mo464a() {
        if (m471f0()) {
            return this.f348W && !mo472h();
        }
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    public final long m465a0() {
        h hVar = this.f391x;
        return hVar.f409c == 0 ? C18643w0.m90430k(this.f338M, hVar.f410d) : this.f339N;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: b */
    public boolean mo466b(C1072a c1072a) {
        return mo456N(c1072a) != 0;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m467b0(long j10) {
        this.f377m0 += j10;
        if (this.f379n0 == null) {
            this.f379n0 = new Handler(Looper.myLooper());
        }
        this.f379n0.removeCallbacksAndMessages(null);
        this.f379n0.postDelayed(new Runnable() { // from class: a3.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f312a.m477j0();
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m468d0() throws InterfaceC0122z.c {
        C20942a4 c20942a4;
        if (this.f378n.m533b()) {
            return false;
        }
        AudioTrack audioTrackM460R = m460R();
        this.f393z = audioTrackM460R;
        if (m431g0(audioTrackM460R)) {
            m487o0(this.f393z);
            h hVar = this.f391x;
            if (hVar.f417k) {
                AudioTrack audioTrack = this.f393z;
                C1072a c1072a = hVar.f407a;
                audioTrack.setOffloadDelayPadding(c1072a.f4682J, c1072a.f4683K);
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && (c20942a4 = this.f388u) != null) {
            c.m501a(this.f393z, c20942a4);
        }
        C0071b0 c0071b0 = this.f368i;
        AudioTrack audioTrack2 = this.f393z;
        h hVar2 = this.f391x;
        c0071b0.m316u(audioTrack2, hVar2.f409c == 2, hVar2.f413g, hVar2.f410d, hVar2.f414h, this.f383p0);
        m493u0();
        int i10 = this.f359d0.f89439a;
        if (i10 != 0) {
            this.f393z.attachAuxEffect(i10);
            this.f393z.setAuxEffectSendLevel(this.f359d0.f89440b);
        }
        C0090j c0090j = this.f361e0;
        if (c0090j != null) {
            b.m500b(this.f393z, c0090j);
            C0088i c0088i = this.f327B;
            if (c0088i != null) {
                c0088i.m404j(this.f361e0.f296a);
            }
        }
        C0088i c0088i2 = this.f327B;
        if (c0088i2 != null) {
            this.f328C = new l(this.f393z, c0088i2);
        }
        this.f342Q = true;
        int audioSessionId = this.f393z.getAudioSessionId();
        boolean z10 = audioSessionId != this.f355b0;
        this.f355b0 = audioSessionId;
        InterfaceC0122z.d dVar = this.f389v;
        if (dVar != null) {
            dVar.mo608o(this.f391x.m518a());
            if (z10) {
                this.f357c0 = true;
                this.f389v.onAudioSessionIdChanged(this.f355b0);
            }
        }
        return true;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: e */
    public C17559f0 mo469e() {
        return this.f332G;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: f */
    public void mo470f(float f10) {
        if (this.f344S != f10) {
            this.f344S = f10;
            m493u0();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m471f0() {
        return this.f393z != null;
    }

    @Override // p004a3.InterfaceC0122z
    public void flush() {
        if (m471f0()) {
            m489q0();
            if (this.f368i.m307k()) {
                this.f393z.pause();
            }
            if (m431g0(this.f393z)) {
                ((o) C18598a.m90016e(this.f376m)).m536b(this.f393z);
            }
            InterfaceC0122z.a aVarM518a = this.f391x.m518a();
            h hVar = this.f390w;
            if (hVar != null) {
                this.f391x = hVar;
                this.f390w = null;
            }
            this.f368i.m314s();
            l lVar = this.f328C;
            if (lVar != null) {
                lVar.m531c();
                this.f328C = null;
            }
            m432p0(this.f393z, this.f389v, aVarM518a);
            this.f393z = null;
        }
        this.f380o.m532a();
        this.f378n.m532a();
        this.f375l0 = 0L;
        this.f377m0 = 0L;
        Handler handler = this.f379n0;
        if (handler != null) {
            ((Handler) C18598a.m90016e(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: h */
    public boolean mo472h() {
        if (m471f0()) {
            return !(Build.VERSION.SDK_INT >= 29 && this.f393z.isOffloadedPlayback() && this.f350Y) && this.f368i.m306j(m465a0());
        }
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m473h0() {
        if (this.f391x.m523f()) {
            this.f369i0 = true;
        }
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: i */
    public void mo474i(int i10) {
        if (this.f357c0) {
            if (this.f355b0 != i10) {
                return;
            } else {
                this.f357c0 = false;
            }
        }
        if (this.f355b0 != i10) {
            this.f355b0 = i10;
            this.f353a0 = i10 != 0;
            flush();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final ByteBuffer m475i0(ByteBuffer byteBuffer) {
        if (this.f391x.f409c == 0) {
            int iM90356D = (int) C18643w0.m90356D(C18643w0.m90371K0(20L), this.f391x.f411e);
            long jM465a0 = m465a0();
            if (jM465a0 < iM90356D) {
                h hVar = this.f391x;
                return C0072b1.m326a(byteBuffer, hVar.f413g, hVar.f410d, (int) jM465a0, iM90356D);
            }
        }
        return byteBuffer;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: j */
    public void mo476j() {
        if (this.f363f0) {
            this.f363f0 = false;
            flush();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m477j0() {
        if (this.f377m0 >= 300000) {
            this.f389v.mo604f();
            this.f377m0 = 0L;
        }
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: k */
    public boolean mo478k(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.f345T;
        C18598a.m90012a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f390w != null) {
            if (!m462T()) {
                return false;
            }
            if (this.f390w.m519b(this.f391x)) {
                this.f391x = this.f390w;
                this.f390w = null;
                AudioTrack audioTrack = this.f393z;
                if (audioTrack != null && m431g0(audioTrack) && this.f391x.f417k) {
                    if (this.f393z.getPlayState() == 3) {
                        this.f393z.setOffloadEndOfStream();
                        this.f368i.m297a();
                    }
                    AudioTrack audioTrack2 = this.f393z;
                    C1072a c1072a = this.f391x.f407a;
                    audioTrack2.setOffloadDelayPadding(c1072a.f4682J, c1072a.f4683K);
                    this.f371j0 = true;
                }
            } else {
                m483m0();
                if (mo472h()) {
                    return false;
                }
                flush();
            }
            m498z(j10);
        }
        if (!m471f0()) {
            try {
                if (!m468d0()) {
                    return false;
                }
            } catch (InterfaceC0122z.c e10) {
                if (e10.f485b) {
                    throw e10;
                }
                this.f378n.m534c(e10);
                return false;
            }
        }
        this.f378n.m532a();
        if (this.f342Q) {
            this.f343R = Math.max(0L, j10);
            this.f341P = false;
            this.f342Q = false;
            if (m497y0()) {
                m491s0();
            }
            m498z(j10);
            if (this.f351Z) {
                play();
            }
        }
        if (!this.f368i.m309m(m465a0())) {
            return false;
        }
        if (this.f345T == null) {
            C18598a.m90012a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            h hVar = this.f391x;
            if (hVar.f409c != 0 && this.f340O == 0) {
                int iM423W = m423W(hVar.f413g, byteBuffer);
                this.f340O = iM423W;
                if (iM423W == 0) {
                    return true;
                }
            }
            if (this.f330E != null) {
                if (!m462T()) {
                    return false;
                }
                m498z(j10);
                this.f330E = null;
            }
            long jM522e = this.f343R + this.f391x.m522e(m463Z() - this.f360e.m386m());
            if (!this.f341P && Math.abs(jM522e - j10) > 200000) {
                InterfaceC0122z.d dVar = this.f389v;
                if (dVar != null) {
                    dVar.mo599a(new InterfaceC0122z.e(j10, jM522e));
                }
                this.f341P = true;
            }
            if (this.f341P) {
                if (!m462T()) {
                    return false;
                }
                long j11 = j10 - jM522e;
                this.f343R += j11;
                this.f341P = false;
                m498z(j10);
                InterfaceC0122z.d dVar2 = this.f389v;
                if (dVar2 != null && j11 != 0) {
                    dVar2.mo602d();
                }
            }
            if (this.f391x.f409c == 0) {
                this.f336K += (long) byteBuffer.remaining();
            } else {
                this.f337L += ((long) this.f340O) * ((long) i10);
            }
            this.f345T = byteBuffer;
            this.f346U = i10;
        }
        m485n0(j10);
        if (!this.f345T.hasRemaining()) {
            this.f345T = null;
            this.f346U = 0;
            return true;
        }
        if (!this.f368i.m308l(m465a0())) {
            return false;
        }
        C18642w.m90344i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m479k0() {
        Context context;
        Looper looperMyLooper = Looper.myLooper();
        C18598a.m90019h(this.f327B == null || this.f373k0 == looperMyLooper, "DefaultAudioSink accessed on multiple threads: " + m424X(this.f373k0) + " and " + m424X(looperMyLooper));
        if (this.f327B == null && (context = this.f352a) != null) {
            this.f373k0 = looperMyLooper;
            C0088i c0088i = new C0088i(context, new C0088i.f() { // from class: a3.n0
                @Override // p004a3.C0088i.f
                /* JADX INFO: renamed from: a */
                public final void mo410a(C0079e c0079e) {
                    this.f315a.m481l0(c0079e);
                }
            }, this.f329D, this.f361e0);
            this.f327B = c0088i;
            this.f326A = c0088i.m402h();
        }
        C18598a.m90016e(this.f326A);
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: l */
    public void mo480l() throws InterfaceC0122z.f {
        if (!this.f348W && m471f0() && m462T()) {
            m483m0();
            this.f348W = true;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m481l0(C0079e c0079e) {
        Looper looperMyLooper = Looper.myLooper();
        C18598a.m90019h(this.f373k0 == looperMyLooper, "Current looper (" + m424X(looperMyLooper) + ") is not the playback looper (" + m424X(this.f373k0) + ")");
        C0079e c0079e2 = this.f326A;
        if (c0079e2 == null || c0079e.equals(c0079e2)) {
            return;
        }
        this.f326A = c0079e;
        InterfaceC0122z.d dVar = this.f389v;
        if (dVar != null) {
            dVar.mo606h();
        }
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: m */
    public long mo482m(boolean z10) {
        if (!m471f0() || this.f342Q) {
            return Long.MIN_VALUE;
        }
        return m457O(m443A(Math.min(this.f368i.m299c(), this.f391x.m521d(m465a0()))));
    }

    /* JADX INFO: renamed from: m0 */
    public final void m483m0() {
        if (this.f349X) {
            return;
        }
        this.f349X = true;
        this.f368i.m304h(m465a0());
        if (m431g0(this.f393z)) {
            this.f350Y = false;
        }
        this.f393z.stop();
        this.f335J = 0;
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: n */
    public void mo484n() {
        this.f341P = true;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m485n0(long j10) throws Exception {
        m461S(j10);
        if (this.f347V != null) {
            return;
        }
        if (!this.f392y.m87660g()) {
            ByteBuffer byteBuffer = this.f345T;
            if (byteBuffer != null) {
                m492t0(byteBuffer);
                m461S(j10);
                return;
            }
            return;
        }
        while (!this.f392y.m87659f()) {
            do {
                ByteBuffer byteBufferM87657d = this.f392y.m87657d();
                if (byteBufferM87657d.hasRemaining()) {
                    m492t0(byteBufferM87657d);
                    m461S(j10);
                } else {
                    ByteBuffer byteBuffer2 = this.f345T;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f392y.m87663j(this.f345T);
                    }
                }
            } while (this.f347V == null);
            return;
        }
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: o */
    public void mo486o() {
        C18598a.m90018g(this.f353a0);
        if (this.f363f0) {
            return;
        }
        this.f363f0 = true;
        flush();
    }

    /* JADX INFO: renamed from: o0 */
    public final void m487o0(AudioTrack audioTrack) {
        if (this.f376m == null) {
            this.f376m = new o();
        }
        this.f376m.m535a(audioTrack);
    }

    @Override // p004a3.InterfaceC0122z
    /* JADX INFO: renamed from: p */
    public void mo488p(boolean z10) {
        this.f333H = z10;
        m490r0(m497y0() ? C17559f0.f89441d : this.f332G);
    }

    @Override // p004a3.InterfaceC0122z
    public void pause() {
        this.f351Z = false;
        if (m471f0()) {
            this.f368i.m313r();
            if (!this.f349X || m431g0(this.f393z)) {
                this.f393z.pause();
            }
        }
    }

    @Override // p004a3.InterfaceC0122z
    public void play() {
        this.f351Z = true;
        if (m471f0()) {
            this.f368i.m319x();
            if (!this.f349X || m431g0(this.f393z)) {
                this.f393z.play();
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m489q0() {
        this.f336K = 0L;
        this.f337L = 0L;
        this.f338M = 0L;
        this.f339N = 0L;
        this.f371j0 = false;
        this.f340O = 0;
        this.f331F = new k(this.f332G, 0L, 0L);
        this.f343R = 0L;
        this.f330E = null;
        this.f370j.clear();
        this.f345T = null;
        this.f346U = 0;
        this.f347V = null;
        this.f349X = false;
        this.f348W = false;
        this.f350Y = false;
        this.f334I = null;
        this.f335J = 0;
        this.f360e.m387n();
        m494v0();
    }

    /* JADX INFO: renamed from: r0 */
    public final void m490r0(C17559f0 c17559f0) {
        k kVar = new k(c17559f0, -9223372036854775807L, -9223372036854775807L);
        if (m471f0()) {
            this.f330E = kVar;
        } else {
            this.f331F = kVar;
        }
    }

    @Override // p004a3.InterfaceC0122z
    public void release() {
        C0088i c0088i = this.f327B;
        if (c0088i != null) {
            c0088i.m405k();
        }
    }

    @Override // p004a3.InterfaceC0122z
    public void reset() {
        flush();
        AbstractC15379l1<InterfaceC17979g> it = this.f366h.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        this.f362f.reset();
        this.f364g.reset();
        C17978f c17978f = this.f392y;
        if (c17978f != null) {
            c17978f.m87664k();
        }
        this.f351Z = false;
        this.f369i0 = false;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m491s0() {
        if (m471f0()) {
            try {
                this.f393z.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f332G.f89444a).setPitch(this.f332G.f89445b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                C18642w.m90345j("DefaultAudioSink", "Failed to set playback params", e10);
            }
            C17559f0 c17559f0 = new C17559f0(this.f393z.getPlaybackParams().getSpeed(), this.f393z.getPlaybackParams().getPitch());
            this.f332G = c17559f0;
            this.f368i.m317v(c17559f0.f89444a);
        }
    }

    @Override // p004a3.InterfaceC0122z
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.f361e0 = audioDeviceInfo == null ? null : new C0090j(audioDeviceInfo);
        C0088i c0088i = this.f327B;
        if (c0088i != null) {
            c0088i.m404j(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f393z;
        if (audioTrack != null) {
            b.m500b(audioTrack, this.f361e0);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m492t0(ByteBuffer byteBuffer) {
        C18598a.m90018g(this.f347V == null);
        if (byteBuffer.hasRemaining()) {
            this.f347V = m475i0(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m493u0() {
        if (m471f0()) {
            this.f393z.setVolume(this.f344S);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m494v0() {
        C17978f c17978f = this.f391x.f415i;
        this.f392y = c17978f;
        c17978f.m87655b();
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m495w0() {
        if (this.f363f0) {
            return false;
        }
        h hVar = this.f391x;
        return hVar.f409c == 0 && !m496x0(hVar.f407a.f4681I);
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m496x0(int i10) {
        return this.f356c && C18643w0.m90455w0(i10);
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m497y0() {
        h hVar = this.f391x;
        return hVar != null && hVar.f416j;
    }

    /* JADX INFO: renamed from: z */
    public final void m498z(long j10) {
        C17559f0 c17559f0Mo528e;
        if (m497y0()) {
            c17559f0Mo528e = C17559f0.f89441d;
        } else {
            c17559f0Mo528e = m495w0() ? this.f354b.mo528e(this.f332G) : C17559f0.f89441d;
            this.f332G = c17559f0Mo528e;
        }
        C17559f0 c17559f0 = c17559f0Mo528e;
        this.f333H = m495w0() ? this.f354b.mo527d(this.f333H) : false;
        this.f370j.add(new k(c17559f0, Math.max(0L, j10), this.f391x.m521d(m465a0())));
        m494v0();
        InterfaceC0122z.d dVar = this.f389v;
        if (dVar != null) {
            dVar.onSkipSilenceEnabledChanged(this.f333H);
        }
    }

    /* JADX INFO: renamed from: a3.p0$j */
    public static final class j extends RuntimeException {
        public j(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: a3.p0$i */
    public static class i implements InterfaceC17980h {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17979g[] f419a;

        /* JADX INFO: renamed from: b */
        public final C0075c1 f420b;

        /* JADX INFO: renamed from: c */
        public final C17985m f421c;

        public i(InterfaceC17979g[] interfaceC17979gArr, C0075c1 c0075c1, C17985m c17985m) {
            InterfaceC17979g[] interfaceC17979gArr2 = new InterfaceC17979g[interfaceC17979gArr.length + 2];
            this.f419a = interfaceC17979gArr2;
            System.arraycopy(interfaceC17979gArr, 0, interfaceC17979gArr2, 0, interfaceC17979gArr.length);
            this.f420b = c0075c1;
            this.f421c = c17985m;
            interfaceC17979gArr2[interfaceC17979gArr.length] = c0075c1;
            interfaceC17979gArr2[interfaceC17979gArr.length + 1] = c17985m;
        }

        @Override // p593r2.InterfaceC17980h
        /* JADX INFO: renamed from: a */
        public long mo524a(long j10) {
            return this.f421c.isActive() ? this.f421c.m87710h(j10) : j10;
        }

        @Override // p593r2.InterfaceC17980h
        /* JADX INFO: renamed from: b */
        public InterfaceC17979g[] mo525b() {
            return this.f419a;
        }

        @Override // p593r2.InterfaceC17980h
        /* JADX INFO: renamed from: c */
        public long mo526c() {
            return this.f420b.m350u();
        }

        @Override // p593r2.InterfaceC17980h
        /* JADX INFO: renamed from: d */
        public boolean mo527d(boolean z10) {
            this.f420b.m339D(z10);
            return z10;
        }

        @Override // p593r2.InterfaceC17980h
        /* JADX INFO: renamed from: e */
        public C17559f0 mo528e(C17559f0 c17559f0) {
            this.f421c.m87714l(c17559f0.f89444a);
            this.f421c.m87713k(c17559f0.f89445b);
            return c17559f0;
        }

        public i(InterfaceC17979g... interfaceC17979gArr) {
            this(interfaceC17979gArr, new C0075c1(), new C17985m());
        }
    }
}
