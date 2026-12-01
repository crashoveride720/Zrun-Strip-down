package p745y2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import kg.AbstractC15407z;
import p004a3.InterfaceC0120y;
import p004a3.InterfaceC0122z;
import p296e3.InterfaceC13262b;
import p321f3.C13527j1;
import p321f3.C13560z;
import p321f3.InterfaceC13503b1;
import p321f3.InterfaceC13505c0;
import p344g3.InterfaceC13825h;
import p359h3.AbstractC14121e0;
import p359h3.C14123f0;
import p359h3.InterfaceC14142y;
import p384i3.InterfaceC14466d;
import p416jg.InterfaceC14884g;
import p428k3.InterfaceC15214l0;
import p428k3.InterfaceC15225v;
import p449l3.C15630d;
import p449l3.InterfaceC15627a;
import p567q2.AbstractC17560g;
import p567q2.AbstractC17569k0;
import p567q2.C17550b;
import p567q2.C17563h0;
import p567q2.C17572m;
import p567q2.C17577o0;
import p567q2.C17578p;
import p567q2.C17587t0;
import p567q2.C17588u;
import p567q2.C17590w;
import p567q2.C17591x;
import p567q2.C17592y;
import p567q2.C17593z;
import p567q2.InterfaceC17561g0;
import p614rp.C18248r0;
import p618s2.C18339a;
import p618s2.C18341c;
import p631t2.C18598a;
import p631t2.C18608f;
import p631t2.C18617j0;
import p631t2.C18620l;
import p631t2.C18640v;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;
import p771z2.C20942a4;
import p771z2.C21052w3;
import p771z2.InterfaceC20937a;
import p771z2.InterfaceC20943b;

