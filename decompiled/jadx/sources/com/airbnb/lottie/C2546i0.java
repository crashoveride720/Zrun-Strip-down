package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.math.C17283a;
import p408j7.C14778a;
import p476m7.EnumC15916a;
import p491n7.C16433a;
import p491n7.C16434b;
import p509o7.C16695c;
import p509o7.C16697e;
import p509o7.C16700h;
import p598r7.C18015c;
import p636t7.C18734v;
import p676v7.C19220e;
import p676v7.C19226k;
import p676v7.C19239x;
import p676v7.ChoreographerFrameCallbackC19224i;
import p676v7.ThreadFactoryC19221f;
import p697w7.C19679c;

/* JADX INFO: renamed from: com.airbnb.lottie.i0 */
/* JADX INFO: loaded from: classes.dex */
public class C2546i0 extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: T */
    public static final boolean f11954T = false;

    /* JADX INFO: renamed from: U */
    public static final List<String> f11955U = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");

    /* JADX INFO: renamed from: V */
    public static final Executor f11956V = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC19221f());

    /* JADX INFO: renamed from: A */
    public Canvas f11957A;

    /* JADX INFO: renamed from: B */
    public Rect f11958B;

    /* JADX INFO: renamed from: C */
    public RectF f11959C;

    /* JADX INFO: renamed from: D */
    public Paint f11960D;

    /* JADX INFO: renamed from: E */
    public Rect f11961E;

    /* JADX INFO: renamed from: F */
    public Rect f11962F;

    /* JADX INFO: renamed from: G */
    public RectF f11963G;

    /* JADX INFO: renamed from: H */
    public RectF f11964H;

    /* JADX INFO: renamed from: I */
    public Matrix f11965I;

    /* JADX INFO: renamed from: J */
    public float[] f11966J;

    /* JADX INFO: renamed from: K */
    public Matrix f11967K;

    /* JADX INFO: renamed from: L */
    public boolean f11968L;

    /* JADX INFO: renamed from: M */
    public EnumC2529a f11969M;

    /* JADX INFO: renamed from: N */
    public final ValueAnimator.AnimatorUpdateListener f11970N;

    /* JADX INFO: renamed from: O */
    public final Semaphore f11971O;

    /* JADX INFO: renamed from: P */
    public Handler f11972P;

    /* JADX INFO: renamed from: Q */
    public Runnable f11973Q;

    /* JADX INFO: renamed from: R */
    public final Runnable f11974R;

    /* JADX INFO: renamed from: S */
    public float f11975S;

    /* JADX INFO: renamed from: a */
    public C2547j f11976a;

    /* JADX INFO: renamed from: b */
    public final ChoreographerFrameCallbackC19224i f11977b;

    /* JADX INFO: renamed from: c */
    public boolean f11978c;

    /* JADX INFO: renamed from: d */
    public boolean f11979d;

    /* JADX INFO: renamed from: e */
    public boolean f11980e;

    /* JADX INFO: renamed from: f */
    public b f11981f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<a> f11982g;

    /* JADX INFO: renamed from: h */
    public C16434b f11983h;

    /* JADX INFO: renamed from: i */
    public String f11984i;

    /* JADX INFO: renamed from: j */
    public C16433a f11985j;

    /* JADX INFO: renamed from: k */
    public Map<String, Typeface> f11986k;

    /* JADX INFO: renamed from: l */
    public String f11987l;

    /* JADX INFO: renamed from: m */
    public final C2550k0 f11988m;

    /* JADX INFO: renamed from: n */
    public boolean f11989n;

    /* JADX INFO: renamed from: o */
    public boolean f11990o;

    /* JADX INFO: renamed from: p */
    public C18015c f11991p;

    /* JADX INFO: renamed from: q */
    public int f11992q;

    /* JADX INFO: renamed from: r */
    public boolean f11993r;

    /* JADX INFO: renamed from: s */
    public boolean f11994s;

    /* JADX INFO: renamed from: t */
    public boolean f11995t;

    /* JADX INFO: renamed from: u */
    public boolean f11996u;

    /* JADX INFO: renamed from: v */
    public boolean f11997v;

    /* JADX INFO: renamed from: w */
    public EnumC2572v0 f11998w;

    /* JADX INFO: renamed from: x */
    public boolean f11999x;

    /* JADX INFO: renamed from: y */
    public final Matrix f12000y;

    /* JADX INFO: renamed from: z */
    public Bitmap f12001z;

    /* JADX INFO: renamed from: com.airbnb.lottie.i0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10719a(C2547j c2547j);
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.i0$b */
    public enum b {
        NONE,
        PLAY,
        RESUME
    }

    public C2546i0() {
        ChoreographerFrameCallbackC19224i choreographerFrameCallbackC19224i = new ChoreographerFrameCallbackC19224i();
        this.f11977b = choreographerFrameCallbackC19224i;
        this.f11978c = true;
        this.f11979d = false;
        this.f11980e = false;
        this.f11981f = b.NONE;
        this.f11982g = new ArrayList<>();
        this.f11988m = new C2550k0();
        this.f11989n = false;
        this.f11990o = true;
        this.f11992q = 255;
        this.f11997v = false;
        this.f11998w = EnumC2572v0.AUTOMATIC;
        this.f11999x = false;
        this.f12000y = new Matrix();
        this.f11966J = new float[9];
        this.f11968L = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.c0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2546i0.m10737g(this.f11929a, valueAnimator);
            }
        };
        this.f11970N = animatorUpdateListener;
        this.f11971O = new Semaphore(1);
        this.f11974R = new Runnable() { // from class: com.airbnb.lottie.d0
            @Override // java.lang.Runnable
            public final void run() {
                C2546i0.m10741k(this.f11931a);
            }
        };
        this.f11975S = -3.4028235E38f;
        choreographerFrameCallbackC19224i.addUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m10737g(C2546i0 c2546i0, ValueAnimator valueAnimator) {
        if (c2546i0.m10757F()) {
            c2546i0.invalidateSelf();
            return;
        }
        C18015c c18015c = c2546i0.f11991p;
        if (c18015c != null) {
            c18015c.mo87809M(c2546i0.f11977b.m92813l());
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m10741k(final C2546i0 c2546i0) {
        C18015c c18015c = c2546i0.f11991p;
        if (c18015c == null) {
            return;
        }
        try {
            c2546i0.f11971O.acquire();
            c18015c.mo87809M(c2546i0.f11977b.m92813l());
            if (f11954T && c2546i0.f11968L) {
                if (c2546i0.f11972P == null) {
                    c2546i0.f11972P = new Handler(Looper.getMainLooper());
                    c2546i0.f11973Q = new Runnable() { // from class: com.airbnb.lottie.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2546i0.m10744n(this.f12130a);
                        }
                    };
                }
                c2546i0.f11972P.post(c2546i0.f11973Q);
            }
        } catch (InterruptedException unused) {
        } finally {
            c2546i0.f11971O.release();
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m10744n(C2546i0 c2546i0) {
        Drawable.Callback callback = c2546i0.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(c2546i0);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m10747A(EnumC2548j0 enumC2548j0, boolean z10) {
        boolean zM10856a = this.f11988m.m10856a(enumC2548j0, z10);
        if (this.f11976a == null || !zM10856a) {
            return;
        }
        m10818t();
    }

    /* JADX INFO: renamed from: A0 */
    public void m10748A0(InterfaceC2533c interfaceC2533c) {
        C16434b c16434b = this.f11983h;
        if (c16434b != null) {
            c16434b.m82688d(interfaceC2533c);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m10749B() {
        this.f11982g.clear();
        this.f11977b.m92812k();
        if (isVisible()) {
            return;
        }
        this.f11981f = b.NONE;
    }

    /* JADX INFO: renamed from: B0 */
    public void m10750B0(String str) {
        this.f11984i = str;
    }

    /* JADX INFO: renamed from: C */
    public final void m10751C(int i10, int i11) {
        Bitmap bitmap = this.f12001z;
        if (bitmap == null || bitmap.getWidth() < i10 || this.f12001z.getHeight() < i11) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.f12001z = bitmapCreateBitmap;
            this.f11957A.setBitmap(bitmapCreateBitmap);
            this.f11968L = true;
            return;
        }
        if (this.f12001z.getWidth() > i10 || this.f12001z.getHeight() > i11) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f12001z, 0, 0, i10, i11);
            this.f12001z = bitmapCreateBitmap2;
            this.f11957A.setBitmap(bitmapCreateBitmap2);
            this.f11968L = true;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m10752C0(boolean z10) {
        this.f11989n = z10;
    }

    /* JADX INFO: renamed from: D */
    public final void m10753D() {
        if (this.f11957A != null) {
            return;
        }
        this.f11957A = new Canvas();
        this.f11964H = new RectF();
        this.f11965I = new Matrix();
        this.f11967K = new Matrix();
        this.f11958B = new Rect();
        this.f11959C = new RectF();
        this.f11960D = new C14778a();
        this.f11961E = new Rect();
        this.f11962F = new Rect();
        this.f11963G = new RectF();
    }

    /* JADX INFO: renamed from: D0 */
    public void m10754D0(final int i10) {
        if (this.f11976a == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.t
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f12108a.m10754D0(i10);
                }
            });
        } else {
            this.f11977b.m92804B(i10 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: E */
    public EnumC2529a m10755E() {
        EnumC2529a enumC2529a = this.f11969M;
        return enumC2529a != null ? enumC2529a : C2537e.m10724d();
    }

    /* JADX INFO: renamed from: E0 */
    public void m10756E0(final String str) {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.a0
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j2) {
                    this.f11925a.m10756E0(str);
                }
            });
            return;
        }
        C16700h c16700hM10844l = c2547j.m10844l(str);
        if (c16700hM10844l != null) {
            m10754D0((int) (c16700hM10844l.f86676b + c16700hM10844l.f86677c));
        } else {
            C17283a.m84787a("Cannot find marker with name ", str, ".");
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m10757F() {
        return m10755E() == EnumC2529a.ENABLED;
    }

    /* JADX INFO: renamed from: F0 */
    public void m10758F0(final float f10) {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j2) {
                    this.f12125a.m10758F0(f10);
                }
            });
        } else {
            this.f11977b.m92804B(C19226k.m92837i(c2547j.m10848p(), this.f11976a.m10838f(), f10));
        }
    }

    /* JADX INFO: renamed from: G */
    public Bitmap m10759G(String str) {
        C16434b c16434bM10773N = m10773N();
        if (c16434bM10773N != null) {
            return c16434bM10773N.m82685a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public void m10760G0(final int i10, final int i11) {
        if (this.f11976a == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.x
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f12127a.m10760G0(i10, i11);
                }
            });
        } else {
            this.f11977b.m92805C(i10, i11 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m10761H() {
        return this.f11997v;
    }

    /* JADX INFO: renamed from: H0 */
    public void m10762H0(final String str) {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.s
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j2) {
                    this.f12100a.m10762H0(str);
                }
            });
            return;
        }
        C16700h c16700hM10844l = c2547j.m10844l(str);
        if (c16700hM10844l == null) {
            C17283a.m84787a("Cannot find marker with name ", str, ".");
        } else {
            int i10 = (int) c16700hM10844l.f86676b;
            m10760G0(i10, ((int) c16700hM10844l.f86677c) + i10);
        }
    }

    /* JADX INFO: renamed from: I */
    public boolean m10763I() {
        return this.f11990o;
    }

    /* JADX INFO: renamed from: I0 */
    public void m10764I0(final int i10) {
        if (this.f11976a == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.u
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f12110a.m10764I0(i10);
                }
            });
        } else {
            this.f11977b.m92806D(i10);
        }
    }

    /* JADX INFO: renamed from: J */
    public C2547j m10765J() {
        return this.f11976a;
    }

    /* JADX INFO: renamed from: J0 */
    public void m10766J0(final String str) {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.b0
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j2) {
                    this.f11927a.m10766J0(str);
                }
            });
            return;
        }
        C16700h c16700hM10844l = c2547j.m10844l(str);
        if (c16700hM10844l != null) {
            m10764I0((int) c16700hM10844l.f86676b);
        } else {
            C17283a.m84787a("Cannot find marker with name ", str, ".");
        }
    }

    /* JADX INFO: renamed from: K */
    public final Context m10767K() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public void m10768K0(final float f10) {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.f0
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j2) {
                    this.f11946a.m10768K0(f10);
                }
            });
        } else {
            m10764I0((int) C19226k.m92837i(c2547j.m10848p(), this.f11976a.m10838f(), f10));
        }
    }

    /* JADX INFO: renamed from: L */
    public final C16433a m10769L() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f11985j == null) {
            C16433a c16433a = new C16433a(getCallback(), null);
            this.f11985j = c16433a;
            String str = this.f11987l;
            if (str != null) {
                c16433a.m82682c(str);
            }
        }
        return this.f11985j;
    }

    /* JADX INFO: renamed from: L0 */
    public void m10770L0(boolean z10) {
        if (this.f11994s == z10) {
            return;
        }
        this.f11994s = z10;
        C18015c c18015c = this.f11991p;
        if (c18015c != null) {
            c18015c.mo87807K(z10);
        }
    }

    /* JADX INFO: renamed from: M */
    public int m10771M() {
        return (int) this.f11977b.m92814m();
    }

    /* JADX INFO: renamed from: M0 */
    public void m10772M0(boolean z10) {
        this.f11993r = z10;
        C2547j c2547j = this.f11976a;
        if (c2547j != null) {
            c2547j.m10854v(z10);
        }
    }

    /* JADX INFO: renamed from: N */
    public final C16434b m10773N() {
        C16434b c16434b = this.f11983h;
        if (c16434b != null && !c16434b.m82686b(m10767K())) {
            this.f11983h = null;
        }
        if (this.f11983h == null) {
            this.f11983h = new C16434b(getCallback(), this.f11984i, null, this.f11976a.m10842j());
        }
        return this.f11983h;
    }

    /* JADX INFO: renamed from: N0 */
    public void m10774N0(final float f10) {
        if (this.f11976a == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.g0
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f11948a.m10774N0(f10);
                }
            });
            return;
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("Drawable#setProgress");
        }
        this.f11977b.m92803A(this.f11976a.m10840h(f10));
        if (C2537e.m10728h()) {
            C2537e.m10723c("Drawable#setProgress");
        }
    }

    /* JADX INFO: renamed from: O */
    public String m10775O() {
        return this.f11984i;
    }

    /* JADX INFO: renamed from: O0 */
    public void m10776O0(EnumC2572v0 enumC2572v0) {
        this.f11998w = enumC2572v0;
        m10824w();
    }

    /* JADX INFO: renamed from: P */
    public C2552l0 m10777P(String str) {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            return null;
        }
        return c2547j.m10842j().get(str);
    }

    /* JADX INFO: renamed from: P0 */
    public void m10778P0(int i10) {
        this.f11977b.setRepeatCount(i10);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m10779Q() {
        return this.f11989n;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m10780Q0(int i10) {
        this.f11977b.setRepeatMode(i10);
    }

    /* JADX INFO: renamed from: R */
    public C16700h m10781R() {
        Iterator<String> it = f11955U.iterator();
        C16700h c16700hM10844l = null;
        while (it.hasNext()) {
            c16700hM10844l = this.f11976a.m10844l(it.next());
            if (c16700hM10844l != null) {
                break;
            }
        }
        return c16700hM10844l;
    }

    /* JADX INFO: renamed from: R0 */
    public void m10782R0(boolean z10) {
        this.f11980e = z10;
    }

    /* JADX INFO: renamed from: S */
    public float m10783S() {
        return this.f11977b.m92816o();
    }

    /* JADX INFO: renamed from: S0 */
    public void m10784S0(float f10) {
        this.f11977b.m92807E(f10);
    }

    /* JADX INFO: renamed from: T */
    public float m10785T() {
        return this.f11977b.m92817p();
    }

    /* JADX INFO: renamed from: T0 */
    public void m10786T0(C2576x0 c2576x0) {
    }

    /* JADX INFO: renamed from: U */
    public C2570u0 m10787U() {
        C2547j c2547j = this.f11976a;
        if (c2547j != null) {
            return c2547j.m10846n();
        }
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public void m10788U0(boolean z10) {
        this.f11977b.m92808F(z10);
    }

    /* JADX INFO: renamed from: V */
    public float m10789V() {
        return this.f11977b.m92813l();
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m10790V0() {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            return false;
        }
        float f10 = this.f11975S;
        float fM92813l = this.f11977b.m92813l();
        this.f11975S = fM92813l;
        return Math.abs(fM92813l - f10) * c2547j.m10836d() >= 50.0f;
    }

    /* JADX INFO: renamed from: W */
    public EnumC2572v0 m10791W() {
        return this.f11999x ? EnumC2572v0.SOFTWARE : EnumC2572v0.HARDWARE;
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m10792W0() {
        return this.f11986k == null && this.f11976a.m10835c().m96055i() > 0;
    }

    /* JADX INFO: renamed from: X */
    public int m10793X() {
        return this.f11977b.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: Y */
    public int m10794Y() {
        return this.f11977b.getRepeatMode();
    }

    /* JADX INFO: renamed from: Z */
    public float m10795Z() {
        return this.f11977b.m92818q();
    }

    /* JADX INFO: renamed from: a0 */
    public C2576x0 m10796a0() {
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public Typeface m10797b0(C16695c c16695c) {
        Map<String, Typeface> map = this.f11986k;
        if (map != null) {
            String strM83552a = c16695c.m83552a();
            if (map.containsKey(strM83552a)) {
                return map.get(strM83552a);
            }
            String strM83553b = c16695c.m83553b();
            if (map.containsKey(strM83553b)) {
                return map.get(strM83553b);
            }
            String str = c16695c.m83552a() + "-" + c16695c.m83554c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C16433a c16433aM10769L = m10769L();
        if (c16433aM10769L != null) {
            return c16433aM10769L.m82681b(c16695c);
        }
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m10798c0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m10799d0() {
        ChoreographerFrameCallbackC19224i choreographerFrameCallbackC19224i = this.f11977b;
        if (choreographerFrameCallbackC19224i == null) {
            return false;
        }
        return choreographerFrameCallbackC19224i.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C18015c c18015c = this.f11991p;
        if (c18015c == null) {
            return;
        }
        boolean zM10757F = m10757F();
        if (zM10757F) {
            try {
                this.f11971O.acquire();
            } catch (InterruptedException unused) {
                if (C2537e.m10728h()) {
                    C2537e.m10723c("Drawable#draw");
                }
                if (!zM10757F) {
                    return;
                }
                this.f11971O.release();
                if (c18015c.m87828P() == this.f11977b.m92813l()) {
                    return;
                }
            } catch (Throwable th2) {
                if (C2537e.m10728h()) {
                    C2537e.m10723c("Drawable#draw");
                }
                if (zM10757F) {
                    this.f11971O.release();
                    if (c18015c.m87828P() != this.f11977b.m92813l()) {
                        f11956V.execute(this.f11974R);
                    }
                }
                throw th2;
            }
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("Drawable#draw");
        }
        if (zM10757F && m10790V0()) {
            m10774N0(this.f11977b.m92813l());
        }
        boolean z10 = this.f11980e;
        boolean z11 = this.f11999x;
        if (z10) {
            try {
                if (z11) {
                    m10807l0(canvas, c18015c);
                } else {
                    m10830z(canvas);
                }
            } catch (Throwable th3) {
                C19220e.m92797b("Lottie crashed in draw!", th3);
            }
        } else if (z11) {
            m10807l0(canvas, c18015c);
        } else {
            m10830z(canvas);
        }
        this.f11968L = false;
        if (C2537e.m10728h()) {
            C2537e.m10723c("Drawable#draw");
        }
        if (zM10757F) {
            this.f11971O.release();
            if (c18015c.m87828P() == this.f11977b.m92813l()) {
                return;
            }
            f11956V.execute(this.f11974R);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m10800e0() {
        if (isVisible()) {
            return this.f11977b.isRunning();
        }
        b bVar = this.f11981f;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m10801f0() {
        return this.f11995t;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m10802g0() {
        return this.f11996u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11992q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            return -1;
        }
        return c2547j.m10834b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            return -1;
        }
        return c2547j.m10834b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m10803h0(EnumC2548j0 enumC2548j0) {
        return this.f11988m.m10857b(enumC2548j0);
    }

    /* JADX INFO: renamed from: i0 */
    public void m10804i0() {
        this.f11982g.clear();
        this.f11977b.m92820s();
        if (isVisible()) {
            return;
        }
        this.f11981f = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f11968L) {
            return;
        }
        this.f11968L = true;
        if ((!f11954T || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m10799d0();
    }

    /* JADX INFO: renamed from: j0 */
    public void m10805j0() {
        if (this.f11991p == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.e0
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f11943a.m10805j0();
                }
            });
            return;
        }
        m10824w();
        if (m10816s(m10767K()) || m10793X() == 0) {
            if (isVisible()) {
                this.f11977b.m92821t();
                this.f11981f = b.NONE;
            } else {
                this.f11981f = b.PLAY;
            }
        }
        if (m10816s(m10767K())) {
            return;
        }
        C16700h c16700hM10781R = m10781R();
        if (c16700hM10781R != null) {
            m10829y0((int) c16700hM10781R.f86676b);
        } else {
            m10829y0((int) (m10795Z() < LlmConfig.TEMPERATURE_MIN ? m10785T() : m10783S()));
        }
        this.f11977b.m92812k();
        if (isVisible()) {
            return;
        }
        this.f11981f = b.NONE;
    }

    /* JADX INFO: renamed from: k0 */
    public void m10806k0() {
        this.f11977b.removeAllListeners();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m10807l0(Canvas canvas, C18015c c18015c) {
        if (this.f11976a == null || c18015c == null) {
            return;
        }
        m10753D();
        canvas.getMatrix(this.f11965I);
        canvas.getClipBounds(this.f11958B);
        m10826x(this.f11958B, this.f11959C);
        this.f11965I.mapRect(this.f11959C);
        m10828y(this.f11959C, this.f11958B);
        boolean z10 = this.f11990o;
        RectF rectF = this.f11964H;
        if (z10) {
            rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c18015c.mo78897g(rectF, null, false);
        }
        this.f11965I.mapRect(this.f11964H);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m10810o0(this.f11964H, fWidth, fHeight);
        if (!m10798c0()) {
            RectF rectF2 = this.f11964H;
            Rect rect = this.f11958B;
            rectF2.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f11964H.width());
        int iCeil2 = (int) Math.ceil(this.f11964H.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        m10751C(iCeil, iCeil2);
        if (this.f11968L) {
            this.f11965I.getValues(this.f11966J);
            float[] fArr = this.f11966J;
            float f10 = fArr[0];
            float f11 = fArr[4];
            this.f12000y.set(this.f11965I);
            this.f12000y.preScale(fWidth, fHeight);
            Matrix matrix = this.f12000y;
            RectF rectF3 = this.f11964H;
            matrix.postTranslate(-rectF3.left, -rectF3.top);
            this.f12000y.postScale(1.0f / f10, 1.0f / f11);
            this.f12001z.eraseColor(0);
            this.f11957A.setMatrix(C19239x.f97209a);
            this.f11957A.scale(f10, f11);
            c18015c.mo78896d(this.f11957A, this.f12000y, this.f11992q, null);
            this.f11965I.invert(this.f11967K);
            this.f11967K.mapRect(this.f11963G, this.f11964H);
            m10828y(this.f11963G, this.f11962F);
        }
        this.f11961E.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f12001z, this.f11961E, this.f11962F, this.f11960D);
    }

    /* JADX INFO: renamed from: m0 */
    public List<C16697e> m10808m0(C16697e c16697e) {
        if (this.f11991p == null) {
            C19220e.m92798c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f11991p.mo78895c(c16697e, 0, arrayList, new C16697e(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: n0 */
    public void m10809n0() {
        if (this.f11991p == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.z
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f12131a.m10809n0();
                }
            });
            return;
        }
        m10824w();
        if (m10816s(m10767K()) || m10793X() == 0) {
            if (isVisible()) {
                this.f11977b.m92825x();
                this.f11981f = b.NONE;
            } else {
                this.f11981f = b.RESUME;
            }
        }
        if (m10816s(m10767K())) {
            return;
        }
        m10829y0((int) (m10795Z() < LlmConfig.TEMPERATURE_MIN ? m10785T() : m10783S()));
        this.f11977b.m92812k();
        if (isVisible()) {
            return;
        }
        this.f11981f = b.NONE;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m10810o0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    /* JADX INFO: renamed from: p0 */
    public void m10811p0(boolean z10) {
        this.f11995t = z10;
    }

    /* JADX INFO: renamed from: q */
    public void m10812q(Animator.AnimatorListener animatorListener) {
        this.f11977b.addListener(animatorListener);
    }

    /* JADX INFO: renamed from: q0 */
    public void m10813q0(boolean z10) {
        this.f11996u = z10;
    }

    /* JADX INFO: renamed from: r */
    public <T> void m10814r(final C16697e c16697e, final T t10, final C19679c<T> c19679c) {
        C18015c c18015c = this.f11991p;
        if (c18015c == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f12117a.m10814r(c16697e, t10, c19679c);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (c16697e == C16697e.f86670c) {
            c18015c.mo78899i(t10, c19679c);
        } else if (c16697e.m83563d() != null) {
            c16697e.m83563d().mo78899i(t10, c19679c);
        } else {
            List<C16697e> listM10808m0 = m10808m0(c16697e);
            for (int i10 = 0; i10 < listM10808m0.size(); i10++) {
                listM10808m0.get(i10).m83563d().mo78899i(t10, c19679c);
            }
            zIsEmpty = true ^ listM10808m0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t10 == InterfaceC2560p0.f12051E) {
                m10774N0(m10789V());
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void m10815r0(EnumC2529a enumC2529a) {
        this.f11969M = enumC2529a;
    }

    /* JADX INFO: renamed from: s */
    public boolean m10816s(Context context) {
        if (this.f11979d) {
            return true;
        }
        return this.f11978c && C2537e.m10726f().mo81360a(context) == EnumC15916a.STANDARD_MOTION;
    }

    /* JADX INFO: renamed from: s0 */
    public void m10817s0(boolean z10) {
        if (z10 != this.f11997v) {
            this.f11997v = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f11992q = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        C19220e.m92798c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            b bVar = this.f11981f;
            if (bVar == b.PLAY) {
                m10805j0();
                return visible;
            }
            if (bVar == b.RESUME) {
                m10809n0();
                return visible;
            }
        } else {
            if (this.f11977b.isRunning()) {
                m10804i0();
                this.f11981f = b.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f11981f = b.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m10805j0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m10749B();
    }

    /* JADX INFO: renamed from: t */
    public final void m10818t() {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            return;
        }
        C18015c c18015c = new C18015c(this, C18734v.m90860a(c2547j), c2547j.m10843k(), c2547j);
        this.f11991p = c18015c;
        if (this.f11994s) {
            c18015c.mo87807K(true);
        }
        this.f11991p.m87829Q(this.f11990o);
    }

    /* JADX INFO: renamed from: t0 */
    public void m10819t0(boolean z10) {
        if (z10 != this.f11990o) {
            this.f11990o = z10;
            C18015c c18015c = this.f11991p;
            if (c18015c != null) {
                c18015c.m87829Q(z10);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m10820u() {
        this.f11982g.clear();
        this.f11977b.cancel();
        if (isVisible()) {
            return;
        }
        this.f11981f = b.NONE;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m10821u0(C2547j c2547j) {
        if (this.f11976a == c2547j) {
            return false;
        }
        this.f11968L = true;
        m10822v();
        this.f11976a = c2547j;
        m10818t();
        this.f11977b.m92827z(c2547j);
        m10774N0(this.f11977b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f11982g).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.mo10719a(c2547j);
            }
            it.remove();
        }
        this.f11982g.clear();
        c2547j.m10854v(this.f11993r);
        m10824w();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: v */
    public void m10822v() {
        if (this.f11977b.isRunning()) {
            this.f11977b.cancel();
            if (!isVisible()) {
                this.f11981f = b.NONE;
            }
        }
        this.f11976a = null;
        this.f11991p = null;
        this.f11983h = null;
        this.f11975S = -3.4028235E38f;
        this.f11977b.m92811j();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: v0 */
    public void m10823v0(String str) {
        this.f11987l = str;
        C16433a c16433aM10769L = m10769L();
        if (c16433aM10769L != null) {
            c16433aM10769L.m82682c(str);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m10824w() {
        C2547j c2547j = this.f11976a;
        if (c2547j == null) {
            return;
        }
        this.f11999x = this.f11998w.m10928b(Build.VERSION.SDK_INT, c2547j.m10849q(), c2547j.m10845m());
    }

    /* JADX INFO: renamed from: w0 */
    public void m10825w0(C2531b c2531b) {
        C16433a c16433a = this.f11985j;
        if (c16433a != null) {
            c16433a.m82683d(c2531b);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m10826x(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: x0 */
    public void m10827x0(Map<String, Typeface> map) {
        if (map == this.f11986k) {
            return;
        }
        this.f11986k = map;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: y */
    public final void m10828y(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: y0 */
    public void m10829y0(final int i10) {
        if (this.f11976a == null) {
            this.f11982g.add(new a() { // from class: com.airbnb.lottie.h0
                @Override // com.airbnb.lottie.C2546i0.a
                /* JADX INFO: renamed from: a */
                public final void mo10719a(C2547j c2547j) {
                    this.f11952a.m10829y0(i10);
                }
            });
        } else {
            this.f11977b.m92803A(i10);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m10830z(Canvas canvas) {
        C18015c c18015c = this.f11991p;
        C2547j c2547j = this.f11976a;
        if (c18015c == null || c2547j == null) {
            return;
        }
        this.f12000y.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / c2547j.m10834b().width();
            float fHeight = bounds.height() / c2547j.m10834b().height();
            this.f12000y.preTranslate(bounds.left, bounds.top);
            this.f12000y.preScale(fWidth, fHeight);
        }
        c18015c.mo78896d(canvas, this.f12000y, this.f11992q, null);
    }

    @Deprecated
    /* JADX INFO: renamed from: z0 */
    public void m10831z0(boolean z10) {
        this.f11979d = z10;
    }
}
