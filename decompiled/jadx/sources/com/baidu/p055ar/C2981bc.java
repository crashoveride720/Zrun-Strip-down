package com.baidu.p055ar;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arrender.IGLRenderer;
import com.baidu.p055ar.arrender.Texture;

/* JADX INFO: renamed from: com.baidu.ar.bc */
/* JADX INFO: loaded from: classes.dex */
public class C2981bc extends C2980bb implements IGLRenderer {

    /* JADX INFO: renamed from: jl */
    private String f14243jl;

    /* JADX INFO: renamed from: jm */
    private String f14244jm;

    public C2981bc(Context context, Looper looper, C3140fs c3140fs, EGLContext eGLContext, String str) {
        super(context, looper, c3140fs, eGLContext, str);
        this.f14243jl = "";
        this.f14244jm = "";
        this.f14243jl = Build.HARDWARE.toLowerCase();
        this.f14244jm = Build.BOARD.toLowerCase();
    }

    @Override // com.baidu.p055ar.arrender.IGLRenderer
    public void bindTargetSurface(Surface surface) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().bindTargetSurface(surface);
    }

    @Override // com.baidu.p055ar.arrender.IGLRenderer
    public Texture createTexture(int i10, int i11, int i12) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return null;
        }
        Texture texture = new Texture();
        long jCreateTexture = this.f14271jH.getARPRenderer().createTexture(i10, i11, i12);
        texture.setHandle(jCreateTexture);
        texture.setId(this.f14271jH.getARPRenderer().getTextureId(jCreateTexture));
        texture.setType(i10);
        return texture;
    }

    @Override // com.baidu.p055ar.arrender.IGLRenderer
    public void destroyTexture(Texture texture) {
        ARPEngine aRPEngine;
        if (texture == null || (aRPEngine = this.f14271jH) == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().destroyTexture(texture.getHandle());
    }

    @Override // com.baidu.p055ar.C2980bb, com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arplay.core.renderer.OnRenderFinishedListener
    public void onRenderFinished(long j10) {
        super.onRenderFinished(j10);
        if (TextUtils.isEmpty(this.f14243jl) || !this.f14243jl.contains("qcom") || TextUtils.isEmpty(this.f14244jm)) {
            return;
        }
        if (this.f14244jm.contains("msm8953") || this.f14244jm.contains("sdm632")) {
            GLES20.glFinish();
        }
    }

    @Override // com.baidu.p055ar.C2980bb, com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    public void release() {
        super.release();
    }

    @Override // com.baidu.p055ar.arrender.IGLRenderer
    public void runSyncOnIOContext(Runnable runnable) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || runnable == null) {
            return;
        }
        this.f14271jH.getARPRenderer().runSyncOnIOContext(runnable);
    }

    @Override // com.baidu.p055ar.arrender.IGLRenderer
    public void setInputTexture(int i10, int i11, int i12, int i13) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().setInputTexture(i10, i11, i12, i13);
    }

    @Override // com.baidu.p055ar.arrender.IGLRenderer
    public void swapBuffer() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().swapBuffer();
    }
}
