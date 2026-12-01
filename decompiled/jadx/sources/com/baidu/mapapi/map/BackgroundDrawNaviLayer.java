package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.baidu.mapapi.map.entity.BackgroundNaviEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviLocEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapController;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BackgroundDrawNaviLayer extends AbsBackgroundDrawNaviLayer {

    /* JADX INFO: renamed from: a */
    private Paint f18161a;

    /* JADX INFO: renamed from: b */
    private Paint f18162b;

    /* JADX INFO: renamed from: c */
    private Point f18163c;

    /* JADX INFO: renamed from: d */
    private Path f18164d;

    /* JADX INFO: renamed from: e */
    private Bitmap f18165e;

    /* JADX INFO: renamed from: f */
    private final Object f18166f;

    /* JADX INFO: renamed from: g */
    private Bitmap f18167g;

    /* JADX INFO: renamed from: h */
    private final Object f18168h;

    /* JADX INFO: renamed from: i */
    private Bitmap f18169i;

    /* JADX INFO: renamed from: j */
    private final Object f18170j;

    /* JADX INFO: renamed from: k */
    private volatile C3780a f18171k;

    /* JADX INFO: renamed from: l */
    private volatile C3780a f18172l;

    /* JADX INFO: renamed from: m */
    private volatile C3780a f18173m;

    /* JADX INFO: renamed from: n */
    private volatile double f18174n;

    /* JADX INFO: renamed from: o */
    private volatile boolean f18175o;

    /* JADX INFO: renamed from: p */
    private volatile int f18176p;

    /* JADX INFO: renamed from: q */
    private volatile int f18177q;

    /* JADX INFO: renamed from: r */
    private volatile boolean f18178r;

    /* JADX INFO: renamed from: s */
    private volatile int f18179s;

    /* JADX INFO: renamed from: t */
    private AbsBackgroundDrawNaviLayer.EraseEffect f18180t;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BackgroundDrawNaviLayer$b */
    public static class C3781b {

        /* JADX INFO: renamed from: a */
        private final int f18189a;

        /* JADX INFO: renamed from: b */
        private final float f18190b;

        /* JADX INFO: renamed from: c */
        private final float f18191c;

        public C3781b(int i10, float f10, float f11) {
            this.f18189a = i10;
            this.f18190b = f10;
            this.f18191c = f11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BackgroundDrawNaviLayer$c */
    public static class C3782c {

        /* JADX INFO: renamed from: a */
        private final List<Float> f18192a;

        /* JADX INFO: renamed from: b */
        private final C3780a f18193b;

        public C3782c(List<Float> list, C3780a c3780a) {
            this.f18192a = list;
            this.f18193b = c3780a;
        }
    }

    public BackgroundDrawNaviLayer(Context context) {
        super(context, 1);
        this.f18166f = new Object();
        this.f18168h = new Object();
        this.f18170j = new Object();
        this.f18175o = true;
        this.f18178r = false;
        this.f18176p = Color.parseColor("#50D27D");
        this.f18179s = Color.parseColor("#E7F1F6");
        this.f18177q = 10;
        this.f18180t = AbsBackgroundDrawNaviLayer.EraseEffect.NONE;
    }

    /* JADX INFO: renamed from: a */
    private C3782c m16606a() {
        C3780a c3780a = this.f18172l;
        if (c3780a == null) {
            return null;
        }
        c3780a.m16615a();
        ArrayList arrayList = new ArrayList(2);
        C3780a c3780a2 = this.f18171k;
        if (c3780a2 == null) {
            arrayList.add(Float.valueOf(c3780a.f18185e));
            arrayList.add(Float.valueOf(c3780a.f18186f));
            return new C3782c(arrayList, c3780a);
        }
        long j10 = c3780a.f18187g - c3780a2.f18187g;
        if (j10 <= 0) {
            arrayList.add(Float.valueOf(c3780a.f18185e));
            arrayList.add(Float.valueOf(c3780a.f18186f));
            return new C3782c(arrayList, c3780a);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - c3780a.f18187g;
        if (jCurrentTimeMillis >= j10) {
            arrayList.add(Float.valueOf(c3780a.f18185e));
            arrayList.add(Float.valueOf(c3780a.f18186f));
            return new C3782c(arrayList, c3780a);
        }
        c3780a2.m16615a();
        float f10 = j10;
        arrayList.add(Float.valueOf(c3780a2.f18185e + ((((long) (c3780a.f18185e - c3780a2.f18185e)) * jCurrentTimeMillis) / f10)));
        arrayList.add(Float.valueOf(c3780a2.f18186f + ((((long) (c3780a.f18186f - c3780a2.f18186f)) * jCurrentTimeMillis) / f10)));
        return new C3782c(arrayList, c3780a2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private void m16609b(BackgroundDrawMapView.CanvasProxy canvasProxy, C3782c c3782c) {
        ArrayList<LatLng> routeShapePoints;
        int size;
        int i10;
        BackgroundNaviEntity backgroundNaviEntity = (BackgroundNaviEntity) this.mEntity;
        if (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty() || (size = routeShapePoints.size()) < 2) {
            return;
        }
        this.f18161a.setStrokeWidth(this.f18177q);
        C3781b c3781bM16605a = m16605a(c3782c);
        Point point = null;
        if (this.f18180t == AbsBackgroundDrawNaviLayer.EraseEffect.NONE) {
            c3781bM16605a = null;
        }
        if (c3781bM16605a != null) {
            i10 = c3781bM16605a.f18189a;
            point = new Point(c3781bM16605a.f18190b, c3781bM16605a.f18191c);
        } else {
            i10 = 0;
        }
        int iMin = Math.min(i10, size);
        if (iMin > 0 && this.f18180t == AbsBackgroundDrawNaviLayer.EraseEffect.ALREADY_PASSED_CHANGE_COLOR) {
            this.f18164d.reset();
            toScreenLocation(routeShapePoints.get(0), this.f18163c);
            Path path = this.f18164d;
            Point point2 = this.f18163c;
            path.moveTo(point2.f36417x, point2.f36418y);
            for (int i11 = 1; i11 < iMin; i11++) {
                toScreenLocation(routeShapePoints.get(i11), this.f18163c);
                Path path2 = this.f18164d;
                Point point3 = this.f18163c;
                path2.lineTo(point3.f36417x, point3.f36418y);
            }
            if (point != null) {
                this.f18164d.lineTo(point.f36417x, point.f36418y);
            }
            this.f18161a.setColor(this.f18179s);
            canvasProxy.drawPath(this.f18164d, this.f18161a);
        }
        int iMax = Math.max(0, iMin - 1);
        this.f18164d.reset();
        if (point != null) {
            this.f18164d.moveTo(point.f36417x, point.f36418y);
            iMax = Math.max(0, this.f18172l.f18181a.getnCurRouteShapeIdx() - 1);
        } else {
            toScreenLocation(routeShapePoints.get(iMax), this.f18163c);
            Path path3 = this.f18164d;
            Point point4 = this.f18163c;
            path3.moveTo(point4.f36417x, point4.f36418y);
        }
        for (int i12 = iMax + 1; i12 < size; i12++) {
            toScreenLocation(routeShapePoints.get(i12), this.f18163c);
            Path path4 = this.f18164d;
            Point point5 = this.f18163c;
            path4.lineTo(point5.f36417x, point5.f36418y);
        }
        this.f18161a.setColor(this.f18176p);
        canvasProxy.drawPath(this.f18164d, this.f18161a);
        if (this.f18175o) {
            synchronized (this.f18166f) {
                try {
                    Bitmap bitmap = this.f18165e;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        toScreenLocation(routeShapePoints.get(0), this.f18163c);
                        canvasProxy.drawBitmap(bitmap, this.f18163c.f36417x - (bitmap.getWidth() / 2.0f), this.f18163c.f36418y - bitmap.getHeight(), this.f18162b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (this.f18168h) {
                try {
                    Bitmap bitmap2 = this.f18167g;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        toScreenLocation(routeShapePoints.get(size - 1), this.f18163c);
                        canvasProxy.drawBitmap(bitmap2, this.f18163c.f36417x - (bitmap2.getWidth() / 2.0f), this.f18163c.f36418y - bitmap2.getHeight(), this.f18162b);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0085 A[EXC_TOP_SPLITTER, PHI: r1
      0x0085: PHI (r1v11 java.io.InputStream) = (r1v10 java.io.InputStream), (r1v22 java.io.InputStream) binds: [B:19:0x0083, B:15:0x007b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onCreate() throws Throwable {
        InputStream inputStreamOpen;
        Throwable th2;
        super.onCreate();
        Paint paint = new Paint();
        this.f18161a = paint;
        paint.setColor(this.f18176p);
        this.f18161a.setStyle(Paint.Style.STROKE);
        this.f18161a.setStrokeWidth(this.f18177q);
        this.f18161a.setPathEffect(new CornerPathEffect(2.5f));
        this.f18162b = new Paint();
        this.f18164d = new Path();
        this.f18163c = new Point();
        try {
            if (this.f18165e == null) {
                inputStreamOpen = this.mContext.getAssets().open("SDK_Default_Icon_Start.png");
                try {
                    try {
                        this.f18165e = BitmapFactory.decodeStream(inputStreamOpen);
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                        this.f18165e = null;
                        this.f18167g = null;
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th2;
                }
            } else {
                inputStreamOpen = null;
            }
            if (this.f18167g == null) {
                inputStreamOpen = this.mContext.getAssets().open("SDK_Default_Icon_End.png");
                this.f18167g = BitmapFactory.decodeStream(inputStreamOpen);
                inputStreamOpen.close();
            }
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
        } catch (IOException unused4) {
            inputStreamOpen = null;
        } catch (Throwable th4) {
            inputStreamOpen = null;
            th2 = th4;
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            throw th2;
        }
        synchronized (this.f18170j) {
            if (this.f18169i == null) {
                try {
                    InputStream inputStreamOpen2 = this.mContext.getAssets().open("SDK_Default_Icon_Passenger.png");
                    try {
                        this.f18169i = BitmapFactory.decodeStream(inputStreamOpen2);
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            if (inputStreamOpen2 != null) {
                                try {
                                    inputStreamOpen2.close();
                                } catch (Throwable th7) {
                                    th5.addSuppressed(th7);
                                }
                            }
                            throw th6;
                        }
                    }
                } catch (IOException unused5) {
                }
            }
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.f18165e;
        Bitmap bitmap2 = this.f18167g;
        Bitmap bitmap3 = this.f18169i;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            bitmap3.recycle();
        }
        this.f18165e = null;
        this.f18167g = null;
        this.f18169i = null;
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
        C3782c c3782cM16606a = m16606a();
        m16609b(canvasProxy, c3782cM16606a);
        m16608a(canvasProxy, c3782cM16606a);
        canvasProxy.restore();
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseColor(int i10) {
        this.f18179s = this.mContext.getResources().getColor(i10);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseEffect(AbsBackgroundDrawNaviLayer.EraseEffect eraseEffect) {
        this.f18180t = eraseEffect;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsLocationDirectionFollowPhone(boolean z10) {
        this.f18178r = z10;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsNeedShowStartAndEndMark(boolean z10) {
        this.f18175o = z10;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviEndMark(Bitmap bitmap) {
        synchronized (this.f18168h) {
            try {
                Bitmap bitmap2 = this.f18167g;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                this.f18167g = bitmap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviLocationMark(Bitmap bitmap) {
        synchronized (this.f18170j) {
            try {
                Bitmap bitmap2 = this.f18169i;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                this.f18169i = bitmap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteColor(int i10) {
        this.f18176p = this.mContext.getResources().getColor(i10);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteWidth(int i10) {
        this.f18177q = Math.min(30, Math.max(1, i10));
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviStartMark(Bitmap bitmap) {
        synchronized (this.f18166f) {
            try {
                Bitmap bitmap2 = this.f18165e;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                this.f18165e = bitmap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void updateHeading(double d10) {
        this.f18174n = d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateNaviRealTimeInfo(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity) {
        if (backgroundNaviRealTimeInfoEntity == null || backgroundNaviLocEntity == null) {
            return;
        }
        C3780a c3780a = this.f18172l;
        if (c3780a != null) {
            BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity2 = c3780a.f18181a;
            BackgroundNaviLocEntity backgroundNaviLocEntity2 = c3780a.f18182b;
            if (backgroundNaviLocEntity2.getGpsLatitude() == backgroundNaviLocEntity.getGpsLatitude() && backgroundNaviLocEntity2.getGpsLongitude() == backgroundNaviLocEntity.getPostLongitude()) {
                return;
            }
            if (backgroundNaviRealTimeInfoEntity2.getStPosY() == backgroundNaviRealTimeInfoEntity.getStPosY() && backgroundNaviRealTimeInfoEntity2.getStPosX() == backgroundNaviRealTimeInfoEntity.getStPosX()) {
                return;
            }
        }
        this.f18171k = c3780a;
        this.f18172l = new C3780a(backgroundNaviRealTimeInfoEntity, backgroundNaviLocEntity, (BackgroundNaviEntity) this.mEntity);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BackgroundDrawNaviLayer$a */
    public class C3780a {

        /* JADX INFO: renamed from: a */
        private final BackgroundNaviRealTimeInfoEntity f18181a;

        /* JADX INFO: renamed from: b */
        private final BackgroundNaviLocEntity f18182b;

        /* JADX INFO: renamed from: c */
        private final double f18183c;

        /* JADX INFO: renamed from: d */
        private final double f18184d;

        /* JADX INFO: renamed from: e */
        private int f18185e = -1;

        /* JADX INFO: renamed from: f */
        private int f18186f = -1;

        /* JADX INFO: renamed from: g */
        private final long f18187g;

        public C3780a(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity, BackgroundNaviEntity backgroundNaviEntity) {
            ArrayList<LatLng> routeShapePoints;
            this.f18181a = backgroundNaviRealTimeInfoEntity;
            this.f18182b = backgroundNaviLocEntity;
            LatLng latLng = (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty()) ? null : routeShapePoints.get(0);
            if (latLng != null) {
                this.f18183c = latLng.longitude;
                this.f18184d = latLng.latitude;
            } else {
                this.f18183c = 0.0d;
                this.f18184d = 0.0d;
            }
            this.f18187g = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: a */
        public void m16615a() {
            boolean zIsbIsNearOrFarawayStatus = this.f18181a.isbIsNearOrFarawayStatus();
            BackgroundDrawNaviLayer backgroundDrawNaviLayer = BackgroundDrawNaviLayer.this;
            if (zIsbIsNearOrFarawayStatus) {
                backgroundDrawNaviLayer.toScreenLocation((int) this.f18181a.getStPosX(), (int) this.f18181a.getStPosY(), BackgroundDrawNaviLayer.this.f18163c);
            } else {
                backgroundDrawNaviLayer.toScreenLocation((int) this.f18181a.getStCurStartPosX(), (int) this.f18181a.getStCurStartPosY(), BackgroundDrawNaviLayer.this.f18163c);
            }
            this.f18185e = BackgroundDrawNaviLayer.this.f18163c.f36417x;
            this.f18186f = BackgroundDrawNaviLayer.this.f18163c.f36418y;
        }

        /* JADX INFO: renamed from: a */
        public boolean m16616a(BackgroundNaviEntity backgroundNaviEntity) {
            ArrayList<LatLng> routeShapePoints;
            if (backgroundNaviEntity != null && (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) != null && !routeShapePoints.isEmpty()) {
                LatLng latLng = routeShapePoints.get(0);
                if (latLng.latitude == this.f18184d && latLng.longitude == this.f18183c) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16608a(BackgroundDrawMapView.CanvasProxy canvasProxy, C3782c c3782c) {
        Bitmap bitmap;
        MapController mapController;
        com.baidu.platform.comapi.map.MapStatus mapStatus;
        List list;
        float gpsDirection;
        C3780a c3780a = this.f18172l;
        if (c3780a == null || (bitmap = this.f18169i) == null || bitmap.isRecycled() || (mapController = this.mController) == null || (mapStatus = mapController.getMapStatus()) == null || c3782c == null || (list = c3782c.f18192a) == null || list.size() != 2) {
            return;
        }
        float fFloatValue = ((Float) list.get(0)).floatValue();
        float fFloatValue2 = ((Float) list.get(1)).floatValue();
        if (!this.f18178r) {
            gpsDirection = c3780a.f18182b.getGpsDirection() - mapStatus.rotation;
        } else {
            gpsDirection = (float) (this.f18174n - ((double) mapStatus.rotation));
        }
        canvasProxy.save();
        canvasProxy.rotate(gpsDirection, fFloatValue, fFloatValue2);
        canvasProxy.drawBitmap(bitmap, fFloatValue - (bitmap.getWidth() / 2.0f), fFloatValue2 - (bitmap.getHeight() / 2.0f), this.f18162b);
        canvasProxy.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private C3781b m16605a(C3782c c3782c) {
        if (c3782c == null) {
            return null;
        }
        List arrayList = c3782c.f18192a;
        C3780a c3780a = c3782c.f18193b;
        if (arrayList == null || c3780a == null) {
            return null;
        }
        if ((c3780a.f18181a.isbIsNearOrFarawayStatus() || (this.f18172l != null && this.f18172l.f18181a.isbIsNearOrFarawayStatus())) && (c3780a = this.f18173m) != null) {
            c3780a.m16615a();
            arrayList = new ArrayList(2);
            arrayList.add(Float.valueOf(c3780a.f18185e));
            arrayList.add(Float.valueOf(c3780a.f18186f));
        }
        if (c3780a == null || !c3780a.m16616a((BackgroundNaviEntity) this.mEntity)) {
            return null;
        }
        this.f18173m = c3780a;
        return new C3781b(c3780a.f18181a.getnCurRouteShapeIdx(), ((Float) arrayList.get(0)).floatValue(), ((Float) arrayList.get(1)).floatValue());
    }
}
