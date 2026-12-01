package p679vb;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import p004a3.ExecutorC0113u0;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;
import p614rp.C18246q0;
import p640tb.C18822o1;
import p640tb.C18833q2;
import p655ub.C19027o1;

/* JADX INFO: renamed from: vb.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C19321z implements InterfaceC19314s {

    /* JADX INFO: renamed from: c0 */
    public static boolean f97648c0 = false;

    /* JADX INFO: renamed from: A */
    public int f97649A;

    /* JADX INFO: renamed from: B */
    public long f97650B;

    /* JADX INFO: renamed from: C */
    public long f97651C;

    /* JADX INFO: renamed from: D */
    public long f97652D;

    /* JADX INFO: renamed from: E */
    public long f97653E;

    /* JADX INFO: renamed from: F */
    public int f97654F;

    /* JADX INFO: renamed from: G */
    public boolean f97655G;

    /* JADX INFO: renamed from: H */
    public boolean f97656H;

    /* JADX INFO: renamed from: I */
    public long f97657I;

    /* JADX INFO: renamed from: J */
    public float f97658J;

    /* JADX INFO: renamed from: K */
    public InterfaceC19296g[] f97659K;

    /* JADX INFO: renamed from: L */
    public ByteBuffer[] f97660L;

    /* JADX INFO: renamed from: M */
    public ByteBuffer f97661M;

    /* JADX INFO: renamed from: N */
    public int f97662N;

    /* JADX INFO: renamed from: O */
    public ByteBuffer f97663O;

    /* JADX INFO: renamed from: P */
    public byte[] f97664P;

    /* JADX INFO: renamed from: Q */
    public int f97665Q;

    /* JADX INFO: renamed from: R */
    public int f97666R;

    /* JADX INFO: renamed from: S */
    public boolean f97667S;

    /* JADX INFO: renamed from: T */
    public boolean f97668T;

    /* JADX INFO: renamed from: U */
    public boolean f97669U;

    /* JADX INFO: renamed from: V */
    public boolean f97670V;

    /* JADX INFO: renamed from: W */
    public int f97671W;

    /* JADX INFO: renamed from: X */
    public C19317v f97672X;

    /* JADX INFO: renamed from: Y */
    public boolean f97673Y;

    /* JADX INFO: renamed from: Z */
    public long f97674Z;

    /* JADX INFO: renamed from: a */
    public final C19294f f97675a;

    /* JADX INFO: renamed from: a0 */
    public boolean f97676a0;

    /* JADX INFO: renamed from: b */
    public final c f97677b;

    /* JADX INFO: renamed from: b0 */
    public boolean f97678b0;

    /* JADX INFO: renamed from: c */
    public final boolean f97679c;

    /* JADX INFO: renamed from: d */
    public final C19319x f97680d;

    /* JADX INFO: renamed from: e */
    public final C19305k0 f97681e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC19296g[] f97682f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC19296g[] f97683g;

    /* JADX INFO: renamed from: h */
    public final ConditionVariable f97684h;

    /* JADX INFO: renamed from: i */
    public final C19316u f97685i;

    /* JADX INFO: renamed from: j */
    public final ArrayDeque<i> f97686j;

    /* JADX INFO: renamed from: k */
    public final boolean f97687k;

    /* JADX INFO: renamed from: l */
    public final int f97688l;

    /* JADX INFO: renamed from: m */
    public l f97689m;

    /* JADX INFO: renamed from: n */
    public final j<InterfaceC19314s.b> f97690n;

    /* JADX INFO: renamed from: o */
    public final j<InterfaceC19314s.e> f97691o;

    /* JADX INFO: renamed from: p */
    public final d f97692p;

    /* JADX INFO: renamed from: q */
    public C19027o1 f97693q;

    /* JADX INFO: renamed from: r */
    public InterfaceC19314s.c f97694r;

    /* JADX INFO: renamed from: s */
    public f f97695s;

    /* JADX INFO: renamed from: t */
    public f f97696t;

    /* JADX INFO: renamed from: u */
    public AudioTrack f97697u;

    /* JADX INFO: renamed from: v */
    public C19292e f97698v;

    /* JADX INFO: renamed from: w */
    public i f97699w;

    /* JADX INFO: renamed from: x */
    public i f97700x;

    /* JADX INFO: renamed from: y */
    public C18833q2 f97701y;

    /* JADX INFO: renamed from: z */
    public ByteBuffer f97702z;

    /* JADX INFO: renamed from: vb.z$a */
    public class a extends Thread {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AudioTrack f97703a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, AudioTrack audioTrack) {
            super(str);
            this.f97703a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f97703a.flush();
                this.f97703a.release();
            } finally {
                C19321z.this.f97684h.open();
            }
        }
    }

    /* JADX INFO: renamed from: vb.z$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m93417a(AudioTrack audioTrack, C19027o1 c19027o1) {
            LogSessionId logSessionIdM92395a = c19027o1.m92395a();
            if (logSessionIdM92395a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM92395a);
        }
    }

    /* JADX INFO: renamed from: vb.z$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        long mo93418a(long j10);

        /* JADX INFO: renamed from: b */
        InterfaceC19296g[] mo93419b();

        /* JADX INFO: renamed from: c */
        long mo93420c();

        /* JADX INFO: renamed from: d */
        boolean mo93421d(boolean z10);

        /* JADX INFO: renamed from: e */
        C18833q2 mo93422e(C18833q2 c18833q2);
    }

    /* JADX INFO: renamed from: vb.z$d */
    public interface d {

        /* JADX INFO: renamed from: a */
        public static final d f97705a = new C19285a0.a().m93157g();

        /* JADX INFO: renamed from: a */
        int mo93146a(int i10, int i11, int i12, int i13, int i14, double d10);
    }

    /* JADX INFO: renamed from: vb.z$e */
    public static final class e {

        /* JADX INFO: renamed from: b */
        public c f97707b;

        /* JADX INFO: renamed from: c */
        public boolean f97708c;

        /* JADX INFO: renamed from: d */
        public boolean f97709d;

        /* JADX INFO: renamed from: a */
        public C19294f f97706a = C19294f.f97491c;

        /* JADX INFO: renamed from: e */
        public int f97710e = 0;

        /* JADX INFO: renamed from: f */
        public d f97711f = d.f97705a;

        /* JADX INFO: renamed from: f */
        public C19321z m93428f() {
            if (this.f97707b == null) {
                this.f97707b = new g(new InterfaceC19296g[0]);
            }
            return new C19321z(this, null);
        }

        /* JADX INFO: renamed from: g */
        public e m93429g(C19294f c19294f) {
            C15678a.m80393e(c19294f);
            this.f97706a = c19294f;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public e m93430h(boolean z10) {
            this.f97709d = z10;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public e m93431i(boolean z10) {
            this.f97708c = z10;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public e m93432j(int i10) {
            this.f97710e = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: vb.z$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final C18822o1 f97712a;

        /* JADX INFO: renamed from: b */
        public final int f97713b;

        /* JADX INFO: renamed from: c */
        public final int f97714c;

        /* JADX INFO: renamed from: d */
        public final int f97715d;

        /* JADX INFO: renamed from: e */
        public final int f97716e;

        /* JADX INFO: renamed from: f */
        public final int f97717f;

        /* JADX INFO: renamed from: g */
        public final int f97718g;

        /* JADX INFO: renamed from: h */
        public final int f97719h;

        /* JADX INFO: renamed from: i */
        public final InterfaceC19296g[] f97720i;

        public f(C18822o1 c18822o1, int i10, int i11, int i12, int i13, int i14, int i15, int i16, InterfaceC19296g[] interfaceC19296gArr) {
            this.f97712a = c18822o1;
            this.f97713b = i10;
            this.f97714c = i11;
            this.f97715d = i12;
            this.f97716e = i13;
            this.f97717f = i14;
            this.f97718g = i15;
            this.f97719h = i16;
            this.f97720i = interfaceC19296gArr;
        }

        /* JADX INFO: renamed from: i */
        public static AudioAttributes m93433i(C19292e c19292e, boolean z10) {
            return z10 ? m93434j() : c19292e.m93201b();
        }

        /* JADX INFO: renamed from: j */
        public static AudioAttributes m93434j() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* JADX INFO: renamed from: a */
        public AudioTrack m93435a(boolean z10, C19292e c19292e, int i10) throws InterfaceC19314s.b {
            try {
                AudioTrack audioTrackM93438d = m93438d(z10, c19292e, i10);
                int state = audioTrackM93438d.getState();
                if (state == 1) {
                    return audioTrackM93438d;
                }
                try {
                    audioTrackM93438d.release();
                } catch (Exception unused) {
                }
                throw new InterfaceC19314s.b(state, this.f97716e, this.f97717f, this.f97719h, this.f97712a, m93444l(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                throw new InterfaceC19314s.b(0, this.f97716e, this.f97717f, this.f97719h, this.f97712a, m93444l(), e10);
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m93436b(f fVar) {
            return fVar.f97714c == this.f97714c && fVar.f97718g == this.f97718g && fVar.f97716e == this.f97716e && fVar.f97717f == this.f97717f && fVar.f97715d == this.f97715d;
        }

        /* JADX INFO: renamed from: c */
        public f m93437c(int i10) {
            return new f(this.f97712a, this.f97713b, this.f97714c, this.f97715d, this.f97716e, this.f97717f, this.f97718g, i10, this.f97720i);
        }

        /* JADX INFO: renamed from: d */
        public final AudioTrack m93438d(boolean z10, C19292e c19292e, int i10) {
            int i11 = C15703m0.f83822a;
            if (i11 >= 29) {
                return m93440f(z10, c19292e, i10);
            }
            return i11 >= 21 ? m93439e(z10, c19292e, i10) : m93441g(c19292e, i10);
        }

        /* JADX INFO: renamed from: e */
        public final AudioTrack m93439e(boolean z10, C19292e c19292e, int i10) {
            return new AudioTrack(m93433i(c19292e, z10), C19321z.m93371K(this.f97716e, this.f97717f, this.f97718g), this.f97719h, 1, i10);
        }

        /* JADX INFO: renamed from: f */
        public final AudioTrack m93440f(boolean z10, C19292e c19292e, int i10) {
            return new AudioTrack.Builder().setAudioAttributes(m93433i(c19292e, z10)).setAudioFormat(C19321z.m93371K(this.f97716e, this.f97717f, this.f97718g)).setTransferMode(1).setBufferSizeInBytes(this.f97719h).setSessionId(i10).setOffloadedPlayback(this.f97714c == 1).build();
        }

        /* JADX INFO: renamed from: g */
        public final AudioTrack m93441g(C19292e c19292e, int i10) {
            int iM80617a0 = C15703m0.m80617a0(c19292e.f97468c);
            return i10 == 0 ? new AudioTrack(iM80617a0, this.f97716e, this.f97717f, this.f97718g, this.f97719h, 1) : new AudioTrack(iM80617a0, this.f97716e, this.f97717f, this.f97718g, this.f97719h, 1, i10);
        }

        /* JADX INFO: renamed from: h */
        public long m93442h(long j10) {
            return (j10 * 1000000) / ((long) this.f97716e);
        }

        /* JADX INFO: renamed from: k */
        public long m93443k(long j10) {
            return (j10 * 1000000) / ((long) this.f97712a.f95628z);
        }

        /* JADX INFO: renamed from: l */
        public boolean m93444l() {
            return this.f97714c == 1;
        }
    }

    /* JADX INFO: renamed from: vb.z$j */
    public static final class j<T extends Exception> {

        /* JADX INFO: renamed from: a */
        public final long f97728a;

        /* JADX INFO: renamed from: b */
        public T f97729b;

        /* JADX INFO: renamed from: c */
        public long f97730c;

        public j(long j10) {
            this.f97728a = j10;
        }

        /* JADX INFO: renamed from: a */
        public void m93445a() {
            this.f97729b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        /* JADX INFO: renamed from: b */
        public void m93446b(T t10) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f97729b == null) {
                this.f97729b = t10;
                this.f97730c = this.f97728a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f97730c) {
                T t11 = this.f97729b;
                if (t11 != t10) {
                    t11.addSuppressed(t10);
                }
                T t12 = this.f97729b;
                m93445a();
                throw t12;
            }
        }
    }

    /* JADX INFO: renamed from: vb.z$l */
    public final class l {

        /* JADX INFO: renamed from: a */
        public final Handler f97732a = new Handler();

        /* JADX INFO: renamed from: b */
        public final AudioTrack$StreamEventCallback f97733b;

        /* JADX INFO: renamed from: vb.z$l$a */
        public class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19321z f97735a;

            public a(C19321z c19321z) {
                this.f97735a = c19321z;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                C15678a.m80394f(audioTrack == C19321z.this.f97697u);
                if (C19321z.this.f97694r == null || !C19321z.this.f97669U) {
                    return;
                }
                C19321z.this.f97694r.mo93197e();
            }

            public void onTearDown(AudioTrack audioTrack) {
                C15678a.m80394f(audioTrack == C19321z.this.f97697u);
                if (C19321z.this.f97694r == null || !C19321z.this.f97669U) {
                    return;
                }
                C19321z.this.f97694r.mo93197e();
            }
        }

        public l() {
            this.f97733b = new a(C19321z.this);
        }

        /* JADX INFO: renamed from: a */
        public void m93447a(AudioTrack audioTrack) {
            Handler handler = this.f97732a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC0113u0(handler), this.f97733b);
        }

        /* JADX INFO: renamed from: b */
        public void m93448b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f97733b);
            this.f97732a.removeCallbacksAndMessages(null);
        }
    }

    public C19321z(e eVar) {
        this.f97675a = eVar.f97706a;
        c cVar = eVar.f97707b;
        this.f97677b = cVar;
        int i10 = C15703m0.f83822a;
        this.f97679c = i10 >= 21 && eVar.f97708c;
        this.f97687k = i10 >= 23 && eVar.f97709d;
        this.f97688l = i10 >= 29 ? eVar.f97710e : 0;
        this.f97692p = eVar.f97711f;
        this.f97684h = new ConditionVariable(true);
        this.f97685i = new C19316u(new k(this, null));
        C19319x c19319x = new C19319x();
        this.f97680d = c19319x;
        C19305k0 c19305k0 = new C19305k0();
        this.f97681e = c19305k0;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C19297g0(), c19319x, c19305k0);
        Collections.addAll(arrayList, cVar.mo93419b());
        this.f97682f = (InterfaceC19296g[]) arrayList.toArray(new InterfaceC19296g[0]);
        this.f97683g = new InterfaceC19296g[]{new C19289c0()};
        this.f97658J = 1.0f;
        this.f97698v = C19292e.f97464g;
        this.f97671W = 0;
        this.f97672X = new C19317v(0, LlmConfig.TEMPERATURE_MIN);
        C18833q2 c18833q2 = C18833q2.f95688d;
        this.f97700x = new i(c18833q2, false, 0L, 0L, null);
        this.f97701y = c18833q2;
        this.f97666R = -1;
        this.f97659K = new InterfaceC19296g[0];
        this.f97660L = new ByteBuffer[0];
        this.f97686j = new ArrayDeque<>();
        this.f97690n = new j<>(100L);
        this.f97691o = new j<>(100L);
    }

    /* JADX INFO: renamed from: K */
    public static AudioFormat m93371K(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    /* JADX INFO: renamed from: M */
    public static int m93372M(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        C15678a.m80394f(minBufferSize != -2);
        return minBufferSize;
    }

    /* JADX INFO: renamed from: N */
    public static int m93373N(int i10) {
        int i11 = C15703m0.f83822a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(C15703m0.f83823b) && i10 == 1) {
            i10 = 2;
        }
        return C15703m0.m80581D(i10);
    }

    /* JADX INFO: renamed from: O */
    public static Pair<Integer, Integer> m93374O(C18822o1 c18822o1, C19294f c19294f) {
        int iM80731d = C15714w.m80731d((String) C15678a.m80393e(c18822o1.f95614l), c18822o1.f95611i);
        int iM93376Q = 6;
        if (iM80731d != 5 && iM80731d != 6 && iM80731d != 18 && iM80731d != 17 && iM80731d != 7 && iM80731d != 8 && iM80731d != 14) {
            return null;
        }
        if (iM80731d == 18 && !c19294f.m93229f(18)) {
            iM80731d = 6;
        } else if (iM80731d == 8 && !c19294f.m93229f(8)) {
            iM80731d = 7;
        }
        if (!c19294f.m93229f(iM80731d)) {
            return null;
        }
        if (iM80731d != 18) {
            iM93376Q = c18822o1.f95627y;
            if (iM93376Q > c19294f.m93228e()) {
                return null;
            }
        } else if (C15703m0.f83822a >= 29) {
            int i10 = c18822o1.f95628z;
            if (i10 == -1) {
                i10 = 48000;
            }
            iM93376Q = m93376Q(18, i10);
            if (iM93376Q == 0) {
                C15710s.m80717i("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                return null;
            }
        }
        int iM93373N = m93373N(iM93376Q);
        if (iM93373N == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM80731d), Integer.valueOf(iM93373N));
    }

    /* JADX INFO: renamed from: P */
    public static int m93375P(int i10, ByteBuffer byteBuffer) {
        switch (i10) {
            case 5:
            case 6:
            case 18:
                return C19286b.m93161d(byteBuffer);
            case 7:
            case 8:
                return C19287b0.m93171e(byteBuffer);
            case 9:
                int iM93222m = C19293e0.m93222m(C15703m0.m80585F(byteBuffer, byteBuffer.position()));
                if (iM93222m != -1) {
                    return iM93222m;
                }
                C18246q0.m88765a();
                return 0;
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            default:
                C19320y.m93367a(38, "Unexpected audio encoding: ", i10);
                return 0;
            case 14:
                int iM93158a = C19286b.m93158a(byteBuffer);
                if (iM93158a == -1) {
                    return 0;
                }
                return C19286b.m93165h(byteBuffer, iM93158a) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return C19288c.m93176c(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static int m93376Q(int i10, int i11) {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i12 = 8; i12 > 0; i12--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(C15703m0.m80581D(i12)).build(), audioAttributesBuild)) {
                return i12;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: X */
    public static boolean m93377X(int i10) {
        return (C15703m0.f83822a >= 24 && i10 == -6) || i10 == -32;
    }

    /* JADX INFO: renamed from: Z */
    public static boolean m93378Z(AudioTrack audioTrack) {
        return C15703m0.f83822a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m93379a0(C18822o1 c18822o1, C19294f c19294f) {
        return m93374O(c18822o1, c19294f) != null;
    }

    /* JADX INFO: renamed from: j0 */
    public static void m93380j0(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }

    /* JADX INFO: renamed from: k0 */
    public static void m93381k0(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    /* JADX INFO: renamed from: q0 */
    public static int m93382q0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    /* JADX INFO: renamed from: D */
    public final void m93388D(long j10) {
        C18833q2 c18833q2Mo93422e = m93412m0() ? this.f97677b.mo93422e(m93395L()) : C18833q2.f95688d;
        boolean zMo93421d = m93412m0() ? this.f97677b.mo93421d(m93398T()) : false;
        this.f97686j.add(new i(c18833q2Mo93422e, zMo93421d, Math.max(0L, j10), this.f97696t.m93442h(m93400V()), null));
        m93411l0();
        InterfaceC19314s.c cVar = this.f97694r;
        if (cVar != null) {
            cVar.onSkipSilenceEnabledChanged(zMo93421d);
        }
    }

    /* JADX INFO: renamed from: E */
    public final long m93389E(long j10) {
        while (!this.f97686j.isEmpty() && j10 >= this.f97686j.getFirst().f97727d) {
            this.f97700x = this.f97686j.remove();
        }
        i iVar = this.f97700x;
        long j11 = j10 - iVar.f97727d;
        if (iVar.f97724a.equals(C18833q2.f95688d)) {
            return this.f97700x.f97726c + j11;
        }
        if (this.f97686j.isEmpty()) {
            return this.f97700x.f97726c + this.f97677b.mo93418a(j11);
        }
        i first = this.f97686j.getFirst();
        return first.f97726c - C15703m0.m80610U(first.f97727d - j10, this.f97700x.f97724a.f95690a);
    }

    /* JADX INFO: renamed from: F */
    public final long m93390F(long j10) {
        return j10 + this.f97696t.m93442h(this.f97677b.mo93420c());
    }

    /* JADX INFO: renamed from: G */
    public final AudioTrack m93391G(f fVar) throws InterfaceC19314s.b {
        try {
            return fVar.m93435a(this.f97673Y, this.f97698v, this.f97671W);
        } catch (InterfaceC19314s.b e10) {
            InterfaceC19314s.c cVar = this.f97694r;
            if (cVar != null) {
                cVar.mo93193a(e10);
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: H */
    public final AudioTrack m93392H() throws InterfaceC19314s.b {
        try {
            return m93391G((f) C15678a.m80393e(this.f97696t));
        } catch (InterfaceC19314s.b e10) {
            f fVar = this.f97696t;
            if (fVar.f97719h > 1000000) {
                f fVarM93437c = fVar.m93437c(CrashStatKey.STATS_REPORT_FINISHED);
                try {
                    AudioTrack audioTrackM93391G = m93391G(fVarM93437c);
                    this.f97696t = fVarM93437c;
                    return audioTrackM93391G;
                } catch (InterfaceC19314s.b e11) {
                    e10.addSuppressed(e11);
                    m93403b0();
                    throw e10;
                }
            }
            m93403b0();
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: I */
    public final boolean m93393I() throws p679vb.InterfaceC19314s.e {
        /*
            r9 = this;
            int r0 = r9.f97666R
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.f97666R = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.f97666R
            vb.g[] r5 = r9.f97659K
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.mo93238d()
        L1f:
            r9.m93405d0(r7)
            boolean r0 = r4.mo93236a()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.f97666R
            int r0 = r0 + r1
            r9.f97666R = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f97663O
            if (r0 == 0) goto L3b
            r9.m93415p0(r0, r7)
            java.nio.ByteBuffer r0 = r9.f97663O
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.f97666R = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p679vb.C19321z.m93393I():boolean");
    }

    /* JADX INFO: renamed from: J */
    public final void m93394J() {
        int i10 = 0;
        while (true) {
            InterfaceC19296g[] interfaceC19296gArr = this.f97659K;
            if (i10 >= interfaceC19296gArr.length) {
                return;
            }
            InterfaceC19296g interfaceC19296g = interfaceC19296gArr[i10];
            interfaceC19296g.flush();
            this.f97660L[i10] = interfaceC19296g.mo93237b();
            i10++;
        }
    }

    /* JADX INFO: renamed from: L */
    public final C18833q2 m93395L() {
        return m93396R().f97724a;
    }

    /* JADX INFO: renamed from: R */
    public final i m93396R() {
        i iVar = this.f97699w;
        if (iVar != null) {
            return iVar;
        }
        return !this.f97686j.isEmpty() ? this.f97686j.getLast() : this.f97700x;
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: S */
    public final int m93397S(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        int i10 = C15703m0.f83822a;
        if (i10 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i10 == 30 && C15703m0.f83825d.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: T */
    public boolean m93398T() {
        return m93396R().f97725b;
    }

    /* JADX INFO: renamed from: U */
    public final long m93399U() {
        f fVar = this.f97696t;
        return fVar.f97714c == 0 ? this.f97650B / ((long) fVar.f97713b) : this.f97651C;
    }

    /* JADX INFO: renamed from: V */
    public final long m93400V() {
        f fVar = this.f97696t;
        return fVar.f97714c == 0 ? this.f97652D / ((long) fVar.f97715d) : this.f97653E;
    }

    /* JADX INFO: renamed from: W */
    public final void m93401W() throws InterfaceC19314s.b {
        C19027o1 c19027o1;
        this.f97684h.block();
        AudioTrack audioTrackM93392H = m93392H();
        this.f97697u = audioTrackM93392H;
        if (m93378Z(audioTrackM93392H)) {
            m93406e0(this.f97697u);
            if (this.f97688l != 3) {
                AudioTrack audioTrack = this.f97697u;
                C18822o1 c18822o1 = this.f97696t.f97712a;
                audioTrack.setOffloadDelayPadding(c18822o1.f95598B, c18822o1.f95599C);
            }
        }
        if (C15703m0.f83822a >= 31 && (c19027o1 = this.f97693q) != null) {
            b.m93417a(this.f97697u, c19027o1);
        }
        this.f97671W = this.f97697u.getAudioSessionId();
        C19316u c19316u = this.f97685i;
        AudioTrack audioTrack2 = this.f97697u;
        f fVar = this.f97696t;
        c19316u.m93356t(audioTrack2, fVar.f97714c == 2, fVar.f97718g, fVar.f97715d, fVar.f97719h);
        m93410i0();
        int i10 = this.f97672X.f97637a;
        if (i10 != 0) {
            this.f97697u.attachAuxEffect(i10);
            this.f97697u.setAuxEffectSendLevel(this.f97672X.f97638b);
        }
        this.f97656H = true;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m93402Y() {
        return this.f97697u != null;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: a */
    public boolean mo93305a() {
        if (m93402Y()) {
            return this.f97667S && !mo93312h();
        }
        return true;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: b */
    public boolean mo93306b(C18822o1 c18822o1) {
        return mo93308d(c18822o1) != 0;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m93403b0() {
        if (this.f97696t.m93444l()) {
            this.f97676a0 = true;
        }
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: c */
    public void mo93307c(C19027o1 c19027o1) {
        this.f97693q = c19027o1;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m93404c0() {
        if (this.f97668T) {
            return;
        }
        this.f97668T = true;
        this.f97685i.m93345h(m93400V());
        this.f97697u.stop();
        this.f97649A = 0;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: d */
    public int mo93308d(C18822o1 c18822o1) {
        if (!"audio/raw".equals(c18822o1.f95614l)) {
            return ((this.f97676a0 || !m93414o0(c18822o1, this.f97698v)) && !m93379a0(c18822o1, this.f97675a)) ? 0 : 2;
        }
        boolean zM80645o0 = C15703m0.m80645o0(c18822o1.f95597A);
        int i10 = c18822o1.f95597A;
        if (zM80645o0) {
            return (i10 == 2 || (this.f97679c && i10 == 4)) ? 2 : 1;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Invalid PCM encoding: ");
        sb2.append(i10);
        C15710s.m80717i("DefaultAudioSink", sb2.toString());
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m93405d0(long j10) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.f97659K.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                byteBuffer = this.f97660L[i10 - 1];
            } else {
                byteBuffer = this.f97661M;
                if (byteBuffer == null) {
                    byteBuffer = InterfaceC19296g.f97496a;
                }
            }
            if (i10 == length) {
                m93415p0(byteBuffer, j10);
            } else {
                InterfaceC19296g interfaceC19296g = this.f97659K[i10];
                if (i10 > this.f97666R) {
                    interfaceC19296g.mo93181c(byteBuffer);
                }
                ByteBuffer byteBufferMo93237b = interfaceC19296g.mo93237b();
                this.f97660L[i10] = byteBufferMo93237b;
                if (byteBufferMo93237b.hasRemaining()) {
                    i10++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i10--;
            }
        }
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: e */
    public C18833q2 mo93309e() {
        return this.f97687k ? this.f97701y : m93395L();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m93406e0(AudioTrack audioTrack) {
        if (this.f97689m == null) {
            this.f97689m = new l();
        }
        this.f97689m.m93447a(audioTrack);
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: f */
    public void mo93310f(float f10) {
        if (this.f97658J != f10) {
            this.f97658J = f10;
            m93410i0();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m93407f0() {
        this.f97650B = 0L;
        this.f97651C = 0L;
        this.f97652D = 0L;
        this.f97653E = 0L;
        this.f97678b0 = false;
        this.f97654F = 0;
        this.f97700x = new i(m93395L(), m93398T(), 0L, 0L, null);
        this.f97657I = 0L;
        this.f97699w = null;
        this.f97686j.clear();
        this.f97661M = null;
        this.f97662N = 0;
        this.f97663O = null;
        this.f97668T = false;
        this.f97667S = false;
        this.f97666R = -1;
        this.f97702z = null;
        this.f97649A = 0;
        this.f97681e.m93281m();
        m93394J();
    }

    @Override // p679vb.InterfaceC19314s
    public void flush() {
        if (m93402Y()) {
            m93407f0();
            if (this.f97685i.m93347j()) {
                this.f97697u.pause();
            }
            if (m93378Z(this.f97697u)) {
                ((l) C15678a.m80393e(this.f97689m)).m93448b(this.f97697u);
            }
            AudioTrack audioTrack = this.f97697u;
            this.f97697u = null;
            if (C15703m0.f83822a < 21 && !this.f97670V) {
                this.f97671W = 0;
            }
            f fVar = this.f97695s;
            if (fVar != null) {
                this.f97696t = fVar;
                this.f97695s = null;
            }
            this.f97685i.m93354r();
            this.f97684h.close();
            new a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f97691o.m93445a();
        this.f97690n.m93445a();
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: g */
    public void mo93311g(C18833q2 c18833q2) {
        C18833q2 c18833q3 = new C18833q2(C15703m0.m80644o(c18833q2.f95690a, 0.1f, 8.0f), C15703m0.m80644o(c18833q2.f95691b, 0.1f, 8.0f));
        if (!this.f97687k || C15703m0.f83822a < 23) {
            m93408g0(c18833q3, m93398T());
        } else {
            m93409h0(c18833q3);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m93408g0(C18833q2 c18833q2, boolean z10) {
        i iVarM93396R = m93396R();
        if (c18833q2.equals(iVarM93396R.f97724a) && z10 == iVarM93396R.f97725b) {
            return;
        }
        i iVar = new i(c18833q2, z10, -9223372036854775807L, -9223372036854775807L, null);
        if (m93402Y()) {
            this.f97699w = iVar;
        } else {
            this.f97700x = iVar;
        }
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: h */
    public boolean mo93312h() {
        return m93402Y() && this.f97685i.m93346i(m93400V());
    }

    /* JADX INFO: renamed from: h0 */
    public final void m93409h0(C18833q2 c18833q2) {
        if (m93402Y()) {
            try {
                this.f97697u.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(c18833q2.f95690a).setPitch(c18833q2.f95691b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                C15710s.m80718j("DefaultAudioSink", "Failed to set playback params", e10);
            }
            c18833q2 = new C18833q2(this.f97697u.getPlaybackParams().getSpeed(), this.f97697u.getPlaybackParams().getPitch());
            this.f97685i.m93357u(c18833q2.f95690a);
        }
        this.f97701y = c18833q2;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: i */
    public void mo93313i(int i10) {
        if (this.f97671W != i10) {
            this.f97671W = i10;
            this.f97670V = i10 != 0;
            flush();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m93410i0() {
        if (m93402Y()) {
            int i10 = C15703m0.f83822a;
            AudioTrack audioTrack = this.f97697u;
            if (i10 >= 21) {
                m93380j0(audioTrack, this.f97658J);
            } else {
                m93381k0(audioTrack, this.f97658J);
            }
        }
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: j */
    public void mo93314j() {
        if (this.f97673Y) {
            this.f97673Y = false;
            flush();
        }
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: k */
    public boolean mo93315k(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.f97661M;
        C15678a.m80389a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f97695s != null) {
            if (!m93393I()) {
                return false;
            }
            if (this.f97695s.m93436b(this.f97696t)) {
                this.f97696t = this.f97695s;
                this.f97695s = null;
                if (m93378Z(this.f97697u) && this.f97688l != 3) {
                    this.f97697u.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f97697u;
                    C18822o1 c18822o1 = this.f97696t.f97712a;
                    audioTrack.setOffloadDelayPadding(c18822o1.f95598B, c18822o1.f95599C);
                    this.f97678b0 = true;
                }
            } else {
                m93404c0();
                if (mo93312h()) {
                    return false;
                }
                flush();
            }
            m93388D(j10);
        }
        if (!m93402Y()) {
            try {
                m93401W();
            } catch (InterfaceC19314s.b e10) {
                if (e10.f97587b) {
                    throw e10;
                }
                this.f97690n.m93446b(e10);
                return false;
            }
        }
        this.f97690n.m93445a();
        if (this.f97656H) {
            this.f97657I = Math.max(0L, j10);
            this.f97655G = false;
            this.f97656H = false;
            if (this.f97687k && C15703m0.f83822a >= 23) {
                m93409h0(this.f97701y);
            }
            m93388D(j10);
            if (this.f97669U) {
                play();
            }
        }
        if (!this.f97685i.m93349l(m93400V())) {
            return false;
        }
        if (this.f97661M == null) {
            C15678a.m80389a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            f fVar = this.f97696t;
            if (fVar.f97714c != 0 && this.f97654F == 0) {
                int iM93375P = m93375P(fVar.f97718g, byteBuffer);
                this.f97654F = iM93375P;
                if (iM93375P == 0) {
                    return true;
                }
            }
            if (this.f97699w != null) {
                if (!m93393I()) {
                    return false;
                }
                m93388D(j10);
                this.f97699w = null;
            }
            long jM93443k = this.f97657I + this.f97696t.m93443k(m93399U() - this.f97681e.m93280l());
            if (!this.f97655G && Math.abs(jM93443k - j10) > 200000) {
                this.f97694r.mo93193a(new InterfaceC19314s.d(j10, jM93443k));
                this.f97655G = true;
            }
            if (this.f97655G) {
                if (!m93393I()) {
                    return false;
                }
                long j11 = j10 - jM93443k;
                this.f97657I += j11;
                this.f97655G = false;
                m93388D(j10);
                InterfaceC19314s.c cVar = this.f97694r;
                if (cVar != null && j11 != 0) {
                    cVar.mo93196d();
                }
            }
            if (this.f97696t.f97714c == 0) {
                this.f97650B += (long) byteBuffer.remaining();
            } else {
                this.f97651C += (long) (this.f97654F * i10);
            }
            this.f97661M = byteBuffer;
            this.f97662N = i10;
        }
        m93405d0(j10);
        if (!this.f97661M.hasRemaining()) {
            this.f97661M = null;
            this.f97662N = 0;
            return true;
        }
        if (!this.f97685i.m93348k(m93400V())) {
            return false;
        }
        C15710s.m80717i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: l */
    public void mo93316l() throws InterfaceC19314s.e {
        if (!this.f97667S && m93402Y() && m93393I()) {
            m93404c0();
            this.f97667S = true;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m93411l0() {
        InterfaceC19296g[] interfaceC19296gArr = this.f97696t.f97720i;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC19296g interfaceC19296g : interfaceC19296gArr) {
            if (interfaceC19296g.isActive()) {
                arrayList.add(interfaceC19296g);
            } else {
                interfaceC19296g.flush();
            }
        }
        int size = arrayList.size();
        this.f97659K = (InterfaceC19296g[]) arrayList.toArray(new InterfaceC19296g[size]);
        this.f97660L = new ByteBuffer[size];
        m93394J();
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: m */
    public long mo93317m(boolean z10) {
        if (!m93402Y() || this.f97656H) {
            return Long.MIN_VALUE;
        }
        return m93390F(m93389E(Math.min(this.f97685i.m93341d(z10), this.f97696t.m93442h(m93400V()))));
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m93412m0() {
        return (this.f97673Y || !"audio/raw".equals(this.f97696t.f97712a.f95614l) || m93413n0(this.f97696t.f97712a.f95597A)) ? false : true;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: n */
    public void mo93318n() {
        this.f97655G = true;
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m93413n0(int i10) {
        return this.f97679c && C15703m0.m80643n0(i10);
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: o */
    public void mo93319o() {
        C15678a.m80394f(C15703m0.f83822a >= 21);
        C15678a.m80394f(this.f97670V);
        if (this.f97673Y) {
            return;
        }
        this.f97673Y = true;
        flush();
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m93414o0(C18822o1 c18822o1, C19292e c19292e) {
        int iM80731d;
        int iM80581D;
        int iM93397S;
        if (C15703m0.f83822a < 29 || this.f97688l == 0 || (iM80731d = C15714w.m80731d((String) C15678a.m80393e(c18822o1.f95614l), c18822o1.f95611i)) == 0 || (iM80581D = C15703m0.m80581D(c18822o1.f95627y)) == 0 || (iM93397S = m93397S(m93371K(c18822o1.f95628z, iM80581D, iM80731d), c19292e.m93201b())) == 0) {
            return false;
        }
        if (iM93397S == 1) {
            return ((c18822o1.f95598B != 0 || c18822o1.f95599C != 0) && (this.f97688l == 1)) ? false : true;
        }
        if (iM93397S == 2) {
            return true;
        }
        C11759a0.m64510a();
        return false;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: p */
    public void mo93320p(boolean z10) {
        m93408g0(m93395L(), z10);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m93415p0(ByteBuffer byteBuffer, long j10) throws Exception {
        C19321z c19321z;
        ByteBuffer byteBuffer2;
        int iM93382q0;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.f97663O;
            if (byteBuffer3 != null) {
                C15678a.m80389a(byteBuffer3 == byteBuffer);
            } else {
                this.f97663O = byteBuffer;
                if (C15703m0.f83822a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f97664P;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f97664P = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f97664P, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f97665Q = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (C15703m0.f83822a < 21) {
                int iM93340c = this.f97685i.m93340c(this.f97652D);
                if (iM93340c > 0) {
                    iM93382q0 = this.f97697u.write(this.f97664P, this.f97665Q, Math.min(iRemaining2, iM93340c));
                    if (iM93382q0 > 0) {
                        this.f97665Q += iM93382q0;
                        byteBuffer.position(byteBuffer.position() + iM93382q0);
                    }
                } else {
                    iM93382q0 = 0;
                }
                c19321z = this;
                byteBuffer2 = byteBuffer;
            } else if (this.f97673Y) {
                C15678a.m80394f(j10 != -9223372036854775807L);
                c19321z = this;
                byteBuffer2 = byteBuffer;
                iM93382q0 = c19321z.m93416r0(this.f97697u, byteBuffer2, iRemaining2, j10);
            } else {
                c19321z = this;
                byteBuffer2 = byteBuffer;
                iM93382q0 = m93382q0(c19321z.f97697u, byteBuffer2, iRemaining2);
            }
            c19321z.f97674Z = SystemClock.elapsedRealtime();
            if (iM93382q0 < 0) {
                boolean zM93377X = m93377X(iM93382q0);
                if (zM93377X) {
                    m93403b0();
                }
                InterfaceC19314s.e eVar = new InterfaceC19314s.e(iM93382q0, c19321z.f97696t.f97712a, zM93377X);
                InterfaceC19314s.c cVar = c19321z.f97694r;
                if (cVar != null) {
                    cVar.mo93193a(eVar);
                }
                if (eVar.f97592b) {
                    throw eVar;
                }
                c19321z.f97691o.m93446b(eVar);
                return;
            }
            c19321z.f97691o.m93445a();
            if (m93378Z(c19321z.f97697u)) {
                long j11 = c19321z.f97653E;
                if (j11 > 0) {
                    c19321z.f97678b0 = false;
                }
                if (c19321z.f97669U && c19321z.f97694r != null && iM93382q0 < iRemaining2 && !c19321z.f97678b0) {
                    c19321z.f97694r.mo93198f(c19321z.f97685i.m93342e(j11));
                }
            }
            int i10 = c19321z.f97696t.f97714c;
            if (i10 == 0) {
                c19321z.f97652D += (long) iM93382q0;
            }
            if (iM93382q0 == iRemaining2) {
                if (i10 != 0) {
                    C15678a.m80394f(byteBuffer2 == c19321z.f97661M);
                    c19321z.f97653E += (long) (c19321z.f97654F * c19321z.f97662N);
                }
                c19321z.f97663O = null;
            }
        }
    }

    @Override // p679vb.InterfaceC19314s
    public void pause() {
        this.f97669U = false;
        if (m93402Y() && this.f97685i.m93353q()) {
            this.f97697u.pause();
        }
    }

    @Override // p679vb.InterfaceC19314s
    public void play() {
        this.f97669U = true;
        if (m93402Y()) {
            this.f97685i.m93358v();
            this.f97697u.play();
        }
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: q */
    public void mo93321q(InterfaceC19314s.c cVar) {
        this.f97694r = cVar;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: r */
    public void mo93322r() {
        if (C15703m0.f83822a < 25) {
            flush();
            return;
        }
        this.f97691o.m93445a();
        this.f97690n.m93445a();
        if (m93402Y()) {
            m93407f0();
            if (this.f97685i.m93347j()) {
                this.f97697u.pause();
            }
            this.f97697u.flush();
            this.f97685i.m93354r();
            C19316u c19316u = this.f97685i;
            AudioTrack audioTrack = this.f97697u;
            f fVar = this.f97696t;
            c19316u.m93356t(audioTrack, fVar.f97714c == 2, fVar.f97718g, fVar.f97715d, fVar.f97719h);
            this.f97656H = true;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final int m93416r0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (C15703m0.f83822a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.f97702z == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f97702z = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f97702z.putInt(1431633921);
        }
        if (this.f97649A == 0) {
            this.f97702z.putInt(4, i10);
            this.f97702z.putLong(8, j10 * 1000);
            this.f97702z.position(0);
            this.f97649A = i10;
        }
        int iRemaining = this.f97702z.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f97702z, iRemaining, 1);
            if (iWrite < 0) {
                this.f97649A = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iM93382q0 = m93382q0(audioTrack, byteBuffer, i10);
        if (iM93382q0 < 0) {
            this.f97649A = 0;
            return iM93382q0;
        }
        this.f97649A -= iM93382q0;
        return iM93382q0;
    }

    @Override // p679vb.InterfaceC19314s
    public void reset() {
        flush();
        for (InterfaceC19296g interfaceC19296g : this.f97682f) {
            interfaceC19296g.reset();
        }
        for (InterfaceC19296g interfaceC19296g2 : this.f97683g) {
            interfaceC19296g2.reset();
        }
        this.f97669U = false;
        this.f97676a0 = false;
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: s */
    public void mo93323s(C18822o1 c18822o1, int i10, int[] iArr) throws InterfaceC19314s.a {
        int i11;
        int iIntValue;
        int iIntValue2;
        int i12;
        int i13;
        InterfaceC19296g[] interfaceC19296gArr;
        int i14;
        int iM80614Y;
        int i15;
        int[] iArr2;
        if ("audio/raw".equals(c18822o1.f95614l)) {
            C15678a.m80389a(C15703m0.m80645o0(c18822o1.f95597A));
            int iM80614Y2 = C15703m0.m80614Y(c18822o1.f95597A, c18822o1.f95627y);
            InterfaceC19296g[] interfaceC19296gArr2 = m93413n0(c18822o1.f95597A) ? this.f97683g : this.f97682f;
            this.f97681e.m93282n(c18822o1.f95598B, c18822o1.f95599C);
            if (C15703m0.f83822a < 21 && c18822o1.f95627y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i16 = 0; i16 < 6; i16++) {
                    iArr2[i16] = i16;
                }
            } else {
                iArr2 = iArr;
            }
            this.f97680d.m93366l(iArr2);
            InterfaceC19296g.a aVar = new InterfaceC19296g.a(c18822o1.f95628z, c18822o1.f95627y, c18822o1.f95597A);
            for (InterfaceC19296g interfaceC19296g : interfaceC19296gArr2) {
                try {
                    InterfaceC19296g.a aVarMo93239e = interfaceC19296g.mo93239e(aVar);
                    if (interfaceC19296g.isActive()) {
                        aVar = aVarMo93239e;
                    }
                } catch (InterfaceC19296g.b e10) {
                    throw new InterfaceC19314s.a(e10, c18822o1);
                }
            }
            iIntValue = aVar.f97500c;
            i11 = aVar.f97498a;
            iIntValue2 = C15703m0.m80581D(aVar.f97499b);
            InterfaceC19296g[] interfaceC19296gArr3 = interfaceC19296gArr2;
            i14 = iM80614Y2;
            interfaceC19296gArr = interfaceC19296gArr3;
            i13 = 0;
            iM80614Y = C15703m0.m80614Y(iIntValue, aVar.f97499b);
        } else {
            InterfaceC19296g[] interfaceC19296gArr4 = new InterfaceC19296g[0];
            i11 = c18822o1.f95628z;
            if (m93414o0(c18822o1, this.f97698v)) {
                iIntValue = C15714w.m80731d((String) C15678a.m80393e(c18822o1.f95614l), c18822o1.f95611i);
                iIntValue2 = C15703m0.m80581D(c18822o1.f95627y);
                i12 = 1;
            } else {
                Pair<Integer, Integer> pairM93374O = m93374O(c18822o1, this.f97675a);
                if (pairM93374O == null) {
                    String strValueOf = String.valueOf(c18822o1);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
                    sb2.append("Unable to configure passthrough for: ");
                    sb2.append(strValueOf);
                    throw new InterfaceC19314s.a(sb2.toString(), c18822o1);
                }
                iIntValue = ((Integer) pairM93374O.first).intValue();
                iIntValue2 = ((Integer) pairM93374O.second).intValue();
                i12 = 2;
            }
            i13 = i12;
            interfaceC19296gArr = interfaceC19296gArr4;
            i14 = -1;
            iM80614Y = -1;
        }
        int i17 = iIntValue;
        int i18 = i11;
        if (i10 != 0) {
            i15 = i10;
        } else {
            int iMo93146a = this.f97692p.mo93146a(m93372M(i18, iIntValue2, i17), i17, i13, iM80614Y, i18, this.f97687k ? 8.0d : 1.0d);
            i17 = i17;
            i15 = iMo93146a;
        }
        if (i17 == 0) {
            String strValueOf2 = String.valueOf(c18822o1);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 48);
            sb3.append("Invalid output encoding (mode=");
            sb3.append(i13);
            sb3.append(") for: ");
            sb3.append(strValueOf2);
            throw new InterfaceC19314s.a(sb3.toString(), c18822o1);
        }
        if (iIntValue2 != 0) {
            this.f97676a0 = false;
            f fVar = new f(c18822o1, i14, i13, iM80614Y, i18, iIntValue2, i17, i15, interfaceC19296gArr);
            if (m93402Y()) {
                this.f97695s = fVar;
                return;
            } else {
                this.f97696t = fVar;
                return;
            }
        }
        String strValueOf3 = String.valueOf(c18822o1);
        StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 54);
        sb4.append("Invalid output channel config (mode=");
        sb4.append(i13);
        sb4.append(") for: ");
        sb4.append(strValueOf3);
        throw new InterfaceC19314s.a(sb4.toString(), c18822o1);
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: t */
    public void mo93324t(C19292e c19292e) {
        if (this.f97698v.equals(c19292e)) {
            return;
        }
        this.f97698v = c19292e;
        if (this.f97673Y) {
            return;
        }
        flush();
    }

    @Override // p679vb.InterfaceC19314s
    /* JADX INFO: renamed from: u */
    public void mo93325u(C19317v c19317v) {
        if (this.f97672X.equals(c19317v)) {
            return;
        }
        int i10 = c19317v.f97637a;
        float f10 = c19317v.f97638b;
        AudioTrack audioTrack = this.f97697u;
        if (audioTrack != null) {
            if (this.f97672X.f97637a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f97697u.setAuxEffectSendLevel(f10);
            }
        }
        this.f97672X = c19317v;
    }

    /* JADX INFO: renamed from: vb.z$h */
    public static final class h extends RuntimeException {
        public /* synthetic */ h(String str, a aVar) {
            this(str);
        }

        public h(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: vb.z$k */
    public final class k implements C19316u.a {
        public k() {
        }

        @Override // p679vb.C19316u.a
        /* JADX INFO: renamed from: a */
        public void mo93359a(int i10, long j10) {
            if (C19321z.this.f97694r != null) {
                C19321z.this.f97694r.mo93195c(i10, j10, SystemClock.elapsedRealtime() - C19321z.this.f97674Z);
            }
        }

        @Override // p679vb.C19316u.a
        /* JADX INFO: renamed from: b */
        public void mo93360b(long j10) {
            if (C19321z.this.f97694r != null) {
                C19321z.this.f97694r.mo93194b(j10);
            }
        }

        @Override // p679vb.C19316u.a
        /* JADX INFO: renamed from: c */
        public void mo93361c(long j10) {
            StringBuilder sb2 = new StringBuilder(61);
            sb2.append("Ignoring impossibly large audio latency: ");
            sb2.append(j10);
            C15710s.m80717i("DefaultAudioSink", sb2.toString());
        }

        @Override // p679vb.C19316u.a
        /* JADX INFO: renamed from: d */
        public void mo93362d(long j10, long j11, long j12, long j13) {
            long jM93399U = C19321z.this.m93399U();
            long jM93400V = C19321z.this.m93400V();
            StringBuilder sb2 = new StringBuilder(182);
            sb2.append("Spurious audio timestamp (frame position mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            sb2.append(jM93399U);
            sb2.append(", ");
            sb2.append(jM93400V);
            String string = sb2.toString();
            if (C19321z.f97648c0) {
                throw new h(string, null);
            }
            C15710s.m80717i("DefaultAudioSink", string);
        }

        @Override // p679vb.C19316u.a
        /* JADX INFO: renamed from: e */
        public void mo93363e(long j10, long j11, long j12, long j13) {
            long jM93399U = C19321z.this.m93399U();
            long jM93400V = C19321z.this.m93400V();
            StringBuilder sb2 = new StringBuilder(180);
            sb2.append("Spurious audio timestamp (system clock mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            sb2.append(jM93399U);
            sb2.append(", ");
            sb2.append(jM93400V);
            String string = sb2.toString();
            if (C19321z.f97648c0) {
                throw new h(string, null);
            }
            C15710s.m80717i("DefaultAudioSink", string);
        }

        public /* synthetic */ k(C19321z c19321z, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: vb.z$i */
    public static final class i {

        /* JADX INFO: renamed from: a */
        public final C18833q2 f97724a;

        /* JADX INFO: renamed from: b */
        public final boolean f97725b;

        /* JADX INFO: renamed from: c */
        public final long f97726c;

        /* JADX INFO: renamed from: d */
        public final long f97727d;

        public i(C18833q2 c18833q2, boolean z10, long j10, long j11) {
            this.f97724a = c18833q2;
            this.f97725b = z10;
            this.f97726c = j10;
            this.f97727d = j11;
        }

        public /* synthetic */ i(C18833q2 c18833q2, boolean z10, long j10, long j11, a aVar) {
            this(c18833q2, z10, j10, j11);
        }
    }

    /* JADX INFO: renamed from: vb.z$g */
    public static class g implements c {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19296g[] f97721a;

        /* JADX INFO: renamed from: b */
        public final C19299h0 f97722b;

        /* JADX INFO: renamed from: c */
        public final C19303j0 f97723c;

        public g(InterfaceC19296g[] interfaceC19296gArr, C19299h0 c19299h0, C19303j0 c19303j0) {
            InterfaceC19296g[] interfaceC19296gArr2 = new InterfaceC19296g[interfaceC19296gArr.length + 2];
            this.f97721a = interfaceC19296gArr2;
            System.arraycopy(interfaceC19296gArr, 0, interfaceC19296gArr2, 0, interfaceC19296gArr.length);
            this.f97722b = c19299h0;
            this.f97723c = c19303j0;
            interfaceC19296gArr2[interfaceC19296gArr.length] = c19299h0;
            interfaceC19296gArr2[interfaceC19296gArr.length + 1] = c19303j0;
        }

        @Override // p679vb.C19321z.c
        /* JADX INFO: renamed from: a */
        public long mo93418a(long j10) {
            return this.f97723c.m93277f(j10);
        }

        @Override // p679vb.C19321z.c
        /* JADX INFO: renamed from: b */
        public InterfaceC19296g[] mo93419b() {
            return this.f97721a;
        }

        @Override // p679vb.C19321z.c
        /* JADX INFO: renamed from: c */
        public long mo93420c() {
            return this.f97722b.m93246o();
        }

        @Override // p679vb.C19321z.c
        /* JADX INFO: renamed from: d */
        public boolean mo93421d(boolean z10) {
            this.f97722b.m93252u(z10);
            return z10;
        }

        @Override // p679vb.C19321z.c
        /* JADX INFO: renamed from: e */
        public C18833q2 mo93422e(C18833q2 c18833q2) {
            this.f97723c.m93279h(c18833q2.f95690a);
            this.f97723c.m93278g(c18833q2.f95691b);
            return c18833q2;
        }

        public g(InterfaceC19296g... interfaceC19296gArr) {
            this(interfaceC19296gArr, new C19299h0(), new C19303j0());
        }
    }

    public /* synthetic */ C19321z(e eVar, a aVar) {
        this(eVar);
    }
}
