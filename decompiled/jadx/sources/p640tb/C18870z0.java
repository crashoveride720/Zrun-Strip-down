package p640tb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.metadata.Metadata;
import com.umeng.analytics.pro.C11759a0;
import id.AbstractC14586a0;
import id.C14588b0;
import id.C14607u;
import id.C14612z;
import id.InterfaceC14603q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import kg.AbstractC15407z;
import md.C15977z;
import md.InterfaceC15961j;
import md.InterfaceC15962k;
import md.InterfaceC15975x;
import p437kc.InterfaceC15290d;
import p438kd.InterfaceC15300e;
import p456ld.C15678a;
import p456ld.C15685d0;
import p456ld.C15690g;
import p456ld.C15702m;
import p456ld.C15703m0;
import p456ld.C15709r;
import p456ld.C15710s;
import p456ld.InterfaceC15684d;
import p456ld.InterfaceC15706o;
import p495nd.C16461l;
import p495nd.InterfaceC16450a;
import p603rc.C18081q0;
import p603rc.InterfaceC18069k0;
import p603rc.InterfaceC18082r;
import p614rp.C18248r0;
import p655ub.C19027o1;
import p655ub.InterfaceC18983a;
import p679vb.C19292e;
import p679vb.InterfaceC19313r;
import p701wb.C19690e;
import p701wb.C19694i;
import p755yc.C20609b;
import p755yc.InterfaceC20619l;

