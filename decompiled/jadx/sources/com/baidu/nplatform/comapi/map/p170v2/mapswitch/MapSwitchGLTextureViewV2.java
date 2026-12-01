package com.baidu.nplatform.comapi.map.p170v2.mapswitch;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.C7292u;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.map.C7553r;
import com.baidu.nplatform.comapi.map.InterfaceC7545j;
import com.baidu.platform.comapi.map.GLTextureView;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class MapSwitchGLTextureViewV2 extends GLTextureView implements InterfaceC7545j {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "MapSwitchGLTextureViewV2";
    private boolean isSetRoundCorner;
    private int mMapHeight;
    private int mMapWidth;
    private MapSwitchRendererV2 mRenderer;
    private final float mapRadius;
    private final AbstractC7421f<String, String> miniMapRequestTask;

    public MapSwitchGLTextureViewV2(Context context) {
        super(context);
        this.mapRadius = JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_14dp);
        this.miniMapRequestTask = new AbstractC7421f<String, String>() { // from class: com.baidu.nplatform.comapi.map.v2.mapswitch.MapSwitchGLTextureViewV2$miniMapRequestTask$1
            {
                super("miniMapRequestTask", null);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                this.this$0.requestRender();
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) this, false);
                C7418c.m39119a().mo39124a(this, new C7420e(2, 0), 1000L);
                return null;
            }
        };
        setEGLContextFactory(new C7553r());
        setPreserveEGLContextOnPause(true);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "MapSwitchGLTextureView: --> create instance");
        }
        setEGLContextClientVersion(2);
        try {
            try {
                if (C7292u.m38306a(8, 8, 8, 8, 24, 8)) {
                    setEGLConfigChooser(8, 8, 8, 8, 24, 8);
                } else {
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused) {
                setEGLConfigChooser(true);
            }
        } catch (IllegalArgumentException unused2) {
        }
        initRender();
    }

    private final void hideMapViewRoundCorner() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "hideMapViewRoundCorner: ");
        }
        if (getOutlineProvider() != null) {
            setOutlineProvider(null);
            setClipToOutline(false);
        }
    }

    private final void initRender() {
        MapSwitchRendererV2 mapSwitchRendererV2 = new MapSwitchRendererV2();
        this.mRenderer = mapSwitchRendererV2;
        setRenderer(mapSwitchRendererV2);
        setRenderMode(0);
    }

    private final void showMapViewRoundCorner(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "showMapViewRoundCorner: " + i10 + ':' + i11);
        }
        if (this.isSetRoundCorner && this.mMapHeight == i11 && this.mMapWidth == i10) {
            return;
        }
        this.mMapWidth = i10;
        this.mMapHeight = i11;
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.baidu.nplatform.comapi.map.v2.mapswitch.MapSwitchGLTextureViewV2$showMapViewRoundCorner$provider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline != null) {
                    outline.setRoundRect(0, 0, this.this$0.mMapWidth, this.this$0.mMapHeight, this.this$0.mapRadius);
                }
            }
        });
        setClipToOutline(true);
        this.isSetRoundCorner = true;
    }

    public final MapSwitchRendererV2 getMRenderer() {
        return this.mRenderer;
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C7418c.m39119a().mo39125b(this.miniMapRequestTask, new C7420e(2, 0), 20L);
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.miniMapRequestTask, false);
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onPause() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "MapSwitchGLTextureView --> onPause");
        }
        super.onPause();
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onResume() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "MapSwitchGLTextureView --> onResume");
        }
        try {
            super.onResume();
        } catch (Exception e10) {
            LogUtil.m37974e(TAG, "onResume error:" + e10.getMessage());
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("onVisibilityChanged" + i10);
        }
        if (i10 == 0) {
            onResume();
        } else {
            onPause();
        }
    }

    public final void setMRenderer(MapSwitchRendererV2 mapSwitchRendererV2) {
        this.mRenderer = mapSwitchRendererV2;
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void surfaceChanged(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "MapSwitchGLTextureView --> surfaceChanged:" + surfaceTexture);
        }
        MapSwitchRendererV2 mapSwitchRendererV2 = this.mRenderer;
        if (mapSwitchRendererV2 != null) {
            mapSwitchRendererV2.setGLResizeParams(i11, i12, 0);
        }
        super.surfaceChanged(surfaceTexture, i10, i11, i12);
        showMapViewRoundCorner(i11, i12);
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void surfaceCreated(SurfaceTexture surfaceTexture) {
        super.surfaceCreated(surfaceTexture);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "MapSwitchGLTextureView: --> surfaceCreated");
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        super.surfaceDestroyed(surfaceTexture);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, " MapSwitchGLTextureView --> surfaceDestroyed:" + surfaceTexture);
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7545j
    public void unInit() {
        MapSwitchRendererV2 mapSwitchRendererV2 = this.mRenderer;
        if (mapSwitchRendererV2 != null) {
            mapSwitchRendererV2.onDestroyed();
        }
        this.mRenderer = null;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
