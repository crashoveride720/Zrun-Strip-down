package com.baidu.navisdk.p159ui.flip;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.flip.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6708a extends Animation {

    /* JADX INFO: renamed from: a */
    private boolean f31698a;

    /* JADX INFO: renamed from: b */
    private float f31699b;

    /* JADX INFO: renamed from: c */
    private float f31700c;

    /* JADX INFO: renamed from: d */
    private float f31701d;

    /* JADX INFO: renamed from: e */
    private float f31702e;

    /* JADX INFO: renamed from: f */
    private Camera f31703f = new Camera();

    public C6708a(boolean z10, float f10, float f11) {
        this.f31698a = z10;
        this.f31699b = f10;
        this.f31700c = f11;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f10, Transformation transformation) {
        super.applyTransformation(f10, transformation);
        float f11 = this.f31699b;
        float f12 = f11 + ((this.f31700c - f11) * f10);
        Matrix matrix = transformation != null ? transformation.getMatrix() : null;
        this.f31703f.save();
        boolean z10 = this.f31698a;
        Camera camera = this.f31703f;
        if (z10) {
            camera.rotateY(f12);
        } else {
            camera.rotateX(f12);
        }
        this.f31703f.getMatrix(matrix);
        this.f31703f.restore();
        if (matrix != null) {
            matrix.preTranslate(-this.f31701d, -this.f31702e);
        }
        if (matrix != null) {
            matrix.postTranslate(this.f31701d, this.f31702e);
        }
    }

    @Override // android.view.animation.Animation
    public void initialize(int i10, int i11, int i12, int i13) {
        super.initialize(i10, i11, i12, i13);
        this.f31701d = i10 / 2;
        this.f31702e = i11 / 2;
    }
}
