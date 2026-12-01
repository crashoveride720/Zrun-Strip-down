package com.baidu.platform.comjni.map.basemap;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import com.baidu.platform.comapi.map.C7664i;
import com.baidu.platform.comapi.map.C7671p;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.NativeComponent;
import com.baidu.platform.comjni.tools.ParcelItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public class NABaseMap extends NativeComponent {

    /* JADX INFO: renamed from: b */
    private long f38353b;

    /* JADX INFO: renamed from: a */
    private ThreadPoolExecutor f38352a = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: c */
    private volatile boolean f38354c = false;

    /* JADX INFO: renamed from: d */
    private final ReadWriteLock f38355d = new ReentrantReadWriteLock(true);

    /* JADX INFO: renamed from: e */
    private final Set<Long> f38356e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$a */
    public class RunnableC7882a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f38357a;

        public RunnableC7882a(Bundle bundle) {
            this.f38357a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    Bundle bundle = this.f38357a;
                    if (bundle != null) {
                        if (NABaseMap.this.m42486a(bundle.getLong("itemaddr", 0L))) {
                            if (zTryLock) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeRemoveItemData(nABaseMap.f38353b, this.f38357a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$b */
    public class RunnableC7883b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f38359a;

        public RunnableC7883b(Bundle bundle) {
            this.f38359a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NABaseMap.this.m42485a()) {
                boolean zTryLock = false;
                try {
                    zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                    if (zTryLock) {
                        NABaseMap nABaseMap = NABaseMap.this;
                        nABaseMap.nativeAddOneOverlayItem(nABaseMap.f38353b, this.f38359a);
                    }
                } catch (Exception unused) {
                } finally {
                    if (zTryLock) {
                        NABaseMap.this.f38355d.readLock().unlock();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$c */
    public class RunnableC7884c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle[] f38361a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f38362b;

        public RunnableC7884c(Bundle[] bundleArr, int i10) {
            this.f38361a = bundleArr;
            this.f38362b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NABaseMap.this.m42485a()) {
                boolean zTryLock = false;
                try {
                    zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                    if (zTryLock) {
                        NABaseMap nABaseMap = NABaseMap.this;
                        nABaseMap.nativeAddOverlayItems(nABaseMap.f38353b, this.f38361a, this.f38362b);
                    }
                } catch (Exception unused) {
                } finally {
                    if (zTryLock) {
                        NABaseMap.this.f38355d.readLock().unlock();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$d */
    public class RunnableC7885d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f38364a;

        public RunnableC7885d(Bundle bundle) {
            this.f38364a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NABaseMap.this.m42485a()) {
                boolean zTryLock = false;
                try {
                    zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                    if (zTryLock) {
                        NABaseMap nABaseMap = NABaseMap.this;
                        nABaseMap.nativeUpdateOneOverlayItem(nABaseMap.f38353b, this.f38364a);
                    }
                } catch (Exception unused) {
                } finally {
                    if (zTryLock) {
                        NABaseMap.this.f38355d.readLock().unlock();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$e */
    public class RunnableC7886e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f38366a;

        public RunnableC7886e(Bundle bundle) {
            this.f38366a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NABaseMap.this.m42485a()) {
                boolean zTryLock = false;
                try {
                    zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                    if (zTryLock) {
                        NABaseMap nABaseMap = NABaseMap.this;
                        nABaseMap.nativeRemoveOneOverlayItem(nABaseMap.f38353b, this.f38366a);
                    }
                } catch (Exception unused) {
                } finally {
                    if (zTryLock) {
                        NABaseMap.this.f38355d.readLock().unlock();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$f */
    public class RunnableC7887f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle[] f38368a;

        public RunnableC7887f(Bundle[] bundleArr) {
            this.f38368a = bundleArr;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            boolean zTryLock;
            Throwable th2;
            if (NABaseMap.this.m42485a()) {
                boolean z10 = false;
                try {
                    zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                    if (zTryLock) {
                        try {
                            for (Bundle bundle : this.f38368a) {
                                if (NABaseMap.this.f38354c) {
                                    break;
                                }
                                NABaseMap nABaseMap = NABaseMap.this;
                                nABaseMap.nativeRemoveOneOverlayItem(nABaseMap.f38353b, bundle);
                            }
                        } catch (Exception unused) {
                            z10 = zTryLock;
                            if (!z10) {
                                return;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (zTryLock) {
                                NABaseMap.this.f38355d.readLock().unlock();
                            }
                            throw th2;
                        }
                    }
                    if (!zTryLock) {
                        return;
                    }
                } catch (Exception unused2) {
                } catch (Throwable th4) {
                    zTryLock = false;
                    th2 = th4;
                }
                NABaseMap.this.f38355d.readLock().unlock();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$g */
    public class RunnableC7888g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38370a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f38371b;

        public RunnableC7888g(long j10, boolean z10) {
            this.f38370a = j10;
            this.f38371b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m42486a(this.f38370a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeShowLayers(nABaseMap.f38353b, this.f38370a, this.f38371b);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$h */
    public class RunnableC7889h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38373a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f38374b;

        public RunnableC7889h(long j10, boolean z10) {
            this.f38373a = j10;
            this.f38374b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m42486a(this.f38373a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSetLayersClickable(nABaseMap.f38353b, this.f38373a, this.f38374b);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$i */
    public class RunnableC7890i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38376a;

        public RunnableC7890i(long j10) {
            this.f38376a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m42486a(this.f38376a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeUpdateLayers(nABaseMap.f38353b, this.f38376a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$j */
    public class RunnableC7891j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38378a;

        public RunnableC7891j(long j10) {
            this.f38378a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.writeLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap.this.f38356e.add(Long.valueOf(this.f38378a));
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeRemoveLayer(nABaseMap.f38353b, this.f38378a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.writeLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$k */
    public class RunnableC7892k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38380a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ long f38381b;

        public RunnableC7892k(long j10, long j11) {
            this.f38380a = j10;
            this.f38381b = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m42486a(this.f38380a) && !NABaseMap.this.m42486a(this.f38381b)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSwitchLayer(nABaseMap.f38353b, this.f38380a, this.f38381b);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$l */
    public class RunnableC7893l implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38383a;

        public RunnableC7893l(long j10) {
            this.f38383a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m42486a(this.f38383a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSyncClearLayer(nABaseMap.f38353b, this.f38383a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$m */
    public class RunnableC7894m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38385a;

        public RunnableC7894m(long j10) {
            this.f38385a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m42486a(this.f38385a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeClearLayer(nABaseMap.f38353b, this.f38385a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$n */
    public class RunnableC7895n implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f38387a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ long f38388b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f38389c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Bundle f38390d;

        public RunnableC7895n(long j10, long j11, boolean z10, Bundle bundle) {
            this.f38387a = j10;
            this.f38388b = j11;
            this.f38389c = z10;
            this.f38390d = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m42486a(this.f38387a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSetFocus(nABaseMap.f38353b, this.f38387a, this.f38388b, this.f38389c, this.f38390d);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$o */
    public class RunnableC7896o implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f38392a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f38393b;

        public RunnableC7896o(Bundle bundle, boolean z10) {
            this.f38392a = bundle;
            this.f38393b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    Bundle bundle = this.f38392a;
                    if (bundle != null) {
                        if (NABaseMap.this.m42486a(bundle.getLong("itemaddr", 0L))) {
                            if (zTryLock) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeAddItemData(nABaseMap.f38353b, this.f38392a, this.f38393b);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    NABaseMap.this.f38355d.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m42486a(long j10) {
        return this.f38356e.contains(Long.valueOf(j10)) && j10 != 0;
    }

    /* JADX INFO: renamed from: b */
    private void m42490b() {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.f38352a;
            if (threadPoolExecutor != null) {
                if (threadPoolExecutor.getQueue() != null) {
                    this.f38352a.getQueue().clear();
                }
                this.f38352a.shutdown();
                this.f38352a.awaitTermination(100L, TimeUnit.MILLISECONDS);
                this.f38352a.shutdownNow();
            }
        } catch (Exception unused) {
        }
    }

    private native void nativSetAuto3DEnter3DByZoomIn(long j10, boolean z10);

    private native void nativeAdd3DModelIDForFilterList(long j10, String str);

    private native boolean nativeAddBmLayerBelow(long j10, long j11, long j12, int i10, int i11);

    private native void nativeAddHexagonMapData(long j10, long j11, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeAddItemData(long j10, Bundle bundle, boolean z10);

    private native long nativeAddLayer(long j10, int i10, int i11, String str);

    private native void nativeAddPopupData(long j10, Bundle bundle);

    private native void nativeAddRtPopData(long j10, Bundle bundle);

    private native void nativeAddStreetCustomMarker(long j10, Bundle bundle, Bitmap bitmap);

    private native void nativeAttachDC(long j10, long j11);

    private native boolean nativeBeginLocationLayerAnimation(long j10);

    private native void nativeCancelPreload(long j10, int i10);

    private native boolean nativeCleanCache(long j10, int i10, boolean z10);

    private native void nativeClearFullscreenMaskColor(long j10);

    private native void nativeClearHeatMapLayerCache(long j10, long j11);

    private native void nativeClearHexagonLayerCache(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeClearLayer(long j10, long j11);

    private native void nativeClearLocationLayerData(long j10, Bundle bundle);

    private native void nativeClearMistmapLayer(long j10);

    private native void nativeClearParticleSystemMemory(long j10);

    private native void nativeClearUniversalLayer(long j10);

    private native boolean nativeCloseCache(long j10);

    private native void nativeCloseParticleEffect(long j10, String str);

    private native void nativeCloseParticleEffectByType(long j10, int i10);

    private native long nativeCreate();

    private native long nativeCreateDuplicate(long j10);

    private native boolean nativeCustomParticleEffectByType(long j10, int i10, Bundle bundle);

    private native boolean nativeDownloadMapStyle(long j10, String str);

    private native int nativeDraw(long j10);

    private native void nativeEnablePOIAnimation(long j10, boolean z10);

    private native void nativeEntrySearchTopic(long j10, int i10, String str, String str2);

    private native void nativeExitSearchTopic(long j10);

    private native void nativeFocusTrafficUGCLabel(long j10);

    private native String nativeGeoPt3ToScrPoint(long j10, int i10, int i11, int i12);

    private native String nativeGeoPtToScrPoint(long j10, int i10, int i11);

    private static native boolean nativeGet3DModelEnable(long j10);

    private native float nativeGetAdapterZoomUnitsEx(long j10);

    private native Bundle nativeGetBaseRoadData(long j10);

    private native int nativeGetCacheSize(long j10, int i10);

    private native boolean nativeGetCityInfoByBound(long j10, Bundle bundle);

    private native String nativeGetCityInfoByID(long j10, int i10);

    private native String nativeGetCurDrawPoiInfo(long j10, int i10);

    private native boolean nativeGetCustomTrafficColorEnable(long j10);

    private static native boolean nativeGetDEMEnable(long j10);

    private native float nativeGetDpiScale(long j10);

    private static native boolean nativeGetDrawHouseHeightEnable(long j10);

    private native Bundle nativeGetDrawingMapStatus(long j10);

    private native float nativeGetFZoomToBoundF(long j10, Bundle bundle, Bundle bundle2);

    private native String nativeGetFocusedBaseIndoorMapInfo(long j10);

    private native int nativeGetFontSizeLevel(long j10);

    private static native int nativeGetHouseSmoothLevel(long j10);

    private native int nativeGetIndoorMapShowMode(long j10, String str);

    private static native long nativeGetLayerIDByTag(long j10, String str);

    private native int nativeGetLayerPos(long j10, long j11);

    private native boolean nativeGetMapBarData(long j10, Bundle bundle);

    private native int nativeGetMapLanguage(long j10);

    private native int nativeGetMapRenderType(long j10);

    private native int nativeGetMapScene(long j10);

    private native int nativeGetMapSceneAttr(long j10);

    private native Bundle nativeGetMapStatus(long j10, boolean z10);

    private static native Bundle nativeGetMapStatusLimits(long j10);

    private native boolean nativeGetMapStatusLimitsLevel(long j10, int[] iArr);

    private native int nativeGetMapTheme(long j10);

    private native String nativeGetNearlyObjID(long j10, long j11, int i10, int i11, int i12);

    private native String nativeGetPoiMarkData(long j10, int i10, int i11, int i12, int i13, boolean z10);

    private static native boolean nativeGetPoiTagEnable(long j10, int i10);

    private static native void nativeGetProjectionMatrix(long j10, float[] fArr);

    private native String nativeGetProjectionPt(long j10, String str);

    private native int nativeGetScaleLevel(long j10, int i10, int i11);

    private native int nativeGetSkyOffset(long j10);

    private static native int nativeGetSkyboxStyle(long j10);

    private native String nativeGetStreetRoadNearPointFromCenter(long j10, double d10, double d11, int i10);

    private native int nativeGetVMPMapCityInfo(long j10, Bundle bundle);

    private static native void nativeGetViewMatrix(long j10, float[] fArr);

    private native boolean nativeGetVirtualPoiShowEnable(long j10);

    private native float nativeGetZoomToBound(long j10, Bundle bundle, int i10, int i11);

    private native float nativeGetZoomToBoundF(long j10, Bundle bundle);

    private native boolean nativeImportMapTheme(long j10, int i10);

    private native boolean nativeInit(long j10, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10, boolean z11);

    private native boolean nativeInitCustomStyle(long j10, String str, String str2);

    private native void nativeInitHeatMapData(long j10, long j11, Bundle bundle);

    private native int nativeInitLayerCallback(long j10);

    private native boolean nativeInitWithBundle(long j10, Bundle bundle, boolean z10);

    private native long nativeInsertLayerAt(long j10, int i10, int i11, int i12, String str);

    private native void nativeInterruptDraw(long j10, boolean z10);

    private native boolean nativeIsAnimationRunning(long j10);

    private native boolean nativeIsBaseIndoorMapMode(long j10);

    private native boolean nativeIsBaseIndoorMapShow(long j10);

    private native boolean nativeIsEnableIndoor3D(long j10);

    private native boolean nativeIsNaviMode(long j10);

    private native boolean nativeIsPointInFocusBarBorder(long j10, double d10, double d11, double d12);

    private native boolean nativeIsPointInFocusIDRBorder(long j10, double d10, double d11);

    private native boolean nativeIsStreetArrowShown(long j10);

    private native boolean nativeIsStreetCustomMarkerShown(long j10);

    private native boolean nativeIsStreetPOIMarkerShown(long j10);

    private native boolean nativeIsStreetRoadClickable(long j10);

    private native boolean nativeIsSupBackgroundDraw(long j10);

    private native boolean nativeLayersIsShow(long j10, long j11);

    private native boolean nativeMoveLayerBelow(long j10, long j11, String str);

    private native boolean nativeMoveLayerBelowTo(long j10, long j11, int i10);

    private native void nativeMoveToScrPoint(long j10, int i10, int i11);

    private native void nativeNewSetMapStatus(long j10, Bundle bundle);

    private native void nativeOnBackground(long j10);

    private native void nativeOnForeground(long j10);

    private native void nativeOnGestureFinish(long j10);

    private native void nativeOnGestureStart(long j10);

    private native String nativeOnHotcityGet(long j10);

    private native void nativeOnPause(long j10);

    private native boolean nativeOnRecordAdd(long j10, int i10);

    private native String nativeOnRecordGetAll(long j10);

    private native String nativeOnRecordGetAt(long j10, int i10);

    private native boolean nativeOnRecordImport(long j10, boolean z10, boolean z11);

    private native boolean nativeOnRecordReload(long j10, int i10, boolean z10);

    private native boolean nativeOnRecordRemove(long j10, int i10, boolean z10);

    private native boolean nativeOnRecordStart(long j10, int i10, boolean z10, int i11);

    private native boolean nativeOnRecordSuspend(long j10, int i10, boolean z10, int i11);

    private native void nativeOnResume(long j10);

    private native String nativeOnSchcityGet(long j10, String str);

    private native boolean nativeOnUsrcityMsgInterval(long j10, int i10);

    private native int nativeOnWifiRecordAdd(long j10, int i10);

    private native boolean nativePerformAction(long j10, String str);

    private native void nativePreLoadParticleFile(long j10, String str);

    private native boolean nativePreload(long j10, Bundle bundle, int i10);

    private native int nativeQueryInterface(long j10);

    private native byte[] nativeReadMapResData(long j10, String str);

    private native void nativeRecycleMemory(long j10, int i10);

    private native int nativeRelease(long j10);

    private native void nativeRemove3DModelIDForFilterList(long j10, String str);

    private native boolean nativeRemoveBmLayer(long j10, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeRemoveItemData(long j10, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeRemoveLayer(long j10, long j11);

    private native void nativeRemoveStreetAllCustomMarker(long j10);

    private native void nativeRemoveStreetCustomMaker(long j10, String str);

    private static native void nativeRenderClearShaderCache(String str);

    private static native void nativeRenderInit(long j10, int i10, int i11, Surface surface, int i12);

    private native void nativeRenderResize(long j10, int i10, int i11);

    private native void nativeResetImageRes(long j10);

    private native boolean nativeResumeCache(long j10);

    private native boolean nativeSaveCache(long j10);

    private native void nativeSaveScreenToLocal(long j10, String str, String str2);

    private native String nativeScr2GeoInGesture(long j10, int i10, int i11);

    private native String nativeScrPtToGeoPoint(long j10, int i10, int i11);

    private static native void nativeSet3DModelEnable(long j10, boolean z10);

    private native void nativeSetAllStreetCustomMarkerVisibility(long j10, boolean z10);

    private native void nativeSetBackgroundColor(long j10, int i10);

    private native void nativeSetCustomStyleEnable(long j10, boolean z10);

    private native void nativeSetCustomTrafficColor(long j10, int i10, int i11, int i12, int i13);

    private native void nativeSetCustomTrafficColorEnable(long j10, boolean z10);

    private native void nativeSetCustomVMPDataRoot(long j10, String str);

    private static native void nativeSetDEMEnable(long j10, boolean z10);

    private native void nativeSetDpiScale(long j10, float f10);

    private static native void nativeSetDrawHouseHeightEnable(long j10, boolean z10);

    private native void nativeSetEnableIndoor3D(long j10, boolean z10);

    private native void nativeSetFeatureConfig(long j10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native String nativeSetFocus(long j10, long j11, long j12, boolean z10, Bundle bundle);

    private native void nativeSetFontSizeLevel(long j10, int i10);

    private native void nativeSetFullscreenMaskColor(long j10, int i10);

    private native void nativeSetGlobalLightEnable(long j10, boolean z10);

    private native void nativeSetHeatMapFrameAnimationIndex(long j10, long j11, int i10);

    private static native void nativeSetHouseSmoothLevel(long j10, int i10);

    private native void nativeSetIndoorMapShowMode(long j10, String str, int i10);

    private native boolean nativeSetItsPreTime(long j10, int i10, int i11, int i12);

    private native boolean nativeSetLayerSceneMode(long j10, long j11, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSetLayersClickable(long j10, long j11, boolean z10);

    private static native void nativeSetLittle3DEnable(long j10, boolean z10);

    private native void nativeSetLocationLayerData(long j10, Bundle bundle);

    private native void nativeSetMapBackgroundImage(long j10, Bundle bundle);

    private native int nativeSetMapControlMode(long j10, int i10);

    private native void nativeSetMapLanguage(long j10, int i10, boolean z10);

    private native boolean nativeSetMapScene(long j10, int i10);

    private native boolean nativeSetMapSceneAttr(long j10, int i10);

    private native void nativeSetMapStatus(long j10, Bundle bundle);

    private static native void nativeSetMapStatusLimits(long j10, Bundle bundle);

    private native boolean nativeSetMapStatusLimitsLevel(long j10, int i10, int i11);

    private native boolean nativeSetMapTheme(long j10, int i10, Bundle bundle);

    private native boolean nativeSetMapThemeScene(long j10, int i10, int i11, Bundle bundle);

    private static native void nativeSetMaxAndMinZoomLevel(long j10, Bundle bundle);

    private native void nativeSetPoiTagEnable(long j10, int i10, boolean z10);

    private native void nativeSetRecommendPOIScene(long j10, int i10);

    private static native void nativeSetSkyboxStyle(long j10, int i10);

    private native void nativeSetStreetArrowShow(long j10, boolean z10);

    private static native void nativeSetStreetLayerNewDesignFlag(long j10, boolean z10);

    private native void nativeSetStreetMarkerClickable(long j10, String str, boolean z10);

    private native void nativeSetStreetRoadClickable(long j10, boolean z10);

    private native void nativeSetStyleMode(long j10, int i10);

    private native void nativeSetSupBackgroundDraw(long j10, boolean z10);

    private native void nativeSetTargetStreetCustomMarkerVisibility(long j10, boolean z10, String str);

    private native boolean nativeSetTestSwitch(long j10, boolean z10);

    private native void nativeSetTrafficUGCData(long j10, String str);

    private native void nativeSetUniversalFilter(long j10, String str);

    private native void nativeSetUseCustomVMP(long j10, boolean z10);

    private native void nativeSetVirtualPoiShowEnable(long j10, boolean z10);

    private native void nativeShowBaseIndoorMap(long j10, boolean z10);

    private native void nativeShowFootMarkGrid(long j10, boolean z10, String str);

    private native void nativeShowHotMap(long j10, boolean z10, int i10);

    private native void nativeShowHotMapWithUid(long j10, boolean z10, int i10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeShowLayers(long j10, long j11, boolean z10);

    private native void nativeShowMistMap(long j10, boolean z10, String str);

    private native void nativeShowOperatorDataByType(long j10, boolean z10, int i10);

    private native boolean nativeShowParticleEffect(long j10, int i10);

    private native boolean nativeShowParticleEffectByFileName(long j10, String str);

    private native boolean nativeShowParticleEffectByFilenameAndPos(long j10, String str, float f10, float f11, float f12);

    private native boolean nativeShowParticleEffectByName(long j10, String str, boolean z10);

    private native boolean nativeShowParticleEffectByType(long j10, int i10);

    private native boolean nativeShowParticleEffectByTypeAndPos(long j10, int i10, float f10, float f11, float f12);

    private native boolean nativeShowParticleEffectByTypeAndStyleID(long j10, int i10, int i11);

    private native void nativeShowSatelliteMap(long j10, boolean z10);

    private native void nativeShowStreetPOIMarker(long j10, boolean z10);

    private native void nativeShowStreetPopup(long j10, boolean z10);

    private native void nativeShowStreetRoadMap(long j10, boolean z10);

    private native void nativeShowTopicPOI(long j10, String str, boolean z10, String str2, boolean z11);

    private native void nativeShowTrafficMap(long j10, boolean z10);

    private native void nativeShowTrafficUGCMap(long j10, boolean z10);

    private native void nativeShowUniversalLayer(long j10, Bundle bundle);

    private native void nativeStartHeatMapFrameAnimation(long j10, long j11);

    private native void nativeStartIndoorAnimation(long j10);

    private native void nativeStopHeatMapFrameAnimation(long j10, long j11);

    private native void nativeSurfaceDestroyed(long j10, Surface surface);

    private native boolean nativeSwitchBaseIndoorMapFloor(long j10, String str, String str2);

    private native void nativeSwitchDayOrDarkTheme(long j10, int i10, boolean z10);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeSwitchLayer(long j10, long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSyncClearLayer(long j10, long j11);

    private native void nativeUnFocusTrafficUGCLabel(long j10);

    private native void nativeUpdateBaseLayers(long j10);

    private native void nativeUpdateDrawFPS(long j10);

    private native void nativeUpdateFootMarkGrid(long j10);

    private native void nativeUpdateHeatMapData(long j10, long j11, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeUpdateLayers(long j10, long j11);

    private native String nativeworldPointToScreenPoint(long j10, float f10, float f11, float f12);

    public static void renderClearShaderCache(String str) {
        nativeRenderClearShaderCache(str);
    }

    public String Scr2GeoInGesture(int i10, int i11) {
        long j10 = this.f38353b;
        return j10 != 0 ? nativeScr2GeoInGesture(j10, i10, i11) : "";
    }

    public void add3DModelIDForFilterList(String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeAdd3DModelIDForFilterList(j10, str);
        }
    }

    public boolean addBmLayerBelow(long j10, long j11, int i10, int i11) {
        return nativeAddBmLayerBelow(this.f38353b, j10, j11, i10, i11);
    }

    public void addHexagonMapData(long j10, Bundle bundle) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeAddHexagonMapData(j11, j10, bundle);
        }
    }

    public void addItemData(Bundle bundle, boolean z10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7896o(bundle, z10));
        }
    }

    public long addLayer(int i10, int i11, String str) {
        long jNativeAddLayer = nativeAddLayer(this.f38353b, i10, i11, str);
        this.f38356e.remove(Long.valueOf(jNativeAddLayer));
        return jNativeAddLayer;
    }

    public void addOneOverlayItem(Bundle bundle) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7883b(bundle));
        }
    }

    public void addOverlayItems(Bundle[] bundleArr, int i10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7884c(bundleArr, i10));
        }
    }

    public void addPopupData(Bundle bundle) {
        nativeAddPopupData(this.f38353b, bundle);
    }

    public void addRtPopData(Bundle bundle) {
        nativeAddRtPopData(this.f38353b, bundle);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeAddStreetCustomMarker(j10, bundle, bitmap);
        }
    }

    public void beginLocationLayerAnimation() {
        nativeBeginLocationLayerAnimation(this.f38353b);
    }

    public void cancelPreload(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeCancelPreload(j10, i10);
        }
    }

    public boolean cleanCache(int i10, boolean z10) {
        return nativeCleanCache(this.f38353b, i10, z10);
    }

    public void clearFullscreenMaskColor() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeClearFullscreenMaskColor(j10);
        }
    }

    public void clearHeatMapLayerCache(long j10) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeClearHeatMapLayerCache(j11, j10);
        }
    }

    public void clearHexagonLayerCache(long j10) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeClearHexagonLayerCache(j11, j10);
        }
    }

    public void clearLayer(long j10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7894m(j10));
        }
    }

    public void clearLocationLayerData(Bundle bundle) {
        nativeClearLocationLayerData(this.f38353b, bundle);
    }

    public void clearMistmapLayer() {
        nativeClearMistmapLayer(this.f38353b);
    }

    public void clearParticleSystemMemory() {
        nativeClearParticleSystemMemory(this.f38353b);
    }

    public void clearSDKLayer(long j10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7893l(j10));
        }
    }

    public void clearUniversalLayer() {
        nativeClearUniversalLayer(this.f38353b);
    }

    public boolean closeCache() {
        return nativeCloseCache(this.f38353b);
    }

    public void closeParticleEffect(String str) {
        nativeCloseParticleEffect(this.f38353b, str);
    }

    public void closeParticleEffectByType(int i10) {
        nativeCloseParticleEffectByType(this.f38353b, i10);
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        long jNativeCreate = nativeCreate();
        this.f38353b = jNativeCreate;
        nativeInitLayerCallback(jNativeCreate);
        return this.f38353b;
    }

    public long createByDuplicate(long j10) {
        long jNativeCreateDuplicate = nativeCreateDuplicate(j10);
        this.f38353b = jNativeCreateDuplicate;
        if (jNativeCreateDuplicate != 0) {
            nativeInitLayerCallback(jNativeCreateDuplicate);
        }
        return this.f38353b;
    }

    public long createDuplicate() {
        return nativeCreateDuplicate(this.f38353b);
    }

    public boolean customParticleEffectByType(int i10, Bundle bundle) {
        return nativeCustomParticleEffectByType(this.f38353b, i10, bundle);
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        if (this.f38353b == 0) {
            return 0;
        }
        this.f38354c = true;
        m42490b();
        int iNativeRelease = nativeRelease(this.f38353b);
        this.f38353b = 0L;
        return iNativeRelease;
    }

    public boolean downloadMapStyle(String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeDownloadMapStyle(j10, str);
        }
        return false;
    }

    public int draw() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeDraw(j10);
        }
        return 0;
    }

    public void enablePOIAnimation(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeEnablePOIAnimation(j10, z10);
        }
    }

    public void entrySearchTopic(int i10, String str, String str2) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeEntrySearchTopic(j10, i10, str, str2);
        }
    }

    public void exitSearchTopic() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeExitSearchTopic(j10);
        }
    }

    public void focusTrafficUGCLabel() {
        nativeFocusTrafficUGCLabel(this.f38353b);
    }

    public String geoPt3ToScrPoint(int i10, int i11, int i12) {
        return nativeGeoPt3ToScrPoint(this.f38353b, i10, i11, i12);
    }

    public String geoPtToScrPoint(int i10, int i11) {
        return nativeGeoPtToScrPoint(this.f38353b, i10, i11);
    }

    public boolean get3DModelEnable() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGet3DModelEnable(j10);
        }
        return false;
    }

    public float getAdapterZoomUnitsEx() {
        return nativeGetAdapterZoomUnitsEx(this.f38353b);
    }

    public Bundle getBaseRoadData() {
        long j10 = this.f38353b;
        if (j10 == 0) {
            return null;
        }
        return nativeGetBaseRoadData(j10);
    }

    public int getCacheSize(int i10) {
        return nativeGetCacheSize(this.f38353b, i10);
    }

    public boolean getCityInfoByBound(Bundle bundle) {
        return nativeGetCityInfoByBound(this.f38353b, bundle);
    }

    public String getCityInfoByID(int i10) {
        return nativeGetCityInfoByID(this.f38353b, i10);
    }

    public String getCurDrawPoiInfo(int i10) {
        long j10 = this.f38353b;
        return j10 != 0 ? nativeGetCurDrawPoiInfo(j10, i10) : "";
    }

    public boolean getCustomTrafficColorEnable() {
        long j10 = this.f38353b;
        if (0 == j10) {
            return false;
        }
        return nativeGetCustomTrafficColorEnable(j10);
    }

    public boolean getDEMEnable() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetDEMEnable(j10);
        }
        return false;
    }

    public float getDpiScale() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetDpiScale(j10);
        }
        return 1.0f;
    }

    public boolean getDrawHouseHeightEnable() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetDrawHouseHeightEnable(j10);
        }
        return false;
    }

    public Bundle getDrawingMapStatus() {
        return nativeGetDrawingMapStatus(this.f38353b);
    }

    public float getFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return nativeGetFZoomToBoundF(this.f38353b, bundle, bundle2);
    }

    public String getFocusedBaseIndoorMapInfo() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetFocusedBaseIndoorMapInfo(j10);
        }
        return null;
    }

    public int getFontSizeLevel() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetFontSizeLevel(j10);
        }
        return 1;
    }

    public int getHouseSmoothLevel() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetHouseSmoothLevel(j10);
        }
        return -1;
    }

    public int getIndoorMapShowMode(String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetIndoorMapShowMode(j10, str);
        }
        return 0;
    }

    public long getLayerIDByTag(String str) {
        if (this.f38353b == 0 || TextUtils.isEmpty(str)) {
            return 0L;
        }
        return nativeGetLayerIDByTag(this.f38353b, str);
    }

    public boolean getMapBarData(Bundle bundle) {
        return nativeGetMapBarData(this.f38353b, bundle);
    }

    public int getMapLanguage() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetMapLanguage(j10);
        }
        return 0;
    }

    public int getMapRenderType() {
        return nativeGetMapRenderType(this.f38353b);
    }

    public int getMapScene() {
        return nativeGetMapScene(this.f38353b);
    }

    public int getMapSceneAttr() {
        return nativeGetMapSceneAttr(this.f38353b);
    }

    public Bundle getMapStatus(boolean z10) {
        return nativeGetMapStatus(this.f38353b, z10);
    }

    public Bundle getMapStatusLimits() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetMapStatusLimits(j10);
        }
        return null;
    }

    public boolean getMapStatusLimitsLevel(int[] iArr) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetMapStatusLimitsLevel(j10, iArr);
        }
        return false;
    }

    public int getMapTheme() {
        return nativeGetMapTheme(this.f38353b);
    }

    public long getNativeMapPointer() {
        return this.f38353b;
    }

    public String getNearlyObjID(long j10, int i10, int i11, int i12) throws Throwable {
        NABaseMap nABaseMap;
        boolean zTryLock = false;
        try {
            zTryLock = this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (!zTryLock) {
                if (zTryLock) {
                    this.f38355d.readLock().unlock();
                }
                return "";
            }
            if (m42486a(j10)) {
                if (zTryLock) {
                    this.f38355d.readLock().unlock();
                }
                return "";
            }
            nABaseMap = this;
            try {
                String strNativeGetNearlyObjID = nABaseMap.nativeGetNearlyObjID(this.f38353b, j10, i10, i11, i12);
                if (zTryLock) {
                    nABaseMap.f38355d.readLock().unlock();
                }
                return strNativeGetNearlyObjID;
            } catch (Exception unused) {
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                if (!zTryLock) {
                    throw th3;
                }
                nABaseMap.f38355d.readLock().unlock();
                throw th3;
            }
        } catch (Exception unused2) {
            nABaseMap = this;
        } catch (Throwable th4) {
            th = th4;
            nABaseMap = this;
        }
        if (zTryLock) {
            nABaseMap.f38355d.readLock().unlock();
        }
        return "";
    }

    public String getPoiMarkData(int i10, int i11, int i12, int i13, boolean z10) {
        return nativeGetPoiMarkData(this.f38353b, i10, i11, i12, i13, z10);
    }

    public boolean getPoiTagEnable(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetPoiTagEnable(j10, i10);
        }
        return false;
    }

    public void getProjectMatrix(float[] fArr) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeGetProjectionMatrix(j10, fArr);
        }
    }

    public String getProjectionPt(String str) {
        return nativeGetProjectionPt(this.f38353b, str);
    }

    public int getScaleLevel(int i10, int i11) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetScaleLevel(j10, i10, i11);
        }
        return -1;
    }

    public int getSkyOffset() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetSkyOffset(j10);
        }
        return 0;
    }

    public int getSkyboxStyle() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeGetSkyboxStyle(j10);
        }
        return 0;
    }

    public String getStreetRoadNearPointFromCenter(double d10, double d11, int i10) {
        return nativeGetStreetRoadNearPointFromCenter(this.f38353b, d10, d11, i10);
    }

    public int getVMPMapCityInfo(Bundle bundle) {
        return nativeGetVMPMapCityInfo(this.f38353b, bundle);
    }

    public void getViewMatrix(float[] fArr) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeGetViewMatrix(j10, fArr);
        }
    }

    public boolean getVirtualPoiShowEnable() {
        return nativeGetVirtualPoiShowEnable(this.f38353b);
    }

    public float getZoomToBound(Bundle bundle, int i10, int i11) {
        return nativeGetZoomToBound(this.f38353b, bundle, i10, i11);
    }

    public float getZoomToBoundF(Bundle bundle) {
        return nativeGetZoomToBoundF(this.f38353b, bundle);
    }

    public boolean importMapTheme(int i10) {
        return nativeImportMapTheme(this.f38353b, i10);
    }

    public boolean init(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10, boolean z11) {
        long j10 = this.f38353b;
        return j10 != 0 && nativeInit(j10, str, str2, str3, str4, str5, str6, str7, i10, i11, i12, i13, i14, i15, i16, z10, z11);
    }

    public boolean initCustomStyle(String str, String str2) {
        long j10 = this.f38353b;
        if (j10 == 0) {
            return true;
        }
        nativeInitCustomStyle(j10, str, str2);
        return true;
    }

    public void initHeatMapData(long j10, Bundle bundle) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeInitHeatMapData(j11, j10, bundle);
        }
    }

    public boolean initWithOptions(Bundle bundle, boolean z10) {
        long j10 = this.f38353b;
        return j10 != 0 && nativeInitWithBundle(j10, bundle, z10);
    }

    public void interruptDraw(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeInterruptDraw(j10, z10);
        }
    }

    public boolean isAnimationRunning() {
        return nativeIsAnimationRunning(this.f38353b);
    }

    public boolean isBaseIndoorMapMode() {
        long j10 = this.f38353b;
        return j10 != 0 && nativeIsBaseIndoorMapMode(j10);
    }

    public boolean isBaseIndoorMapShow() {
        long j10 = this.f38353b;
        return j10 != 0 && nativeIsBaseIndoorMapShow(j10);
    }

    public boolean isEnableIndoor3D() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeIsEnableIndoor3D(j10);
        }
        return true;
    }

    public boolean isNaviMode() {
        return nativeIsNaviMode(this.f38353b);
    }

    public boolean isPointInFocusBarBorder(double d10, double d11, double d12) {
        long j10 = this.f38353b;
        return j10 != 0 && nativeIsPointInFocusBarBorder(j10, d10, d11, d12);
    }

    public boolean isPointInFocusIDRBorder(double d10, double d11) {
        long j10 = this.f38353b;
        return j10 != 0 && nativeIsPointInFocusIDRBorder(j10, d10, d11);
    }

    public boolean isStreetArrowShown() {
        return nativeIsStreetArrowShown(this.f38353b);
    }

    public boolean isStreetCustomMarkerShown() {
        return nativeIsStreetCustomMarkerShown(this.f38353b);
    }

    public boolean isStreetPOIMarkerShown() {
        long j10 = this.f38353b;
        return j10 != 0 && nativeIsStreetPOIMarkerShown(j10);
    }

    public boolean isStreetRoadClickable() {
        return nativeIsStreetRoadClickable(this.f38353b);
    }

    public boolean isSupBackgroundDraw() {
        long j10 = this.f38353b;
        if (j10 == 0) {
            return false;
        }
        return nativeIsSupBackgroundDraw(j10);
    }

    public boolean layersIsShow(long j10) throws Throwable {
        boolean zTryLock;
        boolean z10 = false;
        try {
            zTryLock = this.f38355d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (!zTryLock) {
                if (zTryLock) {
                    this.f38355d.readLock().unlock();
                }
                return false;
            }
            try {
                if (m42486a(j10)) {
                    if (zTryLock) {
                        this.f38355d.readLock().unlock();
                    }
                    return false;
                }
                boolean zNativeLayersIsShow = nativeLayersIsShow(this.f38353b, j10);
                if (zTryLock) {
                    this.f38355d.readLock().unlock();
                }
                return zNativeLayersIsShow;
            } catch (Exception unused) {
                if (zTryLock) {
                    this.f38355d.readLock().unlock();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = zTryLock;
                if (z10) {
                    this.f38355d.readLock().unlock();
                }
                throw th;
            }
        } catch (Exception unused2) {
            zTryLock = false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean moveLayerBelow(long j10, String str) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            return nativeMoveLayerBelow(j11, j10, str);
        }
        return false;
    }

    public boolean moveLayerBelowTo(long j10, int i10) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            return nativeMoveLayerBelowTo(j11, j10, i10);
        }
        return false;
    }

    public void moveToScrPoint(int i10, int i11) {
        nativeMoveToScrPoint(this.f38353b, i10, i11);
    }

    public native void nativeAddOneOverlayItem(long j10, Bundle bundle);

    public native void nativeAddOverlayItems(long j10, Bundle[] bundleArr, int i10);

    public native boolean nativeAddTileOverlay(long j10, Bundle bundle);

    public native boolean nativeCleanSDKTileDataCache(long j10, long j11);

    public native void nativeRemoveOneOverlayItem(long j10, Bundle bundle);

    public native void nativeUpdateOneOverlayItem(long j10, Bundle bundle);

    public native boolean nativeUpdateSDKTile(long j10, Bundle bundle);

    public void onBackground() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeOnBackground(j10);
        }
    }

    public void onForeground() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeOnForeground(j10);
        }
    }

    public void onGestureFinish() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeOnGestureFinish(j10);
        }
    }

    public void onGestureStart() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeOnGestureStart(j10);
        }
    }

    public String onHotcityGet() {
        return nativeOnHotcityGet(this.f38353b);
    }

    public void onPause() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeOnPause(j10);
        }
    }

    public boolean onRecordAdd(int i10) {
        return nativeOnRecordAdd(this.f38353b, i10);
    }

    public String onRecordGetAll() {
        return nativeOnRecordGetAll(this.f38353b);
    }

    public String onRecordGetAt(int i10) {
        return nativeOnRecordGetAt(this.f38353b, i10);
    }

    public boolean onRecordImport(boolean z10, boolean z11) {
        return nativeOnRecordImport(this.f38353b, z10, z11);
    }

    public boolean onRecordReload(int i10, boolean z10) {
        return nativeOnRecordReload(this.f38353b, i10, z10);
    }

    public boolean onRecordRemove(int i10, boolean z10) {
        return nativeOnRecordRemove(this.f38353b, i10, z10);
    }

    public boolean onRecordStart(int i10, boolean z10, int i11) {
        return nativeOnRecordStart(this.f38353b, i10, z10, i11);
    }

    public boolean onRecordSuspend(int i10, boolean z10, int i11) {
        return nativeOnRecordSuspend(this.f38353b, i10, z10, i11);
    }

    public void onResume() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeOnResume(j10);
        }
    }

    public String onSchcityGet(String str) {
        return nativeOnSchcityGet(this.f38353b, str);
    }

    public boolean onUsrcityMsgInterval(int i10) {
        return nativeOnUsrcityMsgInterval(this.f38353b, i10);
    }

    public int onWifiRecordAdd(int i10) {
        return nativeOnWifiRecordAdd(this.f38353b, i10);
    }

    public boolean performAction(String str) {
        return nativePerformAction(this.f38353b, str);
    }

    public boolean preLoad(int i10, List<C7664i> list) {
        if (this.f38353b != 0 && list != null && list.size() > 0) {
            Bundle bundle = new Bundle();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                C7664i c7664i = list.get(i11);
                ParcelItem parcelItem = new ParcelItem();
                Bundle bundle2 = new Bundle();
                bundle2.putDouble("x", c7664i.f37164d);
                bundle2.putDouble("y", c7664i.f37165e);
                bundle2.putDouble("z", c7664i.f37166f);
                bundle2.putFloat(MapBundleKey.MapObjKey.OBJ_LEVEL, c7664i.f37161a);
                bundle2.putInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, c7664i.f37162b);
                bundle2.putDouble("overlooking", c7664i.f37163c);
                parcelItem.setBundle(bundle2);
                arrayList.add(parcelItem);
            }
            if (arrayList.size() > 0) {
                ParcelItem[] parcelItemArr = new ParcelItem[arrayList.size()];
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    parcelItemArr[i12] = (ParcelItem) arrayList.get(i12);
                }
                bundle.putParcelableArray("points", parcelItemArr);
                return nativePreload(this.f38353b, bundle, i10);
            }
        }
        return false;
    }

    public void preLoadParticleFile(String str) {
        nativePreLoadParticleFile(this.f38353b, str);
    }

    public byte[] readMapResData(String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeReadMapResData(j10, str);
        }
        return null;
    }

    public void recycleMemory(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeRecycleMemory(j10, i10);
        }
    }

    public void remove3DModelIDForFilterList(String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeRemove3DModelIDForFilterList(j10, str);
        }
    }

    public void removeBmLayer(long j10) {
        nativeRemoveBmLayer(this.f38353b, j10);
    }

    public boolean removeItemData(Bundle bundle) {
        if (!m42485a()) {
            return false;
        }
        this.f38352a.submit(new RunnableC7882a(bundle));
        return true;
    }

    public void removeLayer(long j10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7891j(j10));
        }
    }

    public void removeOneOverlayItem(Bundle bundle) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7886e(bundle));
        }
    }

    public void removeOneOverlayItems(Bundle[] bundleArr) {
        if (bundleArr == null || !m42485a()) {
            return;
        }
        this.f38352a.submit(new RunnableC7887f(bundleArr));
    }

    public void removeStreetAllCustomMarker() {
        nativeRemoveStreetAllCustomMarker(this.f38353b);
    }

    public void removeStreetCustomMaker(String str) {
        nativeRemoveStreetCustomMaker(this.f38353b, str);
    }

    @Deprecated
    public void renderDone() {
    }

    public void renderInit(int i10, int i11, Surface surface, int i12) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeRenderInit(j10, i10, i11, surface, i12);
        }
    }

    @Deprecated
    public int renderRender() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeDraw(j10);
        }
        return 0;
    }

    public void renderResize(int i10, int i11) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeRenderResize(j10, i10, i11);
        }
    }

    public void resetImageRes() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeResetImageRes(j10);
        }
    }

    public boolean resumeCache() {
        return nativeResumeCache(this.f38353b);
    }

    public boolean saveCache() {
        try {
            return nativeSaveCache(this.f38353b);
        } catch (Throwable unused) {
            return false;
        }
    }

    public void saveScreenToLocal(String str, String str2) {
        nativeSaveScreenToLocal(this.f38353b, str, str2);
    }

    public String scrPtToGeoPoint(int i10, int i11) {
        return nativeScrPtToGeoPoint(this.f38353b, i10, i11);
    }

    public void set3DModelEnable(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSet3DModelEnable(j10, z10);
        }
    }

    public void setAllStreetCustomMarkerVisibility(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetAllStreetCustomMarkerVisibility(j10, z10);
        }
    }

    public void setAutoEnter3DByZoomIn(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativSetAuto3DEnter3DByZoomIn(j10, z10);
        }
    }

    public void setBackgroundColor(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetBackgroundColor(j10, i10);
        }
    }

    public void setCallback(C7671p c7671p) {
        BaseMapCallback.setMapCallback(this.f38353b, c7671p);
    }

    public void setCustomStyleEnable(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetCustomStyleEnable(j10, z10);
        }
    }

    public void setCustomTrafficColor(int i10, int i11, int i12, int i13) {
        long j10 = this.f38353b;
        if (0 == j10) {
            return;
        }
        nativeSetCustomTrafficColor(j10, i10, i11, i12, i13);
    }

    public void setCustomTrafficColorEnable(boolean z10) {
        long j10 = this.f38353b;
        if (0 == j10) {
            return;
        }
        nativeSetCustomTrafficColorEnable(j10, z10);
    }

    public void setDEMEnable(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetDEMEnable(j10, z10);
        }
    }

    public void setDpiScale(float f10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetDpiScale(j10, f10);
        }
    }

    public void setDrawHouseHeightEnable(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetDrawHouseHeightEnable(j10, z10);
        }
    }

    public void setEnableIndoor3D(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetEnableIndoor3D(j10, z10);
        }
    }

    public void setFeatureConfig(String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetFeatureConfig(j10, str);
        }
    }

    public void setFocus(long j10, long j11, boolean z10, Bundle bundle) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7895n(j10, j11, z10, bundle));
        }
    }

    public void setFontSizeLevel(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetFontSizeLevel(j10, i10);
        }
    }

    public void setFullscreenMaskColor(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetFullscreenMaskColor(j10, i10);
        }
    }

    public void setGlobalLightEnable(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetGlobalLightEnable(j10, z10);
        }
    }

    public void setHeatMapFrameAnimationIndex(long j10, int i10) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeSetHeatMapFrameAnimationIndex(j11, j10, i10);
        }
    }

    public void setHouseSmoothLevel(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetHouseSmoothLevel(j10, i10);
        }
    }

    public void setIndoorMapShowMode(String str, int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetIndoorMapShowMode(j10, str, i10);
        }
    }

    public boolean setItsPreTime(int i10, int i11, int i12) {
        return nativeSetItsPreTime(this.f38353b, i10, i11, i12);
    }

    public boolean setLayerSceneMode(long j10, int i10) {
        return nativeSetLayerSceneMode(this.f38353b, j10, i10);
    }

    public void setLayersClickable(long j10, boolean z10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7889h(j10, z10));
        }
    }

    public void setLittle3DEnable(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetLittle3DEnable(j10, z10);
        }
    }

    public void setLocationLayerData(Bundle bundle) {
        nativeSetLocationLayerData(this.f38353b, bundle);
    }

    public void setMapBackgroundImage(Bundle bundle) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetMapBackgroundImage(j10, bundle);
        }
    }

    public int setMapControlMode(int i10) {
        return nativeSetMapControlMode(this.f38353b, i10);
    }

    public void setMapLanguage(int i10, boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetMapLanguage(j10, i10, z10);
        }
    }

    public void setMapScene(int i10) {
        nativeSetMapScene(this.f38353b, i10);
    }

    public boolean setMapSceneAttr(int i10) {
        return nativeSetMapSceneAttr(this.f38353b, i10);
    }

    public void setMapStatus(Bundle bundle) {
        nativeSetMapStatus(this.f38353b, bundle);
    }

    public void setMapStatusLimits(Bundle bundle) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetMapStatusLimits(j10, bundle);
        }
    }

    public boolean setMapStatusLimitsLevel(int i10, int i11) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            return nativeSetMapStatusLimitsLevel(j10, i10, i11);
        }
        return false;
    }

    public boolean setMapTheme(int i10, Bundle bundle) {
        return nativeSetMapTheme(this.f38353b, i10, bundle);
    }

    public boolean setMapThemeScene(int i10, int i11, Bundle bundle) {
        return nativeSetMapThemeScene(this.f38353b, i10, i11, bundle);
    }

    public void setMaxAndMinZoomLevel(Bundle bundle) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetMaxAndMinZoomLevel(j10, bundle);
        }
    }

    public void setNewMapStatus(Bundle bundle) {
        nativeNewSetMapStatus(this.f38353b, bundle);
    }

    public void setPoiTagEnable(int i10, boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetPoiTagEnable(j10, i10, z10);
        }
    }

    public void setRecommendPOIScene(int i10) {
        nativeSetRecommendPOIScene(this.f38353b, i10);
    }

    public void setSkyboxStyle(int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetSkyboxStyle(j10, i10);
        }
    }

    public void setStreetArrowShow(boolean z10) {
        nativeSetStreetArrowShow(this.f38353b, z10);
    }

    public void setStreetLayerNewDesignFlag(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetStreetLayerNewDesignFlag(j10, z10);
        }
    }

    public void setStreetMarkerClickable(String str, boolean z10) {
        nativeSetStreetMarkerClickable(this.f38353b, str, z10);
    }

    public void setStreetRoadClickable(boolean z10) {
        nativeSetStreetRoadClickable(this.f38353b, z10);
    }

    public void setStyleMode(int i10) {
        nativeSetStyleMode(this.f38353b, i10);
    }

    public void setSupBackgroundDraw(boolean z10) {
        long j10 = this.f38353b;
        if (j10 == 0) {
            return;
        }
        nativeSetSupBackgroundDraw(j10, z10);
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z10, String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSetTargetStreetCustomMarkerVisibility(j10, z10, str);
        }
    }

    public boolean setTestSwitch(boolean z10) {
        return nativeSetTestSwitch(this.f38353b, z10);
    }

    public void setTrafficUGCData(String str) {
        nativeSetTrafficUGCData(this.f38353b, str);
    }

    public void setUniversalFilter(String str) {
        nativeSetUniversalFilter(this.f38353b, str);
    }

    public void setVirtualPoiShowEnable(boolean z10) {
        nativeSetVirtualPoiShowEnable(this.f38353b, z10);
    }

    public void showBaseIndoorMap(boolean z10) {
        nativeShowBaseIndoorMap(this.f38353b, z10);
    }

    public void showFootMarkGrid(boolean z10, String str) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeShowFootMarkGrid(j10, z10, str);
        }
    }

    public void showHotMap(boolean z10, int i10, String str) {
        nativeShowHotMapWithUid(this.f38353b, z10, i10, str);
    }

    public void showLayers(long j10, boolean z10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7888g(j10, z10));
        }
    }

    public void showMistMap(boolean z10, String str) {
        nativeShowMistMap(this.f38353b, z10, str);
    }

    public void showOperatorDataByType(boolean z10, int i10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeShowOperatorDataByType(j10, z10, i10);
        }
    }

    public boolean showParticleEffect(int i10) {
        return nativeShowParticleEffect(this.f38353b, i10);
    }

    public boolean showParticleEffectByFileName(String str) {
        return nativeShowParticleEffectByFileName(this.f38353b, str);
    }

    public boolean showParticleEffectByFilenameAndPos(String str, float f10, float f11, float f12) {
        return nativeShowParticleEffectByFilenameAndPos(this.f38353b, str, f10, f11, f12);
    }

    public boolean showParticleEffectByName(String str, boolean z10) {
        return nativeShowParticleEffectByName(this.f38353b, str, z10);
    }

    public boolean showParticleEffectByType(int i10) {
        return nativeShowParticleEffectByType(this.f38353b, i10);
    }

    public boolean showParticleEffectByTypeAndPos(int i10, float f10, float f11, float f12) {
        return nativeShowParticleEffectByTypeAndPos(this.f38353b, i10, f10, f11, f12);
    }

    public boolean showParticleEffectByTypeAndStyleID(int i10, int i11) {
        return nativeShowParticleEffectByTypeAndStyleID(this.f38353b, i10, i11);
    }

    public void showSatelliteMap(boolean z10) {
        nativeShowSatelliteMap(this.f38353b, z10);
    }

    public void showStreetPOIMarker(boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeShowStreetPOIMarker(j10, z10);
        }
    }

    public void showStreetPopup(boolean z10) {
        nativeShowStreetPopup(this.f38353b, z10);
    }

    public void showStreetRoadMap(boolean z10) {
        nativeShowStreetRoadMap(this.f38353b, z10);
    }

    public void showTopicPOI(String str, boolean z10, String str2, boolean z11) {
        nativeShowTopicPOI(this.f38353b, str, z10, str2, z11);
    }

    public void showTrafficMap(boolean z10) {
        nativeShowTrafficMap(this.f38353b, z10);
    }

    public void showTrafficUGCMap(boolean z10) {
        nativeShowTrafficUGCMap(this.f38353b, z10);
    }

    public void showUniversalLayer(Bundle bundle) {
        nativeShowUniversalLayer(this.f38353b, bundle);
    }

    public void startHeatMapFrameAnimation(long j10) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeStartHeatMapFrameAnimation(j11, j10);
        }
    }

    public void startIndoorAnimation() {
        nativeStartIndoorAnimation(this.f38353b);
    }

    public void stopHeatMapFrameAnimation(long j10) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeStopHeatMapFrameAnimation(j11, j10);
        }
    }

    public void surfaceDestroyed(Surface surface) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSurfaceDestroyed(j10, surface);
        }
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        return nativeSwitchBaseIndoorMapFloor(this.f38353b, str, str2);
    }

    public void switchDayOrDarkTheme(int i10, boolean z10) {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeSwitchDayOrDarkTheme(j10, i10, z10);
        }
    }

    public boolean switchLayer(long j10, long j11) {
        if (!m42485a()) {
            return false;
        }
        this.f38352a.submit(new RunnableC7892k(j10, j11));
        return true;
    }

    public void unFocusTrafficUGCLabel() {
        nativeUnFocusTrafficUGCLabel(this.f38353b);
    }

    public void updateBaseLayers() {
        nativeUpdateBaseLayers(this.f38353b);
    }

    public void updateDrawFPS() {
        long j10 = this.f38353b;
        if (j10 != 0) {
            nativeUpdateDrawFPS(j10);
        }
    }

    public void updateFootMarkGrid() {
        nativeUpdateFootMarkGrid(this.f38353b);
    }

    public void updateHeatMapData(long j10, Bundle bundle) {
        long j11 = this.f38353b;
        if (j11 != 0) {
            nativeUpdateHeatMapData(j11, j10, bundle);
        }
    }

    public void updateLayers(long j10) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7890i(j10));
        }
    }

    public void updateOneOverlayItem(Bundle bundle) {
        if (m42485a()) {
            this.f38352a.submit(new RunnableC7885d(bundle));
        }
    }

    public String worldPointToScreenPoint(float f10, float f11, float f12) {
        return nativeworldPointToScreenPoint(this.f38353b, f10, f11, f12);
    }

    public void showHotMap(boolean z10, int i10) {
        nativeShowHotMap(this.f38353b, z10, i10);
    }

    public float getZoomToBound(long j10, Bundle bundle, int i10, int i11) {
        return nativeGetZoomToBound(j10, bundle, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m42485a() {
        return (this.f38352a.isShutdown() || this.f38352a.isTerminated()) ? false : true;
    }
}
