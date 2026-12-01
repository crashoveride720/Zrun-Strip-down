package p716x0;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: x0.e */
/* JADX INFO: loaded from: classes.dex */
public class C19821e extends Drawable {

    /* JADX INFO: renamed from: a */
    public static final double f98625a = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    public static float m94488a(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) f10) + ((1.0d - f98625a) * ((double) f11))) : f10;
    }

    /* JADX INFO: renamed from: b */
    public static float m94489b(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) (f10 * 1.5f)) + ((1.0d - f98625a) * ((double) f11))) : f10 * 1.5f;
    }
}
