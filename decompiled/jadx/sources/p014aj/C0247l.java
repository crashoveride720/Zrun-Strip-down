package p014aj;

import android.widget.ImageView;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: aj.l */
/* JADX INFO: loaded from: classes2.dex */
public class C0247l {

    /* JADX INFO: renamed from: aj.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1001a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f1001a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1238a(float f10, float f11, float f12) {
        if (f10 >= f11) {
            C16412h0.m82600a("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else {
            if (f11 < f12) {
                return;
            }
            C16412h0.m82600a("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m1239b(int i10) {
        return (i10 & 65280) >> 8;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1240c(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m1241d(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (a.f1001a[scaleType.ordinal()] != 1) {
            return true;
        }
        C18248r0.m88772a("Matrix scale type is not supported");
        return false;
    }
}
