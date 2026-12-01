package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.View;
import com.baidu.navisdk.util.common.C7292u;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.t */
/* JADX INFO: loaded from: classes3.dex */
public class C7555t extends BNGLTextureView implements InterfaceC7545j {

    /* JADX INFO: renamed from: r */
    public C7556u f36346r;

    /* JADX INFO: renamed from: s */
    private AbstractC7421f<String, String> f36347s;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.t$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7555t.this.m39826e();
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) C7555t.this.f36347s, false);
            C7418c.m39119a().mo39124a(C7555t.this.f36347s, new C7420e(2, 0), 1000L);
            return null;
        }
    }

    public C7555t(Context context) {
        super(context);
        this.f36347s = new a("miniMapRequestTask", null);
        setEGLContextFactory(new C7553r());
        setRestartGLThreadOnAttach(false);
        setPreserveEGLContextOnPause(true);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLTextureView", "MapSwitchGLTextureView: --> create instance");
        }
        setEGLContextClientVersion(2);
        try {
            try {
                if (C7292u.m38306a(8, 8, 8, 8, 24, 8)) {
                    m39817a(8, 8, 8, 8, 24, 8);
                } else {
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused) {
                setEGLConfigChooser(true);
            }
        } catch (IllegalArgumentException unused2) {
        }
        m40183j();
    }

    /* JADX INFO: renamed from: j */
    private void m40183j() {
        C7556u c7556u = new C7556u();
        this.f36346r = c7556u;
        setRenderer(c7556u);
        setRenderMode(0);
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: a */
    public void mo39820a(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        if (surfaceTexture == null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLTextureView", "MapSwitchGLTextureView --> surfaceChanged:" + surfaceTexture);
        }
        C7556u c7556u = this.f36346r;
        if (c7556u != null) {
            c7556u.m40185a(i11, i12, 0);
        }
        super.mo39820a(surfaceTexture, i10, i11, i12);
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: b */
    public void mo39823b(SurfaceTexture surfaceTexture) {
        super.mo39823b(surfaceTexture);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLTextureView", " MapSwitchGLTextureView --> surfaceDestroyed:" + surfaceTexture);
        }
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: c */
    public void mo39824c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLTextureView", "MapSwitchGLTextureView --> onResume");
        }
        try {
            super.mo39824c();
        } catch (Exception e10) {
            LogUtil.m37974e("MapSwitchGLTextureView", "onResume error:" + e10.getMessage());
        }
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    public String getName() {
        return "MiniWin";
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView, android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C7418c.m39119a().mo39125b(this.f36347s, new C7420e(2, 0), 20L);
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f36347s, false);
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("onVisibilityChanged" + i10);
        }
        if (i10 == 0) {
            mo39824c();
        } else {
            mo39822b();
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7545j
    public void unInit() {
        m39825d();
        C7556u c7556u = this.f36346r;
        if (c7556u != null) {
            c7556u.m40184a();
        }
        this.f36346r = null;
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: b */
    public void mo39822b() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLTextureView", "MapSwitchGLTextureView --> onPause");
        }
        super.mo39822b();
    }

    @Override // com.baidu.nplatform.comapi.map.BNGLTextureView
    /* JADX INFO: renamed from: a */
    public void mo39819a(SurfaceTexture surfaceTexture) {
        super.mo39819a(surfaceTexture);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapSwitchGLTextureView", "MapSwitchGLTextureView: --> surfaceCreated");
        }
    }
}
