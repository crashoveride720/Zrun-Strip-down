package com.baidu.nplatform.comapi.map.p170v2.enlarge;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7292u;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.map.C7529c;
import com.baidu.nplatform.comapi.map.C7531e;
import com.baidu.nplatform.comapi.map.InterfaceC7544i;
import com.baidu.platform.comapi.map.GLTextureView;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class EnlargeMapGLTextureViewV2 extends GLTextureView implements InterfaceC7544i {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "Enlarge_textviewv2";
    private boolean isUseContextFactory;
    private boolean mDirtyMode;
    private final Handler mHandler;
    private EnlargeMapRenderer mRenderer;
    private final Runnable mRequestRunnable;
    private InterfaceC7544i.a mSurfaceDetachListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:14:0x0066 A[Catch: IllegalArgumentException -> 0x0062, TRY_LEAVE, TryCatch #0 {IllegalArgumentException -> 0x0062, blocks: (B:9:0x004a, B:11:0x0050, B:14:0x0066), top: B:26:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0077  */
    /* JADX WARN: Code duplicated, block: B:20:0x008a A[Catch: IllegalArgumentException -> 0x0088, TRY_LEAVE, TryCatch #1 {IllegalArgumentException -> 0x0088, blocks: (B:6:0x0031, B:17:0x0084, B:20:0x008a), top: B:29:0x0031 }] */
    public EnlargeMapGLTextureViewV2(Context context) {
        super(context);
        final EnlargeMapGLTextureViewV2 enlargeMapGLTextureViewV2 = this;
        enlargeMapGLTextureViewV2.mHandler = C7531e.m39951d().m38199a();
        enlargeMapGLTextureViewV2.isUseContextFactory = true;
        enlargeMapGLTextureViewV2.mRequestRunnable = new Runnable() { // from class: com.baidu.nplatform.comapi.map.v2.enlarge.EnlargeMapGLTextureViewV2$mRequestRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.mDirtyMode) {
                    this.this$0.requestRender();
                    this.this$0.mHandler.removeCallbacks(this);
                    this.this$0.mHandler.postDelayed(this, (long) (1000.0d / ((double) C5044f.m23195c().f24119c.f24306n0)));
                }
            }
        };
        boolean z10 = C5044f.m23195c().f24145p.f24418e;
        enlargeMapGLTextureViewV2.isUseContextFactory = z10;
        if (z10) {
            enlargeMapGLTextureViewV2.setEGLContextFactory(new C7529c());
        }
        enlargeMapGLTextureViewV2.setEGLContextClientVersion(2);
        try {
            if (C5044f.m23195c().f24147q.f24231g) {
                try {
                    if (C7292u.m38307a(8, 8, 8, 8, 24, 0, 1, 4)) {
                        enlargeMapGLTextureViewV2.setEGLConfigChooser(8, 8, 8, 8, 24, 0, 4);
                        enlargeMapGLTextureViewV2 = this;
                    } else if (C7292u.m38306a(8, 8, 8, 8, 24, 0)) {
                        enlargeMapGLTextureViewV2 = this;
                        enlargeMapGLTextureViewV2.setEGLConfigChooser(8, 8, 8, 8, 24, 0);
                    } else {
                        enlargeMapGLTextureViewV2 = this;
                        enlargeMapGLTextureViewV2.setEGLConfigChooser(true);
                    }
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    enlargeMapGLTextureViewV2 = this;
                    enlargeMapGLTextureViewV2.setEGLConfigChooser(true);
                    EnumC7268i.MAP.m38118d("EnlargeMapGLTextureViewV2 error: " + e.getCause());
                }
            } else if (C7292u.m38306a(8, 8, 8, 8, 24, 0)) {
                enlargeMapGLTextureViewV2 = this;
                enlargeMapGLTextureViewV2.setEGLConfigChooser(8, 8, 8, 8, 24, 0);
            } else {
                enlargeMapGLTextureViewV2 = this;
                enlargeMapGLTextureViewV2.setEGLConfigChooser(true);
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
        }
        enlargeMapGLTextureViewV2.initRender();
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
        EnlargeMapRenderer enlargeMapRenderer = new EnlargeMapRenderer();
        this.mRenderer = enlargeMapRenderer;
        setRenderer(enlargeMapRenderer);
        this.mDirtyMode = C5044f.m23195c().f24119c.f24304m0;
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "dirtyMode: --> " + this.mDirtyMode);
        }
        setRenderMode(!this.mDirtyMode ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onDetachedFromWindow$lambda-0, reason: not valid java name */
    public static final void m99668onDetachedFromWindow$lambda0(EnlargeMapGLTextureViewV2 enlargeMapGLTextureViewV2) {
        enlargeMapGLTextureViewV2.mHandler.removeCallbacks(enlargeMapGLTextureViewV2.mRequestRunnable);
    }

    private final void showMapViewRoundCorner(ViewOutlineProvider viewOutlineProvider) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "showMapViewRoundCorner: ");
        }
        if (viewOutlineProvider == null) {
            hideMapViewRoundCorner();
        } else {
            setOutlineProvider(viewOutlineProvider);
            setClipToOutline(true);
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public void awakeDrawWaitEvent() {
        EnlargeMapRenderer enlargeMapRenderer = this.mRenderer;
        if (enlargeMapRenderer != null) {
            enlargeMapRenderer.awakeDrawWaitEvent();
        }
    }

    public final EnlargeMapRenderer getMRenderer() {
        return this.mRenderer;
    }

    public final Runnable getMRequestRunnable() {
        return this.mRequestRunnable;
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public Bitmap getWindowBitmap() {
        return getBitmap();
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onAttachedToWindow: --> ");
        }
        if (this.mDirtyMode) {
            this.mHandler.removeCallbacks(this.mRequestRunnable);
            this.mHandler.post(this.mRequestRunnable);
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.View
    public void onDetachedFromWindow() {
        awakeDrawWaitEvent();
        super.onDetachedFromWindow();
        if (this.mDirtyMode) {
            this.mHandler.post(new Runnable() { // from class: com.baidu.nplatform.comapi.map.v2.enlarge.a
                @Override // java.lang.Runnable
                public final void run() {
                    EnlargeMapGLTextureViewV2.m99668onDetachedFromWindow$lambda0(this.f36353a);
                }
            });
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onDetachedFromWindow: --> ");
        }
        InterfaceC7544i.a aVar = this.mSurfaceDetachListener;
        if (aVar != null) {
            aVar.mo36049a(this);
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onPause() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onPause: --> ");
        }
        awakeDrawWaitEvent();
        super.onPause();
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onResume() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onResume: --> ");
        }
        awakeDrawWaitEvent();
        super.onResume();
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onVisibilityChanged" + i10);
        }
        if (i10 == 0) {
            onResume();
        } else {
            onPause();
        }
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i
    public void setDetachWindowListener(InterfaceC7544i.a aVar) {
        this.mSurfaceDetachListener = aVar;
    }

    public final void setMRenderer(EnlargeMapRenderer enlargeMapRenderer) {
        this.mRenderer = enlargeMapRenderer;
    }

    public final void setMapRadius(final float f10, final int i10, final int i11) {
        showMapViewRoundCorner(new ViewOutlineProvider() { // from class: com.baidu.nplatform.comapi.map.v2.enlarge.EnlargeMapGLTextureViewV2.setMapRadius.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline != null) {
                    outline.setRoundRect(0, 0, i10, i11, f10);
                }
            }
        });
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void surfaceChanged(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        awakeDrawWaitEvent();
        super.surfaceChanged(surfaceTexture, i10, i11, i12);
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        EnlargeMapRenderer enlargeMapRenderer;
        super.surfaceDestroyed(surfaceTexture);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "surfaceDestroyed: --> ");
        }
        if (this.isUseContextFactory || (enlargeMapRenderer = this.mRenderer) == null) {
            return;
        }
        enlargeMapRenderer.dynamicWindowShutDown();
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
