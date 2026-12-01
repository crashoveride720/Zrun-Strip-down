package com.baidu.navisdk.widget.photoview;

import android.widget.ImageView;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.l */
/* JADX INFO: loaded from: classes3.dex */
class C7464l {

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f35745a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f35745a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m39313a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (a.f35745a[scaleType.ordinal()] != 1) {
            return true;
        }
        C18248r0.m88772a("Matrix scale type is not supported");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m39312a(float f10, float f11, float f12) {
        if (f10 >= f11) {
            C16412h0.m82600a("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else {
            if (f11 < f12) {
                return;
            }
            C16412h0.m82600a("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m39314a(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* JADX INFO: renamed from: a */
    public static int m39311a(int i10) {
        return (i10 & 65280) >> 8;
    }
}
