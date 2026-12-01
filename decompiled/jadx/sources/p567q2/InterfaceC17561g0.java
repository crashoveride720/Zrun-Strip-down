package p567q2;

import java.util.List;
import java.util.Objects;
import p618s2.C18339a;
import p618s2.C18341c;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.g0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17561g0 {

    /* JADX INFO: renamed from: q2.g0$b */
    public static final class b {

        /* JADX INFO: renamed from: b */
        public static final b f89448b = new a().m85690e();

        /* JADX INFO: renamed from: c */
        public static final String f89449c = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: a */
        public final C17578p f89450a;

        /* JADX INFO: renamed from: q2.g0$b$a */
        public static final class a {

            /* JADX INFO: renamed from: b */
            public static final int[] f89451b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a */
            public final C17578p.b f89452a = new C17578p.b();

            /* JADX INFO: renamed from: a */
            public a m85686a(int i10) {
                this.f89452a.m85831a(i10);
                return this;
            }

            /* JADX INFO: renamed from: b */
            public a m85687b(b bVar) {
                this.f89452a.m85832b(bVar.f89450a);
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m85688c(int... iArr) {
                this.f89452a.m85833c(iArr);
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m85689d(int i10, boolean z10) {
                this.f89452a.m85834d(i10, z10);
                return this;
            }

            /* JADX INFO: renamed from: e */
            public b m85690e() {
                return new b(this.f89452a.m85835e());
            }
        }

        public b(C17578p c17578p) {
            this.f89450a = c17578p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f89450a.equals(((b) obj).f89450a);
            }
            return false;
        }

        public int hashCode() {
            return this.f89450a.hashCode();
        }
    }

    /* JADX INFO: renamed from: q2.g0$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C17578p f89453a;

        public c(C17578p c17578p) {
            this.f89453a = c17578p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f89453a.equals(((c) obj).f89453a);
            }
            return false;
        }

        public int hashCode() {
            return this.f89453a.hashCode();
        }
    }

    /* JADX INFO: renamed from: q2.g0$d */
    public interface d {
        /* JADX INFO: renamed from: B */
        default void mo85691B(C17557e0 c17557e0) {
        }

        /* JADX INFO: renamed from: E */
        default void mo85692E(b bVar) {
        }

        /* JADX INFO: renamed from: G */
        default void mo85693G(AbstractC17569k0 abstractC17569k0, int i10) {
        }

        /* JADX INFO: renamed from: I */
        default void mo85694I(C17592y c17592y) {
        }

        /* JADX INFO: renamed from: L */
        default void mo85695L(InterfaceC17561g0 interfaceC17561g0, c cVar) {
        }

        /* JADX INFO: renamed from: N */
        default void mo85696N(C17550b c17550b) {
        }

        /* JADX INFO: renamed from: O */
        default void mo85697O(C17577o0 c17577o0) {
        }

        /* JADX INFO: renamed from: R */
        default void mo85698R(e eVar, e eVar2, int i10) {
        }

        /* JADX INFO: renamed from: S */
        default void mo85699S(C17572m c17572m) {
        }

        /* JADX INFO: renamed from: W */
        default void mo85700W(C17557e0 c17557e0) {
        }

        /* JADX INFO: renamed from: c */
        default void mo85701c(C17587t0 c17587t0) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        @Deprecated
        default void onCues(List<C18339a> list) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        default void onIsLoadingChanged(boolean z10) {
        }

        default void onIsPlayingChanged(boolean z10) {
        }

        @Deprecated
        default void onLoadingChanged(boolean z10) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        default void onPlaybackStateChanged(int i10) {
        }

        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z10, int i10) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i10) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onSkipSilenceEnabledChanged(boolean z10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        default void onVolumeChanged(float f10) {
        }

        /* JADX INFO: renamed from: s */
        default void mo85702s(C17559f0 c17559f0) {
        }

        /* JADX INFO: renamed from: v */
        default void mo85703v(C17590w c17590w, int i10) {
        }

        /* JADX INFO: renamed from: y */
        default void mo85704y(C18341c c18341c) {
        }

        /* JADX INFO: renamed from: z */
        default void mo85705z(C17593z c17593z) {
        }
    }

    /* JADX INFO: renamed from: q2.g0$e */
    public static final class e {

        /* JADX INFO: renamed from: k */
        public static final String f89454k = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: l */
        public static final String f89455l = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: m */
        public static final String f89456m = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: n */
        public static final String f89457n = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: o */
        public static final String f89458o = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: p */
        public static final String f89459p = C18643w0.m90449t0(5);

        /* JADX INFO: renamed from: q */
        public static final String f89460q = C18643w0.m90449t0(6);

        /* JADX INFO: renamed from: a */
        public final Object f89461a;

        /* JADX INFO: renamed from: b */
        @Deprecated
        public final int f89462b;

        /* JADX INFO: renamed from: c */
        public final int f89463c;

        /* JADX INFO: renamed from: d */
        public final C17590w f89464d;

        /* JADX INFO: renamed from: e */
        public final Object f89465e;

        /* JADX INFO: renamed from: f */
        public final int f89466f;

        /* JADX INFO: renamed from: g */
        public final long f89467g;

        /* JADX INFO: renamed from: h */
        public final long f89468h;

        /* JADX INFO: renamed from: i */
        public final int f89469i;

        /* JADX INFO: renamed from: j */
        public final int f89470j;

        public e(Object obj, int i10, C17590w c17590w, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f89461a = obj;
            this.f89462b = i10;
            this.f89463c = i10;
            this.f89464d = c17590w;
            this.f89465e = obj2;
            this.f89466f = i11;
            this.f89467g = j10;
            this.f89468h = j11;
            this.f89469i = i12;
            this.f89470j = i13;
        }

        /* JADX INFO: renamed from: a */
        public boolean m85706a(e eVar) {
            return this.f89463c == eVar.f89463c && this.f89466f == eVar.f89466f && this.f89467g == eVar.f89467g && this.f89468h == eVar.f89468h && this.f89469i == eVar.f89469i && this.f89470j == eVar.f89470j && Objects.equals(this.f89464d, eVar.f89464d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (m85706a(eVar) && Objects.equals(this.f89461a, eVar.f89461a) && Objects.equals(this.f89465e, eVar.f89465e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f89461a, Integer.valueOf(this.f89463c), this.f89464d, this.f89465e, Integer.valueOf(this.f89466f), Long.valueOf(this.f89467g), Long.valueOf(this.f89468h), Integer.valueOf(this.f89469i), Integer.valueOf(this.f89470j));
        }

        public String toString() {
            String str = "mediaItem=" + this.f89463c + ", period=" + this.f89466f + ", pos=" + this.f89467g;
            if (this.f89469i == -1) {
                return str;
            }
            return str + ", contentPos=" + this.f89468h + ", adGroup=" + this.f89469i + ", ad=" + this.f89470j;
        }
    }

    /* JADX INFO: renamed from: A */
    void mo85664A(int i10, int i11);

    /* JADX INFO: renamed from: B */
    C17577o0 mo85665B();

    /* JADX INFO: renamed from: C */
    void mo85666C(d dVar);

    /* JADX INFO: renamed from: D */
    void mo85667D(C17550b c17550b, boolean z10);

    /* JADX INFO: renamed from: a */
    void mo85668a();

    /* JADX INFO: renamed from: b */
    boolean mo85669b();

    /* JADX INFO: renamed from: c */
    long mo85670c();

    /* JADX INFO: renamed from: d */
    C17557e0 mo85671d();

    /* JADX INFO: renamed from: f */
    void mo85672f(float f10);

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    /* JADX INFO: renamed from: h */
    void mo85673h(boolean z10);

    /* JADX INFO: renamed from: i */
    boolean mo85657i();

    boolean isPlaying();

    /* JADX INFO: renamed from: j */
    int mo85674j();

    /* JADX INFO: renamed from: k */
    boolean mo85658k();

    /* JADX INFO: renamed from: l */
    int mo85675l();

    /* JADX INFO: renamed from: m */
    AbstractC17569k0 mo85676m();

    /* JADX INFO: renamed from: n */
    boolean mo85677n();

    /* JADX INFO: renamed from: o */
    int mo85678o();

    /* JADX INFO: renamed from: p */
    boolean mo85659p();

    void pause();

    void play();

    /* JADX INFO: renamed from: q */
    int mo85679q();

    /* JADX INFO: renamed from: r */
    long mo85680r();

    /* JADX INFO: renamed from: s */
    boolean mo85660s();

    void stop();

    /* JADX INFO: renamed from: t */
    int mo85681t();

    /* JADX INFO: renamed from: u */
    int mo85682u();

    /* JADX INFO: renamed from: v */
    boolean mo85683v();

    /* JADX INFO: renamed from: w */
    boolean mo85661w();

    /* JADX INFO: renamed from: x */
    void mo85662x();

    /* JADX INFO: renamed from: y */
    void mo85684y(List<C17590w> list, boolean z10);

    /* JADX INFO: renamed from: z */
    void mo85663z(C17590w c17590w);
}
