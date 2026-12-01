package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class BackgroundDrawMapView extends TextureView implements TextureView.SurfaceTextureListener {
    private static final int DEFAULT_FPS = 30;
    private static final int MAX_FPS = 60;
    private static final int MIN_FPS = 10;
    private MapController mController;
    private C3779c mDrawThread;
    private final Object mDrawThreadLock;
    private volatile int mFps;
    private final AtomicBoolean mIsReady;
    private final List<IBackgroundDrawLayer> mLayers;
    private MapSurfaceView mMapSurfaceView;
    private MapTextureView mMapTextureView;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BackgroundDrawMapView$a */
    public class ViewOnClickListenerC3777a implements View.OnClickListener {
        public ViewOnClickListenerC3777a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BackgroundDrawMapView$b */
    public class C3778b implements Comparator<IBackgroundDrawLayer> {
        public C3778b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(IBackgroundDrawLayer iBackgroundDrawLayer, IBackgroundDrawLayer iBackgroundDrawLayer2) {
            boolean z10 = iBackgroundDrawLayer instanceof BaseBackgroundDrawLayer;
            if (z10 && (iBackgroundDrawLayer2 instanceof BaseBackgroundDrawLayer)) {
                return ((BaseBackgroundDrawLayer) iBackgroundDrawLayer).mOrder - ((BaseBackgroundDrawLayer) iBackgroundDrawLayer2).mOrder;
            }
            return z10 ? 1 : -1;
        }
    }

    public BackgroundDrawMapView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mIsReady = new AtomicBoolean(false);
        this.mFps = 30;
        this.mDrawThreadLock = new Object();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.mLayers = copyOnWriteArrayList;
        copyOnWriteArrayList.add(new C3835a(getContext()));
        setOnClickListener(new ViewOnClickListenerC3777a());
        setSurfaceTextureListener(this);
    }

    private void setController(MapController mapController) {
        C3779c c3779c = this.mDrawThread;
        if (c3779c != null && c3779c.f18159a.get()) {
            c3779c.interrupt();
            while (c3779c.f18159a.get()) {
            }
        }
        ViewOnClickListenerC3777a viewOnClickListenerC3777a = null;
        this.mDrawThread = null;
        this.mController = null;
        if (mapController == null) {
            return;
        }
        this.mController = mapController;
        if (this.mIsReady.get()) {
            for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
                if (iBackgroundDrawLayer instanceof AbstractC3836b) {
                    ((AbstractC3836b) iBackgroundDrawLayer).updateMapController(mapController);
                }
            }
            C3779c c3779c2 = new C3779c(this, viewOnClickListenerC3777a);
            this.mDrawThread = c3779c2;
            c3779c2.start();
        }
    }

    public void addLayer(BaseBackgroundDrawLayer baseBackgroundDrawLayer) {
        if (baseBackgroundDrawLayer == null || this.mLayers.contains(baseBackgroundDrawLayer)) {
            return;
        }
        this.mLayers.add(baseBackgroundDrawLayer);
        if (this.mIsReady.get()) {
            if (baseBackgroundDrawLayer instanceof AbstractC3836b) {
                ((AbstractC3836b) baseBackgroundDrawLayer).updateMapController(this.mController);
            }
            baseBackgroundDrawLayer.onCreate();
            baseBackgroundDrawLayer.onSizeChanged(getWidth(), getHeight());
        }
        List listAsList = Arrays.asList(this.mLayers.toArray(new IBackgroundDrawLayer[0]));
        Collections.sort(listAsList, new C3778b());
        this.mLayers.clear();
        this.mLayers.addAll(listAsList);
    }

    public void bindView(MapSurfaceView mapSurfaceView) {
        C3779c c3779c = this.mDrawThread;
        if (c3779c != null && c3779c.f18159a.get()) {
            c3779c.interrupt();
        }
        this.mDrawThread = null;
        this.mController = null;
        this.mMapTextureView = null;
        this.mMapSurfaceView = mapSurfaceView;
    }

    public boolean closeBackgroundMap() {
        MapSurfaceView mapSurfaceView = this.mMapSurfaceView;
        if (mapSurfaceView != null) {
            mapSurfaceView.setSupBackgroundDraw(false);
            mapSurfaceView.onForeground(true);
        }
        MapTextureView mapTextureView = this.mMapTextureView;
        if (mapTextureView != null) {
            mapTextureView.setSupBackgroundDraw(false);
            mapTextureView.onForeground(true);
        }
        setController(null);
        return true;
    }

    public IBackgroundDrawBaseRouteLayer getBaseRouteLayer() {
        for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
            if (iBackgroundDrawLayer instanceof C3835a) {
                return (C3835a) iBackgroundDrawLayer;
            }
        }
        return null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        for (IBackgroundDrawLayer iBackgroundDrawLayer : this.mLayers) {
            if (iBackgroundDrawLayer instanceof AbstractC3836b) {
                ((AbstractC3836b) iBackgroundDrawLayer).updateMapController(this.mController);
            }
            iBackgroundDrawLayer.onCreate();
            iBackgroundDrawLayer.onSizeChanged(i10, i11);
        }
        this.mIsReady.set(true);
        setController(this.mController);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C3779c c3779c = this.mDrawThread;
        if (c3779c != null && c3779c.f18159a.get()) {
            c3779c.interrupt();
        }
        Iterator<IBackgroundDrawLayer> it = this.mLayers.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        this.mIsReady.set(false);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        Iterator<IBackgroundDrawLayer> it = this.mLayers.iterator();
        while (it.hasNext()) {
            it.next().onSizeChanged(i10, i11);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Iterator<IBackgroundDrawLayer> it = this.mLayers.iterator();
        while (it.hasNext()) {
            it.next().onUpdated();
        }
    }

    public boolean openBackgroundMap() {
        MapController controller;
        MapSurfaceView mapSurfaceView = this.mMapSurfaceView;
        if (mapSurfaceView != null) {
            controller = mapSurfaceView.getController();
            mapSurfaceView.setSupBackgroundDraw(true);
            mapSurfaceView.onBackground(true);
        } else {
            controller = null;
        }
        MapTextureView mapTextureView = this.mMapTextureView;
        if (controller == null && mapTextureView != null) {
            controller = mapTextureView.getController();
            mapTextureView.setSupBackgroundDraw(true);
            mapTextureView.onBackground(true);
        }
        if (controller == null) {
            return false;
        }
        setController(controller);
        return true;
    }

    public void removeLayer(BaseBackgroundDrawLayer baseBackgroundDrawLayer) {
        if (baseBackgroundDrawLayer == null) {
            return;
        }
        this.mLayers.remove(baseBackgroundDrawLayer);
        if (this.mIsReady.get()) {
            baseBackgroundDrawLayer.onDestroy();
        }
    }

    public void setFps(int i10) {
        this.mFps = Math.min(60, Math.max(10, i10));
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BackgroundDrawMapView$c */
    public class C3779c extends Thread {

        /* JADX INFO: renamed from: a */
        private final AtomicBoolean f18159a;

        private C3779c() {
            this.f18159a = new AtomicBoolean(false);
        }

        /* JADX INFO: renamed from: a */
        private void m16604a(CanvasProxy canvasProxy, List<IBackgroundDrawLayer> list, AppBaseMap appBaseMap) {
            for (IBackgroundDrawLayer iBackgroundDrawLayer : list) {
                if (iBackgroundDrawLayer instanceof C3835a) {
                    ((C3835a) iBackgroundDrawLayer).updateEntity(appBaseMap.getBaseRoadData());
                }
                iBackgroundDrawLayer.onDraw(canvasProxy);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            super.run();
            synchronized (BackgroundDrawMapView.this.mDrawThreadLock) {
                try {
                    this.f18159a.set(true);
                    CanvasProxy canvasProxy = new CanvasProxy(BackgroundDrawMapView.this);
                    long jCurrentTimeMillis = 0;
                    int i10 = 0;
                    while (BackgroundDrawMapView.this.mIsReady.get() && !Thread.interrupted()) {
                        if (canvasProxy.lockCanvas() != null) {
                            try {
                                try {
                                    MapController mapController = BackgroundDrawMapView.this.mController;
                                    if (mapController != null && (baseMap = mapController.getBaseMap()) != null) {
                                        baseMap.Draw();
                                        m16604a(canvasProxy, BackgroundDrawMapView.this.mLayers, baseMap);
                                        if (!isInterrupted()) {
                                            i10 = 0;
                                            canvasProxy.unlockCanvasAndPost(null);
                                            long jCurrentTimeMillis2 = ((long) (1000 / BackgroundDrawMapView.this.mFps)) - (System.currentTimeMillis() - jCurrentTimeMillis);
                                            if (jCurrentTimeMillis2 > 0) {
                                                BackgroundDrawMapView.this.mDrawThreadLock.wait(jCurrentTimeMillis2);
                                            }
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    canvasProxy.unlockCanvasAndPost(null);
                                    throw th2;
                                }
                            } catch (Exception unused) {
                                if (isInterrupted() || i10 > 3) {
                                    canvasProxy.unlockCanvasAndPost(null);
                                    this.f18159a.set(false);
                                } else {
                                    try {
                                        BackgroundDrawMapView.this.mDrawThreadLock.wait(100L);
                                    } catch (InterruptedException unused2) {
                                        interrupt();
                                    }
                                    i10++;
                                }
                            }
                            canvasProxy.unlockCanvasAndPost(null);
                            break;
                        }
                        if (i10 > 3) {
                            break;
                        }
                        i10++;
                        try {
                            BackgroundDrawMapView.this.mDrawThreadLock.wait(100L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    this.f18159a.set(false);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        public /* synthetic */ C3779c(BackgroundDrawMapView backgroundDrawMapView, ViewOnClickListenerC3777a viewOnClickListenerC3777a) {
            this();
        }
    }

    public void bindView(MapTextureView mapTextureView) {
        C3779c c3779c = this.mDrawThread;
        if (c3779c != null && c3779c.f18159a.get()) {
            c3779c.interrupt();
        }
        this.mDrawThread = null;
        this.mController = null;
        this.mMapTextureView = mapTextureView;
        this.mMapSurfaceView = null;
    }

    public static class CanvasProxy {

        /* JADX INFO: renamed from: a */
        private final TextureView f18155a;

        /* JADX INFO: renamed from: b */
        private Canvas f18156b;

        public CanvasProxy(TextureView textureView) {
            this.f18155a = textureView;
        }

        public void drawBitmap(Bitmap bitmap, float f10, float f11, Paint paint) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.drawBitmap(bitmap, f10, f11, paint);
        }

        public void drawColor(int i10) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.drawColor(i10);
        }

        public void drawPath(Path path, Paint paint) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.drawPath(path, paint);
        }

        public void drawPoint(float f10, float f11, Paint paint) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.drawPoint(f10, f11, paint);
        }

        public Canvas lockCanvas() {
            TextureView textureView = this.f18155a;
            if (textureView == null || Thread.currentThread().isInterrupted()) {
                return null;
            }
            Canvas canvasLockCanvas = textureView.lockCanvas();
            this.f18156b = canvasLockCanvas;
            return canvasLockCanvas;
        }

        public void restore() {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.restore();
        }

        public void rotate(float f10) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.rotate(f10);
        }

        public int save() {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return -1;
            }
            return canvas.save();
        }

        public void scale(float f10, float f11) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.scale(f10, f11);
        }

        public void translate(float f10, float f11) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.translate(f10, f11);
        }

        public void unlockCanvasAndPost(Canvas canvas) {
            TextureView textureView = this.f18155a;
            if (textureView == null) {
                return;
            }
            if (canvas == null) {
                canvas = this.f18156b;
            }
            if (canvas != null && canvas == this.f18156b && textureView.isAvailable()) {
                textureView.unlockCanvasAndPost(canvas);
                this.f18156b = null;
            }
        }

        public void rotate(float f10, float f11, float f12) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.rotate(f10, f11, f12);
        }

        public void scale(float f10, float f11, float f12, float f13) {
            Canvas canvas;
            TextureView textureView = this.f18155a;
            if (textureView == null || (canvas = this.f18156b) == null || Thread.currentThread().isInterrupted() || !textureView.isAvailable()) {
                return;
            }
            canvas.scale(f10, f11, f12, f13);
        }
    }

    public BackgroundDrawMapView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BackgroundDrawMapView(Context context) {
        this(context, null);
    }
}
