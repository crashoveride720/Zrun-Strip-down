package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.view.SurfaceHolder;
import com.baidu.navisdk.util.common.C7292u;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.s */
/* JADX INFO: loaded from: classes3.dex */
public class C7554s extends BaiduGLSurfaceView implements InterfaceC7545j {

    /* JADX INFO: renamed from: o */
    public C7556u f36343o;

    /* JADX INFO: renamed from: p */
    private AbstractC7421f<String, String> f36344p;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.s$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7554s.this.m39883b();
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) C7554s.this.f36344p, false);
            C7418c.m39119a().mo39124a(C7554s.this.f36344p, new C7420e(2, 0), 1000L);
            return null;
        }
    }

    public C7554s(Context context) {
        super(context);
        this.f36344p = new a("miniMapRequestTask", null);
        setEGLContextFactory(new C7553r());
        setRestartGLThreadOnAttach(false);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLSurfaceView", "MapSwitchGLSurfaceView: --> create instance");
        }
        setEGLContextClientVersion(2);
        setZOrderMediaOverlay(true);
        try {
            try {
                if (C7292u.m38306a(8, 8, 8, 8, 24, 8)) {
                    m39882a(8, 8, 8, 8, 24, 8);
                } else {
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused) {
                setEGLConfigChooser(true);
            }
        } catch (IllegalArgumentException unused2) {
        }
        getHolder().setFormat(-3);
        m40181e();
    }

    /* JADX INFO: renamed from: e */
    private void m40181e() {
        C7556u c7556u = new C7556u();
        this.f36343o = c7556u;
        setRenderer(c7556u);
        setRenderMode(0);
    }

    @Override // com.baidu.nplatform.comapi.map.BaiduGLSurfaceView, android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C7418c.m39119a().mo39125b(this.f36344p, new C7420e(2, 0), 20L);
    }

    @Override // com.baidu.nplatform.comapi.map.BaiduGLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f36344p, false);
    }

    @Override // com.baidu.nplatform.comapi.map.BaiduGLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLSurfaceView", "MapSwitchGLSurfaceView --> surfaceChanged");
        }
        C7556u c7556u = this.f36343o;
        if (c7556u != null) {
            c7556u.m40185a(i11, i12, 0);
        }
        super.surfaceChanged(surfaceHolder, i10, i11, i12);
    }

    @Override // com.baidu.nplatform.comapi.map.BaiduGLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLSurfaceView", "MapSwitchGLSurfaceView: --> surfaceCreated");
        }
    }

    @Override // com.baidu.nplatform.comapi.map.BaiduGLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        super.surfaceDestroyed(surfaceHolder);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLSurfaceView", " BaiduGLSurfaceView --> surfaceDestroyed");
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7545j
    public void unInit() {
        m39881a();
        C7556u c7556u = this.f36343o;
        if (c7556u != null) {
            c7556u.m40184a();
        }
        this.f36343o = null;
    }
}
