package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7292u;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7532f extends GLSurfaceView implements InterfaceC7544i {

    /* JADX INFO: renamed from: a */
    public C7533g f36230a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7544i.a f36231b;

    /* JADX INFO: renamed from: c */
    private boolean f36232c;

    /* JADX INFO: renamed from: d */
    private Bitmap f36233d;

    /* JADX INFO: renamed from: e */
    private SurfaceHolder f36234e;

    public C7532f(Context context) {
        super(context);
        this.f36232c = true;
        boolean z10 = C5044f.m23195c().f24145p.f24418e;
        this.f36232c = z10;
        if (z10) {
            setEGLContextFactory(new C7529c());
        }
        this.f36234e = getHolder();
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "Constructor: --> ");
        setEGLContextClientVersion(2);
        getHolder().setFormat(-2);
        setZOrderOnTop(true);
        setZOrderMediaOverlay(true);
        try {
            try {
                if (C7292u.m38306a(8, 8, 8, 8, 24, 0)) {
                    setEGLConfigChooser(8, 8, 8, 8, 24, 0);
                } else {
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused) {
                setEGLConfigChooser(true);
            }
        } catch (IllegalArgumentException unused2) {
        }
        m39952a();
    }

    /* JADX INFO: renamed from: a */
    public void m39952a() {
        C7533g c7533g = new C7533g();
        this.f36230a = c7533g;
        setRenderer(c7533g);
        setRenderMode(1);
        if (this.f36234e.lockCanvas(null) != null || C4820j.m21710e()) {
            return;
        }
        this.f36230a.m39954a(true);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public void awakeDrawWaitEvent() {
        C7533g c7533g = this.f36230a;
        if (c7533g != null) {
            c7533g.m39953a();
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public Bitmap getWindowBitmap() {
        SurfaceHolder surfaceHolder = this.f36234e;
        if (surfaceHolder == null) {
            LogUtil.out("CommonWindowLife-SurfaceView", "mSurfaceHolder == null");
            return null;
        }
        Canvas canvasLockCanvas = surfaceHolder.lockCanvas(null);
        if (canvasLockCanvas == null) {
            LogUtil.out("CommonWindowLife-SurfaceView", "canvas == null");
            return C4658d.m20926g().f22226c;
        }
        if (this.f36233d == null) {
            this.f36233d = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap = this.f36233d;
        if (bitmap == null) {
            this.f36234e.unlockCanvasAndPost(canvasLockCanvas);
            LogUtil.out("CommonWindowLife-SurfaceView", "mWindowBitmap == null");
            return null;
        }
        canvasLockCanvas.setBitmap(bitmap);
        draw(canvasLockCanvas);
        this.f36234e.unlockCanvasAndPost(canvasLockCanvas);
        StringBuilder sb2 = new StringBuilder("mWindowBitmap == ----");
        sb2.append(this.f36233d == null);
        LogUtil.out("CommonWindowLife-SurfaceView", sb2.toString());
        return this.f36233d;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "onAttachedToWindow:  --> ");
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        awakeDrawWaitEvent();
        super.onDetachedFromWindow();
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "onDetachedFromWindow:  --> ");
        InterfaceC7544i.a aVar = this.f36231b;
        if (aVar != null) {
            aVar.mo36049a(this);
        }
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "onPause:  --> ");
        super.onPause();
        awakeDrawWaitEvent();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "onResume:  --> ");
        super.onResume();
        awakeDrawWaitEvent();
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public void setDetachWindowListener(InterfaceC7544i.a aVar) {
        this.f36231b = aVar;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "surfaceChanged:  --> ");
        super.surfaceChanged(surfaceHolder, i10, i11, i12);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "surfaceCreated:  --> ");
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C7533g c7533g;
        LogUtil.m37974e("CommonWindowLife-SurfaceView", "surfaceDestroyed:  --> ");
        super.surfaceDestroyed(surfaceHolder);
        if (this.f36232c || (c7533g = this.f36230a) == null) {
            return;
        }
        c7533g.m39955b();
    }
}