/* JADX INFO: renamed from: y2.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20395c2 extends AbstractC17560g implements InterfaceC20477q0 {

    /* JADX INFO: renamed from: A */
    public final d f100504A;

    /* JADX INFO: renamed from: B */
    public final C20404e f100505B;

    /* JADX INFO: renamed from: C */
    public final C20445k4 f100506C;

    /* JADX INFO: renamed from: D */
    public final C20475p4 f100507D;

    /* JADX INFO: renamed from: E */
    public final C20493s4 f100508E;

    /* JADX INFO: renamed from: F */
    public final long f100509F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC20457m4 f100510G;

    /* JADX INFO: renamed from: H */
    public final C18608f<Integer> f100511H;

    /* JADX INFO: renamed from: I */
    public int f100512I;

    /* JADX INFO: renamed from: J */
    public boolean f100513J;

    /* JADX INFO: renamed from: K */
    public int f100514K;

    /* JADX INFO: renamed from: L */
    public int f100515L;

    /* JADX INFO: renamed from: M */
    public boolean f100516M;

    /* JADX INFO: renamed from: N */
    public boolean f100517N;

    /* JADX INFO: renamed from: O */
    public C20391b4 f100518O;

    /* JADX INFO: renamed from: P */
    public C20397c4 f100519P;

    /* JADX INFO: renamed from: Q */
    public InterfaceC13503b1 f100520Q;

    /* JADX INFO: renamed from: R */
    public InterfaceC20477q0.c f100521R;

    /* JADX INFO: renamed from: S */
    public boolean f100522S;

    /* JADX INFO: renamed from: T */
    public InterfaceC17561g0.b f100523T;

    /* JADX INFO: renamed from: U */
    public C17592y f100524U;

    /* JADX INFO: renamed from: V */
    public C17592y f100525V;

    /* JADX INFO: renamed from: W */
    public C1072a f100526W;

    /* JADX INFO: renamed from: X */
    public C1072a f100527X;

    /* JADX INFO: renamed from: Y */
    public Object f100528Y;

    /* JADX INFO: renamed from: Z */
    public Surface f100529Z;

    /* JADX INFO: renamed from: a0 */
    public SurfaceHolder f100530a0;

    /* JADX INFO: renamed from: b */
    public final C14123f0 f100531b;

    /* JADX INFO: renamed from: b0 */
    public C15630d f100532b0;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17561g0.b f100533c;

    /* JADX INFO: renamed from: c0 */
    public boolean f100534c0;

    /* JADX INFO: renamed from: d */
    public final C18620l f100535d = new C18620l();

    /* JADX INFO: renamed from: d0 */
    public TextureView f100536d0;

    /* JADX INFO: renamed from: e */
    public final Context f100537e;

    /* JADX INFO: renamed from: e0 */
    public int f100538e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC17561g0 f100539f;

    /* JADX INFO: renamed from: f0 */
    public int f100540f0;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20513w3[] f100541g;

    /* JADX INFO: renamed from: g0 */
    public C18617j0 f100542g0;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20513w3[] f100543h;

    /* JADX INFO: renamed from: h0 */
    public C20434j f100544h0;

    /* JADX INFO: renamed from: i */
    public final AbstractC14121e0 f100545i;

    /* JADX INFO: renamed from: i0 */
    public C20434j f100546i0;

    /* JADX INFO: renamed from: j */
    public final InterfaceC18634s f100547j;

    /* JADX INFO: renamed from: j0 */
    public C17550b f100548j0;

    /* JADX INFO: renamed from: k */
    public final C20497t2.f f100549k;

    /* JADX INFO: renamed from: k0 */
    public float f100550k0;

    /* JADX INFO: renamed from: l */
    public final C20497t2 f100551l;

    /* JADX INFO: renamed from: l0 */
    public boolean f100552l0;

    /* JADX INFO: renamed from: m */
    public final C18640v<InterfaceC17561g0.d> f100553m;

    /* JADX INFO: renamed from: m0 */
    public C18341c f100554m0;

    /* JADX INFO: renamed from: n */
    public final CopyOnWriteArraySet<InterfaceC20477q0.a> f100555n;

    /* JADX INFO: renamed from: n0 */
    public boolean f100556n0;

    /* JADX INFO: renamed from: o */
    public final AbstractC17569k0.b f100557o;

    /* JADX INFO: renamed from: o0 */
    public boolean f100558o0;

    /* JADX INFO: renamed from: p */
    public final List<e> f100559p;

    /* JADX INFO: renamed from: p0 */
    public int f100560p0;

    /* JADX INFO: renamed from: q */
    public final boolean f100561q;

    /* JADX INFO: renamed from: q0 */
    public C17563h0 f100562q0;

    /* JADX INFO: renamed from: r */
    public final InterfaceC13505c0.a f100563r;

    /* JADX INFO: renamed from: r0 */
    public boolean f100564r0;

    /* JADX INFO: renamed from: s */
    public final InterfaceC20937a f100565s;

    /* JADX INFO: renamed from: s0 */
    public boolean f100566s0;

    /* JADX INFO: renamed from: t */
    public final Looper f100567t;

    /* JADX INFO: renamed from: t0 */
    public C17572m f100568t0;

    /* JADX INFO: renamed from: u */
    public final InterfaceC14466d f100569u;

    /* JADX INFO: renamed from: u0 */
    public C17587t0 f100570u0;

    /* JADX INFO: renamed from: v */
    public final long f100571v;

    /* JADX INFO: renamed from: v0 */
    public C17592y f100572v0;

    /* JADX INFO: renamed from: w */
    public final long f100573w;

    /* JADX INFO: renamed from: w0 */
    public C20492s3 f100574w0;

    /* JADX INFO: renamed from: x */
    public final long f100575x;

    /* JADX INFO: renamed from: x0 */
    public int f100576x0;

    /* JADX INFO: renamed from: y */
    public final InterfaceC18614i f100577y;

    /* JADX INFO: renamed from: y0 */
    public int f100578y0;

    /* JADX INFO: renamed from: z */
    public final c f100579z;

    /* JADX INFO: renamed from: z0 */
    public long f100580z0;

    /* JADX INFO: renamed from: y2.c2$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m96314a(Context context, boolean z10, C20395c2 c20395c2, C20942a4 c20942a4) {
            C21052w3 c21052w3M98380A0 = C21052w3.m98380A0(context);
            if (c21052w3M98380A0 == null) {
                C18642w.m90344i("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return;
            }
            if (z10) {
                c20395c2.m96273I0(c21052w3M98380A0);
            }
            c20942a4.m98146b(c21052w3M98380A0.m98396H0());
        }

        /* JADX INFO: renamed from: b */
        public static void m96315b(final Context context, final C20395c2 c20395c2, final boolean z10, final C20942a4 c20942a4) {
            c20395c2.m96283T0().mo90080d(c20395c2.m96288Y0(), null).mo90197g(new Runnable() { // from class: y2.d2
                @Override // java.lang.Runnable
                public final void run() {
                    C20395c2.b.m96314a(context, z10, c20395c2, c20942a4);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y2.c2$c */
    public final class c implements InterfaceC15214l0, InterfaceC0120y, InterfaceC13825h, InterfaceC13262b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C15630d.a, C20404e.b, C20445k4.b, InterfaceC20477q0.a {
        public c() {
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: A */
        public void mo556A(C1072a c1072a, C20440k c20440k) {
            C20395c2.this.f100527X = c1072a;
            C20395c2.this.f100565s.mo98119A(c1072a, c20440k);
        }

        @Override // p745y2.InterfaceC20477q0.a
        /* JADX INFO: renamed from: C */
        public void mo96326C(boolean z10) {
            C20395c2.this.m96271B1();
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: a */
        public void mo557a(Exception exc) {
            C20395c2.this.f100565s.mo98123a(exc);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: b */
        public void mo78612b(String str) {
            C20395c2.this.f100565s.mo98124b(str);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: c */
        public void mo78613c(final C17587t0 c17587t0) {
            C20395c2.this.f100570u0 = c17587t0;
            C20395c2.this.f100553m.m90330j(25, new C18640v.a() { // from class: y2.l2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85701c(c17587t0);
                }
            });
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: d */
        public void mo78614d(String str, long j10, long j11) {
            C20395c2.this.f100565s.mo98125d(str, j10, j11);
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: e */
        public void mo558e(String str) {
            C20395c2.this.f100565s.mo98126e(str);
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: f */
        public void mo559f(String str, long j10, long j11) {
            C20395c2.this.f100565s.mo98127f(str, j10, j11);
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: g */
        public void mo560g(long j10) {
            C20395c2.this.f100565s.mo98128g(j10);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: h */
        public void mo78615h(Exception exc) {
            C20395c2.this.f100565s.mo98129h(exc);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: i */
        public void mo78616i(int i10, long j10) {
            C20395c2.this.f100565s.mo98130i(i10, j10);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: j */
        public void mo78617j(Object obj, long j10) {
            C20395c2.this.f100565s.mo98131j(obj, j10);
            if (C20395c2.this.f100528Y == obj) {
                C20395c2.this.f100553m.m90330j(26, new C18640v.a() { // from class: y2.m2
                    @Override // p631t2.C18640v.a
                    public final void invoke(Object obj2) {
                        ((InterfaceC17561g0.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: k */
        public void mo561k(Exception exc) {
            C20395c2.this.f100565s.mo98132k(exc);
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: l */
        public void mo562l(int i10, long j10, long j11) {
            C20395c2.this.f100565s.mo98133l(i10, j10, j11);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: m */
        public void mo78618m(long j10, int i10) {
            C20395c2.this.f100565s.mo98134m(j10, i10);
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: n */
        public void mo563n(InterfaceC0122z.a aVar) {
            C20395c2.this.f100565s.mo98135n(aVar);
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: o */
        public void mo564o(InterfaceC0122z.a aVar) {
            C20395c2.this.f100565s.mo98136o(aVar);
        }

        @Override // p004a3.InterfaceC0120y
        public void onAudioSessionIdChanged(final int i10) {
            C20395c2.this.f100511H.m90051h(new InterfaceC14884g() { // from class: y2.o2
                @Override // p416jg.InterfaceC14884g
                public final Object apply(Object obj) {
                    return Integer.valueOf(i10);
                }
            }, new InterfaceC14884g() { // from class: y2.f2
                @Override // p416jg.InterfaceC14884g
                public final Object apply(Object obj) {
                    return Integer.valueOf(i10);
                }
            });
        }

        @Override // p344g3.InterfaceC13825h
        public void onCues(final List<C18339a> list) {
            C20395c2.this.f100553m.m90330j(27, new C18640v.a() { // from class: y2.g2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).onCues(list);
                }
            });
        }

        @Override // p004a3.InterfaceC0120y
        public void onSkipSilenceEnabledChanged(final boolean z10) {
            if (C20395c2.this.f100552l0 == z10) {
                return;
            }
            C20395c2.this.f100552l0 = z10;
            C20395c2.this.f100553m.m90330j(23, new C18640v.a() { // from class: y2.n2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).onSkipSilenceEnabledChanged(z10);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C20395c2.this.m96308u1(surfaceTexture);
            C20395c2.this.m96296i1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C20395c2.this.m96309v1(null);
            C20395c2.this.m96296i1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C20395c2.this.m96296i1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // p745y2.C20445k4.b
        /* JADX INFO: renamed from: p */
        public void mo96327p(int i10) {
            final C17572m c17572mM96229N0 = C20395c2.m96229N0(C20395c2.this.f100506C);
            if (c17572mM96229N0.equals(C20395c2.this.f100568t0)) {
                return;
            }
            C20395c2.this.f100568t0 = c17572mM96229N0;
            C20395c2.this.f100553m.m90330j(29, new C18640v.a() { // from class: y2.h2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85699S(c17572mM96229N0);
                }
            });
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: q */
        public void mo565q(C20434j c20434j) {
            C20395c2.this.f100565s.mo98137q(c20434j);
            C20395c2.this.f100527X = null;
            C20395c2.this.f100546i0 = null;
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: r */
        public void mo78619r(C20434j c20434j) {
            C20395c2.this.f100565s.mo98138r(c20434j);
            C20395c2.this.f100526W = null;
            C20395c2.this.f100544h0 = null;
        }

        @Override // p745y2.C20404e.b
        /* JADX INFO: renamed from: s */
        public void mo96328s() {
            C20395c2.this.m96312y1(false, 3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            C20395c2.this.m96296i1(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (C20395c2.this.f100534c0) {
                C20395c2.this.m96309v1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (C20395c2.this.f100534c0) {
                C20395c2.this.m96309v1(null);
            }
            C20395c2.this.m96296i1(0, 0);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: t */
        public void mo78620t(C20434j c20434j) {
            C20395c2.this.f100544h0 = c20434j;
            C20395c2.this.f100565s.mo98139t(c20434j);
        }

        @Override // p428k3.InterfaceC15214l0
        /* JADX INFO: renamed from: u */
        public void mo78621u(C1072a c1072a, C20440k c20440k) {
            C20395c2.this.f100526W = c1072a;
            C20395c2.this.f100565s.mo98140u(c1072a, c20440k);
        }

        @Override // p449l3.C15630d.a
        /* JADX INFO: renamed from: v */
        public void mo80226v(Surface surface) {
            C20395c2.this.m96309v1(null);
        }

        @Override // p745y2.C20445k4.b
        /* JADX INFO: renamed from: w */
        public void mo96329w(final int i10, final boolean z10) {
            C20395c2.this.f100553m.m90330j(30, new C18640v.a() { // from class: y2.i2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).onDeviceVolumeChanged(i10, z10);
                }
            });
        }

        @Override // p004a3.InterfaceC0120y
        /* JADX INFO: renamed from: x */
        public void mo566x(C20434j c20434j) {
            C20395c2.this.f100546i0 = c20434j;
            C20395c2.this.f100565s.mo98142x(c20434j);
        }

        @Override // p344g3.InterfaceC13825h
        /* JADX INFO: renamed from: y */
        public void mo73325y(final C18341c c18341c) {
            C20395c2.this.f100554m0 = c18341c;
            C20395c2.this.f100553m.m90330j(27, new C18640v.a() { // from class: y2.e2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85704y(c18341c);
                }
            });
        }

        @Override // p296e3.InterfaceC13262b
        /* JADX INFO: renamed from: z */
        public void mo71395z(final C17593z c17593z) {
            C20395c2 c20395c2 = C20395c2.this;
            c20395c2.f100572v0 = c20395c2.f100572v0.m85910a().m85950N(c17593z).m85946J();
            C17592y c17592yM96276L0 = C20395c2.this.m96276L0();
            if (!c17592yM96276L0.equals(C20395c2.this.f100524U)) {
                C20395c2.this.f100524U = c17592yM96276L0;
                C20395c2.this.f100553m.m90328h(14, new C18640v.a() { // from class: y2.j2
                    @Override // p631t2.C18640v.a
                    public final void invoke(Object obj) {
                        ((InterfaceC17561g0.d) obj).mo85694I(C20395c2.this.f100524U);
                    }
                });
            }
            C20395c2.this.f100553m.m90328h(28, new C18640v.a() { // from class: y2.k2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85705z(c17593z);
                }
            });
            C20395c2.this.f100553m.m90326f();
        }
    }

    /* JADX INFO: renamed from: y2.c2$d */
    public static final class d implements InterfaceC15225v, InterfaceC15627a, C20503u3.b {

        /* JADX INFO: renamed from: a */
        public InterfaceC15225v f100582a;

        /* JADX INFO: renamed from: b */
        public InterfaceC15627a f100583b;

        /* JADX INFO: renamed from: c */
        public InterfaceC15225v f100584c;

        /* JADX INFO: renamed from: d */
        public InterfaceC15627a f100585d;

        public d() {
        }

        @Override // p449l3.InterfaceC15627a
        /* JADX INFO: renamed from: b */
        public void mo80218b(long j10, float[] fArr) {
            InterfaceC15627a interfaceC15627a = this.f100585d;
            if (interfaceC15627a != null) {
                interfaceC15627a.mo80218b(j10, fArr);
            }
            InterfaceC15627a interfaceC15627a2 = this.f100583b;
            if (interfaceC15627a2 != null) {
                interfaceC15627a2.mo80218b(j10, fArr);
            }
        }

        @Override // p449l3.InterfaceC15627a
        /* JADX INFO: renamed from: e */
        public void mo80219e() {
            InterfaceC15627a interfaceC15627a = this.f100585d;
            if (interfaceC15627a != null) {
                interfaceC15627a.mo80219e();
            }
            InterfaceC15627a interfaceC15627a2 = this.f100583b;
            if (interfaceC15627a2 != null) {
                interfaceC15627a2.mo80219e();
            }
        }

        @Override // p428k3.InterfaceC15225v
        /* JADX INFO: renamed from: g */
        public void mo78463g(long j10, long j11, C1072a c1072a, MediaFormat mediaFormat) {
            long j12;
            long j13;
            C1072a c1072a2;
            MediaFormat mediaFormat2;
            InterfaceC15225v interfaceC15225v = this.f100584c;
            if (interfaceC15225v != null) {
                interfaceC15225v.mo78463g(j10, j11, c1072a, mediaFormat);
                mediaFormat2 = mediaFormat;
                c1072a2 = c1072a;
                j13 = j11;
                j12 = j10;
            } else {
                j12 = j10;
                j13 = j11;
                c1072a2 = c1072a;
                mediaFormat2 = mediaFormat;
            }
            InterfaceC15225v interfaceC15225v2 = this.f100582a;
            if (interfaceC15225v2 != null) {
                interfaceC15225v2.mo78463g(j12, j13, c1072a2, mediaFormat2);
            }
        }

        @Override // p745y2.C20503u3.b
        /* JADX INFO: renamed from: p */
        public void mo641p(int i10, Object obj) {
            if (i10 == 7) {
                this.f100582a = (InterfaceC15225v) obj;
                return;
            }
            if (i10 == 8) {
                this.f100583b = (InterfaceC15627a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            C15630d c15630d = (C15630d) obj;
            if (c15630d == null) {
                this.f100584c = null;
                this.f100585d = null;
            } else {
                this.f100584c = c15630d.getVideoFrameMetadataListener();
                this.f100585d = c15630d.getCameraMotionListener();
            }
        }
    }

    /* JADX INFO: renamed from: y2.c2$e */
    public static final class e implements InterfaceC20408e3 {

        /* JADX INFO: renamed from: a */
        public final Object f100586a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13505c0 f100587b;

        /* JADX INFO: renamed from: c */
        public AbstractC17569k0 f100588c;

        public e(Object obj, C13560z c13560z) {
            this.f100586a = obj;
            this.f100587b = c13560z;
            this.f100588c = c13560z.m72616U();
        }

        @Override // p745y2.InterfaceC20408e3
        /* JADX INFO: renamed from: a */
        public Object mo96330a() {
            return this.f100586a;
        }

        @Override // p745y2.InterfaceC20408e3
        /* JADX INFO: renamed from: b */
        public AbstractC17569k0 mo96331b() {
            return this.f100588c;
        }

        /* JADX INFO: renamed from: c */
        public void m96332c(AbstractC17569k0 abstractC17569k0) {
            this.f100588c = abstractC17569k0;
        }
    }

    static {
        C17591x.m85906a("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public C20395c2(InterfaceC20477q0.b bVar, InterfaceC17561g0 interfaceC17561g0) {
        InterfaceC18614i interfaceC18614i;
        try {
            C18642w.m90342g("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + C18643w0.f94551e + "]");
            this.f100537e = bVar.f100876a.getApplicationContext();
            this.f100565s = bVar.f100884i.apply(bVar.f100877b);
            this.f100560p0 = bVar.f100886k;
            this.f100562q0 = bVar.f100887l;
            this.f100548j0 = bVar.f100888m;
            this.f100538e0 = bVar.f100894s;
            this.f100540f0 = bVar.f100895t;
            this.f100552l0 = bVar.f100892q;
            this.f100509F = bVar.f100867C;
            c cVar = new c();
            this.f100579z = cVar;
            this.f100504A = new d();
            Handler handler = new Handler(bVar.f100885j);
            InterfaceC20385a4 interfaceC20385a4 = bVar.f100879d.get();
            InterfaceC20513w3[] interfaceC20513w3ArrMo94963a = interfaceC20385a4.mo94963a(handler, cVar, cVar, cVar, cVar);
            this.f100541g = interfaceC20513w3ArrMo94963a;
            C18598a.m90018g(interfaceC20513w3ArrMo94963a.length > 0);
            this.f100543h = new InterfaceC20513w3[interfaceC20513w3ArrMo94963a.length];
            int i10 = 0;
            while (true) {
                InterfaceC20513w3[] interfaceC20513w3Arr = this.f100543h;
                if (i10 >= interfaceC20513w3Arr.length) {
                    break;
                }
                InterfaceC20513w3 interfaceC20513w3 = this.f100541g[i10];
                c cVar2 = this.f100579z;
                InterfaceC20385a4 interfaceC20385a5 = interfaceC20385a4;
                interfaceC20513w3Arr[i10] = interfaceC20385a5.mo96201b(interfaceC20513w3, handler, cVar2, cVar2, cVar2, cVar2);
                i10++;
                interfaceC20385a4 = interfaceC20385a5;
            }
            AbstractC14121e0 abstractC14121e0 = bVar.f100881f.get();
            this.f100545i = abstractC14121e0;
            this.f100563r = bVar.f100880e.get();
            InterfaceC14466d interfaceC14466d = bVar.f100883h.get();
            this.f100569u = interfaceC14466d;
            this.f100561q = bVar.f100896u;
            this.f100519P = bVar.f100897v;
            this.f100571v = bVar.f100899x;
            this.f100573w = bVar.f100900y;
            this.f100575x = bVar.f100901z;
            this.f100518O = bVar.f100898w;
            this.f100522S = bVar.f100868D;
            Looper looper = bVar.f100885j;
            this.f100567t = looper;
            InterfaceC18614i interfaceC18614i2 = bVar.f100877b;
            this.f100577y = interfaceC18614i2;
            InterfaceC17561g0 interfaceC17561g1 = interfaceC17561g0 == null ? this : interfaceC17561g0;
            this.f100539f = interfaceC17561g1;
            this.f100553m = new C18640v<>(looper, interfaceC18614i2, new C18640v.b() { // from class: y2.i1
                @Override // p631t2.C18640v.b
                /* JADX INFO: renamed from: a */
                public final void mo90332a(Object obj, C17578p c17578p) {
                    ((InterfaceC17561g0.d) obj).mo85695L(this.f100682a.f100539f, new InterfaceC17561g0.c(c17578p));
                }
            });
            this.f100555n = new CopyOnWriteArraySet<>();
            this.f100559p = new ArrayList();
            this.f100520Q = new InterfaceC13503b1.a(0);
            this.f100521R = InterfaceC20477q0.c.f100902b;
            InterfaceC20513w3[] interfaceC20513w3Arr2 = this.f100541g;
            C14123f0 c14123f0 = new C14123f0(new C20523y3[interfaceC20513w3Arr2.length], new InterfaceC14142y[interfaceC20513w3Arr2.length], C17577o0.f89686b, null);
            this.f100531b = c14123f0;
            this.f100557o = new AbstractC17569k0.b();
            InterfaceC17561g0.b bVarM85690e = new InterfaceC17561g0.b.a().m85688c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).m85689d(29, abstractC14121e0.mo74372g()).m85689d(23, bVar.f100893r).m85689d(25, bVar.f100893r).m85689d(33, bVar.f100893r).m85689d(26, bVar.f100893r).m85689d(34, bVar.f100893r).m85690e();
            this.f100533c = bVarM85690e;
            this.f100523T = new InterfaceC17561g0.b.a().m85687b(bVarM85690e).m85686a(4).m85686a(10).m85690e();
            this.f100547j = interfaceC18614i2.mo90080d(looper, null);
            C20497t2.f fVar = new C20497t2.f() { // from class: y2.j1
                @Override // p745y2.C20497t2.f
                /* JADX INFO: renamed from: a */
                public final void mo96453a(C20497t2.e eVar) {
                    C20395c2 c20395c2 = this.f100701a;
                    c20395c2.f100547j.mo90197g(new Runnable() { // from class: y2.q1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c20395c2.m96292d1(eVar);
                        }
                    });
                }
            };
            this.f100549k = fVar;
            this.f100574w0 = C20492s3.m96613k(c14123f0);
            this.f100565s.mo98122T(interfaceC17561g1, looper);
            C20942a4 c20942a4 = new C20942a4(bVar.f100873I);
            C20497t2 c20497t2 = new C20497t2(this.f100537e, this.f100541g, this.f100543h, abstractC14121e0, c14123f0, bVar.f100882g.get(), interfaceC14466d, this.f100512I, this.f100513J, this.f100565s, this.f100519P, bVar.f100865A, bVar.f100866B, this.f100522S, bVar.f100874J, looper, interfaceC18614i2, fVar, c20942a4, bVar.f100870F, this.f100521R, this.f100504A);
            this.f100551l = c20497t2;
            Looper looperM96690N = c20497t2.m96690N();
            this.f100550k0 = 1.0f;
            this.f100512I = 0;
            C17592y c17592y = C17592y.f89873I;
            this.f100524U = c17592y;
            this.f100525V = c17592y;
            this.f100572v0 = c17592y;
            this.f100576x0 = -1;
            this.f100554m0 = C18341c.f93651d;
            this.f100556n0 = true;
            mo85666C(this.f100565s);
            interfaceC14466d.mo75705e(new Handler(looper), this.f100565s);
            m96274J0(this.f100579z);
            long j10 = bVar.f100878c;
            if (j10 > 0) {
                c20497t2.m96669G(j10);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                b.m96315b(this.f100537e, this, bVar.f100869E, c20942a4);
            }
            C18608f<Integer> c18608f = new C18608f<>(0, looperM96690N, looper, interfaceC18614i2, new C18608f.a() { // from class: y2.k1
                @Override // p631t2.C18608f.a
                /* JADX INFO: renamed from: a */
                public final void mo90053a(Object obj, Object obj2) {
                    this.f100713a.m96298k1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            this.f100511H = c18608f;
            c18608f.m90048e(new Runnable() { // from class: y2.l1
                @Override // java.lang.Runnable
                public final void run() {
                    C20395c2 c20395c2 = this.f100756a;
                    c20395c2.f100511H.m90050g(Integer.valueOf(C18643w0.m90364H(c20395c2.f100537e)));
                }
            });
            C20404e c20404e = new C20404e(bVar.f100876a, looperM96690N, bVar.f100885j, this.f100579z, interfaceC18614i2);
            InterfaceC18614i interfaceC18614i3 = interfaceC18614i2;
            this.f100505B = c20404e;
            c20404e.m96392d(bVar.f100891p);
            if (bVar.f100872H) {
                InterfaceC20457m4 interfaceC20457m4 = bVar.f100875K;
                this.f100510G = interfaceC20457m4;
                interfaceC20457m4.mo96502a(new InterfaceC20457m4.a() { // from class: y2.m1
                    @Override // p745y2.InterfaceC20457m4.a
                    /* JADX INFO: renamed from: a */
                    public final void mo96501a(boolean z10) {
                        this.f100787a.m96299l1(z10);
                    }
                }, this.f100537e, looper, looperM96690N, interfaceC18614i3);
                interfaceC18614i3 = interfaceC18614i3;
            } else {
                this.f100510G = null;
            }
            if (bVar.f100893r) {
                InterfaceC18614i interfaceC18614i4 = interfaceC18614i3;
                C20445k4 c20445k4 = new C20445k4(bVar.f100876a, this.f100579z, this.f100548j0.m85630b(), looperM96690N, looper, interfaceC18614i4);
                interfaceC18614i = interfaceC18614i4;
                this.f100506C = c20445k4;
            } else {
                interfaceC18614i = interfaceC18614i3;
                this.f100506C = null;
            }
            C20475p4 c20475p4 = new C20475p4(bVar.f100876a, r10, interfaceC18614i);
            this.f100507D = c20475p4;
            c20475p4.m96547c(bVar.f100890o != 0);
            C20493s4 c20493s4 = new C20493s4(bVar.f100876a, looperM96690N, interfaceC18614i);
            this.f100508E = c20493s4;
            c20493s4.m96630c(bVar.f100890o == 2);
            this.f100568t0 = C17572m.f89561e;
            this.f100570u0 = C17587t0.f89713e;
            this.f100542g0 = C18617j0.f94461c;
            c20497t2.m96767u1(this.f100518O);
            c20497t2.m96737g1(this.f100548j0, bVar.f100889n);
            m96304q1(1, 3, this.f100548j0);
            m96304q1(2, 4, Integer.valueOf(this.f100538e0));
            m96304q1(2, 5, Integer.valueOf(this.f100540f0));
            m96304q1(1, 9, Boolean.valueOf(this.f100552l0));
            m96304q1(6, 8, this.f100504A);
            m96305r1(16, Integer.valueOf(this.f100560p0));
        } finally {
            this.f100535d.m90184f();
        }
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m96223I(C20492s3 c20492s3, InterfaceC17561g0.d dVar) {
        dVar.onLoadingChanged(c20492s3.f100954g);
        dVar.onIsLoadingChanged(c20492s3.f100954g);
    }

    /* JADX INFO: renamed from: N0 */
    public static C17572m m96229N0(C20445k4 c20445k4) {
        return new C17572m.b(0).m85778g(c20445k4 != null ? c20445k4.m96466l() : 0).m85777f(c20445k4 != null ? c20445k4.m96465k() : 0).m85776e();
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ void m96242a0(int i10, InterfaceC17561g0.e eVar, InterfaceC17561g0.e eVar2, InterfaceC17561g0.d dVar) {
        dVar.onPositionDiscontinuity(i10);
        dVar.mo85698R(eVar, eVar2, i10);
    }

    /* JADX INFO: renamed from: c1 */
    public static long m96245c1(C20492s3 c20492s3) {
        AbstractC17569k0.c cVar = new AbstractC17569k0.c();
        AbstractC17569k0.b bVar = new AbstractC17569k0.b();
        c20492s3.f100948a.mo72528h(c20492s3.f100949b.f75577a, bVar);
        return c20492s3.f100950c == -9223372036854775807L ? c20492s3.f100948a.m85735n(bVar.f89516c, cVar).m85760c() : bVar.m85751n() + c20492s3.f100950c;
    }

    /* JADX INFO: renamed from: f1 */
    public static C20492s3 m96249f1(C20492s3 c20492s3, int i10) {
        C20492s3 c20492s3M96622h = c20492s3.m96622h(i10);
        return (i10 == 1 || i10 == 4) ? c20492s3M96622h.m96616b(false) : c20492s3M96622h;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: A */
    public void mo85664A(int i10, int i11) {
        m96272C1();
        C18598a.m90012a(i10 >= 0 && i11 >= i10);
        int size = this.f100559p.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        C20492s3 c20492s3M96301n1 = m96301n1(this.f100574w0, i10, iMin);
        m96313z1(c20492s3M96301n1, 0, !c20492s3M96301n1.f100949b.f75577a.equals(this.f100574w0.f100949b.f75577a), 4, m96285V0(c20492s3M96301n1), -1, false);
    }

    /* JADX INFO: renamed from: A1 */
    public final void m96270A1(boolean z10) {
        C17563h0 c17563h0 = this.f100562q0;
        if (c17563h0 != null) {
            if (z10 && !this.f100564r0) {
                c17563h0.m85707a(this.f100560p0);
                this.f100564r0 = true;
            } else {
                if (z10 || !this.f100564r0) {
                    return;
                }
                c17563h0.m85708b(this.f100560p0);
                this.f100564r0 = false;
            }
        }
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: B */
    public C17577o0 mo85665B() {
        m96272C1();
        return this.f100574w0.f100956i.f77972d;
    }

    /* JADX INFO: renamed from: B1 */
    public final void m96271B1() {
        int playbackState = getPlaybackState();
        boolean z10 = false;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                boolean zM96293e1 = m96293e1();
                C20475p4 c20475p4 = this.f100507D;
                if (mo85677n() && !zM96293e1) {
                    z10 = true;
                }
                c20475p4.m96548d(z10);
                this.f100508E.m96631d(mo85677n());
                return;
            }
            if (playbackState != 4) {
                C11759a0.m64510a();
                return;
            }
        }
        this.f100507D.m96548d(false);
        this.f100508E.m96631d(false);
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: C */
    public void mo85666C(InterfaceC17561g0.d dVar) {
        this.f100553m.m90323c((InterfaceC17561g0.d) C18598a.m90016e(dVar));
    }

    /* JADX INFO: renamed from: C1 */
    public final void m96272C1() {
        this.f100535d.m90180b();
        if (Thread.currentThread() != m96282S0().getThread()) {
            String strM90358E = C18643w0.m90358E("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), m96282S0().getThread().getName());
            if (this.f100556n0) {
                C18248r0.m88772a(strM90358E);
            } else {
                C18642w.m90345j("ExoPlayerImpl", strM90358E, this.f100558o0 ? null : new IllegalStateException());
                this.f100558o0 = true;
            }
        }
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: D */
    public void mo85667D(final C17550b c17550b, boolean z10) {
        m96272C1();
        if (this.f100566s0) {
            return;
        }
        if (!Objects.equals(this.f100548j0, c17550b)) {
            this.f100548j0 = c17550b;
            m96304q1(1, 3, c17550b);
            C20445k4 c20445k4 = this.f100506C;
            if (c20445k4 != null) {
                c20445k4.m96469o(c17550b.m85630b());
            }
            this.f100553m.m90328h(20, new C18640v.a() { // from class: y2.t1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85696N(c17550b);
                }
            });
        }
        this.f100551l.m96737g1(this.f100548j0, z10);
        this.f100553m.m90326f();
    }

    /* JADX INFO: renamed from: I0 */
    public void m96273I0(InterfaceC20943b interfaceC20943b) {
        this.f100565s.mo98141w((InterfaceC20943b) C18598a.m90016e(interfaceC20943b));
    }

    /* JADX INFO: renamed from: J0 */
    public void m96274J0(InterfaceC20477q0.a aVar) {
        this.f100555n.add(aVar);
    }

    /* JADX INFO: renamed from: K0 */
    public final List<C20486r3.c> m96275K0(int i10, List<InterfaceC13505c0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            C20486r3.c cVar = new C20486r3.c(list.get(i11), this.f100561q);
            arrayList.add(cVar);
            this.f100559p.add(i11 + i10, new e(cVar.f100935b, cVar.f100934a));
        }
        this.f100520Q = this.f100520Q.mo72272g(i10, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: renamed from: L0 */
    public final C17592y m96276L0() {
        AbstractC17569k0 abstractC17569k0Mo85676m = mo85676m();
        if (abstractC17569k0Mo85676m.m85736q()) {
            return this.f100572v0;
        }
        return this.f100572v0.m85910a().m85948L(abstractC17569k0Mo85676m.m85735n(mo85681t(), this.f89447a).f89539c.f89739e).m85946J();
    }

    /* JADX INFO: renamed from: M0 */
    public final int m96277M0(boolean z10) {
        if (this.f100517N) {
            return 4;
        }
        InterfaceC20457m4 interfaceC20457m4 = this.f100510G;
        if (interfaceC20457m4 == null || interfaceC20457m4.mo96503b()) {
            return (this.f100574w0.f100961n != 1 || z10) ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: O0 */
    public final AbstractC17569k0 m96278O0() {
        return new C20508v3(this.f100559p, this.f100520Q);
    }

    /* JADX INFO: renamed from: P0 */
    public final List<InterfaceC13505c0> m96279P0(List<C17590w> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f100563r.mo72290f(list.get(i10)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Q0 */
    public final C20503u3 m96280Q0(C20503u3.b bVar) {
        int iM96286W0 = m96286W0(this.f100574w0);
        C20497t2 c20497t2 = this.f100551l;
        AbstractC17569k0 abstractC17569k0 = this.f100574w0.f100948a;
        if (iM96286W0 == -1) {
            iM96286W0 = 0;
        }
        return new C20503u3(c20497t2, bVar, abstractC17569k0, iM96286W0, this.f100577y, c20497t2.m96690N());
    }

    /* JADX INFO: renamed from: R0 */
    public final Pair<Boolean, Integer> m96281R0(C20492s3 c20492s3, C20492s3 c20492s4, boolean z10, int i10, boolean z11, boolean z12) {
        AbstractC17569k0 abstractC17569k0 = c20492s4.f100948a;
        AbstractC17569k0 abstractC17569k1 = c20492s3.f100948a;
        if (abstractC17569k1.m85736q() && abstractC17569k0.m85736q()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (abstractC17569k1.m85736q() != abstractC17569k0.m85736q()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (abstractC17569k0.m85735n(abstractC17569k0.mo72528h(c20492s4.f100949b.f75577a, this.f100557o).f89516c, this.f89447a).f89537a.equals(abstractC17569k1.m85735n(abstractC17569k1.mo72528h(c20492s3.f100949b.f75577a, this.f100557o).f89516c, this.f89447a).f89537a)) {
            if (z10 && i10 == 0 && c20492s4.f100949b.f75580d < c20492s3.f100949b.f75580d) {
                return new Pair<>(Boolean.TRUE, 0);
            }
            return (z10 && i10 == 1 && z12) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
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

    /* JADX INFO: renamed from: S0 */
    public Looper m96282S0() {
        return this.f100567t;
    }

    /* JADX INFO: renamed from: T0 */
    public InterfaceC18614i m96283T0() {
        return this.f100577y;
    }

    /* JADX INFO: renamed from: U0 */
    public final long m96284U0(C20492s3 c20492s3) {
        if (!c20492s3.f100949b.m72295b()) {
            return C18643w0.m90425h1(m96285V0(c20492s3));
        }
        c20492s3.f100948a.mo72528h(c20492s3.f100949b.f75577a, this.f100557o);
        return c20492s3.f100950c == -9223372036854775807L ? c20492s3.f100948a.m85735n(m96286W0(c20492s3), this.f89447a).m85759b() : this.f100557o.m85750m() + C18643w0.m90425h1(c20492s3.f100950c);
    }

    /* JADX INFO: renamed from: V0 */
    public final long m96285V0(C20492s3 c20492s3) {
        if (c20492s3.f100948a.m85736q()) {
            return C18643w0.m90371K0(this.f100580z0);
        }
        long jM96625m = c20492s3.f100963p ? c20492s3.m96625m() : c20492s3.f100966s;
        return c20492s3.f100949b.m72295b() ? jM96625m : m96300m1(c20492s3.f100948a, c20492s3.f100949b, jM96625m);
    }

    /* JADX INFO: renamed from: W0 */
    public final int m96286W0(C20492s3 c20492s3) {
        return c20492s3.f100948a.m85736q() ? this.f100576x0 : c20492s3.f100948a.mo72528h(c20492s3.f100949b.f75577a, this.f100557o).f89516c;
    }

    /* JADX INFO: renamed from: X0 */
    public final Pair<Object, Long> m96287X0(AbstractC17569k0 abstractC17569k0, AbstractC17569k0 abstractC17569k1, int i10, long j10) {
        if (abstractC17569k0.m85736q() || abstractC17569k1.m85736q()) {
            boolean z10 = !abstractC17569k0.m85736q() && abstractC17569k1.m85736q();
            return m96295h1(abstractC17569k1, z10 ? -1 : i10, z10 ? -9223372036854775807L : j10);
        }
        Pair<Object, Long> pairM85733j = abstractC17569k0.m85733j(this.f89447a, this.f100557o, i10, C18643w0.m90371K0(j10));
        Object obj = ((Pair) C18643w0.m90423h(pairM85733j)).first;
        if (abstractC17569k1.mo72297b(obj) != -1) {
            return pairM85733j;
        }
        int iM96639W0 = C20497t2.m96639W0(this.f89447a, this.f100557o, this.f100512I, this.f100513J, obj, abstractC17569k0, abstractC17569k1);
        return iM96639W0 != -1 ? m96295h1(abstractC17569k1, iM96639W0, abstractC17569k1.m85735n(iM96639W0, this.f89447a).m85759b()) : m96295h1(abstractC17569k1, -1, -9223372036854775807L);
    }

    /* JADX INFO: renamed from: Y0 */
    public Looper m96288Y0() {
        return this.f100551l.m96690N();
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C20471p0 mo85671d() {
        m96272C1();
        return this.f100574w0.f100953f;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: a */
    public void mo85668a() {
        m96272C1();
        C20492s3 c20492s3 = this.f100574w0;
        if (c20492s3.f100952e != 1) {
            return;
        }
        C20492s3 c20492s3M96620f = c20492s3.m96620f(null);
        C20492s3 c20492s3M96249f1 = m96249f1(c20492s3M96620f, c20492s3M96620f.f100948a.m85736q() ? 4 : 2);
        this.f100514K++;
        this.f100551l.m96667F0();
        m96313z1(c20492s3M96249f1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: a1 */
    public final InterfaceC17561g0.e m96290a1(long j10) {
        Object obj;
        int iMo72297b;
        C17590w c17590w;
        Object obj2;
        int iMo85681t = mo85681t();
        if (this.f100574w0.f100948a.m85736q()) {
            obj = null;
            iMo72297b = -1;
            c17590w = null;
            obj2 = null;
        } else {
            C20492s3 c20492s3 = this.f100574w0;
            Object obj3 = c20492s3.f100949b.f75577a;
            c20492s3.f100948a.mo72528h(obj3, this.f100557o);
            iMo72297b = this.f100574w0.f100948a.mo72297b(obj3);
            obj2 = obj3;
            obj = this.f100574w0.f100948a.m85735n(iMo85681t, this.f89447a).f89537a;
            c17590w = this.f89447a.f89539c;
        }
        int i10 = iMo72297b;
        long jM90425h1 = C18643w0.m90425h1(j10);
        long jM90425h2 = this.f100574w0.f100949b.m72295b() ? C18643w0.m90425h1(m96245c1(this.f100574w0)) : jM90425h1;
        InterfaceC13505c0.b bVar = this.f100574w0.f100949b;
        return new InterfaceC17561g0.e(obj, iMo85681t, c17590w, obj2, i10, jM90425h1, jM90425h2, bVar.f75578b, bVar.f75579c);
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: b */
    public boolean mo85669b() {
        m96272C1();
        return this.f100574w0.f100949b.m72295b();
    }

    /* JADX INFO: renamed from: b1 */
    public final InterfaceC17561g0.e m96291b1(int i10, C20492s3 c20492s3, int i11) {
        int i12;
        Object obj;
        C17590w c17590w;
        Object obj2;
        int i13;
        long jM96245c1;
        long jM96245c2;
        AbstractC17569k0.b bVar = new AbstractC17569k0.b();
        if (c20492s3.f100948a.m85736q()) {
            i12 = i11;
            obj = null;
            c17590w = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = c20492s3.f100949b.f75577a;
            c20492s3.f100948a.mo72528h(obj3, bVar);
            int i14 = bVar.f89516c;
            int iMo72297b = c20492s3.f100948a.mo72297b(obj3);
            Object obj4 = c20492s3.f100948a.m85735n(i14, this.f89447a).f89537a;
            c17590w = this.f89447a.f89539c;
            obj2 = obj3;
            i13 = iMo72297b;
            obj = obj4;
            i12 = i14;
        }
        InterfaceC13505c0.b bVar2 = c20492s3.f100949b;
        if (i10 == 0) {
            boolean zM72295b = bVar2.m72295b();
            InterfaceC13505c0.b bVar3 = c20492s3.f100949b;
            if (zM72295b) {
                jM96245c1 = bVar.m85739b(bVar3.f75578b, bVar3.f75579c);
                jM96245c2 = m96245c1(c20492s3);
            } else {
                jM96245c1 = bVar3.f75581e != -1 ? m96245c1(this.f100574w0) : bVar.f89518e + bVar.f89517d;
                jM96245c2 = jM96245c1;
            }
        } else if (bVar2.m72295b()) {
            jM96245c1 = c20492s3.f100966s;
            jM96245c2 = m96245c1(c20492s3);
        } else {
            jM96245c1 = bVar.f89518e + c20492s3.f100966s;
            jM96245c2 = jM96245c1;
        }
        long jM90425h1 = C18643w0.m90425h1(jM96245c1);
        long jM90425h2 = C18643w0.m90425h1(jM96245c2);
        InterfaceC13505c0.b bVar4 = c20492s3.f100949b;
        return new InterfaceC17561g0.e(obj, i12, c17590w, obj2, i13, jM90425h1, jM90425h2, bVar4.f75578b, bVar4.f75579c);
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: c */
    public long mo85670c() {
        m96272C1();
        return C18643w0.m90425h1(this.f100574w0.f100965r);
    }

    /* JADX INFO: renamed from: d1 */
    public final void m96292d1(C20497t2.e eVar) {
        boolean z10;
        long jM96300m1;
        int i10 = this.f100514K - eVar.f101053c;
        this.f100514K = i10;
        boolean z11 = true;
        if (eVar.f101054d) {
            this.f100515L = eVar.f101055e;
            this.f100516M = true;
        }
        if (i10 == 0) {
            AbstractC17569k0 abstractC17569k0 = eVar.f101052b.f100948a;
            if (!this.f100574w0.f100948a.m85736q() && abstractC17569k0.m85736q()) {
                this.f100576x0 = -1;
                this.f100580z0 = 0L;
                this.f100578y0 = 0;
            }
            if (!abstractC17569k0.m85736q()) {
                List<AbstractC17569k0> listM96817F = ((C20508v3) abstractC17569k0).m96817F();
                C18598a.m90018g(listM96817F.size() == this.f100559p.size());
                for (int i11 = 0; i11 < listM96817F.size(); i11++) {
                    this.f100559p.get(i11).m96332c(listM96817F.get(i11));
                }
            }
            long j10 = -9223372036854775807L;
            if (this.f100516M) {
                if (eVar.f101052b.f100949b.equals(this.f100574w0.f100949b) && eVar.f101052b.f100951d == this.f100574w0.f100966s) {
                    z11 = false;
                }
                if (z11) {
                    if (abstractC17569k0.m85736q() || eVar.f101052b.f100949b.m72295b()) {
                        jM96300m1 = eVar.f101052b.f100951d;
                    } else {
                        C20492s3 c20492s3 = eVar.f101052b;
                        jM96300m1 = m96300m1(abstractC17569k0, c20492s3.f100949b, c20492s3.f100951d);
                    }
                    j10 = jM96300m1;
                }
                z10 = z11;
            } else {
                z10 = false;
            }
            this.f100516M = false;
            m96313z1(eVar.f101052b, 1, z10, this.f100515L, j10, -1, false);
        }
    }

    /* JADX INFO: renamed from: e1 */
    public boolean m96293e1() {
        m96272C1();
        return this.f100574w0.f100963p;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: f */
    public void mo85672f(float f10) {
        m96272C1();
        final float fM90434m = C18643w0.m90434m(f10, LlmConfig.TEMPERATURE_MIN, 1.0f);
        if (this.f100550k0 == fM90434m) {
            return;
        }
        this.f100550k0 = fM90434m;
        this.f100551l.m96662D1(fM90434m);
        this.f100553m.m90330j(22, new C18640v.a() { // from class: y2.o1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC17561g0.d) obj).onVolumeChanged(fM90434m);
            }
        });
    }

    /* JADX INFO: renamed from: g1 */
    public final C20492s3 m96294g1(C20492s3 c20492s3, AbstractC17569k0 abstractC17569k0, Pair<Object, Long> pair) {
        C18598a.m90012a(abstractC17569k0.m85736q() || pair != null);
        AbstractC17569k0 abstractC17569k1 = c20492s3.f100948a;
        long jM96284U0 = m96284U0(c20492s3);
        C20492s3 c20492s3M96624j = c20492s3.m96624j(abstractC17569k0);
        if (abstractC17569k0.m85736q()) {
            InterfaceC13505c0.b bVarM96614l = C20492s3.m96614l();
            long jM90371K0 = C18643w0.m90371K0(this.f100580z0);
            C20492s3 c20492s3M96617c = c20492s3M96624j.m96618d(bVarM96614l, jM90371K0, jM90371K0, jM90371K0, 0L, C13527j1.f75718d, this.f100531b, AbstractC15407z.m79719C()).m96617c(bVarM96614l);
            c20492s3M96617c.f100964q = c20492s3M96617c.f100966s;
            return c20492s3M96617c;
        }
        Object obj = c20492s3M96624j.f100949b.f75577a;
        boolean zEquals = obj.equals(((Pair) C18643w0.m90423h(pair)).first);
        InterfaceC13505c0.b bVar = !zEquals ? new InterfaceC13505c0.b(pair.first) : c20492s3M96624j.f100949b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM90371K1 = C18643w0.m90371K0(jM96284U0);
        if (!abstractC17569k1.m85736q()) {
            jM90371K1 -= abstractC17569k1.mo72528h(obj, this.f100557o).m85751n();
        }
        if (!zEquals || jLongValue < jM90371K1) {
            InterfaceC13505c0.b bVar2 = bVar;
            C18598a.m90018g(!bVar2.m72295b());
            C20492s3 c20492s3M96617c2 = c20492s3M96624j.m96618d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? C13527j1.f75718d : c20492s3M96624j.f100955h, !zEquals ? this.f100531b : c20492s3M96624j.f100956i, !zEquals ? AbstractC15407z.m79719C() : c20492s3M96624j.f100957j).m96617c(bVar2);
            c20492s3M96617c2.f100964q = jLongValue;
            return c20492s3M96617c2;
        }
        if (jLongValue != jM90371K1) {
            InterfaceC13505c0.b bVar3 = bVar;
            C18598a.m90018g(!bVar3.m72295b());
            long jMax = Math.max(0L, c20492s3M96624j.f100965r - (jLongValue - jM90371K1));
            long j10 = c20492s3M96624j.f100964q;
            if (c20492s3M96624j.f100958k.equals(c20492s3M96624j.f100949b)) {
                j10 = jLongValue + jMax;
            }
            C20492s3 c20492s3M96618d = c20492s3M96624j.m96618d(bVar3, jLongValue, jLongValue, jLongValue, jMax, c20492s3M96624j.f100955h, c20492s3M96624j.f100956i, c20492s3M96624j.f100957j);
            c20492s3M96618d.f100964q = j10;
            return c20492s3M96618d;
        }
        int iMo72297b = abstractC17569k0.mo72297b(c20492s3M96624j.f100958k.f75577a);
        if (iMo72297b != -1 && abstractC17569k0.m85732f(iMo72297b, this.f100557o).f89516c == abstractC17569k0.mo72528h(bVar.f75577a, this.f100557o).f89516c) {
            return c20492s3M96624j;
        }
        abstractC17569k0.mo72528h(bVar.f75577a, this.f100557o);
        boolean zM72295b = bVar.m72295b();
        AbstractC17569k0.b bVar4 = this.f100557o;
        long jM85739b = zM72295b ? bVar4.m85739b(bVar.f75578b, bVar.f75579c) : bVar4.f89517d;
        InterfaceC13505c0.b bVar5 = bVar;
        C20492s3 c20492s3M96617c3 = c20492s3M96624j.m96618d(bVar5, c20492s3M96624j.f100966s, c20492s3M96624j.f100966s, c20492s3M96624j.f100951d, jM85739b - c20492s3M96624j.f100966s, c20492s3M96624j.f100955h, c20492s3M96624j.f100956i, c20492s3M96624j.f100957j).m96617c(bVar5);
        c20492s3M96617c3.f100964q = jM85739b;
        return c20492s3M96617c3;
    }

    @Override // p567q2.InterfaceC17561g0
    public long getCurrentPosition() {
        m96272C1();
        return C18643w0.m90425h1(m96285V0(this.f100574w0));
    }

    @Override // p567q2.InterfaceC17561g0
    public long getDuration() {
        m96272C1();
        if (!mo85669b()) {
            return m85655e();
        }
        C20492s3 c20492s3 = this.f100574w0;
        InterfaceC13505c0.b bVar = c20492s3.f100949b;
        c20492s3.f100948a.mo72528h(bVar.f75577a, this.f100557o);
        return C18643w0.m90425h1(this.f100557o.m85739b(bVar.f75578b, bVar.f75579c));
    }

    @Override // p567q2.InterfaceC17561g0
    public int getPlaybackState() {
        m96272C1();
        return this.f100574w0.f100952e;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: h */
    public void mo85673h(boolean z10) {
        m96272C1();
        m96312y1(z10, 1);
    }

    /* JADX INFO: renamed from: h1 */
    public final Pair<Object, Long> m96295h1(AbstractC17569k0 abstractC17569k0, int i10, long j10) {
        if (abstractC17569k0.m85736q()) {
            this.f100576x0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f100580z0 = j10;
            this.f100578y0 = 0;
            return null;
        }
        if (i10 == -1 || i10 >= abstractC17569k0.mo72302p()) {
            i10 = abstractC17569k0.mo72525a(this.f100513J);
            j10 = abstractC17569k0.m85735n(i10, this.f89447a).m85759b();
        }
        return abstractC17569k0.m85733j(this.f89447a, this.f100557o, i10, C18643w0.m90371K0(j10));
    }

    /* JADX INFO: renamed from: i1 */
    public final void m96296i1(final int i10, final int i11) {
        if (i10 == this.f100542g0.m90172b() && i11 == this.f100542g0.m90171a()) {
            return;
        }
        this.f100542g0 = new C18617j0(i10, i11);
        this.f100553m.m90330j(24, new C18640v.a() { // from class: y2.p1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC17561g0.d) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
        m96304q1(2, 14, new C18617j0(i10, i11));
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: j */
    public int mo85674j() {
        m96272C1();
        if (mo85669b()) {
            return this.f100574w0.f100949b.f75578b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m96297j1() {
        C20492s3 c20492s3 = this.f100574w0;
        m96312y1(c20492s3.f100959l, c20492s3.f100960m);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m96298k1(int i10, final int i11) {
        m96272C1();
        m96304q1(1, 10, Integer.valueOf(i11));
        m96304q1(2, 10, Integer.valueOf(i11));
        this.f100553m.m90330j(21, new C18640v.a() { // from class: y2.s1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC17561g0.d) obj).onAudioSessionIdChanged(i11);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: l */
    public int mo85675l() {
        m96272C1();
        return this.f100574w0.f100961n;
    }

    /* JADX INFO: renamed from: l1 */
    public final void m96299l1(boolean z10) {
        if (this.f100566s0) {
            return;
        }
        if (!z10) {
            m96297j1();
        } else if (this.f100574w0.f100961n == 3) {
            m96297j1();
        }
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: m */
    public AbstractC17569k0 mo85676m() {
        m96272C1();
        return this.f100574w0.f100948a;
    }

    /* JADX INFO: renamed from: m1 */
    public final long m96300m1(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, long j10) {
        abstractC17569k0.mo72528h(bVar.f75577a, this.f100557o);
        return j10 + this.f100557o.m85751n();
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: n */
    public boolean mo85677n() {
        m96272C1();
        return this.f100574w0.f100959l;
    }

    /* JADX INFO: renamed from: n1 */
    public final C20492s3 m96301n1(C20492s3 c20492s3, int i10, int i11) {
        int iM96286W0 = m96286W0(c20492s3);
        long jM96284U0 = m96284U0(c20492s3);
        AbstractC17569k0 abstractC17569k0 = c20492s3.f100948a;
        int size = this.f100559p.size();
        this.f100514K++;
        m96302o1(i10, i11);
        AbstractC17569k0 abstractC17569k0M96278O0 = m96278O0();
        C20492s3 c20492s3M96294g1 = m96294g1(c20492s3, abstractC17569k0M96278O0, m96287X0(abstractC17569k0, abstractC17569k0M96278O0, iM96286W0, jM96284U0));
        int i12 = c20492s3M96294g1.f100952e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && iM96286W0 >= c20492s3M96294g1.f100948a.mo72302p()) {
            c20492s3M96294g1 = m96249f1(c20492s3M96294g1, 4);
        }
        this.f100551l.m96685L0(i10, i11, this.f100520Q);
        return c20492s3M96294g1;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: o */
    public int mo85678o() {
        m96272C1();
        if (this.f100574w0.f100948a.m85736q()) {
            return this.f100578y0;
        }
        C20492s3 c20492s3 = this.f100574w0;
        return c20492s3.f100948a.mo72297b(c20492s3.f100949b.f75577a);
    }

    /* JADX INFO: renamed from: o1 */
    public final void m96302o1(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f100559p.remove(i12);
        }
        this.f100520Q = this.f100520Q.mo72266a(i10, i11);
    }

    /* JADX INFO: renamed from: p1 */
    public final void m96303p1() {
        if (this.f100532b0 != null) {
            m96280Q0(this.f100504A).m96811m(10000).m96810l(null).m96809k();
            this.f100532b0.m80224c(this.f100579z);
            this.f100532b0 = null;
        }
        TextureView textureView = this.f100536d0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f100579z) {
                C18642w.m90344i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f100536d0.setSurfaceTextureListener(null);
            }
            this.f100536d0 = null;
        }
        SurfaceHolder surfaceHolder = this.f100530a0;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f100579z);
            this.f100530a0 = null;
        }
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: q */
    public int mo85679q() {
        m96272C1();
        if (mo85669b()) {
            return this.f100574w0.f100949b.f75579c;
        }
        return -1;
    }

    /* JADX INFO: renamed from: q1 */
    public final void m96304q1(int i10, int i11, Object obj) {
        for (InterfaceC20513w3 interfaceC20513w3 : this.f100541g) {
            if (i10 == -1 || interfaceC20513w3.mo96434f() == i10) {
                m96280Q0(interfaceC20513w3).m96811m(i11).m96810l(obj).m96809k();
            }
        }
        for (InterfaceC20513w3 interfaceC20513w4 : this.f100543h) {
            if (interfaceC20513w4 != null && (i10 == -1 || interfaceC20513w4.mo96434f() == i10)) {
                m96280Q0(interfaceC20513w4).m96811m(i11).m96810l(obj).m96809k();
            }
        }
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: r */
    public long mo85680r() {
        m96272C1();
        return m96284U0(this.f100574w0);
    }

    /* JADX INFO: renamed from: r1 */
    public final void m96305r1(int i10, Object obj) {
        m96304q1(-1, i10, obj);
    }

    @Override // p745y2.InterfaceC20477q0
    public void release() {
        C18642w.m90342g("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.8.0] [" + C18643w0.f94551e + "] [" + C17591x.m85907b() + "]");
        m96272C1();
        this.f100505B.m96392d(false);
        C20445k4 c20445k4 = this.f100506C;
        if (c20445k4 != null) {
            c20445k4.m96468n();
        }
        this.f100507D.m96548d(false);
        this.f100508E.m96631d(false);
        InterfaceC20457m4 interfaceC20457m4 = this.f100510G;
        if (interfaceC20457m4 != null) {
            interfaceC20457m4.mo96504d();
        }
        if (!this.f100551l.m96673H0()) {
            this.f100553m.m90330j(10, new C18640v.a() { // from class: y2.h1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85691B(C20471p0.m96542f(new C20502u2(1), 1003));
                }
            });
        }
        this.f100553m.m90329i();
        this.f100547j.mo90195e(null);
        this.f100569u.mo75706g(this.f100565s);
        C20492s3 c20492s3 = this.f100574w0;
        if (c20492s3.f100963p) {
            this.f100574w0 = c20492s3.m96615a();
        }
        C20492s3 c20492s3M96249f1 = m96249f1(this.f100574w0, 1);
        this.f100574w0 = c20492s3M96249f1;
        C20492s3 c20492s3M96617c = c20492s3M96249f1.m96617c(c20492s3M96249f1.f100949b);
        this.f100574w0 = c20492s3M96617c;
        c20492s3M96617c.f100964q = c20492s3M96617c.f100966s;
        this.f100574w0.f100965r = 0L;
        this.f100565s.release();
        m96303p1();
        Surface surface = this.f100529Z;
        if (surface != null) {
            surface.release();
            this.f100529Z = null;
        }
        if (this.f100564r0) {
            ((C17563h0) C18598a.m90016e(this.f100562q0)).m85708b(this.f100560p0);
            this.f100564r0 = false;
        }
        this.f100554m0 = C18341c.f93651d;
        this.f100566s0 = true;
    }

    /* JADX INFO: renamed from: s1 */
    public void m96306s1(List<InterfaceC13505c0> list, boolean z10) {
        m96272C1();
        m96307t1(list, -1, -9223372036854775807L, z10);
    }

    @Override // p567q2.InterfaceC17561g0
    public void stop() {
        m96272C1();
        m96310w1(null);
        this.f100554m0 = new C18341c(AbstractC15407z.m79719C(), this.f100574w0.f100966s);
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: t */
    public int mo85681t() {
        m96272C1();
        int iM96286W0 = m96286W0(this.f100574w0);
        if (iM96286W0 == -1) {
            return 0;
        }
        return iM96286W0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX INFO: renamed from: t1 */
    public final void m96307t1(List<InterfaceC13505c0> list, int i10, long j10, boolean z10) {
        long j11;
        int i11;
        int i12;
        C20492s3 c20492s3M96249f1;
        boolean z11;
        int iMo72525a = i10;
        int iM96286W0 = m96286W0(this.f100574w0);
        long currentPosition = getCurrentPosition();
        this.f100514K++;
        if (!this.f100559p.isEmpty()) {
            m96302o1(0, this.f100559p.size());
        }
        List<C20486r3.c> listM96275K0 = m96275K0(0, list);
        AbstractC17569k0 abstractC17569k0M96278O0 = m96278O0();
        if (!abstractC17569k0M96278O0.m85736q() && iMo72525a >= abstractC17569k0M96278O0.mo72302p()) {
            throw new C17588u(abstractC17569k0M96278O0, iMo72525a, j10);
        }
        if (!z10) {
            if (iMo72525a == -1) {
                i11 = iM96286W0;
                j11 = currentPosition;
            } else {
                j11 = j10;
            }
            C20492s3 c20492s3M96294g1 = m96294g1(this.f100574w0, abstractC17569k0M96278O0, m96295h1(abstractC17569k0M96278O0, i11, j11));
            i12 = c20492s3M96294g1.f100952e;
            if (i11 != -1 && i12 != 1) {
                if (!abstractC17569k0M96278O0.m85736q() || i11 >= abstractC17569k0M96278O0.mo72302p()) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            c20492s3M96249f1 = m96249f1(c20492s3M96294g1, i12);
            this.f100551l.m96746l1(listM96275K0, i11, C18643w0.m90371K0(j11), this.f100520Q);
            if (!this.f100574w0.f100949b.f75577a.equals(c20492s3M96249f1.f100949b.f75577a) || this.f100574w0.f100948a.m85736q()) {
                z11 = false;
            } else {
                z11 = true;
            }
            m96313z1(c20492s3M96249f1, 0, z11, 4, m96285V0(c20492s3M96249f1), -1, false);
        }
        iMo72525a = abstractC17569k0M96278O0.mo72525a(this.f100513J);
        j11 = -9223372036854775807L;
        i11 = iMo72525a;
        C20492s3 c20492s3M96294g2 = m96294g1(this.f100574w0, abstractC17569k0M96278O0, m96295h1(abstractC17569k0M96278O0, i11, j11));
        i12 = c20492s3M96294g2.f100952e;
        if (i11 != -1) {
            if (abstractC17569k0M96278O0.m85736q()) {
                i12 = 4;
            } else {
                i12 = 4;
            }
        }
        c20492s3M96249f1 = m96249f1(c20492s3M96294g2, i12);
        this.f100551l.m96746l1(listM96275K0, i11, C18643w0.m90371K0(j11), this.f100520Q);
        if (this.f100574w0.f100949b.f75577a.equals(c20492s3M96249f1.f100949b.f75577a)) {
            z11 = false;
        } else {
            z11 = false;
        }
        m96313z1(c20492s3M96249f1, 0, z11, 4, m96285V0(c20492s3M96249f1), -1, false);
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: u */
    public int mo85682u() {
        m96272C1();
        return this.f100512I;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m96308u1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m96309v1(surface);
        this.f100529Z = surface;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: v */
    public boolean mo85683v() {
        m96272C1();
        return this.f100513J;
    }

    /* JADX INFO: renamed from: v1 */
    public final void m96309v1(Object obj) {
        Object obj2 = this.f100528Y;
        boolean z10 = (obj2 == null || obj2 == obj) ? false : true;
        boolean zM96656B1 = this.f100551l.m96656B1(obj, z10 ? this.f100509F : -9223372036854775807L);
        if (z10) {
            Object obj3 = this.f100528Y;
            Surface surface = this.f100529Z;
            if (obj3 == surface) {
                surface.release();
                this.f100529Z = null;
            }
        }
        this.f100528Y = obj;
        if (zM96656B1) {
            return;
        }
        m96310w1(C20471p0.m96542f(new C20502u2(3), 1003));
    }

    /* JADX INFO: renamed from: w1 */
    public final void m96310w1(C20471p0 c20471p0) {
        C20492s3 c20492s3 = this.f100574w0;
        C20492s3 c20492s3M96617c = c20492s3.m96617c(c20492s3.f100949b);
        c20492s3M96617c.f100964q = c20492s3M96617c.f100966s;
        c20492s3M96617c.f100965r = 0L;
        C20492s3 c20492s3M96249f1 = m96249f1(c20492s3M96617c, 1);
        if (c20471p0 != null) {
            c20492s3M96249f1 = c20492s3M96249f1.m96620f(c20471p0);
        }
        this.f100514K++;
        this.f100551l.m96686L1();
        m96313z1(c20492s3M96249f1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: x1 */
    public final void m96311x1() {
        InterfaceC17561g0.b bVar = this.f100523T;
        InterfaceC17561g0.b bVarM90374M = C18643w0.m90374M(this.f100539f, this.f100533c);
        this.f100523T = bVarM90374M;
        if (bVarM90374M.equals(bVar)) {
            return;
        }
        this.f100553m.m90328h(13, new C18640v.a() { // from class: y2.r1
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                ((InterfaceC17561g0.d) obj).mo85692E(this.f100915a.f100523T);
            }
        });
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: y */
    public void mo85684y(List<C17590w> list, boolean z10) {
        m96272C1();
        m96306s1(m96279P0(list), z10);
    }

    /* JADX INFO: renamed from: y1 */
    public final void m96312y1(boolean z10, int i10) {
        int iM96277M0 = m96277M0(z10);
        C20492s3 c20492s3M96615a = this.f100574w0;
        if (c20492s3M96615a.f100959l == z10 && c20492s3M96615a.f100961n == iM96277M0 && c20492s3M96615a.f100960m == i10) {
            return;
        }
        this.f100514K++;
        if (c20492s3M96615a.f100963p) {
            c20492s3M96615a = c20492s3M96615a.m96615a();
        }
        C20492s3 c20492s3M96619e = c20492s3M96615a.m96619e(z10, i10, iM96277M0);
        this.f100551l.m96752o1(z10, i10, iM96277M0);
        m96313z1(c20492s3M96619e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: z1 */
    public final void m96313z1(final C20492s3 c20492s3, final int i10, boolean z10, final int i11, long j10, int i12, boolean z11) {
        C20492s3 c20492s4 = this.f100574w0;
        this.f100574w0 = c20492s3;
        boolean zEquals = c20492s4.f100948a.equals(c20492s3.f100948a);
        Pair<Boolean, Integer> pairM96281R0 = m96281R0(c20492s3, c20492s4, z10, i11, !zEquals, z11);
        boolean zBooleanValue = ((Boolean) pairM96281R0.first).booleanValue();
        final int iIntValue = ((Integer) pairM96281R0.second).intValue();
        final C17590w c17590w = null;
        if (zBooleanValue) {
            if (!c20492s3.f100948a.m85736q()) {
                c17590w = c20492s3.f100948a.m85735n(c20492s3.f100948a.mo72528h(c20492s3.f100949b.f75577a, this.f100557o).f89516c, this.f89447a).f89539c;
            }
            this.f100572v0 = C17592y.f89873I;
        }
        if (zBooleanValue || !c20492s4.f100957j.equals(c20492s3.f100957j)) {
            this.f100572v0 = this.f100572v0.m85910a().m85949M(c20492s3.f100957j).m85946J();
        }
        C17592y c17592yM96276L0 = m96276L0();
        boolean zEquals2 = c17592yM96276L0.equals(this.f100524U);
        this.f100524U = c17592yM96276L0;
        boolean z12 = c20492s4.f100959l != c20492s3.f100959l;
        boolean z13 = c20492s4.f100952e != c20492s3.f100952e;
        if (z13 || z12) {
            m96271B1();
        }
        boolean z14 = c20492s4.f100954g;
        boolean z15 = c20492s3.f100954g;
        boolean z16 = z14 != z15;
        if (z16) {
            m96270A1(z15);
        }
        if (!zEquals) {
            this.f100553m.m90328h(0, new C18640v.a() { // from class: y2.c1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    InterfaceC17561g0.d dVar = (InterfaceC17561g0.d) obj;
                    dVar.mo85693G(c20492s3.f100948a, i10);
                }
            });
        }
        if (z10) {
            final InterfaceC17561g0.e eVarM96291b1 = m96291b1(i11, c20492s4, i12);
            final InterfaceC17561g0.e eVarM96290a1 = m96290a1(j10);
            this.f100553m.m90328h(11, new C18640v.a() { // from class: y2.x1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    C20395c2.m96242a0(i11, eVarM96291b1, eVarM96290a1, (InterfaceC17561g0.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f100553m.m90328h(1, new C18640v.a() { // from class: y2.y1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85703v(c17590w, iIntValue);
                }
            });
        }
        if (c20492s4.f100953f != c20492s3.f100953f) {
            this.f100553m.m90328h(10, new C18640v.a() { // from class: y2.z1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85700W(c20492s3.f100953f);
                }
            });
            if (c20492s3.f100953f != null) {
                this.f100553m.m90328h(10, new C18640v.a() { // from class: y2.a2
                    @Override // p631t2.C18640v.a
                    public final void invoke(Object obj) {
                        ((InterfaceC17561g0.d) obj).mo85691B(c20492s3.f100953f);
                    }
                });
            }
        }
        C14123f0 c14123f0 = c20492s4.f100956i;
        C14123f0 c14123f1 = c20492s3.f100956i;
        if (c14123f0 != c14123f1) {
            this.f100545i.mo74351h(c14123f1.f77973e);
            this.f100553m.m90328h(2, new C18640v.a() { // from class: y2.b2
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85697O(c20492s3.f100956i.f77972d);
                }
            });
        }
        if (!zEquals2) {
            final C17592y c17592y = this.f100524U;
            this.f100553m.m90328h(14, new C18640v.a() { // from class: y2.d1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85694I(c17592y);
                }
            });
        }
        if (z16) {
            this.f100553m.m90328h(3, new C18640v.a() { // from class: y2.e1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    C20395c2.m96223I(c20492s3, (InterfaceC17561g0.d) obj);
                }
            });
        }
        if (z13 || z12) {
            this.f100553m.m90328h(-1, new C18640v.a() { // from class: y2.f1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    C20492s3 c20492s5 = c20492s3;
                    ((InterfaceC17561g0.d) obj).onPlayerStateChanged(c20492s5.f100959l, c20492s5.f100952e);
                }
            });
        }
        if (z13) {
            this.f100553m.m90328h(4, new C18640v.a() { // from class: y2.g1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).onPlaybackStateChanged(c20492s3.f100952e);
                }
            });
        }
        if (z12 || c20492s4.f100960m != c20492s3.f100960m) {
            this.f100553m.m90328h(5, new C18640v.a() { // from class: y2.n1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    C20492s3 c20492s5 = c20492s3;
                    ((InterfaceC17561g0.d) obj).onPlayWhenReadyChanged(c20492s5.f100959l, c20492s5.f100960m);
                }
            });
        }
        if (c20492s4.f100961n != c20492s3.f100961n) {
            this.f100553m.m90328h(6, new C18640v.a() { // from class: y2.u1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).onPlaybackSuppressionReasonChanged(c20492s3.f100961n);
                }
            });
        }
        if (c20492s4.m96626n() != c20492s3.m96626n()) {
            this.f100553m.m90328h(7, new C18640v.a() { // from class: y2.v1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).onIsPlayingChanged(c20492s3.m96626n());
                }
            });
        }
        if (!c20492s4.f100962o.equals(c20492s3.f100962o)) {
            this.f100553m.m90328h(12, new C18640v.a() { // from class: y2.w1
                @Override // p631t2.C18640v.a
                public final void invoke(Object obj) {
                    ((InterfaceC17561g0.d) obj).mo85702s(c20492s3.f100962o);
                }
            });
        }
        m96311x1();
        this.f100553m.m90326f();
        if (c20492s4.f100963p != c20492s3.f100963p) {
            Iterator<InterfaceC20477q0.a> it = this.f100555n.iterator();
            while (it.hasNext()) {
                it.next().mo96326C(c20492s3.f100963p);
            }
        }
    }
}
