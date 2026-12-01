package p004a3;

import android.media.AudioDeviceInfo;
import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import p567q2.C17550b;
import p567q2.C17558f;
import p567q2.C17559f0;
import p631t2.InterfaceC18614i;
import p771z2.C20942a4;

/* JADX INFO: renamed from: a3.z */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0122z {

    /* JADX INFO: renamed from: a3.z$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f477a;

        /* JADX INFO: renamed from: b */
        public final int f478b;

        /* JADX INFO: renamed from: c */
        public final int f479c;

        /* JADX INFO: renamed from: d */
        public final boolean f480d;

        /* JADX INFO: renamed from: e */
        public final boolean f481e;

        /* JADX INFO: renamed from: f */
        public final int f482f;

        public a(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
            this.f477a = i10;
            this.f478b = i11;
            this.f479c = i12;
            this.f480d = z10;
            this.f481e = z11;
            this.f482f = i13;
        }
    }

    /* JADX INFO: renamed from: a3.z$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        default void mo599a(Exception exc) {
        }

        /* JADX INFO: renamed from: b */
        default void mo600b(long j10) {
        }

        /* JADX INFO: renamed from: c */
        void mo601c(int i10, long j10, long j11);

        /* JADX INFO: renamed from: d */
        void mo602d();

        /* JADX INFO: renamed from: e */
        default void mo603e() {
        }

        /* JADX INFO: renamed from: f */
        default void mo604f() {
        }

        /* JADX INFO: renamed from: g */
        default void mo605g() {
        }

        /* JADX INFO: renamed from: h */
        default void mo606h() {
        }

        /* JADX INFO: renamed from: n */
        default void mo607n(a aVar) {
        }

        /* JADX INFO: renamed from: o */
        default void mo608o(a aVar) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        void onSkipSilenceEnabledChanged(boolean z10);
    }

    /* JADX INFO: renamed from: a3.z$e */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: a */
        public final long f487a;

        /* JADX INFO: renamed from: b */
        public final long f488b;

        public e(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
            this.f487a = j10;
            this.f488b = j11;
        }
    }

    /* JADX INFO: renamed from: a3.z$f */
    public static final class f extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f489a;

        /* JADX INFO: renamed from: b */
        public final boolean f490b;

        /* JADX INFO: renamed from: c */
        public final C1072a f491c;

        public f(int i10, C1072a c1072a, boolean z10) {
            super("AudioTrack write failed: " + i10);
            this.f490b = z10;
            this.f489a = i10;
            this.f491c = c1072a;
        }
    }

    /* JADX INFO: renamed from: B */
    void mo445B(C17559f0 c17559f0);

    /* JADX INFO: renamed from: C */
    default C0092k mo446C(C1072a c1072a) {
        return C0092k.f297d;
    }

    /* JADX INFO: renamed from: D */
    long mo447D();

    /* JADX INFO: renamed from: E */
    void mo448E(C17558f c17558f);

    /* JADX INFO: renamed from: F */
    default void mo449F(int i10) {
    }

    /* JADX INFO: renamed from: G */
    default void mo450G(C20942a4 c20942a4) {
    }

    /* JADX INFO: renamed from: H */
    void mo451H(C1072a c1072a, int i10, int[] iArr) throws b;

    /* JADX INFO: renamed from: I */
    default void mo452I(InterfaceC18614i interfaceC18614i) {
    }

    /* JADX INFO: renamed from: J */
    default void mo453J(int i10, int i11) {
    }

    /* JADX INFO: renamed from: K */
    void mo454K(d dVar);

    /* JADX INFO: renamed from: L */
    default void m598L(long j10) {
    }

    /* JADX INFO: renamed from: M */
    void mo455M(C17550b c17550b);

    /* JADX INFO: renamed from: N */
    int mo456N(C1072a c1072a);

    /* JADX INFO: renamed from: a */
    boolean mo464a();

    /* JADX INFO: renamed from: b */
    boolean mo466b(C1072a c1072a);

    /* JADX INFO: renamed from: e */
    C17559f0 mo469e();

    /* JADX INFO: renamed from: f */
    void mo470f(float f10);

    void flush();

    /* JADX INFO: renamed from: h */
    boolean mo472h();

    /* JADX INFO: renamed from: i */
    void mo474i(int i10);

    /* JADX INFO: renamed from: j */
    void mo476j();

    /* JADX INFO: renamed from: k */
    boolean mo478k(ByteBuffer byteBuffer, long j10, int i10) throws c, f;

    /* JADX INFO: renamed from: l */
    void mo480l() throws f;

    /* JADX INFO: renamed from: m */
    long mo482m(boolean z10);

    /* JADX INFO: renamed from: n */
    void mo484n();

    /* JADX INFO: renamed from: o */
    void mo486o();

    /* JADX INFO: renamed from: p */
    void mo488p(boolean z10);

    void pause();

    void play();

    default void release() {
    }

    void reset();

    default void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
    }

    /* JADX INFO: renamed from: a3.z$b */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a */
        public final C1072a f483a;

        public b(Throwable th2, C1072a c1072a) {
            super(th2);
            this.f483a = c1072a;
        }

        public b(String str, C1072a c1072a) {
            super(str);
            this.f483a = c1072a;
        }
    }

    /* JADX INFO: renamed from: a3.z$c */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f484a;

        /* JADX INFO: renamed from: b */
        public final boolean f485b;

        /* JADX INFO: renamed from: c */
        public final C1072a f486c;

        public c(int i10, int i11, int i12, int i13, int i14, C1072a c1072a, boolean z10, Exception exc) {
            StringBuilder sb2 = new StringBuilder("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(", ");
            sb2.append(i14);
            sb2.append(") ");
            sb2.append(c1072a);
            sb2.append(z10 ? " (recoverable)" : "");
            this(sb2.toString(), i10, c1072a, z10, exc);
        }

        public c(String str, int i10, C1072a c1072a, boolean z10, Throwable th2) {
            super(str, th2);
            this.f484a = i10;
            this.f485b = z10;
            this.f486c = c1072a;
        }
    }
}
