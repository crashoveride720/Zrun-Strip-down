package p668v;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import p022b0.C1398n2;
import p564q.C17527a;
import p644u.C18916c;

/* JADX INFO: renamed from: v.o */
/* JADX INFO: loaded from: classes.dex */
public class C19159o {

    /* JADX INFO: renamed from: a */
    public static final Rational f96961a = new Rational(16, 9);

    /* JADX INFO: renamed from: a */
    public static boolean m92648a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    /* JADX INFO: renamed from: b */
    public static void m92649b(Size size, C1398n2.b bVar) {
        if (((PreviewPixelHDRnetQuirk) C18916c.m91908b(PreviewPixelHDRnetQuirk.class)) == null || m92648a(size, f96961a)) {
            return;
        }
        C17527a.a aVar = new C17527a.a();
        aVar.m85557f(CaptureRequest.TONEMAP_MODE, 2);
        bVar.m7454g(aVar.m85554c());
    }
}
