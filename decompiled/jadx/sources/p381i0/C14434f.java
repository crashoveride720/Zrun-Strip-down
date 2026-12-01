package p381i0;

import android.media.MediaCodec;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p022b0.AbstractC1440y0;
import p022b0.C1398n2;
import p356h0.C14085b;
import p742y.C20332p1;

/* JADX INFO: renamed from: i0.f */
/* JADX INFO: loaded from: classes.dex */
public class C14434f {

    /* JADX INFO: renamed from: a */
    public final boolean f79258a;

    public C14434f() {
        this.f79258a = C14085b.m74071b(SurfaceOrderQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m75369a(C14434f c14434f, C1398n2.f fVar, C1398n2.f fVar2) {
        c14434f.getClass();
        return c14434f.m75370b(fVar.mo7316f()) - c14434f.m75370b(fVar2.mo7316f());
    }

    /* JADX INFO: renamed from: b */
    public final int m75370b(AbstractC1440y0 abstractC1440y0) {
        if (abstractC1440y0.m7634g() == MediaCodec.class) {
            return 2;
        }
        return abstractC1440y0.m7634g() == C20332p1.class ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    public void m75371c(List<C1398n2.f> list) {
        if (this.f79258a) {
            Collections.sort(list, new Comparator() { // from class: i0.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C14434f.m75369a(this.f79257a, (C1398n2.f) obj, (C1398n2.f) obj2);
                }
            });
        }
    }
}
