package com.baidu.p055ar.camera;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.p259uc.crashsdk.export.LogType;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class DuMixRenderer implements GLSurfaceView.Renderer {
    private static final String TAG = "DuMixRenderer";

    /* JADX INFO: renamed from: cx */
    private SurfaceTexture f14470cx;

    /* JADX INFO: renamed from: ng */
    private DuMixDrawer f14472ng;

    /* JADX INFO: renamed from: nh */
    private SurfaceTexture f14473nh;

    /* JADX INFO: renamed from: nj */
    private InterfaceC3022a f14475nj;

    /* JADX INFO: renamed from: nf */
    private int f14471nf = -1;

    /* JADX INFO: renamed from: ni */
    private int f14474ni = -1;

    /* JADX INFO: renamed from: nk */
    private boolean f14476nk = true;

    /* JADX INFO: renamed from: com.baidu.ar.camera.DuMixRenderer$a */
    public interface InterfaceC3022a {
        /* JADX INFO: renamed from: a */
        void mo13319a(SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2);

        void onSurfaceChanged(int i10, int i11);
    }

    public DuMixRenderer(InterfaceC3022a interfaceC3022a) {
        this.f14475nj = interfaceC3022a;
    }

    /* JADX INFO: renamed from: c */
    private int m13317c(int i10) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(i10, iArr[0]);
        GLES20.glTexParameterf(i10, 10241, 9729.0f);
        GLES20.glTexParameterf(i10, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameteri(i10, 10242, 33071);
        GLES20.glTexParameteri(i10, 10243, 33071);
        return iArr[0];
    }

    /* JADX INFO: renamed from: cA */
    private void m13318cA() {
        if (this.f14476nk) {
            try {
                this.f14473nh.detachFromGLContext();
            } catch (Exception e10) {
                Log.e(TAG, "onSurfaceChanged attachToGLContext error!!!");
                e10.printStackTrace();
            }
            try {
                this.f14470cx.detachFromGLContext();
            } catch (Exception e11) {
                Log.e(TAG, "onSurfaceChanged attachToGLContext error!!!");
                e11.printStackTrace();
            }
            try {
                this.f14473nh.attachToGLContext(this.f14474ni);
            } catch (Exception e12) {
                Log.e(TAG, "onSurfaceChanged attachToGLContext error!!!");
                e12.printStackTrace();
            }
            this.f14476nk = false;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        m13318cA();
        GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GLES20.glClear(LogType.UNEXP_RESTART);
        try {
            SurfaceTexture surfaceTexture = this.f14473nh;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
                float[] fArr = new float[16];
                this.f14473nh.getTransformMatrix(fArr);
                this.f14472ng.draw(fArr);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        GLES20.glViewport(0, 0, i10, i11);
        InterfaceC3022a interfaceC3022a = this.f14475nj;
        if (interfaceC3022a != null) {
            interfaceC3022a.onSurfaceChanged(i10, i11);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f14471nf = m13317c(3553);
        this.f14470cx = new SurfaceTexture(this.f14471nf);
        this.f14474ni = m13317c(3553);
        this.f14473nh = new SurfaceTexture(this.f14474ni);
        this.f14472ng = new DuMixDrawer(this.f14474ni, 3553);
        InterfaceC3022a interfaceC3022a = this.f14475nj;
        if (interfaceC3022a != null) {
            interfaceC3022a.mo13319a(this.f14470cx, this.f14473nh);
        }
    }

    public void release() {
        this.f14472ng = null;
        SurfaceTexture surfaceTexture = this.f14470cx;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f14470cx = null;
        }
        SurfaceTexture surfaceTexture2 = this.f14473nh;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
            this.f14473nh = null;
        }
        this.f14475nj = null;
    }
}
