package com.baidu.p055ar.npc;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class RendererUtils {
    private static final int FLOAT_SIZE_BYTES = 4;
    private static final String FRAGMENT_SHADER = "precision mediump float;\nuniform sampler2D tex_sampler;\nvarying vec2 v_texcoord;\nvoid main() {\n  gl_FragColor = texture2D(tex_sampler, v_texcoord);\n}\n";
    private static final String VERTEX_SHADER = "attribute vec4 a_position;\nattribute vec2 a_texcoord;\nvarying vec2 v_texcoord;\nvoid main() {\n  gl_Position = a_position;\n  v_texcoord = a_texcoord;\n}\n";
    private static final float[] TEX_VERTICES = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, 1.0f};
    private static final float[] POS_VERTICES = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    public static class RenderContext {
        private int posCoordHandle;
        private FloatBuffer posVertices;
        private int shaderProgram;
        private int texCoordHandle;
        private int texSamplerHandle;
        private FloatBuffer texVertices;
    }

    public static int createFBO(int i10, int i11, int i12, int i13) {
        int[] iArr = new int[1];
        GLES20.glGenRenderbuffers(1, iArr, 0);
        GLES20.glBindRenderbuffer(36161, iArr[0]);
        GLES20.glRenderbufferStorage(36161, i13, i11, i12);
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i10, 0);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, iArr[0]);
        GLES20.glBindFramebuffer(36160, 0);
        return iArr2[0];
    }

    public static RenderContext createProgram() {
        int iLoadShader;
        int iLoadShader2 = loadShader(35633, VERTEX_SHADER);
        if (iLoadShader2 == 0 || (iLoadShader = loadShader(35632, FRAGMENT_SHADER)) == 0) {
            return null;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram);
                GLES20.glDeleteProgram(iGlCreateProgram);
                C3389a.m14818a("Could not link program: ", strGlGetProgramInfoLog);
                return null;
            }
        }
        RenderContext renderContext = new RenderContext();
        renderContext.texSamplerHandle = GLES20.glGetUniformLocation(iGlCreateProgram, "tex_sampler");
        renderContext.texCoordHandle = GLES20.glGetAttribLocation(iGlCreateProgram, "a_texcoord");
        renderContext.posCoordHandle = GLES20.glGetAttribLocation(iGlCreateProgram, "a_position");
        renderContext.texVertices = createVerticesBuffer(TEX_VERTICES);
        renderContext.posVertices = createVerticesBuffer(POS_VERTICES);
        renderContext.shaderProgram = iGlCreateProgram;
        return renderContext;
    }

    public static int createTexture(int i10, int i11) {
        int iCreateTexture = createTexture();
        GLES20.glBindTexture(3553, iCreateTexture);
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, 5121, null);
        return iCreateTexture;
    }

    private static FloatBuffer createVerticesBuffer(float[] fArr) {
        if (fArr.length != 8) {
            C3552j.m15396a("Number of vertices should be four.");
            return null;
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr).position(0);
        return floatBufferAsFloatBuffer;
    }

    private static int loadShader(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
                GLES20.glDeleteShader(iGlCreateShader);
                throw new RuntimeException("Could not compile shader " + i10 + SystemInfoUtil.COLON + strGlGetShaderInfoLog);
            }
        }
        return iGlCreateShader;
    }

    public static void renderTexture(RenderContext renderContext, int i10, int i11, int i12) {
        GLES20.glViewport(0, 0, i11, i12);
        GLES20.glClearColor(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        GLES20.glClear(16384);
        GLES20.glUseProgram(renderContext.shaderProgram);
        GLES20.glDisable(2929);
        GLES20.glDisable(3042);
        GLES20.glVertexAttribPointer(renderContext.texCoordHandle, 2, 5126, false, 0, (Buffer) renderContext.texVertices);
        GLES20.glEnableVertexAttribArray(renderContext.texCoordHandle);
        GLES20.glVertexAttribPointer(renderContext.posCoordHandle, 2, 5126, false, 0, (Buffer) renderContext.posVertices);
        GLES20.glEnableVertexAttribArray(renderContext.posCoordHandle);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniform1i(renderContext.texSamplerHandle, 0);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public static int createTexture(Bitmap bitmap) {
        int iCreateTexture = createTexture();
        GLES20.glBindTexture(3553, iCreateTexture);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        return iCreateTexture;
    }

    public static int createTexture() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }
}
