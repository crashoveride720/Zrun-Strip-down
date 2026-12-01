package p425k0;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import p002a1.C0064c;
import p022b0.InterfaceC1368g0;
import p038c0.C2079m;
import p038c0.C2083q;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;
import p742y.InterfaceC20356x1;

/* JADX INFO: renamed from: k0.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15156q0 implements InterfaceC20356x1 {

    /* JADX INFO: renamed from: b */
    public final Surface f81875b;

    /* JADX INFO: renamed from: c */
    public final int f81876c;

    /* JADX INFO: renamed from: d */
    public final int f81877d;

    /* JADX INFO: renamed from: e */
    public final Size f81878e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20356x1.a f81879f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20356x1.a f81880g;

    /* JADX INFO: renamed from: h */
    public final float[] f81881h;

    /* JADX INFO: renamed from: i */
    public final float[] f81882i;

    /* JADX INFO: renamed from: j */
    public final float[] f81883j;

    /* JADX INFO: renamed from: k */
    public final float[] f81884k;

    /* JADX INFO: renamed from: l */
    public InterfaceC18587a<InterfaceC20356x1.b> f81885l;

    /* JADX INFO: renamed from: m */
    public Executor f81886m;

    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC16850n<Void> f81889p;

    /* JADX INFO: renamed from: q */
    public C0064c.a<Void> f81890q;

    /* JADX INFO: renamed from: r */
    public Matrix f81891r;

    /* JADX INFO: renamed from: a */
    public final Object f81874a = new Object();

    /* JADX INFO: renamed from: n */
    public boolean f81887n = false;

    /* JADX INFO: renamed from: o */
    public boolean f81888o = false;

    public C15156q0(Surface surface, int i10, int i11, Size size, InterfaceC20356x1.a aVar, InterfaceC20356x1.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f81881h = fArr;
        float[] fArr2 = new float[16];
        this.f81882i = fArr2;
        float[] fArr3 = new float[16];
        this.f81883j = fArr3;
        float[] fArr4 = new float[16];
        this.f81884k = fArr4;
        this.f81875b = surface;
        this.f81876c = i10;
        this.f81877d = i11;
        this.f81878e = size;
        this.f81879f = aVar;
        this.f81880g = aVar2;
        this.f81891r = matrix;
        m78251e(fArr, fArr3, aVar);
        m78251e(fArr2, fArr4, aVar2);
        this.f81889p = C0064c.m261a(new C0064c.c() { // from class: k0.o0
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar3) {
                return C15156q0.m78249c(this.f81865a, aVar3);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m78249c(C15156q0 c15156q0, C0064c.a aVar) {
        c15156q0.f81890q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m78250d(C15156q0 c15156q0, AtomicReference atomicReference) {
        c15156q0.getClass();
        ((InterfaceC18587a) atomicReference.get()).accept(InterfaceC20356x1.b.m95992c(0, c15156q0));
    }

    /* JADX INFO: renamed from: e */
    public static void m78251e(float[] fArr, float[] fArr2, InterfaceC20356x1.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        C2079m.m8930d(fArr, 0.5f);
        C2079m.m8929c(fArr, aVar.mo95783e(), 0.5f, 0.5f);
        if (aVar.mo95782d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeM8951o = C2083q.m8951o(aVar.mo95781c(), aVar.mo95783e());
        Matrix matrixM8941e = C2083q.m8941e(C2083q.m8954r(aVar.mo95781c()), C2083q.m8954r(sizeM8951o), aVar.mo95783e(), aVar.mo95782d());
        RectF rectF = new RectF(aVar.mo95780b());
        matrixM8941e.mapRect(rectF);
        float width = rectF.left / sizeM8951o.getWidth();
        float height = ((sizeM8951o.getHeight() - rectF.height()) - rectF.top) / sizeM8951o.getHeight();
        float fWidth = rectF.width() / sizeM8951o.getWidth();
        float fHeight = rectF.height() / sizeM8951o.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, LlmConfig.TEMPERATURE_MIN);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        m78252g(fArr2, aVar.mo95779a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    /* JADX INFO: renamed from: g */
    public static void m78252g(float[] fArr, InterfaceC1368g0 interfaceC1368g0) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        C2079m.m8930d(fArr, 0.5f);
        if (interfaceC1368g0 != null) {
            C18595i.m90010j(interfaceC1368g0.mo7302o(), "Camera has no transform.");
            C2079m.m8929c(fArr, interfaceC1368g0.mo7292b().mo7282a(), 0.5f, 0.5f);
            if (interfaceC1368g0.m7300m()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    @Override // p742y.InterfaceC20356x1
    /* JADX INFO: renamed from: D0 */
    public void mo78253D0(float[] fArr, float[] fArr2) {
        mo78257o(fArr, fArr2, true);
    }

    @Override // p742y.InterfaceC20356x1
    /* JADX INFO: renamed from: F0 */
    public Surface mo78254F0(Executor executor, InterfaceC18587a<InterfaceC20356x1.b> interfaceC18587a) {
        boolean z10;
        synchronized (this.f81874a) {
            this.f81886m = executor;
            this.f81885l = interfaceC18587a;
            z10 = this.f81887n;
        }
        if (z10) {
            m78256k();
        }
        return this.f81875b;
    }

    @Override // p742y.InterfaceC20356x1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f81874a) {
            try {
                if (!this.f81888o) {
                    this.f81888o = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f81890q.m264c(null);
    }

    @Override // p742y.InterfaceC20356x1
    public int getFormat() {
        return this.f81877d;
    }

    @Override // p742y.InterfaceC20356x1
    public Size getSize() {
        return this.f81878e;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC16850n<Void> m78255j() {
        return this.f81889p;
    }

    /* JADX INFO: renamed from: k */
    public void m78256k() {
        Executor executor;
        InterfaceC18587a<InterfaceC20356x1.b> interfaceC18587a;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f81874a) {
            try {
                if (this.f81886m == null || (interfaceC18587a = this.f81885l) == null) {
                    this.f81887n = true;
                } else if (!this.f81888o) {
                    atomicReference.set(interfaceC18587a);
                    executor = this.f81886m;
                    this.f81887n = false;
                }
                executor = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: k0.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C15156q0.m78250d(this.f81868a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C20303h1.m95785b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }

    @Override // p742y.InterfaceC20356x1
    /* JADX INFO: renamed from: o */
    public void mo78257o(float[] fArr, float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.f81881h : this.f81882i, 0);
    }
}
