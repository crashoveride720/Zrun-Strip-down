package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Bundle;
import android.util.LruCache;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.map.MapController;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.mapapi.map.a */
/* JADX INFO: loaded from: classes2.dex */
class C3835a extends AbstractC3836b<Bundle> implements IBackgroundDrawBaseRouteLayer {

    /* JADX INFO: renamed from: a */
    private c f19162a;

    /* JADX INFO: renamed from: b */
    private Path f19163b;

    /* JADX INFO: renamed from: c */
    private Point f19164c;

    /* JADX INFO: renamed from: d */
    private Paint f19165d;

    /* JADX INFO: renamed from: e */
    private int f19166e;

    /* JADX INFO: renamed from: f */
    private int f19167f;

    /* JADX INFO: renamed from: g */
    private int f19168g;

    /* JADX INFO: renamed from: h */
    private final LruCache<String, b> f19169h;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final float f19170a;

        /* JADX INFO: renamed from: b */
        private final float f19171b;

        public b(float f10, float f11) {
            this.f19170a = f10;
            this.f19171b = f11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f19170a == bVar.f19170a && this.f19171b == bVar.f19171b;
        }

        public int hashCode() {
            return Float.hashCode(this.f19170a) + Float.hashCode(this.f19171b);
        }
    }

    public C3835a(Context context) {
        super(context);
        this.f19166e = Color.parseColor("#EFEEE9");
        this.f19167f = Color.parseColor("#9B9B9B");
        this.f19168g = Color.parseColor("#9B9B9B");
        this.f19169h = new LruCache<>(BmLocated.ALIGN_BOTTOM);
    }

    /* JADX INFO: renamed from: a */
    private b m16947a(int i10, int i11, com.baidu.platform.comapi.map.MapStatus mapStatus) {
        String str = i10 + SystemInfoUtil.COMMA + i11;
        LruCache<String, b> lruCache = this.f19169h;
        b bVar = lruCache != null ? lruCache.get(str) : null;
        if (bVar != null) {
            return bVar;
        }
        toScreenLocation(i10, i11, this.f19164c);
        Point point = this.f19164c;
        b bVar2 = new b(point.f36417x, point.f36418y);
        if (lruCache != null) {
            lruCache.put(str, bVar2);
        }
        return bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private void m16949b(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        int size;
        c cVar;
        MapController mapController;
        com.baidu.platform.comapi.map.MapStatus mapStatus;
        int length;
        Bundle bundle = (Bundle) this.mEntity;
        if (bundle == null || (size = bundle.size()) <= 0 || (cVar = this.f19162a) == null || (mapController = this.mController) == null || (mapStatus = mapController.getMapStatus()) == null) {
            return;
        }
        this.f19169h.evictAll();
        char c10 = 0;
        int i10 = 0;
        while (i10 < size && getLife() != 2) {
            cVar.m16953a(bundle.getBundle(String.valueOf(i10)));
            if (cVar.m16957e()) {
                float fM16952a = (float) cVar.m16952a();
                boolean zM16956d = cVar.m16956d();
                if (zM16956d || fM16952a > LlmConfig.TEMPERATURE_MIN) {
                    if (zM16956d) {
                        fM16952a = 0.0f;
                    }
                    int[] iArrM16954b = cVar.m16954b();
                    int[] iArrM16955c = cVar.m16955c();
                    if (iArrM16954b != null && iArrM16955c != null && (length = iArrM16954b.length) >= 2 && length == iArrM16955c.length) {
                        this.f19163b.reset();
                        b bVarM16947a = m16947a(iArrM16954b[c10], iArrM16955c[c10], mapStatus);
                        this.f19163b.moveTo(bVarM16947a.f19170a, bVarM16947a.f19171b);
                        for (int i11 = 1; i11 < length; i11++) {
                            if (getLife() == 2) {
                                return;
                            }
                            b bVarM16947a2 = m16947a(iArrM16954b[i11], iArrM16955c[i11], mapStatus);
                            this.f19163b.lineTo(bVarM16947a2.f19170a, bVarM16947a2.f19171b);
                        }
                        this.f19165d.setStrokeWidth(fM16952a);
                        this.f19165d.setColor(this.f19167f);
                        this.f19165d.setStyle(Paint.Style.STROKE);
                        if (zM16956d) {
                            this.f19165d.setColor(this.f19168g);
                            this.f19165d.setStyle(Paint.Style.FILL);
                        }
                        canvasProxy.drawPath(this.f19163b, this.f19165d);
                        cVar.m16958f();
                    }
                }
            }
            i10++;
            c10 = 0;
        }
    }

    @Override // com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onCreate() {
        super.onCreate();
        this.f19162a = new c();
        this.f19164c = new Point(-1, -1);
        this.f19163b = new Path();
        this.f19165d = new Paint();
    }

    @Override // com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDraw(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        com.baidu.platform.comapi.map.MapStatus mapStatus;
        com.baidu.platform.comapi.map.MapStatus.WinRound winRound;
        int i10;
        float f10;
        int iMin;
        MapController mapController = this.mController;
        if (mapController == null || (mapStatus = mapController.getMapStatus()) == null || (winRound = mapStatus.winRound) == null) {
            return;
        }
        int iAbs = Math.abs(winRound.right - winRound.left);
        int iAbs2 = Math.abs(winRound.bottom - winRound.top);
        if (iAbs2 <= 0 || iAbs <= 0 || this.mWidth <= 0 || this.mHeight <= 0) {
            return;
        }
        canvasProxy.save();
        canvasProxy.translate((this.mWidth - iAbs) / 2.0f, (this.mHeight - iAbs2) / 2.0f);
        int i11 = this.mWidth;
        if (i11 != iAbs && (i10 = this.mHeight) != iAbs2) {
            if (i11 < iAbs || i10 < iAbs2) {
                if (i11 > iAbs || i10 > iAbs2) {
                    f10 = i11 <= iAbs ? i10 / iAbs2 : i11 / iAbs;
                } else {
                    iMin = Math.min(iAbs / i11, iAbs2 / i10);
                }
                canvasProxy.scale(f10, f10, this.mWidth / 2.0f, this.mHeight / 2.0f);
            } else {
                iMin = Math.min(i11 / iAbs, i10 / iAbs2);
            }
            f10 = iMin;
            canvasProxy.scale(f10, f10, this.mWidth / 2.0f, this.mHeight / 2.0f);
        }
        m16948a(canvasProxy);
        m16949b(canvasProxy);
        canvasProxy.restore();
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setBackgroundColor(int i10) {
        this.f19166e = this.mContext.getResources().getColor(i10);
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setRouteColor(int i10) {
        setRouteLineColor(i10);
        setRouteSurfaceColor(i10);
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setRouteLineColor(int i10) {
        this.f19167f = this.mContext.getResources().getColor(i10);
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawBaseRouteLayer
    public void setRouteSurfaceColor(int i10) {
        this.f19168g = this.mContext.getResources().getColor(i10);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private Bundle f19172a;

        private c() {
        }

        /* JADX INFO: renamed from: a */
        public double m16952a() {
            Bundle bundle = this.f19172a;
            if (bundle == null) {
                return 0.0d;
            }
            return bundle.getDouble("ulWidth", 0.0d);
        }

        /* JADX INFO: renamed from: b */
        public int[] m16954b() {
            Bundle bundle = this.f19172a;
            if (bundle == null) {
                return null;
            }
            return bundle.getIntArray("allPtX");
        }

        /* JADX INFO: renamed from: c */
        public int[] m16955c() {
            Bundle bundle = this.f19172a;
            if (bundle == null) {
                return null;
            }
            return bundle.getIntArray("allPtY");
        }

        /* JADX INFO: renamed from: d */
        public boolean m16956d() {
            Bundle bundle = this.f19172a;
            return bundle != null && bundle.getInt("bIsClosedRegion", 0) == 1;
        }

        /* JADX INFO: renamed from: e */
        public boolean m16957e() {
            return this.f19172a != null;
        }

        /* JADX INFO: renamed from: f */
        public void m16958f() {
            this.f19172a = null;
        }

        /* JADX INFO: renamed from: a */
        public void m16953a(Bundle bundle) {
            this.f19172a = bundle;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16948a(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        canvasProxy.drawColor(this.f19166e);
    }
}
