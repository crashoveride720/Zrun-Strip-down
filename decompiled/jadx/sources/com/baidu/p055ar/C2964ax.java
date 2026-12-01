package com.baidu.p055ar;

import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;

/* JADX INFO: renamed from: com.baidu.ar.ax */
/* JADX INFO: loaded from: classes.dex */
public class C2964ax {
    private static final String TAG = "ax";

    /* JADX INFO: renamed from: ga */
    private SurfaceTexture f14162ga;

    /* JADX INFO: renamed from: iJ */
    private Surface f14165iJ;

    /* JADX INFO: renamed from: iK */
    private Canvas f14166iK;
    public int mTextureId;

    /* JADX INFO: renamed from: iH */
    private int f14163iH = 500;

    /* JADX INFO: renamed from: iI */
    private int f14164iI = 500;

    /* JADX INFO: renamed from: iL */
    private boolean f14167iL = true;

    /* JADX INFO: renamed from: a */
    public Surface m13065a(int i10, int i11, int i12) {
        this.mTextureId = i10;
        this.f14162ga = new SurfaceTexture(i10);
        m13067h(i11, i12);
        Surface surface = new Surface(this.f14162ga);
        this.f14165iJ = surface;
        return surface;
    }

    /* JADX INFO: renamed from: bk */
    public void m13066bk() {
        Canvas canvas = this.f14166iK;
        if (canvas != null) {
            this.f14165iJ.unlockCanvasAndPost(canvas);
        }
        this.f14166iK = null;
    }

    /* JADX INFO: renamed from: h */
    public void m13067h(int i10, int i11) {
        this.f14163iH = i10;
        this.f14164iI = i11;
        this.f14162ga.setDefaultBufferSize(i10, i11);
    }

    public Canvas lockCanvas() {
        this.f14166iK = null;
        Surface surface = this.f14165iJ;
        if (surface != null) {
            try {
                this.f14166iK = surface.lockCanvas(null);
            } catch (Exception e10) {
                Log.e(TAG, "error while rendering view to gl: " + e10);
            }
        }
        return this.f14166iK;
    }

    public void release() {
        Surface surface = this.f14165iJ;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.f14162ga;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.f14165iJ = null;
        this.f14162ga = null;
    }

    public void update() {
        try {
            this.f14162ga.updateTexImage();
        } catch (Exception e10) {
            Log.e(TAG, "error while update view to gl: " + e10);
        }
    }
}
