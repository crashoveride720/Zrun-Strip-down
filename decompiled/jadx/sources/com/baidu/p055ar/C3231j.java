package com.baidu.p055ar;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: renamed from: com.baidu.ar.j */
/* JADX INFO: loaded from: classes.dex */
public class C3231j {

    /* JADX INFO: renamed from: dT */
    private static final float[] f15294dT;

    /* JADX INFO: renamed from: ed */
    private static final short[] f15295ed = {0, 1, 2, 0, 2, 3};

    /* JADX INFO: renamed from: ee */
    private static final float[] f15296ee = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: ef */
    private static final float[] f15297ef = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: eg */
    private static final float[] f15298eg = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, 1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: dU */
    private FloatBuffer f15299dU;

    /* JADX INFO: renamed from: dV */
    private FloatBuffer f15300dV;

    /* JADX INFO: renamed from: dW */
    private ShortBuffer f15301dW;

    /* JADX INFO: renamed from: dX */
    private final int f15302dX;

    /* JADX INFO: renamed from: dY */
    private int f15303dY;

    /* JADX INFO: renamed from: dZ */
    private int f15304dZ;

    /* JADX INFO: renamed from: ea */
    private int f15305ea = -1;

    /* JADX INFO: renamed from: eb */
    private int f15306eb = -1;

    /* JADX INFO: renamed from: ec */
    private int f15307ec;

    /* JADX INFO: renamed from: eh */
    private int f15308eh;
    private int mHeight;
    private int mWidth;

    static {
        float[] fArr = new float[16];
        f15294dT = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x007c  */
    public C3231j(int i10, int i11) {
        String str;
        this.f15308eh = i10;
        float[] fArr = f15296ee;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        this.f15299dU = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr);
        this.f15299dU.position(0);
        short[] sArr = f15295ed;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(sArr.length * 2);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect2.asShortBuffer();
        this.f15301dW = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.put(sArr);
        this.f15301dW.position(0);
        float[] fArr2 = f15298eg;
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(fArr2.length * 4);
        byteBufferAllocateDirect3.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect3.asFloatBuffer();
        this.f15300dV = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(fArr2);
        this.f15300dV.position(0);
        int iM14230a = m14230a(35633, "attribute vec4 vPosition;\nuniform mat4 uMVPMatrix;uniform mat4 uTextureMatrix;\nattribute vec4 inputTextureCoordinate;\nvarying vec2 textureCoordinate;\nvoid main()\n{\n  gl_Position = uMVPMatrix * vPosition;\n  textureCoordinate = (uTextureMatrix * inputTextureCoordinate).xy;\n}");
        if (i11 == 0) {
            str = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;varying vec2 textureCoordinate;\nuniform samplerExternalOES s_texture;\nvoid main() {  gl_FragColor = texture2D( s_texture, textureCoordinate );\n}";
        } else if (i11 == 1) {
            str = "precision mediump float;\nuniform sampler2D s_texture;\nvarying vec2 textureCoordinate;\nvoid main()\n{\n  gl_FragColor = texture2D(s_texture, textureCoordinate);\n}";
        } else if (i11 != 2) {
            str = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;varying vec2 textureCoordinate;\nuniform samplerExternalOES s_texture;\nvoid main() {  gl_FragColor = texture2D( s_texture, textureCoordinate );\n}";
        } else {
            str = "precision mediump float;\nuniform sampler2D s_texture;\nvarying vec2 textureCoordinate;\nvoid main()\n{\n  vec4 vCameraColor = texture2D(s_texture, textureCoordinate);\n  float fGrayColor = (0.3*vCameraColor.r + 0.59*vCameraColor.g + 0.11*vCameraColor.b);\n  gl_FragColor = vec4(fGrayColor, fGrayColor, fGrayColor, 1.0);\n}";
        }
        int iM14230a2 = m14230a(35632, str);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f15302dX = iGlCreateProgram;
        GLES20.glAttachShader(iGlCreateProgram, iM14230a);
        GLES20.glAttachShader(iGlCreateProgram, iM14230a2);
        GLES20.glLinkProgram(iGlCreateProgram);
    }

    /* JADX INFO: renamed from: a */
    public void m14231a(float[] fArr, float[] fArr2, int i10, int i11) {
        if (fArr == null) {
            fArr = f15294dT;
        }
        if (fArr2 == null) {
            fArr2 = f15294dT;
        }
        GLES20.glBindFramebuffer(36160, i11);
        GLES20.glViewport(0, 0, this.mWidth, this.mHeight);
        GLES20.glClear(16384);
        GLES20.glClearColor(1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f);
        if (-1 == i10) {
            return;
        }
        GLES20.glUseProgram(this.f15302dX);
        this.f15305ea = GLES20.glGetUniformLocation(this.f15302dX, "uTextureMatrix");
        this.f15306eb = GLES20.glGetUniformLocation(this.f15302dX, "s_texture");
        this.f15307ec = GLES20.glGetUniformLocation(this.f15302dX, "uMVPMatrix");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.f15308eh, i10);
        GLES20.glUniform1i(this.f15306eb, 0);
        int i12 = this.f15307ec;
        if (i12 >= 0) {
            GLES20.glUniformMatrix4fv(i12, 1, false, fArr, 0);
        }
        int i13 = this.f15305ea;
        if (i13 >= 0) {
            GLES20.glUniformMatrix4fv(i13, 1, false, fArr2, 0);
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f15302dX, "vPosition");
        this.f15303dY = iGlGetAttribLocation;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(this.f15303dY, 2, 5126, false, 8, (Buffer) this.f15299dU);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f15302dX, "inputTextureCoordinate");
        this.f15304dZ = iGlGetAttribLocation2;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(this.f15304dZ, 2, 5126, false, 8, (Buffer) this.f15300dV);
        GLES20.glDrawElements(4, f15295ed.length, 5123, this.f15301dW);
        GLES20.glDisableVertexAttribArray(this.f15303dY);
        GLES20.glDisableVertexAttribArray(this.f15304dZ);
        GLES20.glBindTexture(this.f15308eh, 0);
        GLES20.glUseProgram(0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m14232c(int i10, int i11) {
        this.mWidth = i10;
        this.mHeight = i11;
    }

    /* JADX INFO: renamed from: a */
    private int m14230a(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }
}
