package com.baidu.p055ar;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.Log;
import com.baidu.p055ar.arrender.Texture;
import com.baidu.p055ar.bean.Size;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.p259uc.crashsdk.export.LogType;
import com.zijun.voicelib.llm.LlmConfig;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.baidu.ar.k */
/* JADX INFO: loaded from: classes.dex */
public class C3258k implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: ei */
    private Texture f15444ei;

    /* JADX INFO: renamed from: ej */
    private C3231j f15445ej;

    /* JADX INFO: renamed from: ek */
    private float[] f15446ek;

    /* JADX INFO: renamed from: el */
    private float[] f15447el;

    /* JADX INFO: renamed from: em */
    private C3231j f15448em;

    /* JADX INFO: renamed from: en */
    private SurfaceTexture f15449en;

    /* JADX INFO: renamed from: eo */
    private int f15450eo = -1;

    /* JADX INFO: renamed from: ep */
    private boolean f15451ep = true;

    /* JADX INFO: renamed from: eq */
    private boolean f15452eq = false;

    /* JADX INFO: renamed from: er */
    private a f15453er;

    /* JADX INFO: renamed from: es */
    private int f15454es;

    /* JADX INFO: renamed from: et */
    private int f15455et;
    private int mWindowHeight;
    private int mWindowWidth;

    /* JADX INFO: renamed from: com.baidu.ar.k$a */
    public interface a {
        void onDrawFrame();

        void onSurfaceChanged(int i10, int i11);

        void onSurfaceCreated(Texture texture);

        void onSurfaceCreated(Texture texture, SurfaceTexture surfaceTexture, int i10, int i11);
    }

    /* JADX INFO: renamed from: a */
    private Size m14346a(int i10, int i11, int i12, int i13) {
        Size size = new Size(i10, i11);
        if (i10 > 0 && i11 > 0 && i12 > 0 && i13 > 0) {
            float f10 = i10;
            float f11 = i11;
            float f12 = f10 / f11;
            float f13 = i12 / i13;
            if (f12 > f13) {
                size.setWidth((int) (f11 * f13));
                size.setHeight(i11);
                return size;
            }
            if (f12 < f13) {
                size.setWidth(i10);
                size.setHeight((int) (f10 / f13));
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: c */
    private int m14347c(int i10) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(i10, iArr[0]);
        GLES20.glTexParameterf(i10, 10241, 9729.0f);
        GLES20.glTexParameterf(i10, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameteri(i10, 10242, 33071);
        GLES20.glTexParameteri(i10, 10243, 33071);
        return iArr[0];
    }

    /* JADX INFO: renamed from: b */
    public void m14349b(int i10, int i11) {
        this.f15454es = i10;
        this.f15455et = i11;
    }

    /* JADX INFO: renamed from: g */
    public void m14350g(boolean z10) {
        this.f15452eq = z10;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GLES20.glClear(LogType.UNEXP_RESTART);
        a aVar = this.f15453er;
        if (aVar != null) {
            aVar.onDrawFrame();
        }
        try {
            if (this.f15452eq) {
                SurfaceTexture surfaceTexture = this.f15449en;
                if (surfaceTexture == null || this.f15450eo <= -1) {
                    return;
                }
                surfaceTexture.updateTexImage();
                this.f15448em.m14231a(null, null, this.f15450eo, 0);
                return;
            }
            if (this.f15444ei != null) {
                if (this.f15447el == null) {
                    float[] fArr = new float[16];
                    this.f15447el = fArr;
                    Matrix.setIdentityM(fArr, 0);
                    Matrix.scaleM(this.f15447el, 0, (((this.f15454es / m14346a(this.f15455et, this.f15454es, this.mWindowWidth, this.mWindowHeight).getWidth()) - 1.0f) / 2.0f) + 1.0f, 1.0f, 1.0f);
                }
                if (this.f15446ek == null) {
                    float[] fArr2 = new float[16];
                    this.f15446ek = fArr2;
                    Matrix.setIdentityM(fArr2, 0);
                    Matrix.rotateM(this.f15446ek, 0, 270.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
                    Matrix.translateM(this.f15446ek, 0, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                }
                this.f15445ej.m14231a(this.f15447el, this.f15446ek, this.f15444ei.getId(), 0);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        Log.d("VpasRenderer", "onSurfaceChanged() width * " + i10 + " * " + i11);
        GLES20.glViewport(0, 0, i10, i11);
        this.mWindowWidth = i10;
        this.mWindowHeight = i11;
        C3231j c3231j = this.f15445ej;
        if (c3231j != null) {
            c3231j.m14232c(i10, i11);
        }
        C3231j c3231j2 = this.f15448em;
        if (c3231j2 != null) {
            c3231j2.m14232c(i10, i11);
        }
        a aVar = this.f15453er;
        if (aVar != null) {
            if (!this.f15451ep) {
                aVar.onSurfaceChanged(i10, i11);
            } else {
                aVar.onSurfaceCreated(this.f15444ei, this.f15449en, i10, i11);
                this.f15451ep = false;
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        Log.d("VpasRenderer", "onSurfaceCreated()");
        this.f15444ei = new Texture(m14347c(36197), 36197);
        this.f15445ej = new C3231j(36197, 0);
        this.f15450eo = m14347c(36197);
        this.f15449en = new SurfaceTexture(this.f15450eo);
        this.f15448em = new C3231j(36197, 0);
        a aVar = this.f15453er;
        if (aVar != null) {
            aVar.onSurfaceCreated(this.f15444ei);
        }
    }

    public void release() {
        this.f15445ej = null;
        this.f15448em = null;
        this.f15444ei = null;
        SurfaceTexture surfaceTexture = this.f15449en;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f15449en = null;
        }
        this.f15446ek = null;
        this.f15447el = null;
        this.f15453er = null;
    }

    /* JADX INFO: renamed from: a */
    public void m14348a(a aVar) {
        this.f15453er = aVar;
    }
}
