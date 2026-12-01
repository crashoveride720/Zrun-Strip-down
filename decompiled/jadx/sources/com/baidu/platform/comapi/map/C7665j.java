package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.map.C4083b;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.lang.ref.WeakReference;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.j */
/* JADX INFO: loaded from: classes3.dex */
class C7665j implements SurfaceRenderer {

    /* JADX INFO: renamed from: a */
    public static boolean f37167a = false;

    /* JADX INFO: renamed from: d */
    private InterfaceC7676u f37170d;

    /* JADX INFO: renamed from: e */
    private WeakReference<MapSurfaceView> f37171e;

    /* JADX INFO: renamed from: f */
    private WeakReference<MapTextureView> f37172f;

    /* JADX INFO: renamed from: g */
    private CaptureMapViewListener f37173g;

    /* JADX INFO: renamed from: i */
    private int f37175i;

    /* JADX INFO: renamed from: j */
    private int f37176j;

    /* JADX INFO: renamed from: k */
    private int f37177k;

    /* JADX INFO: renamed from: l */
    private int f37178l;

    /* JADX INFO: renamed from: m */
    private Bitmap.Config f37179m;

    /* JADX INFO: renamed from: n */
    private InterfaceC7659d f37180n;

    /* JADX INFO: renamed from: o */
    private boolean f37181o;

    /* JADX INFO: renamed from: p */
    private int f37182p;

    /* JADX INFO: renamed from: q */
    private int f37183q;

    /* JADX INFO: renamed from: r */
    private int f37184r;

    /* JADX INFO: renamed from: v */
    public int f37188v;

    /* JADX INFO: renamed from: w */
    public int f37189w;

    /* JADX INFO: renamed from: b */
    private AppBaseMap f37168b = null;

    /* JADX INFO: renamed from: c */
    private boolean f37169c = false;

    /* JADX INFO: renamed from: h */
    private volatile boolean f37174h = false;

    /* JADX INFO: renamed from: s */
    private long f37185s = 0;

    /* JADX INFO: renamed from: t */
    private boolean f37186t = false;

    /* JADX INFO: renamed from: u */
    private volatile boolean f37187u = false;

    /* JADX INFO: renamed from: x */
    public int f37190x = 0;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.j$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MapSurfaceView f37191a;

