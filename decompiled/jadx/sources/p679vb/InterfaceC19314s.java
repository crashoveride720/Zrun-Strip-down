package p679vb;

import java.nio.ByteBuffer;
import p640tb.C18822o1;
import p640tb.C18833q2;
import p655ub.C19027o1;

/* JADX INFO: renamed from: vb.s */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC19314s {

    /* JADX INFO: renamed from: vb.s$b */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f97586a;

        /* JADX INFO: renamed from: b */
        public final boolean f97587b;

        /* JADX INFO: renamed from: c */
        public final C18822o1 f97588c;

        public b(int i10, int i11, int i12, int i13, C18822o1 c18822o1, boolean z10, Exception exc) {
            String str = z10 ? " (recoverable)" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + 80);
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(")");
            sb2.append(str);
            super(sb2.toString(), exc);
            this.f97586a = i10;
            this.f97587b = z10;
            this.f97588c = c18822o1;
        }
    }

    /* JADX INFO: renamed from: vb.s$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        default void mo93193a(Exception exc) {
        }

        /* JADX INFO: renamed from: b */
        default void mo93194b(long j10) {
        }

        /* JADX INFO: renamed from: c */
        void mo93195c(int i10, long j10, long j11);

        /* JADX INFO: renamed from: d */
        void mo93196d();

        /* JADX INFO: renamed from: e */
        default void mo93197e() {
        }

        /* JADX INFO: renamed from: f */
        default void mo93198f(long j10) {
        }

        void onSkipSilenceEnabledChanged(boolean z10);
    }

    /* JADX INFO: renamed from: vb.s$d */
    public static final class d extends Exception {

        /* JADX INFO: renamed from: a */
        public final long f97589a;

        /* JADX INFO: renamed from: b */
        public final long f97590b;

        public d(long j10, long j11) {
            StringBuilder sb2 = new StringBuilder(103);
            sb2.append("Unexpected audio track timestamp discontinuity: expected ");
            sb2.append(j11);
            sb2.append(", got ");
            sb2.append(j10);
            super(sb2.toString());
            this.f97589a = j10;
            this.f97590b = j11;
        }
    }

    /* JADX INFO: renamed from: vb.s$e */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f97591a;

        /* JADX INFO: renamed from: b */
        public final boolean f97592b;

        /* JADX INFO: renamed from: c */
        public final C18822o1 f97593c;

        public e(int i10, C18822o1 c18822o1, boolean z10) {
            StringBuilder sb2 = new StringBuilder(36);
            sb2.append("AudioTrack write failed: ");
            sb2.append(i10);
            super(sb2.toString());
            this.f97592b = z10;
            this.f97591a = i10;
            this.f97593c = c18822o1;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo93305a();

    /* JADX INFO: renamed from: b */
    boolean mo93306b(C18822o1 c18822o1);

    /* JADX INFO: renamed from: c */
    default void mo93307c(C19027o1 c19027o1) {
    }

    /* JADX INFO: renamed from: d */
    int mo93308d(C18822o1 c18822o1);

    /* JADX INFO: renamed from: e */
    C18833q2 mo93309e();

    /* JADX INFO: renamed from: f */
    void mo93310f(float f10);

    void flush();

    /* JADX INFO: renamed from: g */
    void mo93311g(C18833q2 c18833q2);

    /* JADX INFO: renamed from: h */
    boolean mo93312h();

    /* JADX INFO: renamed from: i */
    void mo93313i(int i10);

    /* JADX INFO: renamed from: j */
    void mo93314j();

    /* JADX INFO: renamed from: k */
    boolean mo93315k(ByteBuffer byteBuffer, long j10, int i10) throws e, b;

    /* JADX INFO: renamed from: l */
    void mo93316l() throws e;

    /* JADX INFO: renamed from: m */
    long mo93317m(boolean z10);

    /* JADX INFO: renamed from: n */
    void mo93318n();

    /* JADX INFO: renamed from: o */
    void mo93319o();

    /* JADX INFO: renamed from: p */
    void mo93320p(boolean z10);

    void pause();

    void play();

    /* JADX INFO: renamed from: q */
    void mo93321q(c cVar);

    /* JADX INFO: renamed from: r */
    void mo93322r();

    void reset();

    /* JADX INFO: renamed from: s */
    void mo93323s(C18822o1 c18822o1, int i10, int[] iArr) throws a;

    /* JADX INFO: renamed from: t */
    void mo93324t(C19292e c19292e);

    /* JADX INFO: renamed from: u */
    void mo93325u(C19317v c19317v);

    /* JADX INFO: renamed from: vb.s$a */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a */
        public final C18822o1 f97585a;

        public a(Throwable th2, C18822o1 c18822o1) {
            super(th2);
            this.f97585a = c18822o1;
        }

        public a(String str, C18822o1 c18822o1) {
            super(str);
            this.f97585a = c18822o1;
        }
    }
}
