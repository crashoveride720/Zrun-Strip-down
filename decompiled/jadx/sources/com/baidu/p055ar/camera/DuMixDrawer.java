package com.baidu.p055ar.camera;

import android.opengl.GLES20;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class DuMixDrawer {

    /* JADX INFO: renamed from: nb */
    private static float[] f14452nb = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: nc */
    private static float[] f14453nc = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, 1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: dX */
    private int f14454dX;

    /* JADX INFO: renamed from: mS */
    private FloatBuffer f14459mS;

    /* JADX INFO: renamed from: mT */
    private FloatBuffer f14460mT;

    /* JADX INFO: renamed from: mV */
    private ShortBuffer f14462mV;

    /* JADX INFO: renamed from: nd */
    private int f14468nd;

    /* JADX INFO: renamed from: ne */
    private int f14469ne;

    /* JADX INFO: renamed from: mQ */
    private final String f14457mQ = "attribute vec4 vPosition;uniform mat4 uMVPMatrix;attribute vec2 inputTextureCoordinate;varying vec2 textureCoordinate;void main(){gl_Position = uMVPMatrix * vPosition;textureCoordinate = inputTextureCoordinate;}";

    /* JADX INFO: renamed from: mR */
    private final String f14458mR = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;varying vec2 textureCoordinate;\nuniform samplerExternalOES inputTexture;\nvoid main() {  gl_FragColor = texture2D( inputTexture, textureCoordinate );\n}";

    /* JADX INFO: renamed from: mU */
    private int[] f14461mU = new int[1];

    /* JADX INFO: renamed from: mW */
    private int[] f14463mW = new int[1];

    /* JADX INFO: renamed from: dY */
    private int f14455dY = -1;

    /* JADX INFO: renamed from: dZ */
    private int f14456dZ = -1;

    /* JADX INFO: renamed from: mX */
    private int f14464mX = -1;

    /* JADX INFO: renamed from: mY */
    private int f14465mY = -1;

    /* JADX INFO: renamed from: mZ */
    private short[] f14466mZ = {0, 1, 2, 0, 2, 3};

    /* JADX INFO: renamed from: na */
    private final int f14467na = 8;

    public DuMixDrawer(int i10, int i11) {
        this.f14468nd = i10;
        this.f14469ne = i11;
        m13316cz();
    }

    /* JADX INFO: renamed from: a */
    private int m13315a(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }

    /* JADX INFO: renamed from: cz */
    private void m13316cz() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(f14452nb.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        this.f14459mS = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(f14452nb);
        this.f14459mS.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(f14453nc.length * 4);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        this.f14460mT = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(f14453nc);
        this.f14460mT.position(0);
        GLES20.glGenBuffers(1, this.f14461mU, 0);
        GLES20.glBindBuffer(34962, this.f14461mU[0]);
        GLES20.glBufferData(34962, (f14452nb.length * 4) + (f14453nc.length * 4), null, 35044);
        GLES20.glBufferSubData(34962, 0, f14452nb.length * 4, this.f14459mS);
        GLES20.glBufferSubData(34962, f14452nb.length * 4, f14453nc.length * 4, this.f14460mT);
        GLES20.glBindBuffer(34962, 0);
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(this.f14466mZ.length * 2);
        byteBufferAllocateDirect3.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect3.asShortBuffer();
        this.f14462mV = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.put(this.f14466mZ);
        this.f14462mV.position(0);
        GLES20.glGenBuffers(1, this.f14463mW, 0);
        GLES20.glBindBuffer(34963, this.f14463mW[0]);
        GLES20.glBufferData(34963, this.f14466mZ.length * 2, null, 35044);
        GLES20.glBufferSubData(34963, 0, this.f14466mZ.length * 2, this.f14462mV);
        GLES20.glBindBuffer(34963, 0);
        int iM13315a = m13315a(35633, "attribute vec4 vPosition;uniform mat4 uMVPMatrix;attribute vec2 inputTextureCoordinate;varying vec2 textureCoordinate;void main(){gl_Position = uMVPMatrix * vPosition;textureCoordinate = inputTextureCoordinate;}");
        int iM13315a2 = m13315a(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;varying vec2 textureCoordinate;\nuniform samplerExternalOES inputTexture;\nvoid main() {  gl_FragColor = texture2D( inputTexture, textureCoordinate );\n}");
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f14454dX = iGlCreateProgram;
        GLES20.glAttachShader(iGlCreateProgram, iM13315a);
        GLES20.glAttachShader(this.f14454dX, iM13315a2);
        GLES20.glLinkProgram(this.f14454dX);
        GLES20.glUseProgram(this.f14454dX);
    }

    public void destroyGL() {
        GLES20.glUseProgram(0);
        GLES20.glFinish();
        GLES20.glDisableVertexAttribArray(this.f14455dY);
        GLES20.glDisableVertexAttribArray(this.f14456dZ);
        int[] iArr = this.f14461mU;
        GLES20.glDeleteBuffers(iArr.length, iArr, 0);
        int[] iArr2 = this.f14463mW;
        GLES20.glDeleteBuffers(iArr2.length, iArr2, 0);
    }

    public void draw(float[] fArr) {
        if (this.f14465mY == -1) {
            this.f14465mY = GLES20.glGetUniformLocation(this.f14454dX, "inputTexture");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.f14469ne, this.f14468nd);
            GLES20.glUniform1i(this.f14465mY, 0);
        }
        if (this.f14464mX == -1) {
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f14454dX, "uMVPMatrix");
            this.f14464mX = iGlGetUniformLocation;
            GLES20.glUniformMatrix4fv(iGlGetUniformLocation, 1, false, fArr, 0);
        }
        if (this.f14455dY == -1 || this.f14456dZ == -1) {
            GLES20.glBindBuffer(34962, this.f14461mU[0]);
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f14454dX, "vPosition");
            this.f14455dY = iGlGetAttribLocation;
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
            GLES20.glVertexAttribPointer(this.f14455dY, 2, 5126, false, 8, 0);
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f14454dX, "inputTextureCoordinate");
            this.f14456dZ = iGlGetAttribLocation2;
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
            GLES20.glVertexAttribPointer(this.f14456dZ, 2, 5126, false, 8, f14452nb.length * 4);
            GLES20.glBindBuffer(34962, 0);
        }
        GLES20.glBindBuffer(34963, this.f14463mW[0]);
        GLES20.glDrawElements(4, this.f14466mZ.length, 5123, 0);
        GLES20.glBindBuffer(34963, 0);
    }
}
