package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;

/* JADX INFO: renamed from: com.baidu.ar.av */
/* JADX INFO: loaded from: classes.dex */
public class C2962av extends WebView {

    /* JADX INFO: renamed from: ij */
    private a f14128ij;

    /* JADX INFO: renamed from: ik */
    private boolean f14129ik;

    /* JADX INFO: renamed from: com.baidu.ar.av$a */
    public static class a {

        /* JADX INFO: renamed from: gb */
        public int f14132gb;
        public int height;

        /* JADX INFO: renamed from: io */
        public boolean f14133io;

        /* JADX INFO: renamed from: ip */
        public String f14134ip;
        public String url;
        public int width;
    }

    public C2962av(Context context) {
        super(context);
        this.f14129ik = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.f14128ij == null || canvas == null || !this.f14129ik) {
            return;
        }
        final C2964ax c2964axM13070m = C2965ay.m13068bl().m13070m(this.f14128ij.f14132gb);
        if (c2964axM13070m == null) {
            Log.e("GLWebView", "HtmlTextureHolder is null: mTextureId: " + this.f14128ij.f14132gb);
            return;
        }
        Canvas canvasLockCanvas = c2964axM13070m.lockCanvas();
        if (canvasLockCanvas != null) {
            float width = canvasLockCanvas.getWidth() / canvas.getWidth();
            canvasLockCanvas.scale(width, width);
            canvasLockCanvas.translate(-getScrollX(), -getScrollY());
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            super.draw(canvasLockCanvas);
        }
        c2964axM13070m.m13066bk();
        ARPEngine.getInstance().getARPRenderer().runSyncOnRenderContext(new Runnable() { // from class: com.baidu.ar.av.1
            @Override // java.lang.Runnable
            public void run() {
                C2964ax c2964ax = c2964axM13070m;
                if (c2964ax != null) {
                    c2964ax.update();
                    C2962av.this.f14129ik = false;
                }
            }
        });
    }

    public a getWebViewData() {
        return this.f14128ij;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setIsNeedRender(boolean z10) {
        this.f14129ik = z10;
    }

    public void setWebViewData(a aVar) {
        this.f14128ij = aVar;
    }
}
