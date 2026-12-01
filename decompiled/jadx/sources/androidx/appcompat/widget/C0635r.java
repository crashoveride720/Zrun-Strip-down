package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import p470m1.InterfaceC15850e;

/* JADX INFO: renamed from: androidx.appcompat.widget.r */
/* JADX INFO: loaded from: classes.dex */
public class C0635r {

    /* JADX INFO: renamed from: c */
    public static final int[] f2724c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a */
    public final ProgressBar f2725a;

    /* JADX INFO: renamed from: b */
    public Bitmap f2726b;

    /* JADX INFO: renamed from: androidx.appcompat.widget.r$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m2753a(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i10) {
            layerDrawable2.setLayerGravity(i10, layerDrawable.getLayerGravity(i10));
            layerDrawable2.setLayerWidth(i10, layerDrawable.getLayerWidth(i10));
            layerDrawable2.setLayerHeight(i10, layerDrawable.getLayerHeight(i10));
            layerDrawable2.setLayerInsetLeft(i10, layerDrawable.getLayerInsetLeft(i10));
            layerDrawable2.setLayerInsetRight(i10, layerDrawable.getLayerInsetRight(i10));
            layerDrawable2.setLayerInsetTop(i10, layerDrawable.getLayerInsetTop(i10));
            layerDrawable2.setLayerInsetBottom(i10, layerDrawable.getLayerInsetBottom(i10));
            layerDrawable2.setLayerInsetStart(i10, layerDrawable.getLayerInsetStart(i10));
            layerDrawable2.setLayerInsetEnd(i10, layerDrawable.getLayerInsetEnd(i10));
        }
    }

    public C0635r(ProgressBar progressBar) {
        this.f2725a = progressBar;
    }

    /* JADX INFO: renamed from: a */
    public final Shape m2748a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m2749b() {
        return this.f2726b;
    }

    /* JADX INFO: renamed from: c */
    public void mo2750c(AttributeSet attributeSet, int i10) {
        C0646w0 c0646w0M2775v = C0646w0.m2775v(this.f2725a.getContext(), attributeSet, f2724c, i10, 0);
        Drawable drawableM2783h = c0646w0M2775v.m2783h(0);
        if (drawableM2783h != null) {
            this.f2725a.setIndeterminateDrawable(m2752e(drawableM2783h));
        }
        Drawable drawableM2783h2 = c0646w0M2775v.m2783h(1);
        if (drawableM2783h2 != null) {
            this.f2725a.setProgressDrawable(m2751d(drawableM2783h2, false));
        }
        c0646w0M2775v.m2796x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public Drawable m2751d(Drawable drawable, boolean z10) {
        if (drawable instanceof InterfaceC15850e) {
            InterfaceC15850e interfaceC15850e = (InterfaceC15850e) drawable;
            Drawable drawableM81082a = interfaceC15850e.m81082a();
            if (drawableM81082a != null) {
                interfaceC15850e.m81083b(m2751d(drawableM81082a, z10));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    int id2 = layerDrawable.getId(i10);
                    drawableArr[i10] = m2751d(layerDrawable.getDrawable(i10), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    layerDrawable2.setId(i11, layerDrawable.getId(i11));
                    a.m2753a(layerDrawable, layerDrawable2, i11);
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f2726b == null) {
                    this.f2726b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(m2748a());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z10 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m2752e(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i10 = 0; i10 < numberOfFrames; i10++) {
            Drawable drawableM2751d = m2751d(animationDrawable.getFrame(i10), true);
            drawableM2751d.setLevel(10000);
            animationDrawable2.addFrame(drawableM2751d, animationDrawable.getDuration(i10));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }
}
