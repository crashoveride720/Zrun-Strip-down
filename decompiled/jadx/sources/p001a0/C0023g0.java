package p001a0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.InterfaceC0667d;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import p022b0.InterfaceC1431w;
import p038c0.C2072f;
import p038c0.C2083q;
import p318f0.C13457c;
import p401j0.C14711b;
import p425k0.AbstractC15126b0;
import p425k0.InterfaceC15124a0;
import p630t1.C18595i;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0023g0 implements InterfaceC15124a0<C0041p0.b, AbstractC15126b0<InterfaceC0667d>> {
    /* JADX INFO: renamed from: b */
    public static AbstractC15126b0<InterfaceC0667d> m85b(C0043q0 c0043q0, C2072f c2072f, InterfaceC0667d interfaceC0667d) {
        return AbstractC15126b0.m78210k(interfaceC0667d, c2072f, c0043q0.m120b(), c0043q0.m124f(), c0043q0.m125g(), m87d(interfaceC0667d));
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC15126b0<InterfaceC0667d> m86c(C0043q0 c0043q0, C2072f c2072f, InterfaceC0667d interfaceC0667d) {
        Size size = new Size(interfaceC0667d.getWidth(), interfaceC0667d.getHeight());
        int iM124f = c0043q0.m124f() - c2072f.m8874s();
        Size sizeM88e = m88e(iM124f, size);
        Matrix matrixM8940d = C2083q.m8940d(new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, size.getWidth(), size.getHeight()), new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, sizeM88e.getWidth(), sizeM88e.getHeight()), iM124f);
        return AbstractC15126b0.m78211l(interfaceC0667d, c2072f, sizeM88e, m89f(c0043q0.m120b(), matrixM8940d), c2072f.m8874s(), m90g(c0043q0.m125g(), matrixM8940d), m87d(interfaceC0667d));
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC1431w m87d(InterfaceC0667d interfaceC0667d) {
        return interfaceC0667d.mo160e1() instanceof C13457c ? ((C13457c) interfaceC0667d.mo160e1()).m72014d() : InterfaceC1431w.a.m7612k();
    }

    /* JADX INFO: renamed from: e */
    public static Size m88e(int i10, Size size) {
        return C2083q.m8945i(C2083q.m8957u(i10)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    /* JADX INFO: renamed from: f */
    public static Rect m89f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* JADX INFO: renamed from: g */
    public static Matrix m90g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // p425k0.InterfaceC15124a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC15126b0<InterfaceC0667d> apply(C0041p0.b bVar) throws C20355x0 {
        C2072f c2072fM8861j;
        InterfaceC0667d interfaceC0667dMo48a = bVar.mo48a();
        C0043q0 c0043q0Mo49b = bVar.mo49b();
        if (C14711b.m76408j(interfaceC0667dMo48a.getFormat())) {
            try {
                c2072fM8861j = C2072f.m8861j(interfaceC0667dMo48a);
                interfaceC0667dMo48a.mo162z0()[0].mo163q().rewind();
            } catch (IOException e10) {
                throw new C20355x0(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            c2072fM8861j = null;
        }
        if (!C0060z.f142g.m75365b(interfaceC0667dMo48a)) {
            return m85b(c0043q0Mo49b, c2072fM8861j, interfaceC0667dMo48a);
        }
        C18595i.m90008h(c2072fM8861j, "JPEG image must have exif.");
        return m86c(c0043q0Mo49b, c2072fM8861j, interfaceC0667dMo48a);
    }
}