/* JADX INFO: renamed from: tb.z0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18870z0 extends AbstractC18770e implements InterfaceC18840s {

    /* JADX INFO: renamed from: A */
    public final C18765d f95891A;

    /* JADX INFO: renamed from: B */
    public final C18784g3 f95892B;

    /* JADX INFO: renamed from: C */
    public final C18839r3 f95893C;

    /* JADX INFO: renamed from: D */
    public final C18844s3 f95894D;

    /* JADX INFO: renamed from: E */
    public final long f95895E;

    /* JADX INFO: renamed from: F */
    public int f95896F;

    /* JADX INFO: renamed from: G */
    public boolean f95897G;

    /* JADX INFO: renamed from: H */
    public int f95898H;

    /* JADX INFO: renamed from: I */
    public int f95899I;

    /* JADX INFO: renamed from: J */
    public boolean f95900J;

    /* JADX INFO: renamed from: K */
    public int f95901K;

    /* JADX INFO: renamed from: L */
    public C18769d3 f95902L;

    /* JADX INFO: renamed from: M */
    public InterfaceC18069k0 f95903M;

    /* JADX INFO: renamed from: N */
    public boolean f95904N;

    /* JADX INFO: renamed from: O */
    public InterfaceC18838r2.b f95905O;

    /* JADX INFO: renamed from: P */
    public C18758b2 f95906P;

    /* JADX INFO: renamed from: Q */
    public C18758b2 f95907Q;

    /* JADX INFO: renamed from: R */
    public C18822o1 f95908R;

    /* JADX INFO: renamed from: S */
    public C18822o1 f95909S;

    /* JADX INFO: renamed from: T */
    public AudioTrack f95910T;

    /* JADX INFO: renamed from: U */
    public Object f95911U;

    /* JADX INFO: renamed from: V */
    public Surface f95912V;

    /* JADX INFO: renamed from: W */
    public SurfaceHolder f95913W;

    /* JADX INFO: renamed from: X */
    public C16461l f95914X;

    /* JADX INFO: renamed from: Y */
    public boolean f95915Y;

    /* JADX INFO: renamed from: Z */
    public TextureView f95916Z;

    /* JADX INFO: renamed from: a0 */
    public int f95917a0;

    /* JADX INFO: renamed from: b */
    public final C14588b0 f95918b;

    /* JADX INFO: renamed from: b0 */
    public int f95919b0;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18838r2.b f95920c;

    /* JADX INFO: renamed from: c0 */
    public int f95921c0;

    /* JADX INFO: renamed from: d */
    public final C15690g f95922d;

    /* JADX INFO: renamed from: d0 */
    public int f95923d0;

    /* JADX INFO: renamed from: e */
    public final Context f95924e;

    /* JADX INFO: renamed from: e0 */
    public C19690e f95925e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18838r2 f95926f;

    /* JADX INFO: renamed from: f0 */
    public C19690e f95927f0;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18872z2[] f95928g;

    /* JADX INFO: renamed from: g0 */
    public int f95929g0;

    /* JADX INFO: renamed from: h */
    public final AbstractC14586a0 f95930h;

    /* JADX INFO: renamed from: h0 */
    public C19292e f95931h0;

    /* JADX INFO: renamed from: i */
    public final InterfaceC15706o f95932i;

    /* JADX INFO: renamed from: i0 */
    public float f95933i0;

    /* JADX INFO: renamed from: j */
    public final C18802k1.f f95934j;

    /* JADX INFO: renamed from: j0 */
    public boolean f95935j0;

    /* JADX INFO: renamed from: k */
    public final C18802k1 f95936k;

    /* JADX INFO: renamed from: k0 */
    public List<C20609b> f95937k0;

    /* JADX INFO: renamed from: l */
    public final C15709r<InterfaceC18838r2.d> f95938l;

    /* JADX INFO: renamed from: l0 */
    public boolean f95939l0;

    /* JADX INFO: renamed from: m */
    public final CopyOnWriteArraySet<InterfaceC18840s.a> f95940m;

    /* JADX INFO: renamed from: m0 */
    public boolean f95941m0;

    /* JADX INFO: renamed from: n */
    public final AbstractC18809l3.b f95942n;

    /* JADX INFO: renamed from: n0 */
    public C15685d0 f95943n0;

    /* JADX INFO: renamed from: o */
    public final List<e> f95944o;

    /* JADX INFO: renamed from: o0 */
    public boolean f95945o0;

    /* JADX INFO: renamed from: p */
    public final boolean f95946p;

    /* JADX INFO: renamed from: p0 */
    public boolean f95947p0;

    /* JADX INFO: renamed from: q */
    public final InterfaceC18082r.a f95948q;

    /* JADX INFO: renamed from: q0 */
    public C18825p f95949q0;

    /* JADX INFO: renamed from: r */
    public final InterfaceC18983a f95950r;

    /* JADX INFO: renamed from: r0 */
    public C15977z f95951r0;

    /* JADX INFO: renamed from: s */
    public final Looper f95952s;

    /* JADX INFO: renamed from: s0 */
    public C18758b2 f95953s0;

    /* JADX INFO: renamed from: t */
    public final InterfaceC15300e f95954t;

    /* JADX INFO: renamed from: t0 */
    public C18823o2 f95955t0;

    /* JADX INFO: renamed from: u */
    public final long f95956u;

    /* JADX INFO: renamed from: u0 */
    public int f95957u0;

    /* JADX INFO: renamed from: v */
    public final long f95958v;

    /* JADX INFO: renamed from: v0 */
    public int f95959v0;

    /* JADX INFO: renamed from: w */
    public final InterfaceC15684d f95960w;

    /* JADX INFO: renamed from: w0 */
    public long f95961w0;

    /* JADX INFO: renamed from: x */
    public final c f95962x;

    /* JADX INFO: renamed from: y */
    public final d f95963y;

    /* JADX INFO: renamed from: z */
    public final C18755b f95964z;

    /* JADX INFO: renamed from: tb.z0$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static C19027o1 m91763a() {
            return new C19027o1(LogSessionId.LOG_SESSION_ID_NONE);
        }
    }

    /* JADX INFO: renamed from: tb.z0$c */
    public final class c implements InterfaceC15975x, InterfaceC19313r, InterfaceC20619l, InterfaceC15290d, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C16461l.b, C18765d.b, C18755b.b, C18784g3.b, InterfaceC18840s.a {
        public c() {
        }

        @Override // p640tb.InterfaceC18840s.a
        /* JADX INFO: renamed from: A */
        public void mo91577A(boolean z10) {
            C18870z0.this.m91745X1();
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: a */
        public void mo91771a(Exception exc) {
            C18870z0.this.f95950r.mo92217a(exc);
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: b */
        public void mo81562b(String str) {
            C18870z0.this.f95950r.mo92218b(str);
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: c */
        public void mo81563c(C19690e c19690e) {
            C18870z0.this.f95950r.mo92219c(c19690e);
            C18870z0.this.f95908R = null;
            C18870z0.this.f95925e0 = null;
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: d */
        public void mo81564d(String str, long j10, long j11) {
            C18870z0.this.f95950r.mo92220d(str, j10, j11);
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: e */
        public void mo91772e(String str) {
            C18870z0.this.f95950r.mo92221e(str);
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: f */
        public void mo91773f(String str, long j10, long j11) {
            C18870z0.this.f95950r.mo92222f(str, j10, j11);
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: g */
        public void mo91774g(long j10) {
            C18870z0.this.f95950r.mo92223g(j10);
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: h */
        public void mo81565h(Exception exc) {
            C18870z0.this.f95950r.mo92224h(exc);
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: i */
        public void mo81566i(int i10, long j10) {
            C18870z0.this.f95950r.mo92225i(i10, j10);
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: j */
        public void mo81567j(Object obj, long j10) {
            C18870z0.this.f95950r.mo92226j(obj, j10);
            if (C18870z0.this.f95911U == obj) {
                C18870z0.this.f95938l.m80704k(26, new C15709r.a() { // from class: tb.f1
                    @Override // p456ld.C15709r.a
                    public final void invoke(Object obj2) {
                        ((InterfaceC18838r2.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: k */
        public void mo91775k(Exception exc) {
            C18870z0.this.f95950r.mo92227k(exc);
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: l */
        public void mo91776l(int i10, long j10, long j11) {
            C18870z0.this.f95950r.mo92228l(i10, j10, j11);
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: m */
        public void mo81568m(long j10, int i10) {
            C18870z0.this.f95950r.mo92229m(j10, i10);
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: n */
        public void mo81569n(C18822o1 c18822o1, C19694i c19694i) {
            C18870z0.this.f95908R = c18822o1;
            C18870z0.this.f95950r.mo92230n(c18822o1, c19694i);
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: o */
        public void mo91777o(C18822o1 c18822o1, C19694i c19694i) {
            C18870z0.this.f95909S = c18822o1;
            C18870z0.this.f95950r.mo92231o(c18822o1, c19694i);
        }

        @Override // p755yc.InterfaceC20619l
        public void onCues(final List<C20609b> list) {
            C18870z0.this.f95937k0 = list;
            C18870z0.this.f95938l.m80704k(27, new C15709r.a() { // from class: tb.a1
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onCues(list);
                }
            });
        }

        @Override // p437kc.InterfaceC15290d
        public void onMetadata(final Metadata metadata) {
            C18870z0 c18870z0 = C18870z0.this;
            c18870z0.f95953s0 = c18870z0.f95953s0.m90937b().m90973J(metadata).m90970G();
            C18758b2 c18758b2M91751m1 = C18870z0.this.m91751m1();
            if (!c18758b2M91751m1.equals(C18870z0.this.f95906P)) {
                C18870z0.this.f95906P = c18758b2M91751m1;
                C18870z0.this.f95938l.m80701h(14, new C15709r.a() { // from class: tb.b1
                    @Override // p456ld.C15709r.a
                    public final void invoke(Object obj) {
                        ((InterfaceC18838r2.d) obj).onMediaMetadataChanged(C18870z0.this.f95906P);
                    }
                });
            }
            C18870z0.this.f95938l.m80701h(28, new C15709r.a() { // from class: tb.c1
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onMetadata(metadata);
                }
            });
            C18870z0.this.f95938l.m80699f();
        }

        @Override // p679vb.InterfaceC19313r
        public void onSkipSilenceEnabledChanged(final boolean z10) {
            if (C18870z0.this.f95935j0 == z10) {
                return;
            }
            C18870z0.this.f95935j0 = z10;
            C18870z0.this.f95938l.m80704k(23, new C15709r.a() { // from class: tb.h1
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onSkipSilenceEnabledChanged(z10);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C18870z0.this.m91737P1(surfaceTexture);
            C18870z0.this.m91729H1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C18870z0.this.m91738Q1(null);
            C18870z0.this.m91729H1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C18870z0.this.m91729H1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // md.InterfaceC15975x
        public void onVideoSizeChanged(final C15977z c15977z) {
            C18870z0.this.f95951r0 = c15977z;
            C18870z0.this.f95938l.m80704k(25, new C15709r.a() { // from class: tb.g1
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onVideoSizeChanged(c15977z);
                }
            });
        }

        @Override // p640tb.C18784g3.b
        /* JADX INFO: renamed from: p */
        public void mo91147p(int i10) {
            final C18825p c18825pM91712p1 = C18870z0.m91712p1(C18870z0.this.f95892B);
            if (c18825pM91712p1.equals(C18870z0.this.f95949q0)) {
                return;
            }
            C18870z0.this.f95949q0 = c18825pM91712p1;
            C18870z0.this.f95938l.m80704k(29, new C15709r.a() { // from class: tb.e1
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onDeviceInfoChanged(c18825pM91712p1);
                }
            });
        }

        @Override // p640tb.C18765d.b
        /* JADX INFO: renamed from: q */
        public void mo91052q(float f10) {
            C18870z0.this.m91735N1();
        }

        @Override // p640tb.C18765d.b
        /* JADX INFO: renamed from: r */
        public void mo91053r(int i10) {
            boolean zMo91548n = C18870z0.this.mo91548n();
            C18870z0.this.m91742U1(zMo91548n, i10, C18870z0.m91721x1(zMo91548n, i10));
        }

        @Override // p640tb.C18755b.b
        /* JADX INFO: renamed from: s */
        public void mo90933s() {
            C18870z0.this.m91742U1(false, -1, 3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            C18870z0.this.m91729H1(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (C18870z0.this.f95915Y) {
                C18870z0.this.m91738Q1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (C18870z0.this.f95915Y) {
                C18870z0.this.m91738Q1(null);
            }
            C18870z0.this.m91729H1(0, 0);
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: t */
        public void mo91778t(C19690e c19690e) {
            C18870z0.this.f95950r.mo92232t(c19690e);
            C18870z0.this.f95909S = null;
            C18870z0.this.f95927f0 = null;
        }

        @Override // p679vb.InterfaceC19313r
        /* JADX INFO: renamed from: u */
        public void mo91779u(C19690e c19690e) {
            C18870z0.this.f95927f0 = c19690e;
            C18870z0.this.f95950r.mo92233u(c19690e);
        }

        @Override // p495nd.C16461l.b
        /* JADX INFO: renamed from: v */
        public void mo82762v(Surface surface) {
            C18870z0.this.m91738Q1(null);
        }

        @Override // p640tb.C18784g3.b
        /* JADX INFO: renamed from: w */
        public void mo91148w(final int i10, final boolean z10) {
            C18870z0.this.f95938l.m80704k(30, new C15709r.a() { // from class: tb.d1
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onDeviceVolumeChanged(i10, z10);
                }
            });
        }

        @Override // md.InterfaceC15975x
        /* JADX INFO: renamed from: x */
        public void mo81570x(C19690e c19690e) {
            C18870z0.this.f95925e0 = c19690e;
            C18870z0.this.f95950r.mo92235x(c19690e);
        }

        @Override // p495nd.C16461l.b
        /* JADX INFO: renamed from: y */
        public void mo82763y(Surface surface) {
            C18870z0.this.m91738Q1(surface);
        }
    }

    /* JADX INFO: renamed from: tb.z0$d */
    public static final class d implements InterfaceC15962k, InterfaceC16450a, C18852u2.b {

        /* JADX INFO: renamed from: a */
        public InterfaceC15962k f95966a;

        /* JADX INFO: renamed from: b */
        public InterfaceC16450a f95967b;

        /* JADX INFO: renamed from: c */
        public InterfaceC15962k f95968c;

        /* JADX INFO: renamed from: d */
        public InterfaceC16450a f95969d;

        public d() {
        }

        @Override // p495nd.InterfaceC16450a
        /* JADX INFO: renamed from: b */
        public void mo82711b(long j10, float[] fArr) {
            InterfaceC16450a interfaceC16450a = this.f95969d;
            if (interfaceC16450a != null) {
                interfaceC16450a.mo82711b(j10, fArr);
            }
            InterfaceC16450a interfaceC16450a2 = this.f95967b;
            if (interfaceC16450a2 != null) {
                interfaceC16450a2.mo82711b(j10, fArr);
            }
        }

        @Override // p495nd.InterfaceC16450a
        /* JADX INFO: renamed from: e */
        public void mo82712e() {
            InterfaceC16450a interfaceC16450a = this.f95969d;
            if (interfaceC16450a != null) {
                interfaceC16450a.mo82712e();
            }
            InterfaceC16450a interfaceC16450a2 = this.f95967b;
            if (interfaceC16450a2 != null) {
                interfaceC16450a2.mo82712e();
            }
        }

        @Override // md.InterfaceC15962k
        /* JADX INFO: renamed from: g */
        public void mo81530g(long j10, long j11, C18822o1 c18822o1, MediaFormat mediaFormat) {
            long j12;
            long j13;
            C18822o1 c18822o2;
            MediaFormat mediaFormat2;
            InterfaceC15962k interfaceC15962k = this.f95968c;
            if (interfaceC15962k != null) {
                interfaceC15962k.mo81530g(j10, j11, c18822o1, mediaFormat);
                mediaFormat2 = mediaFormat;
                c18822o2 = c18822o1;
                j13 = j11;
                j12 = j10;
            } else {
                j12 = j10;
                j13 = j11;
                c18822o2 = c18822o1;
                mediaFormat2 = mediaFormat;
            }
            InterfaceC15962k interfaceC15962k2 = this.f95966a;
            if (interfaceC15962k2 != null) {
                interfaceC15962k2.mo81530g(j12, j13, c18822o2, mediaFormat2);
            }
        }

        @Override // p640tb.C18852u2.b
        /* JADX INFO: renamed from: p */
        public void mo81523p(int i10, Object obj) {
            if (i10 == 7) {
                this.f95966a = (InterfaceC15962k) obj;
                return;
            }
            if (i10 == 8) {
                this.f95967b = (InterfaceC16450a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            C16461l c16461l = (C16461l) obj;
            if (c16461l == null) {
                this.f95968c = null;
                this.f95969d = null;
            } else {
                this.f95968c = c16461l.getVideoFrameMetadataListener();
                this.f95969d = c16461l.getCameraMotionListener();
            }
        }
    }

    /* JADX INFO: renamed from: tb.z0$e */
    public static final class e implements InterfaceC18783g2 {

        /* JADX INFO: renamed from: a */
        public final Object f95970a;

        /* JADX INFO: renamed from: b */
        public AbstractC18809l3 f95971b;

        public e(Object obj, AbstractC18809l3 abstractC18809l3) {
            this.f95970a = obj;
            this.f95971b = abstractC18809l3;
        }

        @Override // p640tb.InterfaceC18783g2
        /* JADX INFO: renamed from: a */
        public Object mo91136a() {
            return this.f95970a;
        }

        @Override // p640tb.InterfaceC18783g2
        /* JADX INFO: renamed from: b */
        public AbstractC18809l3 mo91137b() {
            return this.f95971b;
        }
    }

    static {
        C18807l1.m91339a("goog.exo.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public C18870z0(InterfaceC18840s.b bVar, InterfaceC18838r2 interfaceC18838r2) {
        C15690g c15690g = new C15690g();
        this.f95922d = c15690g;
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = C15703m0.f83826e;
            StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
            sb2.append("Init ");
            sb2.append(hexString);
            sb2.append(" [ExoPlayerLib/2.17.1] [");
            sb2.append(str);
            sb2.append("]");
            C15710s.m80714f("ExoPlayerImpl", sb2.toString());
            Context applicationContext = bVar.f95733a.getApplicationContext();
            this.f95924e = applicationContext;
            InterfaceC18983a interfaceC18983aApply = bVar.f95741i.apply(bVar.f95734b);
            this.f95950r = interfaceC18983aApply;
            this.f95943n0 = bVar.f95743k;
            this.f95931h0 = bVar.f95744l;
            this.f95917a0 = bVar.f95749q;
            this.f95919b0 = bVar.f95750r;
            this.f95935j0 = bVar.f95748p;
            this.f95895E = bVar.f95757y;
            c cVar = new c();
            this.f95962x = cVar;
            d dVar = new d();
            this.f95963y = dVar;
            Handler handler = new Handler(bVar.f95742j);
            InterfaceC18872z2[] interfaceC18872z2ArrMo91033a = bVar.f95736d.get().mo91033a(handler, cVar, cVar, cVar, cVar);
            this.f95928g = interfaceC18872z2ArrMo91033a;
            C15678a.m80394f(interfaceC18872z2ArrMo91033a.length > 0);
            AbstractC14586a0 abstractC14586a0 = bVar.f95738f.get();
            this.f95930h = abstractC14586a0;
            this.f95948q = bVar.f95737e.get();
            InterfaceC15300e interfaceC15300e = bVar.f95740h.get();
            this.f95954t = interfaceC15300e;
            this.f95946p = bVar.f95751s;
            this.f95902L = bVar.f95752t;
            this.f95956u = bVar.f95753u;
            this.f95958v = bVar.f95754v;
            this.f95904N = bVar.f95758z;
            Looper looper = bVar.f95742j;
            this.f95952s = looper;
            InterfaceC15684d interfaceC15684d = bVar.f95734b;
            this.f95960w = interfaceC15684d;
            InterfaceC18838r2 interfaceC18838r3 = interfaceC18838r2 == null ? this : interfaceC18838r2;
            this.f95926f = interfaceC18838r3;
            this.f95938l = new C15709r<>(looper, interfaceC15684d, new C15709r.b() { // from class: tb.i0
                @Override // p456ld.C15709r.b
                /* JADX INFO: renamed from: a */
                public final void mo80705a(Object obj, C15702m c15702m) {
                    ((InterfaceC18838r2.d) obj).onEvents(this.f95383a.f95926f, new InterfaceC18838r2.c(c15702m));
                }
            });
            this.f95940m = new CopyOnWriteArraySet<>();
            this.f95944o = new ArrayList();
            this.f95903M = new InterfaceC18069k0.a(0);
            C14588b0 c14588b0 = new C14588b0(new C18759b3[interfaceC18872z2ArrMo91033a.length], new InterfaceC14603q[interfaceC18872z2ArrMo91033a.length], C18834q3.f95693b, null);
            this.f95918b = c14588b0;
            this.f95942n = new AbstractC18809l3.b();
            InterfaceC18838r2.b bVarM91566e = new InterfaceC18838r2.b.a().m91564c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28).m91565d(29, abstractC14586a0.mo75934e()).m91566e();
            this.f95920c = bVarM91566e;
            this.f95905O = new InterfaceC18838r2.b.a().m91563b(bVarM91566e).m91562a(4).m91562a(10).m91566e();
            this.f95932i = interfaceC15684d.mo80482d(looper, null);
            C18802k1.f fVar = new C18802k1.f() { // from class: tb.j0
                @Override // p640tb.C18802k1.f
                /* JADX INFO: renamed from: a */
                public final void mo91183a(C18802k1.e eVar) {
                    C18870z0 c18870z0 = this.f95414a;
                    c18870z0.f95932i.mo80517g(new Runnable() { // from class: tb.o0
                        @Override // java.lang.Runnable
                        public final void run() {
                            c18870z0.m91725C1(eVar);
                        }
                    });
                }
            };
            this.f95934j = fVar;
            this.f95955t0 = C18823o2.m91480k(c14588b0);
            interfaceC18983aApply.mo92215F(interfaceC18838r3, looper);
            int i10 = C15703m0.f83822a;
            C18802k1 c18802k1 = new C18802k1(interfaceC18872z2ArrMo91033a, abstractC14586a0, c14588b0, bVar.f95739g.get(), interfaceC15300e, this.f95896F, this.f95897G, interfaceC18983aApply, this.f95902L, bVar.f95755w, bVar.f95756x, this.f95904N, looper, interfaceC15684d, fVar, i10 < 31 ? new C19027o1() : b.m91763a());
            this.f95936k = c18802k1;
            this.f95933i0 = 1.0f;
            this.f95896F = 0;
            C18758b2 c18758b2 = C18758b2.f95212H;
            this.f95906P = c18758b2;
            this.f95907Q = c18758b2;
            this.f95953s0 = c18758b2;
            this.f95957u0 = -1;
            if (i10 < 21) {
                this.f95929g0 = m91726D1(0);
            } else {
                this.f95929g0 = C15703m0.m80579C(applicationContext);
            }
            this.f95937k0 = AbstractC15407z.m79719C();
            this.f95939l0 = true;
            mo91530O(interfaceC18983aApply);
            interfaceC15300e.mo79158b(new Handler(looper), interfaceC18983aApply);
            m91747i1(cVar);
            long j10 = bVar.f95735c;
            if (j10 > 0) {
                c18802k1.m91303t(j10);
            }
            C18755b c18755b = new C18755b(bVar.f95733a, handler, cVar);
            this.f95964z = c18755b;
            c18755b.m90932b(bVar.f95747o);
            C18765d c18765d = new C18765d(bVar.f95733a, handler, cVar);
            this.f95891A = c18765d;
            c18765d.m91046m(bVar.f95745m ? this.f95931h0 : null);
            C18784g3 c18784g3 = new C18784g3(bVar.f95733a, handler, cVar);
            this.f95892B = c18784g3;
            c18784g3.m91145h(C15703m0.m80617a0(this.f95931h0.f97468c));
            C18839r3 c18839r3 = new C18839r3(bVar.f95733a);
            this.f95893C = c18839r3;
            c18839r3.m91572a(bVar.f95746n != 0);
            C18844s3 c18844s3 = new C18844s3(bVar.f95733a);
            this.f95894D = c18844s3;
            c18844s3.m91587a(bVar.f95746n == 2);
            this.f95949q0 = m91712p1(c18784g3);
            this.f95951r0 = C15977z.f84639e;
            m91734M1(1, 10, Integer.valueOf(this.f95929g0));
            m91734M1(2, 10, Integer.valueOf(this.f95929g0));
            m91734M1(1, 3, this.f95931h0);
            m91734M1(2, 4, Integer.valueOf(this.f95917a0));
            m91734M1(2, 5, Integer.valueOf(this.f95919b0));
            m91734M1(1, 9, Boolean.valueOf(this.f95935j0));
            m91734M1(2, 7, dVar);
            m91734M1(6, 8, dVar);
            c15690g.m80507e();
        } catch (Throwable th2) {
            this.f95922d.m80507e();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: B1 */
    public static long m91669B1(C18823o2 c18823o2) {
        AbstractC18809l3.d dVar = new AbstractC18809l3.d();
        AbstractC18809l3.b bVar = new AbstractC18809l3.b();
        c18823o2.f95660a.mo90918l(c18823o2.f95661b.f92961a, bVar);
        return c18823o2.f95662c == -9223372036854775807L ? c18823o2.f95660a.m91353r(bVar.f95541c, dVar).m91384e() : bVar.m91373q() + c18823o2.f95662c;
    }

    /* JADX INFO: renamed from: D0 */
    public static /* synthetic */ void m91671D0(C18823o2 c18823o2, InterfaceC18838r2.d dVar) {
        dVar.onLoadingChanged(c18823o2.f95666g);
        dVar.onIsLoadingChanged(c18823o2.f95666g);
    }

    /* JADX INFO: renamed from: E1 */
    public static boolean m91673E1(C18823o2 c18823o2) {
        return c18823o2.f95664e == 3 && c18823o2.f95671l && c18823o2.f95672m == 0;
    }

    /* JADX INFO: renamed from: p1 */
    public static C18825p m91712p1(C18784g3 c18784g3) {
        return new C18825p(0, c18784g3.m91143d(), c18784g3.m91142c());
    }

    /* JADX INFO: renamed from: u0 */
    public static /* synthetic */ void m91717u0(int i10, InterfaceC18838r2.e eVar, InterfaceC18838r2.e eVar2, InterfaceC18838r2.d dVar) {
        dVar.onPositionDiscontinuity(i10);
        dVar.onPositionDiscontinuity(eVar, eVar2, i10);
    }

    /* JADX INFO: renamed from: x1 */
    public static int m91721x1(boolean z10, int i10) {
        return (!z10 || i10 == 1) ? 1 : 2;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: A */
    public List<C20609b> mo91519A() {
        m91746Y1();
        return this.f95937k0;
    }

    /* JADX INFO: renamed from: A1 */
    public final InterfaceC18838r2.e m91724A1(int i10, C18823o2 c18823o2, int i11) {
        int i12;
        Object obj;
        C18863x1 c18863x1;
        Object obj2;
        int i13;
        long jM91669B1;
        long jM91669B2;
        AbstractC18809l3.b bVar = new AbstractC18809l3.b();
        if (c18823o2.f95660a.m91354u()) {
            i12 = i11;
            obj = null;
            c18863x1 = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = c18823o2.f95661b.f92961a;
            c18823o2.f95660a.mo90918l(obj3, bVar);
            int i14 = bVar.f95541c;
            int iMo88169f = c18823o2.f95660a.mo88169f(obj3);
            Object obj4 = c18823o2.f95660a.m91353r(i14, this.f95331a).f95554a;
            c18863x1 = this.f95331a.f95556c;
            obj2 = obj3;
            i13 = iMo88169f;
            obj = obj4;
            i12 = i14;
        }
        InterfaceC18082r.b bVar2 = c18823o2.f95661b;
        if (i10 == 0) {
            boolean zM88221b = bVar2.m88221b();
            InterfaceC18082r.b bVar3 = c18823o2.f95661b;
            if (zM88221b) {
                jM91669B1 = bVar.m91361e(bVar3.f92962b, bVar3.f92963c);
                jM91669B2 = m91669B1(c18823o2);
            } else {
                jM91669B1 = bVar3.f92965e != -1 ? m91669B1(this.f95955t0) : bVar.f95543e + bVar.f95542d;
                jM91669B2 = jM91669B1;
            }
        } else if (bVar2.m88221b()) {
            jM91669B1 = c18823o2.f95678s;
            jM91669B2 = m91669B1(c18823o2);
        } else {
            jM91669B1 = bVar.f95543e + c18823o2.f95678s;
            jM91669B2 = jM91669B1;
        }
        long jM80602N0 = C15703m0.m80602N0(jM91669B1);
        long jM80602N1 = C15703m0.m80602N0(jM91669B2);
        InterfaceC18082r.b bVar4 = c18823o2.f95661b;
        return new InterfaceC18838r2.e(obj, i12, c18863x1, obj2, i13, jM80602N0, jM80602N1, bVar4.f92962b, bVar4.f92963c);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: C */
    public C18834q3 mo91520C() {
        m91746Y1();
        return this.f95955t0.f95668i.f79859d;
    }

    /* JADX INFO: renamed from: C1 */
    public final void m91725C1(C18802k1.e eVar) {
        long jM91730I1;
        int i10 = this.f95898H - eVar.f95506c;
        this.f95898H = i10;
        boolean z10 = true;
        if (eVar.f95507d) {
            this.f95899I = eVar.f95508e;
            this.f95900J = true;
        }
        if (eVar.f95509f) {
            this.f95901K = eVar.f95510g;
        }
        if (i10 == 0) {
            AbstractC18809l3 abstractC18809l3 = eVar.f95505b.f95660a;
            if (!this.f95955t0.f95660a.m91354u() && abstractC18809l3.m91354u()) {
                this.f95957u0 = -1;
                this.f95961w0 = 0L;
                this.f95959v0 = 0;
            }
            if (!abstractC18809l3.m91354u()) {
                List<AbstractC18809l3> listM91604J = ((C18856v2) abstractC18809l3).m91604J();
                C15678a.m80394f(listM91604J.size() == this.f95944o.size());
                for (int i11 = 0; i11 < listM91604J.size(); i11++) {
                    this.f95944o.get(i11).f95971b = listM91604J.get(i11);
                }
            }
            long j10 = -9223372036854775807L;
            if (this.f95900J) {
                if (eVar.f95505b.f95661b.equals(this.f95955t0.f95661b) && eVar.f95505b.f95663d == this.f95955t0.f95678s) {
                    z10 = false;
                }
                if (z10) {
                    if (abstractC18809l3.m91354u() || eVar.f95505b.f95661b.m88221b()) {
                        jM91730I1 = eVar.f95505b.f95663d;
                    } else {
                        C18823o2 c18823o2 = eVar.f95505b;
                        jM91730I1 = m91730I1(abstractC18809l3, c18823o2.f95661b, c18823o2.f95663d);
                    }
                    j10 = jM91730I1;
                }
            } else {
                z10 = false;
            }
            long j11 = j10;
            this.f95900J = false;
            m91743V1(eVar.f95505b, 1, this.f95901K, false, z10, this.f95899I, j11, -1);
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: D */
    public Looper mo91521D() {
        return this.f95952s;
    }

    /* JADX INFO: renamed from: D1 */
    public final int m91726D1(int i10) {
        AudioTrack audioTrack = this.f95910T;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i10) {
            this.f95910T.release();
            this.f95910T = null;
        }
        if (this.f95910T == null) {
            this.f95910T = new AudioTrack(3, 4000, 4, 2, 2, 0, i10);
        }
        return this.f95910T.getAudioSessionId();
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: E */
    public C14612z mo91522E() {
        m91746Y1();
        return this.f95930h.mo75931b();
    }

    /* JADX INFO: renamed from: F1 */
    public final C18823o2 m91727F1(C18823o2 c18823o2, AbstractC18809l3 abstractC18809l3, Pair<Object, Long> pair) {
        C15678a.m80389a(abstractC18809l3.m91354u() || pair != null);
        AbstractC18809l3 abstractC18809l4 = c18823o2.f95660a;
        C18823o2 c18823o2M91491j = c18823o2.m91491j(abstractC18809l3);
        if (abstractC18809l3.m91354u()) {
            InterfaceC18082r.b bVarM91481l = C18823o2.m91481l();
            long jM80659v0 = C15703m0.m80659v0(this.f95961w0);
            C18823o2 c18823o2M91483b = c18823o2M91491j.m91484c(bVarM91481l, jM80659v0, jM80659v0, jM80659v0, 0L, C18081q0.f92966d, this.f95918b, AbstractC15407z.m79719C()).m91483b(bVarM91481l);
            c18823o2M91483b.f95676q = c18823o2M91483b.f95678s;
            return c18823o2M91483b;
        }
        Object obj = c18823o2M91491j.f95661b.f92961a;
        boolean zEquals = obj.equals(((Pair) C15703m0.m80634j(pair)).first);
        InterfaceC18082r.b bVar = !zEquals ? new InterfaceC18082r.b(pair.first) : c18823o2M91491j.f95661b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM80659v1 = C15703m0.m80659v0(mo91551r());
        if (!abstractC18809l4.m91354u()) {
            jM80659v1 -= abstractC18809l4.mo90918l(obj, this.f95942n).m91373q();
        }
        if (!zEquals || jLongValue < jM80659v1) {
            InterfaceC18082r.b bVar2 = bVar;
            C15678a.m80394f(!bVar2.m88221b());
            C18823o2 c18823o2M91483b2 = c18823o2M91491j.m91484c(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? C18081q0.f92966d : c18823o2M91491j.f95667h, !zEquals ? this.f95918b : c18823o2M91491j.f95668i, !zEquals ? AbstractC15407z.m79719C() : c18823o2M91491j.f95669j).m91483b(bVar2);
            c18823o2M91483b2.f95676q = jLongValue;
            return c18823o2M91483b2;
        }
        if (jLongValue != jM80659v1) {
            InterfaceC18082r.b bVar3 = bVar;
            C15678a.m80394f(!bVar3.m88221b());
            long jMax = Math.max(0L, c18823o2M91491j.f95677r - (jLongValue - jM80659v1));
            long j10 = c18823o2M91491j.f95676q;
            if (c18823o2M91491j.f95670k.equals(c18823o2M91491j.f95661b)) {
                j10 = jLongValue + jMax;
            }
            C18823o2 c18823o2M91484c = c18823o2M91491j.m91484c(bVar3, jLongValue, jLongValue, jLongValue, jMax, c18823o2M91491j.f95667h, c18823o2M91491j.f95668i, c18823o2M91491j.f95669j);
            c18823o2M91484c.f95676q = j10;
            return c18823o2M91484c;
        }
        int iMo88169f = abstractC18809l3.mo88169f(c18823o2M91491j.f95670k.f92961a);
        if (iMo88169f != -1 && abstractC18809l3.m91350j(iMo88169f, this.f95942n).f95541c == abstractC18809l3.mo90918l(bVar.f92961a, this.f95942n).f95541c) {
            return c18823o2M91491j;
        }
        abstractC18809l3.mo90918l(bVar.f92961a, this.f95942n);
        boolean zM88221b = bVar.m88221b();
        AbstractC18809l3.b bVar4 = this.f95942n;
        long jM91361e = zM88221b ? bVar4.m91361e(bVar.f92962b, bVar.f92963c) : bVar4.f95542d;
        InterfaceC18082r.b bVar5 = bVar;
        C18823o2 c18823o2M91483b3 = c18823o2M91491j.m91484c(bVar5, c18823o2M91491j.f95678s, c18823o2M91491j.f95678s, c18823o2M91491j.f95663d, jM91361e - c18823o2M91491j.f95678s, c18823o2M91491j.f95667h, c18823o2M91491j.f95668i, c18823o2M91491j.f95669j).m91483b(bVar5);
        c18823o2M91483b3.f95676q = jM91361e;
        return c18823o2M91483b3;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: G */
    public void mo91523G(TextureView textureView) {
        m91746Y1();
        if (textureView == null) {
            m91752n1();
            return;
        }
        m91733L1();
        this.f95916Z = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            C15710s.m80717i("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f95962x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m91738Q1(null);
            m91729H1(0, 0);
        } else {
            m91737P1(surfaceTexture);
            m91729H1(textureView.getWidth(), textureView.getHeight());
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final Pair<Object, Long> m91728G1(AbstractC18809l3 abstractC18809l3, int i10, long j10) {
        if (abstractC18809l3.m91354u()) {
            this.f95957u0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f95961w0 = j10;
            this.f95959v0 = 0;
            return null;
        }
        if (i10 == -1 || i10 >= abstractC18809l3.mo88175t()) {
            i10 = abstractC18809l3.mo88168e(this.f95897G);
            j10 = abstractC18809l3.m91353r(i10, this.f95331a).m91383d();
        }
        return abstractC18809l3.m91351n(this.f95331a, this.f95942n, i10, C15703m0.m80659v0(j10));
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: H */
    public void mo91524H(int i10, long j10) {
        m91746Y1();
        this.f95950r.mo92234v();
        AbstractC18809l3 abstractC18809l3 = this.f95955t0.f95660a;
        if (i10 < 0 || (!abstractC18809l3.m91354u() && i10 >= abstractC18809l3.mo88175t())) {
            throw new C18847t1(abstractC18809l3, i10, j10);
        }
        this.f95898H++;
        if (mo91539b()) {
            C15710s.m80717i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            C18802k1.e eVar = new C18802k1.e(this.f95955t0);
            eVar.m91322b(1);
            this.f95934j.mo91183a(eVar);
            return;
        }
        int i11 = getPlaybackState() != 1 ? 2 : 1;
        int iMo91552t = mo91552t();
        C18823o2 c18823o2M91727F1 = m91727F1(this.f95955t0.m91489h(i11), abstractC18809l3, m91728G1(abstractC18809l3, i10, j10));
        this.f95936k.m91310y0(abstractC18809l3, i10, C15703m0.m80659v0(j10));
        m91743V1(c18823o2M91727F1, 0, 1, true, true, 1, m91758u1(c18823o2M91727F1), iMo91552t);
    }

    /* JADX INFO: renamed from: H1 */
    public final void m91729H1(final int i10, final int i11) {
        if (i10 == this.f95921c0 && i11 == this.f95923d0) {
            return;
        }
        this.f95921c0 = i10;
        this.f95923d0 = i11;
        this.f95938l.m80704k(24, new C15709r.a() { // from class: tb.m0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18838r2.d) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: I */
    public InterfaceC18838r2.b mo91525I() {
        m91746Y1();
        return this.f95905O;
    }

    /* JADX INFO: renamed from: I1 */
    public final long m91730I1(AbstractC18809l3 abstractC18809l3, InterfaceC18082r.b bVar, long j10) {
        abstractC18809l3.mo90918l(bVar.f92961a, this.f95942n);
        return j10 + this.f95942n.m91373q();
    }

    @Override // p640tb.InterfaceC18840s
    /* JADX INFO: renamed from: J */
    public void mo91575J(InterfaceC18082r interfaceC18082r) {
        m91746Y1();
        m91750l1(Collections.singletonList(interfaceC18082r));
    }

    /* JADX INFO: renamed from: J1 */
    public final C18823o2 m91731J1(int i10, int i11) {
        C15678a.m80389a(i10 >= 0 && i11 >= i10 && i11 <= this.f95944o.size());
        int iMo91552t = mo91552t();
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        int size = this.f95944o.size();
        this.f95898H++;
        m91732K1(i10, i11);
        AbstractC18809l3 abstractC18809l3M91754q1 = m91754q1();
        C18823o2 c18823o2M91727F1 = m91727F1(this.f95955t0, abstractC18809l3M91754q1, m91760w1(abstractC18809l3Mo91547m, abstractC18809l3M91754q1));
        int i12 = c18823o2M91727F1.f95664e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && iMo91552t >= c18823o2M91727F1.f95660a.mo88175t()) {
            c18823o2M91727F1 = c18823o2M91727F1.m91489h(4);
        }
        this.f95936k.m91288l0(i10, i11, this.f95903M);
        return c18823o2M91727F1;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: K */
    public void mo91526K(final boolean z10) {
        m91746Y1();
        if (this.f95897G != z10) {
            this.f95897G = z10;
            this.f95936k.m91249T0(z10);
            this.f95938l.m80701h(9, new C15709r.a() { // from class: tb.n0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onShuffleModeEnabledChanged(z10);
                }
            });
            m91741T1();
            this.f95938l.m80699f();
        }
    }

    /* JADX INFO: renamed from: K1 */
    public final void m91732K1(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f95944o.remove(i12);
        }
        this.f95903M = this.f95903M.mo88177a(i10, i11);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: L */
    public long mo91527L() {
        m91746Y1();
        return 3000L;
    }

    /* JADX INFO: renamed from: L1 */
    public final void m91733L1() {
        if (this.f95914X != null) {
            m91755r1(this.f95963y).m91603n(10000).m91602m(null).m91601l();
            this.f95914X.m82757g(this.f95962x);
            this.f95914X = null;
        }
        TextureView textureView = this.f95916Z;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f95962x) {
                C15710s.m80717i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f95916Z.setSurfaceTextureListener(null);
            }
            this.f95916Z = null;
        }
        SurfaceHolder surfaceHolder = this.f95913W;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f95962x);
            this.f95913W = null;
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: M */
    public void mo91528M(TextureView textureView) {
        m91746Y1();
        if (textureView == null || textureView != this.f95916Z) {
            return;
        }
        m91752n1();
    }

    /* JADX INFO: renamed from: M1 */
    public final void m91734M1(int i10, int i11, Object obj) {
        for (InterfaceC18872z2 interfaceC18872z2 : this.f95928g) {
            if (interfaceC18872z2.mo90930f() == i10) {
                m91755r1(interfaceC18872z2).m91603n(i11).m91602m(obj).m91601l();
            }
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: N */
    public C15977z mo91529N() {
        m91746Y1();
        return this.f95951r0;
    }

    /* JADX INFO: renamed from: N1 */
    public final void m91735N1() {
        m91734M1(1, 2, Float.valueOf(this.f95933i0 * this.f95891A.m91040g()));
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: O */
    public void mo91530O(InterfaceC18838r2.d dVar) {
        C15678a.m80393e(dVar);
        this.f95938l.m80696c(dVar);
    }

    /* JADX INFO: renamed from: O1 */
    public final void m91736O1(SurfaceHolder surfaceHolder) {
        this.f95915Y = false;
        this.f95913W = surfaceHolder;
        surfaceHolder.addCallback(this.f95962x);
        Surface surface = this.f95913W.getSurface();
        if (surface == null || !surface.isValid()) {
            m91729H1(0, 0);
        } else {
            Rect surfaceFrame = this.f95913W.getSurfaceFrame();
            m91729H1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: P */
    public long mo91531P() {
        m91746Y1();
        return this.f95958v;
    }

    /* JADX INFO: renamed from: P1 */
    public final void m91737P1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m91738Q1(surface);
        this.f95912V = surface;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: Q */
    public void mo91532Q(InterfaceC18838r2.d dVar) {
        C15678a.m80393e(dVar);
        this.f95938l.m80703j(dVar);
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m91738Q1(Object obj) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        InterfaceC18872z2[] interfaceC18872z2Arr = this.f95928g;
        int length = interfaceC18872z2Arr.length;
        int i10 = 0;
        while (true) {
            z10 = true;
            if (i10 >= length) {
                break;
            }
            InterfaceC18872z2 interfaceC18872z2 = interfaceC18872z2Arr[i10];
            if (interfaceC18872z2.mo90930f() == 2) {
                arrayList.add(m91755r1(interfaceC18872z2).m91603n(1).m91602m(obj).m91601l());
            }
            i10++;
        }
        Object obj2 = this.f95911U;
        if (obj2 == null || obj2 == obj) {
            z10 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C18852u2) it.next()).m91590a(this.f95895E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z10 = false;
            Object obj3 = this.f95911U;
            Surface surface = this.f95912V;
            if (obj3 == surface) {
                surface.release();
                this.f95912V = null;
            }
        }
        this.f95911U = obj;
        if (z10) {
            m91740S1(false, C18835r.m91516j(new C18812m1(3), 1003));
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: R */
    public void mo91533R(final int i10) {
        m91746Y1();
        if (this.f95896F != i10) {
            this.f95896F = i10;
            this.f95936k.m91244Q0(i10);
            this.f95938l.m80701h(8, new C15709r.a() { // from class: tb.l0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onRepeatModeChanged(i10);
                }
            });
            m91741T1();
            this.f95938l.m80699f();
        }
    }

    /* JADX INFO: renamed from: R1 */
    public void m91739R1(SurfaceHolder surfaceHolder) {
        m91746Y1();
        if (surfaceHolder == null) {
            m91752n1();
            return;
        }
        m91733L1();
        this.f95915Y = true;
        this.f95913W = surfaceHolder;
        surfaceHolder.addCallback(this.f95962x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m91738Q1(null);
            m91729H1(0, 0);
        } else {
            m91738Q1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m91729H1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: S */
    public void mo91534S(SurfaceView surfaceView) {
        m91746Y1();
        m91753o1(surfaceView == null ? null : surfaceView.getHolder());
    }

    /* JADX INFO: renamed from: S1 */
    public final void m91740S1(boolean z10, C18835r c18835r) {
        C18823o2 c18823o2M91483b;
        if (z10) {
            c18823o2M91483b = m91731J1(0, this.f95944o.size()).m91487f(null);
        } else {
            C18823o2 c18823o2 = this.f95955t0;
            c18823o2M91483b = c18823o2.m91483b(c18823o2.f95661b);
            c18823o2M91483b.f95676q = c18823o2M91483b.f95678s;
            c18823o2M91483b.f95677r = 0L;
        }
        C18823o2 c18823o2M91489h = c18823o2M91483b.m91489h(1);
        if (c18835r != null) {
            c18823o2M91489h = c18823o2M91489h.m91487f(c18835r);
        }
        C18823o2 c18823o3 = c18823o2M91489h;
        this.f95898H++;
        this.f95936k.m91270d1();
        m91743V1(c18823o3, 0, 1, false, c18823o3.f95660a.m91354u() && !this.f95955t0.f95660a.m91354u(), 4, m91758u1(c18823o3), -1);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: T */
    public long mo91535T() {
        m91746Y1();
        if (this.f95955t0.f95660a.m91354u()) {
            return this.f95961w0;
        }
        C18823o2 c18823o2 = this.f95955t0;
        if (c18823o2.f95670k.f92964d != c18823o2.f95661b.f92964d) {
            return c18823o2.f95660a.m91353r(mo91552t(), this.f95331a).m91385f();
        }
        long j10 = c18823o2.f95676q;
        if (this.f95955t0.f95670k.m88221b()) {
            C18823o2 c18823o3 = this.f95955t0;
            AbstractC18809l3.b bVarMo90918l = c18823o3.f95660a.mo90918l(c18823o3.f95670k.f92961a, this.f95942n);
            long jM91365i = bVarMo90918l.m91365i(this.f95955t0.f95670k.f92962b);
            j10 = jM91365i == Long.MIN_VALUE ? bVarMo90918l.f95542d : jM91365i;
        }
        C18823o2 c18823o4 = this.f95955t0;
        return C15703m0.m80602N0(m91730I1(c18823o4.f95660a, c18823o4.f95670k, j10));
    }

    /* JADX INFO: renamed from: T1 */
    public final void m91741T1() {
        InterfaceC18838r2.b bVar = this.f95905O;
        InterfaceC18838r2.b bVarM80583E = C15703m0.m80583E(this.f95926f, this.f95920c);
        this.f95905O = bVarM80583E;
        if (bVarM80583E.equals(bVar)) {
            return;
        }
        this.f95938l.m80701h(13, new C15709r.a() { // from class: tb.p0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18838r2.d) obj).onAvailableCommandsChanged(this.f95684a.f95905O);
            }
        });
    }

    /* JADX INFO: renamed from: U1 */
    public final void m91742U1(boolean z10, int i10, int i11) {
        int i12 = 0;
        boolean z11 = z10 && i10 != -1;
        if (z11 && i10 != 1) {
            i12 = 1;
        }
        C18823o2 c18823o2 = this.f95955t0;
        if (c18823o2.f95671l == z11 && c18823o2.f95672m == i12) {
            return;
        }
        this.f95898H++;
        C18823o2 c18823o2M91486e = c18823o2.m91486e(z11, i12);
        this.f95936k.m91238M0(z11, i12);
        m91743V1(c18823o2M91486e, 0, i11, false, false, 5, -9223372036854775807L, -1);
    }

    /* JADX INFO: renamed from: V1 */
    public final void m91743V1(final C18823o2 c18823o2, final int i10, final int i11, boolean z10, boolean z11, final int i12, long j10, int i13) {
        C18823o2 c18823o3 = this.f95955t0;
        this.f95955t0 = c18823o2;
        Pair<Boolean, Integer> pairM91756s1 = m91756s1(c18823o2, c18823o3, z11, i12, !c18823o3.f95660a.equals(c18823o2.f95660a));
        boolean zBooleanValue = ((Boolean) pairM91756s1.first).booleanValue();
        final int iIntValue = ((Integer) pairM91756s1.second).intValue();
        C18758b2 c18758b2M91751m1 = this.f95906P;
        final C18863x1 c18863x1 = null;
        if (zBooleanValue) {
            if (!c18823o2.f95660a.m91354u()) {
                c18863x1 = c18823o2.f95660a.m91353r(c18823o2.f95660a.mo90918l(c18823o2.f95661b.f92961a, this.f95942n).f95541c, this.f95331a).f95556c;
            }
            this.f95953s0 = C18758b2.f95212H;
        }
        if (zBooleanValue || !c18823o3.f95669j.equals(c18823o2.f95669j)) {
            this.f95953s0 = this.f95953s0.m90937b().m90974K(c18823o2.f95669j).m90970G();
            c18758b2M91751m1 = m91751m1();
        }
        boolean zEquals = c18758b2M91751m1.equals(this.f95906P);
        this.f95906P = c18758b2M91751m1;
        boolean z12 = c18823o3.f95671l != c18823o2.f95671l;
        boolean z13 = c18823o3.f95664e != c18823o2.f95664e;
        if (z13 || z12) {
            m91745X1();
        }
        boolean z14 = c18823o3.f95666g;
        boolean z15 = c18823o2.f95666g;
        boolean z16 = z14 != z15;
        if (z16) {
            m91744W1(z15);
        }
        if (!c18823o3.f95660a.equals(c18823o2.f95660a)) {
            this.f95938l.m80701h(0, new C15709r.a() { // from class: tb.r0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    InterfaceC18838r2.d dVar = (InterfaceC18838r2.d) obj;
                    dVar.onTimelineChanged(c18823o2.f95660a, i10);
                }
            });
        }
        if (z11) {
            final InterfaceC18838r2.e eVarM91724A1 = m91724A1(i12, c18823o3, i13);
            final InterfaceC18838r2.e eVarM91762z1 = m91762z1(j10);
            this.f95938l.m80701h(11, new C15709r.a() { // from class: tb.y0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    C18870z0.m91717u0(i12, eVarM91724A1, eVarM91762z1, (InterfaceC18838r2.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f95938l.m80701h(1, new C15709r.a() { // from class: tb.a0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onMediaItemTransition(c18863x1, iIntValue);
                }
            });
        }
        if (c18823o3.f95665f != c18823o2.f95665f) {
            this.f95938l.m80701h(10, new C15709r.a() { // from class: tb.b0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onPlayerErrorChanged(c18823o2.f95665f);
                }
            });
            if (c18823o2.f95665f != null) {
                this.f95938l.m80701h(10, new C15709r.a() { // from class: tb.c0
                    @Override // p456ld.C15709r.a
                    public final void invoke(Object obj) {
                        ((InterfaceC18838r2.d) obj).onPlayerError(c18823o2.f95665f);
                    }
                });
            }
        }
        C14588b0 c14588b0 = c18823o3.f95668i;
        C14588b0 c14588b1 = c18823o2.f95668i;
        if (c14588b0 != c14588b1) {
            this.f95930h.mo75935f(c14588b1.f79860e);
            final C14607u c14607u = new C14607u(c18823o2.f95668i.f79858c);
            this.f95938l.m80701h(2, new C15709r.a() { // from class: tb.d0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    InterfaceC18838r2.d dVar = (InterfaceC18838r2.d) obj;
                    dVar.onTracksChanged(c18823o2.f95667h, c14607u);
                }
            });
            this.f95938l.m80701h(2, new C15709r.a() { // from class: tb.e0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onTracksInfoChanged(c18823o2.f95668i.f79859d);
                }
            });
        }
        if (!zEquals) {
            final C18758b2 c18758b2 = this.f95906P;
            this.f95938l.m80701h(14, new C15709r.a() { // from class: tb.f0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onMediaMetadataChanged(c18758b2);
                }
            });
        }
        if (z16) {
            this.f95938l.m80701h(3, new C15709r.a() { // from class: tb.g0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    C18870z0.m91671D0(c18823o2, (InterfaceC18838r2.d) obj);
                }
            });
        }
        if (z13 || z12) {
            this.f95938l.m80701h(-1, new C15709r.a() { // from class: tb.h0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    C18823o2 c18823o4 = c18823o2;
                    ((InterfaceC18838r2.d) obj).onPlayerStateChanged(c18823o4.f95671l, c18823o4.f95664e);
                }
            });
        }
        if (z13) {
            this.f95938l.m80701h(4, new C15709r.a() { // from class: tb.s0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onPlaybackStateChanged(c18823o2.f95664e);
                }
            });
        }
        if (z12) {
            this.f95938l.m80701h(5, new C15709r.a() { // from class: tb.t0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    InterfaceC18838r2.d dVar = (InterfaceC18838r2.d) obj;
                    dVar.onPlayWhenReadyChanged(c18823o2.f95671l, i11);
                }
            });
        }
        if (c18823o3.f95672m != c18823o2.f95672m) {
            this.f95938l.m80701h(6, new C15709r.a() { // from class: tb.u0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onPlaybackSuppressionReasonChanged(c18823o2.f95672m);
                }
            });
        }
        if (m91673E1(c18823o3) != m91673E1(c18823o2)) {
            this.f95938l.m80701h(7, new C15709r.a() { // from class: tb.v0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onIsPlayingChanged(C18870z0.m91673E1(c18823o2));
                }
            });
        }
        if (!c18823o3.f95673n.equals(c18823o2.f95673n)) {
            this.f95938l.m80701h(12, new C15709r.a() { // from class: tb.w0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onPlaybackParametersChanged(c18823o2.f95673n);
                }
            });
        }
        if (z10) {
            this.f95938l.m80701h(-1, new C15709r.a() { // from class: tb.x0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onSeekProcessed();
                }
            });
        }
        m91741T1();
        this.f95938l.m80699f();
        if (c18823o3.f95674o != c18823o2.f95674o) {
            Iterator<InterfaceC18840s.a> it = this.f95940m.iterator();
            while (it.hasNext()) {
                it.next().m91578C(c18823o2.f95674o);
            }
        }
        if (c18823o3.f95675p != c18823o2.f95675p) {
            Iterator<InterfaceC18840s.a> it2 = this.f95940m.iterator();
            while (it2.hasNext()) {
                it2.next().mo91577A(c18823o2.f95675p);
            }
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: W */
    public C18758b2 mo91536W() {
        m91746Y1();
        return this.f95906P;
    }

    /* JADX INFO: renamed from: W1 */
    public final void m91744W1(boolean z10) {
        C15685d0 c15685d0 = this.f95943n0;
        if (c15685d0 != null) {
            if (z10 && !this.f95945o0) {
                c15685d0.m80484a(0);
                this.f95945o0 = true;
            } else {
                if (z10 || !this.f95945o0) {
                    return;
                }
                c15685d0.m80485b(0);
                this.f95945o0 = false;
            }
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: X */
    public long mo91537X() {
        m91746Y1();
        return this.f95956u;
    }

    /* JADX INFO: renamed from: X1 */
    public final void m91745X1() {
        int playbackState = getPlaybackState();
        boolean z10 = false;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                boolean zM91757t1 = m91757t1();
                C18839r3 c18839r3 = this.f95893C;
                if (mo91548n() && !zM91757t1) {
                    z10 = true;
                }
                c18839r3.m91573b(z10);
                this.f95894D.m91588b(mo91548n());
                return;
            }
            if (playbackState != 4) {
                C11759a0.m64510a();
                return;
            }
        }
        this.f95893C.m91573b(false);
        this.f95894D.m91588b(false);
    }

    /* JADX INFO: renamed from: Y1 */
    public final void m91746Y1() {
        this.f95922d.m80504b();
        if (Thread.currentThread() != mo91521D().getThread()) {
            String strM80666z = C15703m0.m80666z("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), mo91521D().getThread().getName());
            if (this.f95939l0) {
                C18248r0.m88772a(strM80666z);
            } else {
                C15710s.m80718j("ExoPlayerImpl", strM80666z, this.f95941m0 ? null : new IllegalStateException());
                this.f95941m0 = true;
            }
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: a */
    public void mo91538a() {
        m91746Y1();
        boolean zMo91548n = mo91548n();
        int iM91049p = this.f95891A.m91049p(zMo91548n, 2);
        m91742U1(zMo91548n, iM91049p, m91721x1(zMo91548n, iM91049p));
        C18823o2 c18823o2 = this.f95955t0;
        if (c18823o2.f95664e != 1) {
            return;
        }
        C18823o2 c18823o2M91487f = c18823o2.m91487f(null);
        C18823o2 c18823o2M91489h = c18823o2M91487f.m91489h(c18823o2M91487f.f95660a.m91354u() ? 4 : 2);
        this.f95898H++;
        this.f95936k.m91275g0();
        m91743V1(c18823o2M91489h, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: b */
    public boolean mo91539b() {
        m91746Y1();
        return this.f95955t0.f95661b.m88221b();
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: c */
    public long mo91540c() {
        m91746Y1();
        return C15703m0.m80602N0(this.f95955t0.f95677r);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: e */
    public C18833q2 mo91542e() {
        m91746Y1();
        return this.f95955t0.f95673n;
    }

    @Override // p640tb.InterfaceC18840s
    /* JADX INFO: renamed from: f */
    public void mo91576f(final C19292e c19292e, boolean z10) {
        m91746Y1();
        if (this.f95947p0) {
            return;
        }
        if (!C15703m0.m80620c(this.f95931h0, c19292e)) {
            this.f95931h0 = c19292e;
            m91734M1(1, 3, c19292e);
            this.f95892B.m91145h(C15703m0.m80617a0(c19292e.f97468c));
            this.f95938l.m80701h(20, new C15709r.a() { // from class: tb.z
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onAudioAttributesChanged(c19292e);
                }
            });
        }
        C18765d c18765d = this.f95891A;
        if (!z10) {
            c19292e = null;
        }
        c18765d.m91046m(c19292e);
        boolean zMo91548n = mo91548n();
        int iM91049p = this.f95891A.m91049p(zMo91548n, getPlaybackState());
        m91742U1(zMo91548n, iM91049p, m91721x1(zMo91548n, iM91049p));
        this.f95938l.m80699f();
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: g */
    public void mo91543g(C18833q2 c18833q2) {
        m91746Y1();
        if (c18833q2 == null) {
            c18833q2 = C18833q2.f95688d;
        }
        if (this.f95955t0.f95673n.equals(c18833q2)) {
            return;
        }
        C18823o2 c18823o2M91488g = this.f95955t0.m91488g(c18833q2);
        this.f95898H++;
        this.f95936k.m91241O0(c18833q2);
        m91743V1(c18823o2M91488g, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // p640tb.InterfaceC18838r2
    public long getCurrentPosition() {
        m91746Y1();
        return C15703m0.m80602N0(m91758u1(this.f95955t0));
    }

    @Override // p640tb.InterfaceC18838r2
    public long getDuration() {
        m91746Y1();
        if (!mo91539b()) {
            return m91061Y();
        }
        C18823o2 c18823o2 = this.f95955t0;
        InterfaceC18082r.b bVar = c18823o2.f95661b;
        c18823o2.f95660a.mo90918l(bVar.f92961a, this.f95942n);
        return C15703m0.m80602N0(this.f95942n.m91361e(bVar.f92962b, bVar.f92963c));
    }

    @Override // p640tb.InterfaceC18838r2
    public int getPlaybackState() {
        m91746Y1();
        return this.f95955t0.f95664e;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: h */
    public void mo91544h(boolean z10) {
        m91746Y1();
        int iM91049p = this.f95891A.m91049p(z10, getPlaybackState());
        m91742U1(z10, iM91049p, m91721x1(z10, iM91049p));
    }

    /* JADX INFO: renamed from: i1 */
    public void m91747i1(InterfaceC18840s.a aVar) {
        this.f95940m.add(aVar);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: j */
    public int mo91545j() {
        m91746Y1();
        if (mo91539b()) {
            return this.f95955t0.f95661b.f92962b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: j1 */
    public final List<C18793i2.c> m91748j1(int i10, List<InterfaceC18082r> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            C18793i2.c cVar = new C18793i2.c(list.get(i11), this.f95946p);
            arrayList.add(cVar);
            this.f95944o.add(i11 + i10, new e(cVar.f95405b, cVar.f95404a.m88205K()));
        }
        this.f95903M = this.f95903M.mo88183g(i10, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: renamed from: k1 */
    public void m91749k1(int i10, List<InterfaceC18082r> list) {
        m91746Y1();
        C15678a.m80389a(i10 >= 0);
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        this.f95898H++;
        List<C18793i2.c> listM91748j1 = m91748j1(i10, list);
        AbstractC18809l3 abstractC18809l3M91754q1 = m91754q1();
        C18823o2 c18823o2M91727F1 = m91727F1(this.f95955t0, abstractC18809l3M91754q1, m91760w1(abstractC18809l3Mo91547m, abstractC18809l3M91754q1));
        this.f95936k.m91284k(i10, listM91748j1, this.f95903M);
        m91743V1(c18823o2M91727F1, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: l */
    public int mo91546l() {
        m91746Y1();
        return this.f95955t0.f95672m;
    }

    /* JADX INFO: renamed from: l1 */
    public void m91750l1(List<InterfaceC18082r> list) {
        m91746Y1();
        m91749k1(this.f95944o.size(), list);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: m */
    public AbstractC18809l3 mo91547m() {
        m91746Y1();
        return this.f95955t0.f95660a;
    }

    /* JADX INFO: renamed from: m1 */
    public final C18758b2 m91751m1() {
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        if (abstractC18809l3Mo91547m.m91354u()) {
            return this.f95953s0;
        }
        return this.f95953s0.m90937b().m90972I(abstractC18809l3Mo91547m.m91353r(mo91552t(), this.f95331a).f95556c.f95806e).m90970G();
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: n */
    public boolean mo91548n() {
        m91746Y1();
        return this.f95955t0.f95671l;
    }

    /* JADX INFO: renamed from: n1 */
    public void m91752n1() {
        m91746Y1();
        m91733L1();
        m91738Q1(null);
        m91729H1(0, 0);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: o */
    public int mo91549o() {
        m91746Y1();
        if (this.f95955t0.f95660a.m91354u()) {
            return this.f95959v0;
        }
        C18823o2 c18823o2 = this.f95955t0;
        return c18823o2.f95660a.mo88169f(c18823o2.f95661b.f92961a);
    }

    /* JADX INFO: renamed from: o1 */
    public void m91753o1(SurfaceHolder surfaceHolder) {
        m91746Y1();
        if (surfaceHolder == null || surfaceHolder != this.f95913W) {
            return;
        }
        m91752n1();
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: q */
    public int mo91550q() {
        m91746Y1();
        if (mo91539b()) {
            return this.f95955t0.f95661b.f92963c;
        }
        return -1;
    }

    /* JADX INFO: renamed from: q1 */
    public final AbstractC18809l3 m91754q1() {
        return new C18856v2(this.f95944o, this.f95903M);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: r */
    public long mo91551r() {
        m91746Y1();
        if (!mo91539b()) {
            return getCurrentPosition();
        }
        C18823o2 c18823o2 = this.f95955t0;
        c18823o2.f95660a.mo90918l(c18823o2.f95661b.f92961a, this.f95942n);
        C18823o2 c18823o3 = this.f95955t0;
        return c18823o3.f95662c == -9223372036854775807L ? c18823o3.f95660a.m91353r(mo91552t(), this.f95331a).m91383d() : this.f95942n.m91372p() + C15703m0.m80602N0(this.f95955t0.f95662c);
    }

    /* JADX INFO: renamed from: r1 */
    public final C18852u2 m91755r1(C18852u2.b bVar) {
        int iM91759v1 = m91759v1();
        C18802k1 c18802k1 = this.f95936k;
        AbstractC18809l3 abstractC18809l3 = this.f95955t0.f95660a;
        if (iM91759v1 == -1) {
            iM91759v1 = 0;
        }
        return new C18852u2(c18802k1, bVar, abstractC18809l3, iM91759v1, this.f95960w, c18802k1.m91213A());
    }

    @Override // p640tb.InterfaceC18838r2
    public void release() {
        AudioTrack audioTrack;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C15703m0.f83826e;
        String strM91340b = C18807l1.m91340b();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(strM91340b).length());
        sb2.append("Release ");
        sb2.append(hexString);
        sb2.append(" [ExoPlayerLib/2.17.1] [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(strM91340b);
        sb2.append("]");
        C15710s.m80714f("ExoPlayerImpl", sb2.toString());
        m91746Y1();
        if (C15703m0.f83822a < 21 && (audioTrack = this.f95910T) != null) {
            audioTrack.release();
            this.f95910T = null;
        }
        this.f95964z.m90932b(false);
        this.f95892B.m91144g();
        this.f95893C.m91573b(false);
        this.f95894D.m91588b(false);
        this.f95891A.m91042i();
        if (!this.f95936k.m91279i0()) {
            this.f95938l.m80704k(10, new C15709r.a() { // from class: tb.k0
                @Override // p456ld.C15709r.a
                public final void invoke(Object obj) {
                    ((InterfaceC18838r2.d) obj).onPlayerError(C18835r.m91516j(new C18812m1(1), 1003));
                }
            });
        }
        this.f95938l.m80702i();
        this.f95932i.mo80515e(null);
        this.f95954t.mo79159e(this.f95950r);
        C18823o2 c18823o2M91489h = this.f95955t0.m91489h(1);
        this.f95955t0 = c18823o2M91489h;
        C18823o2 c18823o2M91483b = c18823o2M91489h.m91483b(c18823o2M91489h.f95661b);
        this.f95955t0 = c18823o2M91483b;
        c18823o2M91483b.f95676q = c18823o2M91483b.f95678s;
        this.f95955t0.f95677r = 0L;
        this.f95950r.release();
        m91733L1();
        Surface surface = this.f95912V;
        if (surface != null) {
            surface.release();
            this.f95912V = null;
        }
        if (this.f95945o0) {
            ((C15685d0) C15678a.m80393e(this.f95943n0)).m80485b(0);
            this.f95945o0 = false;
        }
        this.f95937k0 = AbstractC15407z.m79719C();
        this.f95947p0 = true;
    }

    /* JADX INFO: renamed from: s1 */
    public final Pair<Boolean, Integer> m91756s1(C18823o2 c18823o2, C18823o2 c18823o3, boolean z10, int i10, boolean z11) {
        AbstractC18809l3 abstractC18809l3 = c18823o3.f95660a;
        AbstractC18809l3 abstractC18809l4 = c18823o2.f95660a;
        if (abstractC18809l4.m91354u() && abstractC18809l3.m91354u()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (abstractC18809l4.m91354u() != abstractC18809l3.m91354u()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (abstractC18809l3.m91353r(abstractC18809l3.mo90918l(c18823o3.f95661b.f92961a, this.f95942n).f95541c, this.f95331a).f95554a.equals(abstractC18809l4.m91353r(abstractC18809l4.mo90918l(c18823o2.f95661b.f92961a, this.f95942n).f95541c, this.f95331a).f95554a)) {
            return (z10 && i10 == 0 && c18823o3.f95661b.f92964d < c18823o2.f95661b.f92964d) ? new Pair<>(Boolean.TRUE, 0) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            C11759a0.m64510a();
            return null;
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i11));
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: t */
    public int mo91552t() {
        m91746Y1();
        int iM91759v1 = m91759v1();
        if (iM91759v1 == -1) {
            return 0;
        }
        return iM91759v1;
    }

    /* JADX INFO: renamed from: t1 */
    public boolean m91757t1() {
        m91746Y1();
        return this.f95955t0.f95675p;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: u */
    public int mo91553u() {
        m91746Y1();
        return this.f95896F;
    }

    /* JADX INFO: renamed from: u1 */
    public final long m91758u1(C18823o2 c18823o2) {
        if (c18823o2.f95660a.m91354u()) {
            return C15703m0.m80659v0(this.f95961w0);
        }
        return c18823o2.f95661b.m88221b() ? c18823o2.f95678s : m91730I1(c18823o2.f95660a, c18823o2.f95661b, c18823o2.f95678s);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: v */
    public boolean mo91554v() {
        m91746Y1();
        return this.f95897G;
    }

    /* JADX INFO: renamed from: v1 */
    public final int m91759v1() {
        if (this.f95955t0.f95660a.m91354u()) {
            return this.f95957u0;
        }
        C18823o2 c18823o2 = this.f95955t0;
        return c18823o2.f95660a.mo90918l(c18823o2.f95661b.f92961a, this.f95942n).f95541c;
    }

    /* JADX INFO: renamed from: w1 */
    public final Pair<Object, Long> m91760w1(AbstractC18809l3 abstractC18809l3, AbstractC18809l3 abstractC18809l4) {
        long jMo91551r = mo91551r();
        if (abstractC18809l3.m91354u() || abstractC18809l4.m91354u()) {
            boolean z10 = !abstractC18809l3.m91354u() && abstractC18809l4.m91354u();
            int iM91759v1 = z10 ? -1 : m91759v1();
            if (z10) {
                jMo91551r = -9223372036854775807L;
            }
            return m91728G1(abstractC18809l4, iM91759v1, jMo91551r);
        }
        Pair<Object, Long> pairM91351n = abstractC18809l3.m91351n(this.f95331a, this.f95942n, mo91552t(), C15703m0.m80659v0(jMo91551r));
        Object obj = ((Pair) C15703m0.m80634j(pairM91351n)).first;
        if (abstractC18809l4.mo88169f(obj) != -1) {
            return pairM91351n;
        }
        Object objM91212w0 = C18802k1.m91212w0(this.f95331a, this.f95942n, this.f95896F, this.f95897G, obj, abstractC18809l3, abstractC18809l4);
        if (objM91212w0 == null) {
            return m91728G1(abstractC18809l4, -1, -9223372036854775807L);
        }
        abstractC18809l4.mo90918l(objM91212w0, this.f95942n);
        int i10 = this.f95942n.f95541c;
        return m91728G1(abstractC18809l4, i10, abstractC18809l4.m91353r(i10, this.f95331a).m91383d());
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: x */
    public void mo91555x(final C14612z c14612z) {
        m91746Y1();
        if (!this.f95930h.mo75934e() || c14612z.equals(this.f95930h.mo75931b())) {
            return;
        }
        this.f95930h.mo75937h(c14612z);
        this.f95938l.m80704k(19, new C15709r.a() { // from class: tb.q0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18838r2.d) obj).onTrackSelectionParametersChanged(c14612z);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: y */
    public void mo91556y(SurfaceView surfaceView) {
        m91746Y1();
        if (surfaceView instanceof InterfaceC15961j) {
            m91733L1();
            m91738Q1(surfaceView);
            m91736O1(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof C16461l)) {
                m91739R1(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            m91733L1();
            this.f95914X = (C16461l) surfaceView;
            m91755r1(this.f95963y).m91603n(10000).m91602m(this.f95914X).m91601l();
            this.f95914X.m82755d(this.f95962x);
            m91738Q1(this.f95914X.getVideoSurface());
            m91736O1(surfaceView.getHolder());
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public C18835r mo91541d() {
        m91746Y1();
        return this.f95955t0.f95665f;
    }

    /* JADX INFO: renamed from: z1 */
    public final InterfaceC18838r2.e m91762z1(long j10) {
        Object obj;
        int iMo88169f;
        C18863x1 c18863x1;
        Object obj2;
        int iMo91552t = mo91552t();
        if (this.f95955t0.f95660a.m91354u()) {
            obj = null;
            iMo88169f = -1;
            c18863x1 = null;
            obj2 = null;
        } else {
            C18823o2 c18823o2 = this.f95955t0;
            Object obj3 = c18823o2.f95661b.f92961a;
            c18823o2.f95660a.mo90918l(obj3, this.f95942n);
            iMo88169f = this.f95955t0.f95660a.mo88169f(obj3);
            obj2 = obj3;
            obj = this.f95955t0.f95660a.m91353r(iMo91552t, this.f95331a).f95554a;
            c18863x1 = this.f95331a.f95556c;
        }
        int i10 = iMo88169f;
        long jM80602N0 = C15703m0.m80602N0(j10);
        long jM80602N1 = this.f95955t0.f95661b.m88221b() ? C15703m0.m80602N0(m91669B1(this.f95955t0)) : jM80602N0;
        InterfaceC18082r.b bVar = this.f95955t0.f95661b;
        return new InterfaceC18838r2.e(obj, iMo91552t, c18863x1, obj2, i10, jM80602N0, jM80602N1, bVar.f92962b, bVar.f92963c);
    }
}
