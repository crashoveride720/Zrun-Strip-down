package p742y;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.C0669f;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0667d;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import p002a1.C0064c;
import p022b0.InterfaceC1389l1;
import p038c0.C2083q;
import p293e0.C13238n;
import p341g0.C13805a;
import p518og.InterfaceFutureC16850n;
import p566q1.C17544n;

/* JADX INFO: renamed from: y.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20328o0 implements InterfaceC1389l1.a {

    /* JADX INFO: renamed from: a */
    public C20318l0.a f100261a;

    /* JADX INFO: renamed from: b */
    public volatile int f100262b;

    /* JADX INFO: renamed from: c */
    public volatile int f100263c;

    /* JADX INFO: renamed from: e */
    public volatile boolean f100265e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f100266f;

    /* JADX INFO: renamed from: g */
    public Executor f100267g;

    /* JADX INFO: renamed from: h */
    public C0669f f100268h;

    /* JADX INFO: renamed from: i */
    public ImageWriter f100269i;

    /* JADX INFO: renamed from: n */
    public ByteBuffer f100274n;

    /* JADX INFO: renamed from: o */
    public ByteBuffer f100275o;

    /* JADX INFO: renamed from: p */
    public ByteBuffer f100276p;

    /* JADX INFO: renamed from: q */
    public ByteBuffer f100277q;

    /* JADX INFO: renamed from: d */
    public volatile int f100264d = 1;

    /* JADX INFO: renamed from: j */
    public Rect f100270j = new Rect();

    /* JADX INFO: renamed from: k */
    public Rect f100271k = new Rect();

    /* JADX INFO: renamed from: l */
    public Matrix f100272l = new Matrix();

    /* JADX INFO: renamed from: m */
    public Matrix f100273m = new Matrix();

    /* JADX INFO: renamed from: r */
    public final Object f100278r = new Object();

    /* JADX INFO: renamed from: s */
    public boolean f100279s = true;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m95920b(AbstractC20328o0 abstractC20328o0, InterfaceC0667d interfaceC0667d, Matrix matrix, InterfaceC0667d interfaceC0667d2, Rect rect, C20318l0.a aVar, C0064c.a aVar2) {
        if (!abstractC20328o0.f100279s) {
            aVar2.m267f(new C17544n("ImageAnalysis is detached"));
            return;
        }
        C20350v1 c20350v1 = new C20350v1(interfaceC0667d2, AbstractC20291e1.m95762d(interfaceC0667d.mo160e1().mo167b(), interfaceC0667d.mo160e1().getTimestamp(), abstractC20328o0.f100265e ? 0 : abstractC20328o0.f100262b, matrix));
        if (!rect.isEmpty()) {
            c20350v1.mo159V(rect);
        }
        aVar.mo76314b(c20350v1);
        aVar2.m264c(null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m95921c(final AbstractC20328o0 abstractC20328o0, Executor executor, final InterfaceC0667d interfaceC0667d, final Matrix matrix, final InterfaceC0667d interfaceC0667d2, final Rect rect, final C20318l0.a aVar, final C0064c.a aVar2) {
        abstractC20328o0.getClass();
        executor.execute(new Runnable() { // from class: y.n0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC20328o0.m95920b(this.f100252a, interfaceC0667d, matrix, interfaceC0667d2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    /* JADX INFO: renamed from: i */
    public static C0669f m95922i(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new C0669f(C20287d1.m95759a(i15, i10, i13, i14));
    }

    /* JADX INFO: renamed from: k */
    public static Matrix m95923k(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i10, i11), C2083q.f9556a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(C2083q.m8939c(new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i12, i13)));
        }
        return matrix;
    }

    /* JADX INFO: renamed from: l */
    public static Rect m95924l(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @Override // p022b0.InterfaceC1389l1.a
    /* JADX INFO: renamed from: a */
    public void mo47a(InterfaceC1389l1 interfaceC1389l1) {
        try {
            InterfaceC0667d interfaceC0667dMo3092d = mo3092d(interfaceC1389l1);
            if (interfaceC0667dMo3092d != null) {
                mo3094m(interfaceC0667dMo3092d);
            }
        } catch (IllegalStateException e10) {
            C20303h1.m95787d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC0667d mo3092d(InterfaceC1389l1 interfaceC1389l1);

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC16850n<Void> m95925e(final InterfaceC0667d interfaceC0667d) throws Throwable {
        Object obj;
        final Executor executor;
        final C20318l0.a aVar;
        boolean z10;
        C0669f c0669f;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        InterfaceC0667d interfaceC0667d2;
        InterfaceC0667d interfaceC0667dM3086m;
        int i10 = this.f100265e ? this.f100262b : 0;
        Object obj2 = this.f100278r;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f100267g;
                    aVar = this.f100261a;
                    z10 = this.f100265e && i10 != this.f100263c;
                    if (z10) {
                        m95930o(interfaceC0667d, i10);
                    }
                    if (this.f100265e) {
                        m95927h(interfaceC0667d);
                    }
                    try {
                        c0669f = this.f100268h;
                        try {
                            imageWriter = this.f100269i;
                            byteBuffer = this.f100274n;
                            try {
                                byteBuffer2 = this.f100275o;
                                byteBuffer3 = this.f100276p;
                                byteBuffer4 = this.f100277q;
                            } catch (Throwable th2) {
                                th = th2;
                                obj = obj2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    obj = obj2;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
        if (aVar == null || executor == null || !this.f100279s) {
            return C13238n.m71007n(new C17544n("No analyzer or executor currently set."));
        }
        if (c0669f == null) {
            interfaceC0667d2 = null;
        } else {
            if (this.f100264d == 2) {
                interfaceC0667dM3086m = ImageProcessingUtil.m3080g(interfaceC0667d, c0669f, byteBuffer, i10, this.f100266f);
            } else {
                if (this.f100264d == 1) {
                    if (this.f100266f) {
                        ImageProcessingUtil.m3076c(interfaceC0667d);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        interfaceC0667dM3086m = ImageProcessingUtil.m3086m(interfaceC0667d, c0669f, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                    }
                }
                interfaceC0667d2 = null;
            }
            interfaceC0667d2 = interfaceC0667dM3086m;
        }
        boolean z11 = interfaceC0667d2 == null;
        final InterfaceC0667d interfaceC0667d3 = z11 ? interfaceC0667d : interfaceC0667d2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f100278r) {
            if (z10 && !z11) {
                try {
                    m95929n(interfaceC0667d.getWidth(), interfaceC0667d.getHeight(), interfaceC0667d3.getWidth(), interfaceC0667d3.getHeight());
                } catch (Throwable th7) {
                    throw th7;
                }
            }
            this.f100263c = i10;
            rect.set(this.f100271k);
            matrix.set(this.f100273m);
        }
        return C0064c.m261a(new C0064c.c() { // from class: y.m0
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar2) {
                return AbstractC20328o0.m95921c(this.f100235a, executor, interfaceC0667d, matrix, interfaceC0667d3, rect, aVar, aVar2);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public void m95926f() {
        this.f100279s = true;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo3093g();

    /* JADX INFO: renamed from: h */
    public final void m95927h(InterfaceC0667d interfaceC0667d) {
        if (this.f100264d != 1) {
            if (this.f100264d == 2 && this.f100274n == null) {
                this.f100274n = ByteBuffer.allocateDirect(interfaceC0667d.getWidth() * interfaceC0667d.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.f100275o == null) {
            this.f100275o = ByteBuffer.allocateDirect(interfaceC0667d.getWidth() * interfaceC0667d.getHeight());
        }
        this.f100275o.position(0);
        if (this.f100276p == null) {
            this.f100276p = ByteBuffer.allocateDirect((interfaceC0667d.getWidth() * interfaceC0667d.getHeight()) / 4);
        }
        this.f100276p.position(0);
        if (this.f100277q == null) {
            this.f100277q = ByteBuffer.allocateDirect((interfaceC0667d.getWidth() * interfaceC0667d.getHeight()) / 4);
        }
        this.f100277q.position(0);
    }

    /* JADX INFO: renamed from: j */
    public void m95928j() {
        this.f100279s = false;
        mo3093g();
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo3094m(InterfaceC0667d interfaceC0667d);

    /* JADX INFO: renamed from: n */
    public final void m95929n(int i10, int i11, int i12, int i13) {
        Matrix matrixM95923k = m95923k(i10, i11, i12, i13, this.f100262b);
        this.f100271k = m95924l(this.f100270j, matrixM95923k);
        this.f100273m.setConcat(this.f100272l, matrixM95923k);
    }

    /* JADX INFO: renamed from: o */
    public final void m95930o(InterfaceC0667d interfaceC0667d, int i10) {
        C0669f c0669f = this.f100268h;
        if (c0669f == null) {
            return;
        }
        c0669f.m3113j();
        this.f100268h = m95922i(interfaceC0667d.getWidth(), interfaceC0667d.getHeight(), i10, this.f100268h.mo52c(), this.f100268h.mo55f());
        if (this.f100264d == 1) {
            ImageWriter imageWriter = this.f100269i;
            if (imageWriter != null) {
                C13805a.m73263a(imageWriter);
            }
            this.f100269i = C13805a.m73265c(this.f100268h.getSurface(), this.f100268h.mo55f());
        }
    }

    /* JADX INFO: renamed from: p */
    public void m95931p(Executor executor, C20318l0.a aVar) {
        if (aVar == null) {
            mo3093g();
        }
        synchronized (this.f100278r) {
            this.f100261a = aVar;
            this.f100267g = executor;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m95932q(boolean z10) {
        this.f100266f = z10;
    }

    /* JADX INFO: renamed from: r */
    public void m95933r(int i10) {
        this.f100264d = i10;
    }

    /* JADX INFO: renamed from: s */
    public void m95934s(boolean z10) {
        this.f100265e = z10;
    }

    /* JADX INFO: renamed from: t */
    public void m95935t(C0669f c0669f) {
        synchronized (this.f100278r) {
            this.f100268h = c0669f;
        }
    }

    /* JADX INFO: renamed from: u */
    public void m95936u(int i10) {
        this.f100262b = i10;
    }

    /* JADX INFO: renamed from: v */
    public void m95937v(Matrix matrix) {
        synchronized (this.f100278r) {
            this.f100272l = matrix;
            this.f100273m = new Matrix(this.f100272l);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m95938w(Rect rect) {
        synchronized (this.f100278r) {
            this.f100270j = rect;
            this.f100271k = new Rect(this.f100270j);
        }
    }
}