        public a(MapSurfaceView mapSurfaceView) {
            this.f37191a = mapSurfaceView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapSurfaceView mapSurfaceView = this.f37191a;
            if (mapSurfaceView != null) {
                mapSurfaceView.setBackgroundResource(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.j$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f37193a;

        public b(Bitmap bitmap) {
            this.f37193a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7665j.this.f37173g.onCompleted(this.f37193a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.j$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bitmap f37195a;

        public c(Bitmap bitmap) {
            this.f37195a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7665j.this.f37173g.onCompleted(this.f37195a);
        }
    }

    public C7665j(MapTextureView mapTextureView, InterfaceC7676u interfaceC7676u) {
        this.f37172f = new WeakReference<>(mapTextureView);
        this.f37170d = interfaceC7676u;
    }

    /* JADX INFO: renamed from: a */
    private void m40899a(Object obj) {
        Object obj2;
        MapTextureView mapTextureView;
        int i10;
        int i11;
        MapSurfaceView mapSurfaceView;
        int i12;
        int i13;
        if (this.f37173g == null) {
            return;
        }
        WeakReference<MapSurfaceView> weakReference = this.f37171e;
        if (weakReference == null || (mapSurfaceView = weakReference.get()) == null || (i12 = this.f37175i) <= 0 || (i13 = this.f37176j) <= 0) {
            obj2 = obj;
        } else {
            obj2 = obj;
            MapTaskManager.postToMainThread(new b(mapSurfaceView.captureImageFromSurface(this.f37177k, this.f37178l, i12, i13, obj2, this.f37179m)), 0L);
        }
        WeakReference<MapTextureView> weakReference2 = this.f37172f;
        if (weakReference2 == null || (mapTextureView = weakReference2.get()) == null || (i10 = this.f37175i) <= 0 || (i11 = this.f37176j) <= 0) {
            return;
        }
        MapTaskManager.postToMainThread(new c(mapTextureView.captureImageFromSurface(this.f37177k, this.f37178l, i10, i11, obj2, this.f37179m)), 0L);
    }

    /* JADX INFO: renamed from: b */
    public void m40907b() {
        this.f37187u = true;
    }

    /* JADX INFO: renamed from: c */
    public void m40908c() {
        this.f37187u = false;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onDrawFrame(Object obj) {
        List<InterfaceC7677v> list;
        List<InterfaceC7677v> list2;
        InterfaceC7659d interfaceC7659d;
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MapSurfaceView mapSurfaceView2;
        if (m40900a()) {
            if (!this.f37186t) {
                this.f37186t = true;
                WeakReference<MapSurfaceView> weakReference = this.f37171e;
                if (weakReference != null && (mapSurfaceView2 = weakReference.get()) != null) {
                    try {
                        mapSurfaceView2.post(new a(mapSurfaceView2));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f37167a) {
                f37167a = false;
                return;
            }
            if (this.f37187u) {
                return;
            }
            int iDraw = this.f37168b.Draw();
            WeakReference<MapSurfaceView> weakReference2 = this.f37171e;
            if (weakReference2 != null && (mapSurfaceView = weakReference2.get()) != null) {
                if (iDraw == 1) {
                    mapSurfaceView.requestRender();
                } else if (mapSurfaceView.getRenderMode() != 0) {
                    mapSurfaceView.setRenderMode(0);
                }
            }
            WeakReference<MapTextureView> weakReference3 = this.f37172f;
            if (weakReference3 != null && (mapTextureView = weakReference3.get()) != null) {
                if (iDraw == 1) {
                    mapTextureView.requestRender();
                } else if (mapTextureView.getRenderMode() != 0) {
                    mapTextureView.setRenderMode(0);
                }
            }
            if (this.f37174h) {
                this.f37174h = false;
                if (this.f37173g != null) {
                    m40899a(obj);
                }
            }
            if (!this.f37181o) {
                int i10 = this.f37182p + 1;
                this.f37182p = i10;
                if (i10 == 2 && (interfaceC7659d = this.f37180n) != null) {
                    interfaceC7659d.m40834a();
                    if (OpenLogUtil.isMapLogEnable()) {
                        C4077a.m17512a().m17515a("BasicMap onDrawFirstFrame");
                    }
                }
                this.f37181o = this.f37182p == 2;
            }
            WeakReference<MapSurfaceView> weakReference4 = this.f37171e;
            C4083b baseMap = (weakReference4 == null || weakReference4.get() == null) ? null : this.f37171e.get().getBaseMap();
            if (baseMap != null && (list2 = baseMap.f20417v) != null) {
                for (InterfaceC7677v interfaceC7677v : list2) {
                    C4100s c4100sM17685n = baseMap.m17685n();
                    if (interfaceC7677v != null) {
                        interfaceC7677v.mo16708a((GL10) null, c4100sM17685n);
                    }
                }
            }
            WeakReference<MapTextureView> weakReference5 = this.f37172f;
            C4083b baseMap2 = (weakReference5 == null || weakReference5.get() == null) ? null : this.f37172f.get().getBaseMap();
            if (baseMap2 == null || (list = baseMap2.f20417v) == null) {
                return;
            }
            for (InterfaceC7677v interfaceC7677v2 : list) {
                C4100s c4100sM17685n2 = baseMap2.m17685n();
                if (interfaceC7677v2 != null) {
                    interfaceC7677v2.mo16708a((GL10) null, c4100sM17685n2);
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceChanged(int i10, int i11) {
        AppBaseMap appBaseMap = this.f37168b;
        if (appBaseMap != null) {
            appBaseMap.renderResize(i10, i11);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap onSurfaceChanged width = " + i10 + "; height = " + i11);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceCreated(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.f37181o = false;
        this.f37182p = 0;
        this.f37184r = 0;
        this.f37183q = 0;
        if (m40900a()) {
            this.f37168b.renderInit(i10, i11, surfaceHolder != null ? surfaceHolder.getSurface() : null, i12);
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("BasicMap onSurfaceCreated ok");
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        Surface surface = surfaceHolder != null ? surfaceHolder.getSurface() : null;
        AppBaseMap appBaseMap = this.f37168b;
        if (appBaseMap != null) {
            appBaseMap.surfaceDestroyed(surface);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("BasicMap onSurfaceDestroyed");
        }
    }

    public C7665j(WeakReference<MapSurfaceView> weakReference, InterfaceC7676u interfaceC7676u) {
        this.f37170d = interfaceC7676u;
        this.f37171e = weakReference;
    }

    /* JADX INFO: renamed from: a */
    public void m40905a(AppBaseMap appBaseMap) {
        this.f37168b = appBaseMap;
    }

    /* JADX INFO: renamed from: a */
    public void m40906a(boolean z10) {
        this.f37169c = z10;
    }

    /* JADX INFO: renamed from: a */
    private boolean m40900a() {
        return this.f37168b != null && this.f37169c;
    }

    /* JADX INFO: renamed from: a */
    public void m40901a(CaptureMapViewListener captureMapViewListener, int i10, int i11) {
        this.f37174h = true;
        this.f37173g = captureMapViewListener;
        this.f37175i = i10;
        this.f37176j = i11;
        this.f37179m = null;
    }

    /* JADX INFO: renamed from: a */
    public void m40903a(CaptureMapViewListener captureMapViewListener, int i10, int i11, Bitmap.Config config) {
        this.f37174h = true;
        this.f37173g = captureMapViewListener;
        this.f37175i = i10;
        this.f37176j = i11;
        this.f37179m = config;
    }

    /* JADX INFO: renamed from: a */
    public void m40902a(CaptureMapViewListener captureMapViewListener, int i10, int i11, int i12, int i13, Bitmap.Config config) {
        this.f37174h = true;
        this.f37173g = captureMapViewListener;
        this.f37177k = i10;
        this.f37178l = i11;
        this.f37175i = i12;
        this.f37176j = i13;
        this.f37179m = config;
    }

    /* JADX INFO: renamed from: a */
    public void m40904a(InterfaceC7659d interfaceC7659d) {
        this.f37180n = interfaceC7659d;
    }
}
