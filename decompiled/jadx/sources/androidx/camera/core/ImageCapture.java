package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import com.baidu.p055ar.C2968b0;
import java.io.File;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.AbstractC0021f1;
import p001a0.C0060z;
import p001a0.C0061z0;
import p001a0.InterfaceC0058y;
import p022b0.AbstractC1418s2;
import p022b0.C1377i1;
import p022b0.C1398n2;
import p022b0.C1412r0;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1381j1;
import p022b0.InterfaceC1385k1;
import p022b0.InterfaceC1389l1;
import p022b0.InterfaceC1406p2;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1421t1;
import p038c0.C2070d;
import p038c0.C2082p;
import p038c0.C2083q;
import p270d0.C12936a;
import p293e0.C13238n;
import p318f0.C13464j;
import p318f0.C13465k;
import p318f0.InterfaceC13462h;
import p318f0.InterfaceC13467m;
import p381i0.C14430b;
import p401j0.C14711b;
import p483n.InterfaceC16370a;
import p484n0.C16371a;
import p484n0.C16373c;
import p484n0.C16374d;
import p490n6.C16412h0;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p742y.AbstractC20312j2;
import p742y.C20286d0;
import p742y.C20298g0;
import p742y.C20303h1;
import p742y.C20340s0;
import p742y.C20355x0;
import retrofit2.C18113c0;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCapture extends AbstractC20312j2 {

    /* JADX INFO: renamed from: C */
    public static final C0657c f2835C = new C0657c();

    /* JADX INFO: renamed from: D */
    public static final C14430b f2836D = new C14430b();

    /* JADX INFO: renamed from: A */
    public C1398n2.c f2837A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC0058y f2838B;

    /* JADX INFO: renamed from: q */
    public final InterfaceC1389l1.a f2839q;

    /* JADX INFO: renamed from: r */
    public final int f2840r;

    /* JADX INFO: renamed from: s */
    public final AtomicReference<Integer> f2841s;

    /* JADX INFO: renamed from: t */
    public final int f2842t;

    /* JADX INFO: renamed from: u */
    public int f2843u;

    /* JADX INFO: renamed from: v */
    public Rational f2844v;

    /* JADX INFO: renamed from: w */
    public C13464j f2845w;

    /* JADX INFO: renamed from: x */
    public C1398n2.b f2846x;

    /* JADX INFO: renamed from: y */
    public C0060z f2847y;

    /* JADX INFO: renamed from: z */
    public C0061z0 f2848z;

    public interface OnImageSavedCallback {
        /* JADX INFO: renamed from: a */
        default void m3037a(Bitmap bitmap) {
        }

        /* JADX INFO: renamed from: b */
        default void m3038b() {
        }

        /* JADX INFO: renamed from: c */
        void mo3039c(C0660f c0660f);

        /* JADX INFO: renamed from: d */
        void mo3040d(C20355x0 c20355x0);

        default void onCaptureProcessProgressed(int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$a */
    public class C0655a implements InterfaceC0058y {
        public C0655a() {
        }

        @Override // p001a0.InterfaceC0058y
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC16850n<Void> mo205a(List<C1412r0> list) {
            return ImageCapture.this.m3033x0(list);
        }

        @Override // p001a0.InterfaceC0058y
        /* JADX INFO: renamed from: b */
        public void mo206b() {
            ImageCapture.this.m3027s0();
        }

        @Override // p001a0.InterfaceC0058y
        /* JADX INFO: renamed from: c */
        public void mo207c() {
            ImageCapture.this.m3006B0();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$c */
    public static final class C0657c {

        /* JADX INFO: renamed from: a */
        public static final C16373c f2863a;

        /* JADX INFO: renamed from: b */
        public static final C1377i1 f2864b;

        /* JADX INFO: renamed from: c */
        public static final C20286d0 f2865c;

        static {
            C16373c c16373cM82472a = new C16373c.a().m82474d(C16371a.f85605c).m82476f(C16374d.f85617c).m82472a();
            f2863a = c16373cM82472a;
            C20286d0 c20286d0 = C20286d0.f100103d;
            f2865c = c20286d0;
            f2864b = new C0656b().m3058k(4).m3059l(0).m3057j(c16373cM82472a).m3056i(0).m3055h(c20286d0).mo3050b();
        }

        /* JADX INFO: renamed from: a */
        public C1377i1 m3063a() {
            return f2864b;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$d */
    public static final class C0658d {

        /* JADX INFO: renamed from: a */
        public boolean f2866a;

        /* JADX INFO: renamed from: b */
        public boolean f2867b = false;

        /* JADX INFO: renamed from: c */
        public boolean f2868c;

        /* JADX INFO: renamed from: d */
        public Location f2869d;

        /* JADX INFO: renamed from: a */
        public Location m3064a() {
            return this.f2869d;
        }

        /* JADX INFO: renamed from: b */
        public boolean m3065b() {
            return this.f2866a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m3066c() {
            return this.f2868c;
        }

        public String toString() {
            return "Metadata{mIsReversedHorizontal=" + this.f2866a + ", mIsReversedVertical=" + this.f2868c + ", mLocation=" + this.f2869d + "}";
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$e */
    public static abstract class AbstractC0659e {
        /* JADX INFO: renamed from: a */
        public abstract void m3067a(int i10);

        /* JADX INFO: renamed from: b */
        public abstract void m3068b();

        /* JADX INFO: renamed from: c */
        public abstract void m3069c(InterfaceC0667d interfaceC0667d);

        /* JADX INFO: renamed from: d */
        public abstract void m3070d(C20355x0 c20355x0);

        /* JADX INFO: renamed from: e */
        public abstract void m3071e(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$f */
    public static class C0660f {

        /* JADX INFO: renamed from: a */
        public final Uri f2870a;

        public C0660f(Uri uri) {
            this.f2870a = uri;
        }

        /* JADX INFO: renamed from: a */
        public Uri m3072a() {
            return this.f2870a;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$g */
    public interface InterfaceC0661g {
        /* JADX INFO: renamed from: a */
        void mo3073a(long j10, InterfaceC0662h interfaceC0662h);

        void clear();
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$h */
    public interface InterfaceC0662h {
        void onCompleted();
    }

    public ImageCapture(C1377i1 c1377i1) {
        super(c1377i1);
        this.f2839q = new InterfaceC1389l1.a() { // from class: y.u0
            @Override // p022b0.InterfaceC1389l1.a
            /* JADX INFO: renamed from: a */
            public final void mo47a(InterfaceC1389l1 interfaceC1389l1) {
                ImageCapture.m2998Z(interfaceC1389l1);
            }
        };
        this.f2841s = new AtomicReference<>(null);
        this.f2843u = -1;
        this.f2844v = null;
        this.f2838B = new C0655a();
        C1377i1 c1377i2 = (C1377i1) m95860j();
        if (c1377i2.mo7350e(C1377i1.f6349J)) {
            this.f2840r = c1377i2.m7339Z();
        } else {
            this.f2840r = 1;
        }
        this.f2842t = c1377i2.m7341b0(0);
        this.f2845w = C13464j.m72063f(c1377i2.m7345f0());
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ Void m2997Y(List list) {
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ void m2998Z(InterfaceC1389l1 interfaceC1389l1) {
        try {
            InterfaceC0667d interfaceC0667dMo51a = interfaceC1389l1.mo51a();
            try {
                Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + interfaceC0667dMo51a);
                if (interfaceC0667dMo51a != null) {
                    interfaceC0667dMo51a.close();
                }
            } catch (Throwable th2) {
                if (interfaceC0667dMo51a != null) {
                    try {
                        interfaceC0667dMo51a.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IllegalStateException e10) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e10);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ void m2999a0(ImageCapture imageCapture, C1398n2 c1398n2, C1398n2.g gVar) {
        if (imageCapture.m95857g() == null) {
            return;
        }
        imageCapture.f2848z.m228i();
        imageCapture.m3015f0(true);
        C1398n2.b bVarM3016g0 = imageCapture.m3016g0(imageCapture.m95859i(), (C1377i1) imageCapture.m95860j(), (AbstractC1418s2) C18595i.m90007g(imageCapture.m95855e()));
        imageCapture.f2846x = bVarM3016g0;
        imageCapture.m95848V(C20298g0.m95767a(new Object[]{bVarM3016g0.m7462o()}));
        imageCapture.m95841G();
        imageCapture.f2848z.m229j();
    }

    /* JADX INFO: renamed from: e0 */
    private void m3002e0() {
        m3015f0(false);
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m3003p0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m3004q0(InterfaceC1421t1 interfaceC1421t1) {
        return Objects.equals(interfaceC1421t1.mo7353h(C1377i1.f6353N, null), 1);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m3005A0() {
        synchronized (this.f2841s) {
            try {
                if (this.f2841s.get() != null) {
                    return;
                }
                m95858h().mo7204e(m3021k0());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void m3006B0() {
        synchronized (this.f2841s) {
            try {
                Integer andSet = this.f2841s.getAndSet(null);
                if (andSet == null) {
                    return;
                }
                if (andSet.intValue() != m3021k0()) {
                    m3005A0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: I */
    public void mo3007I() {
        C18595i.m90008h(m95857g(), "Attached camera cannot be null");
        if (m3021k0() != 3 || m3018i0() == 0) {
            return;
        }
        C16412h0.m82600a("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: J */
    public void mo3008J() {
        C20303h1.m95784a("ImageCapture", "onCameraControlReady");
        m3005A0();
        m3030v0();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: K */
    public InterfaceC1357d3<?> mo3009K(InterfaceC1364f0 interfaceC1364f0, InterfaceC1357d3.a<?, ?, ?> aVar) {
        if (interfaceC1364f0.mo7279g().m7333a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            InterfaceC1421t1 interfaceC1421t1Mo3049a = aVar.mo3049a();
            InterfaceC1420t0.a<Boolean> aVar2 = C1377i1.f6356Q;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(interfaceC1421t1Mo3049a.mo7353h(aVar2, bool2))) {
                C20303h1.m95795l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                C20303h1.m95788e("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.mo3049a().mo7586v(aVar2, bool2);
            }
        }
        boolean zM3017h0 = m3017h0(aVar.mo3049a());
        Integer num = (Integer) aVar.mo3049a().mo7353h(C1377i1.f6352M, null);
        if (num != null) {
            C18595i.m90002b(!m3026r0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            aVar.mo3049a().mo7586v(InterfaceC1381j1.f6377h, Integer.valueOf(zM3017h0 ? 35 : num.intValue()));
        } else if (m3004q0(aVar.mo3049a())) {
            aVar.mo3049a().mo7586v(InterfaceC1381j1.f6377h, 4101);
            aVar.mo3049a().mo7586v(InterfaceC1381j1.f6378i, C20286d0.f100102c);
        } else if (zM3017h0) {
            aVar.mo3049a().mo7586v(InterfaceC1381j1.f6377h, 35);
        } else {
            List list = (List) aVar.mo3049a().mo7353h(InterfaceC1385k1.f6392q, null);
            if (list == null || m3003p0(list, 256)) {
                aVar.mo3049a().mo7586v(InterfaceC1381j1.f6377h, 256);
            } else if (m3003p0(list, 35)) {
                aVar.mo3049a().mo7586v(InterfaceC1381j1.f6377h, 35);
            }
        }
        return aVar.mo3050b();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: M */
    public void mo3010M() {
        m3014c0();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: N */
    public AbstractC1418s2 mo3011N(InterfaceC1420t0 interfaceC1420t0) {
        this.f2846x.m7454g(interfaceC1420t0);
        m95848V(C20298g0.m95767a(new Object[]{this.f2846x.m7462o()}));
        return m95855e().mo7360g().mo7364d(interfaceC1420t0).mo7361a();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: O */
    public AbstractC1418s2 mo3012O(AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        C1398n2.b bVarM3016g0 = m3016g0(m95859i(), (C1377i1) m95860j(), abstractC1418s2);
        this.f2846x = bVarM3016g0;
        m95848V(C20298g0.m95767a(new Object[]{bVarM3016g0.m7462o()}));
        m95839E();
        return abstractC1418s2;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: P */
    public void mo3013P() {
        m3014c0();
        m3002e0();
        m3031w0(null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m3014c0() {
        this.f2845w.m72066e();
        C0061z0 c0061z0 = this.f2848z;
        if (c0061z0 != null) {
            c0061z0.m224e();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m3015f0(boolean z10) {
        C0061z0 c0061z0;
        Log.d("ImageCapture", "clearPipeline");
        C2082p.m8933a();
        C1398n2.c cVar = this.f2837A;
        if (cVar != null) {
            cVar.m7473b();
            this.f2837A = null;
        }
        C0060z c0060z = this.f2847y;
        if (c0060z != null) {
            c0060z.m208a();
            this.f2847y = null;
        }
        if (z10 || (c0061z0 = this.f2848z) == null) {
            return;
        }
        c0061z0.m224e();
        this.f2848z = null;
    }

    /* JADX INFO: renamed from: g0 */
    public final C1398n2.b m3016g0(String str, C1377i1 c1377i1, AbstractC1418s2 abstractC1418s2) {
        InterfaceC1406p2 interfaceC1406p2M3023m0;
        C2082p.m8933a();
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, abstractC1418s2));
        Size sizeMo7358e = abstractC1418s2.mo7358e();
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g);
        boolean z10 = !interfaceC1368g0M95857g.mo7302o();
        if (this.f2847y != null) {
            C18595i.m90009i(z10);
            this.f2847y.m208a();
        }
        int i10 = 35;
        Size size = null;
        if (((Boolean) m95860j().mo7353h(C1377i1.f6361V, Boolean.FALSE)).booleanValue() && (interfaceC1406p2M3023m0 = m3023m0()) != null) {
            C16373c c16373c = (C16373c) m95860j().mo7353h(C1377i1.f6360U, null);
            Map<Integer, List<Size>> mapM7502i = interfaceC1406p2M3023m0.m7502i(sizeMo7358e);
            List<Size> list = mapM7502i.get(35);
            if (list == null || list.isEmpty()) {
                i10 = 256;
                list = mapM7502i.get(256);
            }
            List<Size> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                if (c16373c != null) {
                    Collections.sort(list2, new C2070d(true));
                    InterfaceC1368g0 interfaceC1368g0M95857g2 = m95857g();
                    Rect rectMo7203d = interfaceC1368g0M95857g2.mo7293e().mo7203d();
                    InterfaceC1364f0 interfaceC1364f0Mo7299k = interfaceC1368g0M95857g2.mo7299k();
                    List<Size> listM72078p = C13465k.m72078p(c16373c, list2, null, m3025o0(), new Rational(rectMo7203d.width(), rectMo7203d.height()), interfaceC1364f0Mo7299k.mo7282a(), interfaceC1364f0Mo7299k.mo7283d());
                    if (listM72078p.isEmpty()) {
                        C16412h0.m82600a("The postview ResolutionSelector cannot select a valid size for the postview.");
                        return null;
                    }
                    size = listM72078p.get(0);
                } else {
                    size = (Size) Collections.max(list2, new C2070d());
                }
            }
        }
        this.f2847y = new C0060z(c1377i1, sizeMo7358e, m95861l(), z10, size, i10);
        if (this.f2848z == null) {
            this.f2848z = new C0061z0(this.f2838B);
        }
        this.f2848z.m230k(this.f2847y);
        C1398n2.b bVarM213f = this.f2847y.m213f(abstractC1418s2.mo7358e());
        if (m3019j0() == 2 && !abstractC1418s2.mo7359f()) {
            m95858h().mo7200a(bVarM213f);
        }
        if (abstractC1418s2.mo7357d() != null) {
            bVarM213f.m7454g(abstractC1418s2.mo7357d());
        }
        C1398n2.c cVar = this.f2837A;
        if (cVar != null) {
            cVar.m7473b();
        }
        C1398n2.c cVar2 = new C1398n2.c(new C1398n2.d() { // from class: y.v0
            @Override // p022b0.C1398n2.d
            /* JADX INFO: renamed from: a */
            public final void mo7472a(C1398n2 c1398n2, C1398n2.g gVar) {
                ImageCapture.m2999a0(this.f100335a, c1398n2, gVar);
            }
        });
        this.f2837A = cVar2;
        bVarM213f.m7464r(cVar2);
        return bVarM213f;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m3017h0(InterfaceC1421t1 interfaceC1421t1) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        InterfaceC1420t0.a<Boolean> aVar = C1377i1.f6356Q;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(interfaceC1421t1.mo7353h(aVar, bool2))) {
            if (m3026r0()) {
                C20303h1.m95795l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) interfaceC1421t1.mo7353h(C1377i1.f6352M, null);
            if (num == null || num.intValue() == 256) {
                z11 = z10;
            } else {
                C20303h1.m95795l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z11) {
                C20303h1.m95795l("ImageCapture", "Unable to support software JPEG. Disabling.");
                interfaceC1421t1.mo7586v(aVar, bool2);
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: i0 */
    public final int m3018i0() {
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        if (interfaceC1368g0M95857g != null) {
            return interfaceC1368g0M95857g.mo7292b().mo7283d();
        }
        return -1;
    }

    /* JADX INFO: renamed from: j0 */
    public int m3019j0() {
        return this.f2840r;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: k */
    public InterfaceC1357d3<?> mo3020k(boolean z10, InterfaceC1362e3 interfaceC1362e3) {
        C0657c c0657c = f2835C;
        InterfaceC1420t0 interfaceC1420t0Mo7273a = interfaceC1362e3.mo7273a(c0657c.m3063a().mo7255O(), m3019j0());
        if (z10) {
            interfaceC1420t0Mo7273a = InterfaceC1420t0.m7580z(interfaceC1420t0Mo7273a, c0657c.m3063a());
        }
        if (interfaceC1420t0Mo7273a == null) {
            return null;
        }
        return mo3035z(interfaceC1420t0Mo7273a).mo3050b();
    }

    /* JADX INFO: renamed from: k0 */
    public int m3021k0() {
        int iM7340a0;
        synchronized (this.f2841s) {
            iM7340a0 = this.f2843u;
            if (iM7340a0 == -1) {
                iM7340a0 = ((C1377i1) m95860j()).m7340a0(2);
            }
        }
        return iM7340a0;
    }

    /* JADX INFO: renamed from: l0 */
    public final int m3022l0() {
        C1377i1 c1377i1 = (C1377i1) m95860j();
        if (c1377i1.mo7350e(C1377i1.f6358S)) {
            return c1377i1.m7344e0();
        }
        int i10 = this.f2840r;
        if (i10 == 0) {
            return 100;
        }
        if (i10 == 1 || i10 == 2) {
            return 95;
        }
        C20340s0.m95970a("CaptureMode ", this.f2840r, " is invalid");
        return 0;
    }

    /* JADX INFO: renamed from: m0 */
    public final InterfaceC1406p2 m3023m0() {
        return m95857g().mo7294f().m7626o(null);
    }

    /* JADX INFO: renamed from: n0 */
    public final Rect m3024n0() {
        Rect rectM95835A = m95835A();
        Size sizeM95856f = m95856f();
        Objects.requireNonNull(sizeM95856f);
        if (rectM95835A != null) {
            return rectM95835A;
        }
        if (!C14711b.m76407i(this.f2844v)) {
            return new Rect(0, 0, sizeM95856f.getWidth(), sizeM95856f.getHeight());
        }
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g);
        int iM95866q = m95866q(interfaceC1368g0M95857g);
        Rational rational = new Rational(this.f2844v.getDenominator(), this.f2844v.getNumerator());
        if (!C2083q.m8945i(iM95866q)) {
            rational = this.f2844v;
        }
        Rect rectM76399a = C14711b.m76399a(sizeM95856f, rational);
        Objects.requireNonNull(rectM76399a);
        return rectM76399a;
    }

    /* JADX INFO: renamed from: o0 */
    public int m3025o0() {
        return m95873y();
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m3026r0() {
        return (m95857g() == null || m95857g().mo7294f().m7626o(null) == null) ? false : true;
    }

    /* JADX INFO: renamed from: s0 */
    public void m3027s0() {
        synchronized (this.f2841s) {
            try {
                if (this.f2841s.get() != null) {
                    return;
                }
                this.f2841s.set(Integer.valueOf(m3021k0()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m3028t0(Executor executor, AbstractC0659e abstractC0659e, OnImageSavedCallback onImageSavedCallback) {
        C20355x0 c20355x0 = new C20355x0(4, "Not bound to a valid Camera [" + this + "]", null);
        if (onImageSavedCallback != null) {
            onImageSavedCallback.mo3040d(c20355x0);
        } else {
            C16412h0.m82600a("Must have either in-memory or on-disk callback.");
        }
    }

    public String toString() {
        return "ImageCapture:" + m95864o();
    }

    /* JADX INFO: renamed from: u0 */
    public void m3029u0(Rational rational) {
        this.f2844v = rational;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m3030v0() {
        m3031w0(this.f2845w);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m3031w0(InterfaceC0661g interfaceC0661g) {
        m95858h().mo7207i(interfaceC0661g);
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: x */
    public Set<Integer> mo3032x() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    /* JADX INFO: renamed from: x0 */
    public InterfaceFutureC16850n<Void> m3033x0(List<C1412r0> list) {
        C2082p.m8933a();
        return C13238n.m71017x(m95858h().mo7201b(list, this.f2840r, this.f2842t), new InterfaceC16370a() { // from class: y.w0
            @Override // p483n.InterfaceC16370a
            public final Object apply(Object obj) {
                return ImageCapture.m2997Y((List) obj);
            }
        }, C12936a.m69824a());
    }

    /* JADX INFO: renamed from: y0 */
    public void m3034y0(final OutputFileOptions outputFileOptions, final Executor executor, final OnImageSavedCallback onImageSavedCallback) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            C12936a.m69827d().execute(new Runnable() { // from class: y.t0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f100316a.m3034y0(outputFileOptions, executor, onImageSavedCallback);
                }
            });
        } else {
            m3036z0(executor, null, onImageSavedCallback, outputFileOptions);
        }
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: z */
    public InterfaceC1357d3.a<?, ?, ?> mo3035z(InterfaceC1420t0 interfaceC1420t0) {
        return C0656b.m3048d(interfaceC1420t0);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m3036z0(Executor executor, AbstractC0659e abstractC0659e, OnImageSavedCallback onImageSavedCallback, OutputFileOptions outputFileOptions) {
        C2082p.m8933a();
        if (m3021k0() == 3 && this.f2845w.m72067g() == null) {
            C16412h0.m82600a("ScreenFlash not set for FLASH_MODE_SCREEN");
            return;
        }
        Log.d("ImageCapture", "takePictureInternal");
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        if (interfaceC1368g0M95857g == null) {
            m3028t0(executor, abstractC0659e, onImageSavedCallback);
            return;
        }
        C0061z0 c0061z0 = this.f2848z;
        Objects.requireNonNull(c0061z0);
        c0061z0.m227h(AbstractC0021f1.m65q(executor, abstractC0659e, onImageSavedCallback, outputFileOptions, m3024n0(), m95871v(), m95866q(interfaceC1368g0M95857g), m3022l0(), m3019j0(), this.f2846x.m7463q()));
    }

    public static final class OutputFileOptions {

        /* JADX INFO: renamed from: a */
        public final File f2849a;

        /* JADX INFO: renamed from: b */
        public final ContentResolver f2850b;

        /* JADX INFO: renamed from: c */
        public final Uri f2851c;

        /* JADX INFO: renamed from: d */
        public final ContentValues f2852d;

        /* JADX INFO: renamed from: e */
        public final OutputStream f2853e;

        /* JADX INFO: renamed from: f */
        public final C0658d f2854f;

        public OutputFileOptions(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, C0658d c0658d) {
            this.f2849a = file;
            this.f2850b = contentResolver;
            this.f2851c = uri;
            this.f2852d = contentValues;
            this.f2853e = outputStream;
            this.f2854f = c0658d == null ? new C0658d() : c0658d;
        }

        /* JADX INFO: renamed from: a */
        public ContentResolver m3041a() {
            return this.f2850b;
        }

        /* JADX INFO: renamed from: b */
        public ContentValues m3042b() {
            return this.f2852d;
        }

        /* JADX INFO: renamed from: c */
        public File m3043c() {
            return this.f2849a;
        }

        /* JADX INFO: renamed from: d */
        public C0658d m3044d() {
            return this.f2854f;
        }

        /* JADX INFO: renamed from: e */
        public OutputStream m3045e() {
            return this.f2853e;
        }

        /* JADX INFO: renamed from: f */
        public Uri m3046f() {
            return this.f2851c;
        }

        public String toString() {
            return "OutputFileOptions{mFile=" + this.f2849a + ", mContentResolver=" + this.f2850b + ", mSaveCollection=" + this.f2851c + ", mContentValues=" + this.f2852d + ", mOutputStream=" + this.f2853e + ", mMetadata=" + this.f2854f + "}";
        }

        /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$OutputFileOptions$a */
        public static final class C0654a {

            /* JADX INFO: renamed from: a */
            public File f2855a;

            /* JADX INFO: renamed from: b */
            public ContentResolver f2856b;

            /* JADX INFO: renamed from: c */
            public Uri f2857c;

            /* JADX INFO: renamed from: d */
            public ContentValues f2858d;

            /* JADX INFO: renamed from: e */
            public OutputStream f2859e;

            /* JADX INFO: renamed from: f */
            public C0658d f2860f;

            public C0654a(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
                this.f2856b = contentResolver;
                this.f2857c = uri;
                this.f2858d = contentValues;
            }

            /* JADX INFO: renamed from: a */
            public OutputFileOptions m3047a() {
                return new OutputFileOptions(this.f2855a, this.f2856b, this.f2857c, this.f2858d, this.f2859e, this.f2860f);
            }

            public C0654a(File file) {
                this.f2855a = file;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$b */
    public static final class C0656b implements InterfaceC1357d3.a<ImageCapture, C1377i1, C0656b> {

        /* JADX INFO: renamed from: a */
        public final C1425u1 f2862a;

        public C0656b(C1425u1 c1425u1) {
            this.f2862a = c1425u1;
            Class cls = (Class) c1425u1.mo7353h(InterfaceC13467m.f75434G, null);
            if (cls != null && !cls.equals(ImageCapture.class)) {
                C18113c0.m88308a("Invalid target class configuration for ", this, ": ", cls);
                throw null;
            }
            m3054g(InterfaceC1362e3.b.IMAGE_CAPTURE);
            m3060m(ImageCapture.class);
        }

        /* JADX INFO: renamed from: d */
        public static C0656b m3048d(InterfaceC1420t0 interfaceC1420t0) {
            return new C0656b(C1425u1.m7594c0(interfaceC1420t0));
        }

        @Override // p742y.InterfaceC20290e0
        /* JADX INFO: renamed from: a */
        public InterfaceC1421t1 mo3049a() {
            return this.f2862a;
        }

        /* JADX INFO: renamed from: c */
        public ImageCapture m3051c() {
            Integer num = (Integer) mo3049a().mo7353h(C1377i1.f6352M, null);
            if (num != null) {
                mo3049a().mo7586v(InterfaceC1381j1.f6377h, num);
            } else if (ImageCapture.m3004q0(mo3049a())) {
                mo3049a().mo7586v(InterfaceC1381j1.f6377h, 4101);
                mo3049a().mo7586v(InterfaceC1381j1.f6378i, C20286d0.f100102c);
            } else {
                mo3049a().mo7586v(InterfaceC1381j1.f6377h, 256);
            }
            C1377i1 c1377i1Mo3050b = mo3050b();
            InterfaceC1385k1.m7381k(c1377i1Mo3050b);
            ImageCapture imageCapture = new ImageCapture(c1377i1Mo3050b);
            Size size = (Size) mo3049a().mo7353h(InterfaceC1385k1.f6389n, null);
            if (size != null) {
                imageCapture.m3029u0(new Rational(size.getWidth(), size.getHeight()));
            }
            C18595i.m90008h((Executor) mo3049a().mo7353h(InterfaceC13462h.f75417E, C12936a.m69826c()), "The IO executor can't be null");
            InterfaceC1421t1 interfaceC1421t1Mo3049a = mo3049a();
            InterfaceC1420t0.a<Integer> aVar = C1377i1.f6350K;
            if (interfaceC1421t1Mo3049a.mo7350e(aVar)) {
                Integer num2 = (Integer) mo3049a().mo7351f(aVar);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    C2968b0.m13077a("The flash mode is not allowed to set: ", num2);
                    return null;
                }
                if (num2.intValue() == 3 && mo3049a().mo7353h(C1377i1.f6359T, null) == null) {
                    C16412h0.m82600a("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                    return null;
                }
            }
            return imageCapture;
        }

        @Override // p022b0.InterfaceC1357d3.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C1377i1 mo3050b() {
            return new C1377i1(C1445z1.m7646a0(this.f2862a));
        }

        /* JADX INFO: renamed from: f */
        public C0656b m3053f(int i10) {
            mo3049a().mo7586v(C1377i1.f6349J, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C0656b m3054g(InterfaceC1362e3.b bVar) {
            mo3049a().mo7586v(InterfaceC1357d3.f6276B, bVar);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public C0656b m3055h(C20286d0 c20286d0) {
            mo3049a().mo7586v(InterfaceC1381j1.f6378i, c20286d0);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C0656b m3056i(int i10) {
            mo3049a().mo7586v(C1377i1.f6353N, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: j */
        public C0656b m3057j(C16373c c16373c) {
            mo3049a().mo7586v(InterfaceC1385k1.f6393r, c16373c);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public C0656b m3058k(int i10) {
            mo3049a().mo7586v(InterfaceC1357d3.f6283x, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: l */
        public C0656b m3059l(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            mo3049a().mo7586v(InterfaceC1385k1.f6385j, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: m */
        public C0656b m3060m(Class<ImageCapture> cls) {
            mo3049a().mo7586v(InterfaceC13467m.f75434G, cls);
            if (mo3049a().mo7353h(InterfaceC13467m.f75433F, null) == null) {
                m3061n(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: n */
        public C0656b m3061n(String str) {
            mo3049a().mo7586v(InterfaceC13467m.f75433F, str);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public C0656b m3062o(int i10) {
            mo3049a().mo7586v(InterfaceC1385k1.f6386k, Integer.valueOf(i10));
            return this;
        }

        public C0656b() {
            this(C1425u1.m7593b0());
        }
    }
}
