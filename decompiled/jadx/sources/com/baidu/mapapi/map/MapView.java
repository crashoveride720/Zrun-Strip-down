package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.android.common.util.DeviceId;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.BMapManagerInternal;
import com.baidu.mapsdkplatform.comapi.MapAuthListener;
import com.baidu.mapsdkplatform.comapi.commonutils.AssetsLoadUtil;
import com.baidu.mapsdkplatform.comapi.map.C4084c;
import com.baidu.mapsdkplatform.comapi.map.C4086e;
import com.baidu.mapsdkplatform.comapi.map.C4098q;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.mapsdkplatform.comapi.map.ViewOnTouchListenerC4106y;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.InterfaceC7677v;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.p174c.C7600b;
import com.baidu.platform.comapi.util.C7695h;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.base.sdkauth.EnumC7881a;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.util.HashMap;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public final class MapView extends ViewGroup {

    /* JADX INFO: renamed from: a */
    private static final String f18579a = "MapView";

    /* JADX INFO: renamed from: b */
    private static String f18580b;

    /* JADX INFO: renamed from: c */
    private static int f18581c;

    /* JADX INFO: renamed from: d */
    private static int f18582d;

    /* JADX INFO: renamed from: e */
    private static final SparseIntArray f18583e;

    /* JADX INFO: renamed from: A */
    private int f18584A;

    /* JADX INFO: renamed from: B */
    private int f18585B;

    /* JADX INFO: renamed from: C */
    private int f18586C;

    /* JADX INFO: renamed from: D */
    private int f18587D;

    /* JADX INFO: renamed from: E */
    private boolean f18588E;

    /* JADX INFO: renamed from: f */
    private MapSurfaceView f18589f;

    /* JADX INFO: renamed from: g */
    private BaiduMap f18590g;

    /* JADX INFO: renamed from: h */
    private ImageView f18591h;

    /* JADX INFO: renamed from: i */
    private Bitmap f18592i;

    /* JADX INFO: renamed from: j */
    private ViewOnTouchListenerC4106y f18593j;

    /* JADX INFO: renamed from: k */
    private Point f18594k;

    /* JADX INFO: renamed from: l */
    private Point f18595l;

    /* JADX INFO: renamed from: m */
    private RelativeLayout f18596m;

    /* JADX INFO: renamed from: n */
    private TextView f18597n;

    /* JADX INFO: renamed from: o */
    private TextView f18598o;

    /* JADX INFO: renamed from: p */
    private ImageView f18599p;

    /* JADX INFO: renamed from: q */
    private Context f18600q;

    /* JADX INFO: renamed from: r */
    private final Object f18601r;

    /* JADX INFO: renamed from: s */
    private boolean f18602s;

    /* JADX INFO: renamed from: t */
    private MapAuthListener f18603t;

    /* JADX INFO: renamed from: u */
    private int f18604u;

    /* JADX INFO: renamed from: v */
    private boolean f18605v;

    /* JADX INFO: renamed from: w */
    private boolean f18606w;

    /* JADX INFO: renamed from: x */
    private float f18607x;

    /* JADX INFO: renamed from: y */
    private int f18608y;

    /* JADX INFO: renamed from: z */
    private int f18609z;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.MapView$a */
    public class C3806a implements MapAuthListener {
        public C3806a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.MapAuthListener
        public void setAuthParam(String str) {
            synchronized (MapView.this.f18601r) {
                try {
                    if (MapView.this.f18602s) {
                        return;
                    }
                    if (str != null) {
                        C7695h.m40993b().m40995a(str, EnumC7881a.ParkingSpace.m42469a());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.MapView$b */
    public class C3807b implements C4084c.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CustomMapStyleCallBack f18611a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MapCustomStyleOptions f18612b;

        public C3807b(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f18611a = customMapStyleCallBack;
            this.f18612b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onCustomMapStyleLoadFailed(int i10, String str, String str2) {
            HashMap map = new HashMap();
            map.put(DeviceId.CUIDInfo.I_FIXED, "local");
            map.put("E", "0");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", map);
            CustomMapStyleCallBack customMapStyleCallBack = this.f18611a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i10, str, str2)) && !MapView.this.f18588E) {
                MapView.this.m16823a(str2, this.f18612b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onCustomMapStyleLoadSuccess(boolean z10, String str) {
            HashMap map = new HashMap();
            map.put(DeviceId.CUIDInfo.I_FIXED, "online");
            map.put("E", "1");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", map);
            CustomMapStyleCallBack customMapStyleCallBack = this.f18611a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z10, str)) && z10 && !TextUtils.isEmpty(str)) {
                MapView.this.m16824a(str, "");
                MapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f18611a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                MapView.this.m16823a(str, this.f18612b);
                MapView.this.f18588E = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.MapView$c */
    public class C3808c implements InterfaceC7677v {
        public C3808c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16706a(C4100s c4100s) {
            if (MapView.this.f18589f == null || MapView.this.f18589f.getController() == null) {
                return;
            }
            float zoomLevel = MapView.this.f18589f.getZoomLevel();
            float f10 = MapView.this.f18589f.getController().mMinZoomLevel;
            MapView mapView = MapView.this;
            if (zoomLevel < f10) {
                zoomLevel = mapView.f18589f.getController().mMinZoomLevel;
            } else if (zoomLevel > mapView.f18589f.getController().mMaxZoomLevel) {
                zoomLevel = MapView.this.f18589f.getController().mMaxZoomLevel;
            }
            if (Math.abs(MapView.this.f18607x - zoomLevel) > LlmConfig.TEMPERATURE_MIN) {
                MapView.this.updateScaleUI(zoomLevel);
            }
            MapView.this.m16816a();
            MapView.this.requestLayout();
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public boolean mo16720b(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public boolean mo16724c(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public boolean mo16727d(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: e */
        public void mo16728e(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: f */
        public void mo16729f(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: g */
        public void mo16730g(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        public void onFirstMapTileLoaded() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16717b(C4100s c4100s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16722c(C4100s c4100s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public void mo16726d(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16718b(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16723c(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public void mo16725d() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16719b(String str) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16721c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16716b() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16705a(MotionEvent motionEvent) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16707a(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16708a(GL10 gl10, C4100s c4100s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16709a(boolean z10) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16710a(boolean z10, int i10) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16711a(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16712a(Point point, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16713a(MotionEvent motionEvent, float f10, float f11, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16714a(BmDrawItem bmDrawItem) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16715a(String str) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16704a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.MapView$d */
    public class ViewOnClickListenerC3809d implements View.OnClickListener {
        public ViewOnClickListenerC3809d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = MapView.this.f18589f.getZoomLevel();
            float fFloor = zoomLevel - 1.0f;
            double d10 = zoomLevel;
            if (Math.floor(d10) != d10) {
                fFloor = (float) Math.floor(d10);
            }
            if (MapView.this.f18589f.getController() == null) {
                return;
            }
            float fMax = Math.max(fFloor, MapView.this.f18589f.getController().mMinZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            MapView.this.f18589f.setZoomLevel(fMax);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.MapView$e */
    public class ViewOnClickListenerC3810e implements View.OnClickListener {
        public ViewOnClickListenerC3810e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = MapView.this.f18589f.getZoomLevel();
            float fCeil = 1.0f + zoomLevel;
            double d10 = zoomLevel;
            if (((int) Math.ceil(d10)) != ((int) zoomLevel)) {
                fCeil = (float) Math.ceil(d10);
            }
            if (MapView.this.f18589f.getController() == null) {
                return;
            }
            float fMin = Math.min(fCeil, MapView.this.f18589f.getController().mMaxZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            MapView.this.f18589f.setZoomLevel(fMin);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.MapView$f */
    public class RunnableC3811f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f18617a;

        public RunnableC3811f(View view) {
            this.f18617a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapView.this.removeView(this.f18617a);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f18583e = sparseIntArray;
        sparseIntArray.append(3, 2000000);
        sparseIntArray.append(4, CrashStatKey.STATS_REPORT_FINISHED);
        sparseIntArray.append(5, 500000);
        sparseIntArray.append(6, 200000);
        sparseIntArray.append(7, ComplexPt.TEN_THOUSAND);
        sparseIntArray.append(8, 50000);
        sparseIntArray.append(9, ErrorCode.ERROR_IVW_ENGINE_UNINI);
        sparseIntArray.append(10, 20000);
        sparseIntArray.append(11, 10000);
        sparseIntArray.append(12, 5000);
        sparseIntArray.append(13, 2000);
        sparseIntArray.append(14, 1000);
        sparseIntArray.append(15, 500);
        sparseIntArray.append(16, 200);
        sparseIntArray.append(17, 100);
        sparseIntArray.append(18, 50);
        sparseIntArray.append(19, 20);
        sparseIntArray.append(20, 10);
        sparseIntArray.append(21, 5);
        sparseIntArray.append(22, 2);
        sparseIntArray.append(23, 2);
        sparseIntArray.append(24, 2);
        sparseIntArray.append(25, 2);
        sparseIntArray.append(26, 2);
    }

    public MapView(Context context) {
        super(context);
        this.f18601r = new Object();
        this.f18602s = false;
        this.f18603t = new C3806a();
        this.f18604u = LogoPosition.logoPostionleftBottom.ordinal();
        this.f18605v = true;
        this.f18606w = true;
        this.f18588E = false;
        m16818a(context, (BaiduMapOptions) null);
    }

    /* JADX INFO: renamed from: a */
    private void m16818a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        this.f18600q = context;
        C4086e.m17736c();
        BMapManager.init();
        if (SysOSUtil.getAuthToken() != null) {
            synchronized (this.f18601r) {
                C7695h.m40993b().m40995a(SysOSUtil.getAuthToken(), EnumC7881a.ParkingSpace.m42469a() | EnumC7881a.WaterMark.m42469a());
                this.f18602s = false;
            }
        } else {
            BMapManagerInternal.getInstance().setMapAuthListener(this.f18603t);
            PermissionCheck.permissionCheck();
        }
        m16819a(context, baiduMapOptions, f18580b, f18581c);
        m16817a(context);
        m16829c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f18292h) {
            this.f18593j.setVisibility(4);
        }
        m16827b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f18293i) {
            this.f18596m.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.f18294j) != null) {
            this.f18604u = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f18296l) != null) {
            this.f18595l = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.f18295k) != null) {
            this.f18594k = point;
        }
        m16835e();
        m16826b();
    }

    /* JADX INFO: renamed from: b */
    private void m16827b(Context context) {
        this.f18596m = new RelativeLayout(context);
        this.f18596m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f18597n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f18597n.setTextColor(Color.parseColor("#FFFFFF"));
        this.f18597n.setTextSize(2, 11.0f);
        TextView textView = this.f18597n;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f18597n.setLayoutParams(layoutParams);
        this.f18597n.setId(Integer.MAX_VALUE);
        this.f18596m.addView(this.f18597n);
        this.f18598o = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f18598o.setTextColor(Color.parseColor("#000000"));
        this.f18598o.setTextSize(2, 11.0f);
        this.f18598o.setLayoutParams(layoutParams2);
        this.f18596m.addView(this.f18598o);
        this.f18599p = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f18597n.getId());
        ImageView imageView = this.f18599p;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams3);
            Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile("icon_scale.9.png", context);
            if (bitmapLoadAssetsFile != null) {
                byte[] ninePatchChunk = bitmapLoadAssetsFile.getNinePatchChunk();
                if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                    this.f18599p.setBackgroundDrawable(new NinePatchDrawable(bitmapLoadAssetsFile, ninePatchChunk, new Rect(), null));
                }
            }
            this.f18596m.addView(this.f18599p);
        }
        addView(this.f18596m);
    }

    /* JADX INFO: renamed from: c */
    private void m16829c(Context context) {
        ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = new ViewOnTouchListenerC4106y(context, false);
        this.f18593j = viewOnTouchListenerC4106y;
        if (viewOnTouchListenerC4106y.m17792c()) {
            this.f18593j.setOnZoomOutClickListener(new ViewOnClickListenerC3809d());
            this.f18593j.setOnZoomInClickListener(new ViewOnClickListenerC3810e());
            addView(this.f18593j);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m16833d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: e */
    private void m16835e() {
        HashMap map = new HashMap();
        if (m16830c()) {
            map.put("T", "1");
        } else {
            map.put("T", "0");
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0", map);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            C3552j.m15396a("BDMapSDKException: customMapStylePath String is illegal");
        } else if (new File(str).exists()) {
            f18580b = str;
        } else {
            C3552j.m15396a("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
    }

    @Deprecated
    public static void setIconCustom(int i10) {
        f18582d = i10;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i10) {
        f18581c = i10;
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            super.addView(view, layoutParams);
        }
    }

    public void cancelRenderMap() {
    }

    public final LogoPosition getLogoPosition() {
        int i10 = this.f18604u;
        if (i10 == 1) {
            return LogoPosition.logoPostionleftTop;
        }
        if (i10 == 2) {
            return LogoPosition.logoPostionCenterBottom;
        }
        if (i10 == 3) {
            return LogoPosition.logoPostionCenterTop;
        }
        if (i10 != 4) {
            return i10 != 5 ? LogoPosition.logoPostionleftBottom : LogoPosition.logoPostionRightTop;
        }
        return LogoPosition.logoPostionRightBottom;
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.f18590g;
        baiduMap.f18235h0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f18583e.get(Math.round(this.f18589f.getZoomLevel()));
    }

    public Point getScaleControlPosition() {
        return this.f18594k;
    }

    public int getScaleControlViewHeight() {
        return this.f18586C;
    }

    public int getScaleControlViewWidth() {
        return this.f18587D;
    }

    public Point getZoomControlsPosition() {
        return this.f18595l;
    }

    public boolean handleMultiTouch(float f10, float f11, float f12, float f13) {
        return false;
    }

    public void handleTouchDown(float f10, float f11) {
    }

    public boolean handleTouchMove(float f10, float f11) {
        return false;
    }

    public boolean handleTouchUp(float f10, float f11) {
        return false;
    }

    public boolean inRangeOfView(float f10, float f11) {
        MapSurfaceView mapSurfaceView = this.f18589f;
        return mapSurfaceView != null && mapSurfaceView.inRangeOfView(f10, f11);
    }

    public boolean isSetBackgroundDraw() {
        MapSurfaceView mapSurfaceView = this.f18589f;
        if (mapSurfaceView == null) {
            return false;
        }
        return mapSurfaceView.isSetBackgroundDraw();
    }

    public boolean isShowScaleControl() {
        return this.f18606w;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.f18594k != null) {
            this.f18594k = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f18595l != null) {
            this.f18595l = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f18605v = bundle.getBoolean("mZoomControlEnabled");
        this.f18606w = bundle.getBoolean("mScaleControlEnabled");
        this.f18604u = bundle.getInt("logoPosition");
        setPadding(bundle.getInt(DimenAttr.DIMEN_PADDING_LEFT), bundle.getInt(DimenAttr.DIMEN_PADDING_TOP), bundle.getInt(DimenAttr.DIMEN_PADDING_RIGHT), bundle.getInt(DimenAttr.DIMEN_PADDING_BOTTOM));
    }

    public final void onDestroy() {
        synchronized (this.f18601r) {
            try {
                BaiduMap baiduMap = this.f18590g;
                if (baiduMap != null) {
                    baiduMap.m16694d();
                }
                C7695h.m40992a();
                this.f18602s = true;
                MapSurfaceView mapSurfaceView = this.f18589f;
                if (mapSurfaceView != null) {
                    mapSurfaceView.unInit();
                }
                Bitmap bitmap = this.f18592i;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.f18592i.recycle();
                    this.f18592i = null;
                }
                if (f18580b != null) {
                    f18580b = null;
                }
                BMapManagerInternal.getInstance().removeMapAuthListener(this.f18603t);
                this.f18593j.m17793d();
                BMapManager.destroy();
                C4086e.m17734a();
                this.f18600q = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float width;
        float height;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        m16820a(this.f18591h);
        if (((getWidth() - this.f18608y) - this.f18609z) - this.f18591h.getMeasuredWidth() <= 0 || ((getHeight() - this.f18584A) - this.f18585B) - this.f18591h.getMeasuredHeight() <= 0) {
            this.f18608y = 0;
            this.f18609z = 0;
            this.f18585B = 0;
            this.f18584A = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.f18608y) - this.f18609z) / getWidth();
            height = ((getHeight() - this.f18584A) - this.f18585B) / getHeight();
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt != null) {
                MapSurfaceView mapSurfaceView = this.f18589f;
                if (childAt == mapSurfaceView) {
                    mapSurfaceView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.f18591h;
                    if (childAt == imageView) {
                        float f10 = width * 5.0f;
                        int width2 = (int) (this.f18608y + f10);
                        int i15 = (int) (this.f18609z + f10);
                        float f11 = 5.0f * height;
                        int measuredHeight2 = (int) (this.f18584A + f11);
                        int i16 = (int) (this.f18585B + f11);
                        int i17 = this.f18604u;
                        if (i17 == 1) {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.f18591h.getMeasuredWidth() + width2;
                        } else if (i17 == 2) {
                            measuredHeight = getHeight() - i16;
                            measuredHeight2 = measuredHeight - this.f18591h.getMeasuredHeight();
                            width2 = (((getWidth() - this.f18591h.getMeasuredWidth()) + this.f18608y) - this.f18609z) / 2;
                            measuredWidth = (((getWidth() + this.f18591h.getMeasuredWidth()) + this.f18608y) - this.f18609z) / 2;
                        } else if (i17 != 3) {
                            if (i17 == 4) {
                                measuredHeight = getHeight() - i16;
                                measuredHeight2 = measuredHeight - this.f18591h.getMeasuredHeight();
                                measuredWidth = getWidth() - i15;
                                measuredWidth2 = this.f18591h.getMeasuredWidth();
                            } else if (i17 != 5) {
                                measuredHeight = getHeight() - i16;
                                measuredWidth = this.f18591h.getMeasuredWidth() + width2;
                                measuredHeight2 = measuredHeight - this.f18591h.getMeasuredHeight();
                            } else {
                                measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                measuredWidth = getWidth() - i15;
                                measuredWidth2 = this.f18591h.getMeasuredWidth();
                            }
                            width2 = measuredWidth - measuredWidth2;
                        } else {
                            measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                            width2 = (((getWidth() - this.f18591h.getMeasuredWidth()) + this.f18608y) - this.f18609z) / 2;
                            measuredWidth = (((getWidth() + this.f18591h.getMeasuredWidth()) + this.f18608y) - this.f18609z) / 2;
                        }
                        this.f18591h.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = this.f18593j;
                        if (childAt != viewOnTouchListenerC4106y) {
                            RelativeLayout relativeLayout = this.f18596m;
                            if (childAt == relativeLayout) {
                                m16820a(relativeLayout);
                                Point point = this.f18594k;
                                if (point == null) {
                                    int i18 = (int) (this.f18585B + (height * 5.0f) + 56.0f);
                                    this.f18587D = this.f18596m.getMeasuredWidth();
                                    this.f18586C = this.f18596m.getMeasuredHeight();
                                    int i19 = (int) (this.f18608y + (5.0f * width));
                                    int height2 = (getHeight() - i18) - this.f18591h.getMeasuredHeight();
                                    this.f18596m.layout(i19, height2, this.f18587D + i19, this.f18586C + height2);
                                } else {
                                    RelativeLayout relativeLayout2 = this.f18596m;
                                    int i20 = point.x;
                                    relativeLayout2.layout(i20, point.y, relativeLayout2.getMeasuredWidth() + i20, this.f18594k.y + this.f18596m.getMeasuredHeight());
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    Point pointM17609a = mapViewLayoutParams.f18621c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.f18620b : this.f18589f.getBaseMap() != null ? this.f18589f.getBaseMap().m17609a(CoordUtil.ll2mc(mapViewLayoutParams.f18619a)) : new Point();
                                    m16820a(childAt);
                                    int measuredWidth3 = childAt.getMeasuredWidth();
                                    int measuredHeight3 = childAt.getMeasuredHeight();
                                    float f12 = mapViewLayoutParams.f18622d;
                                    float f13 = mapViewLayoutParams.f18623e;
                                    int i21 = ((int) (pointM17609a.x - (f12 * measuredWidth3))) + mapViewLayoutParams.f18625g;
                                    int i22 = ((int) (pointM17609a.y - (f13 * measuredHeight3))) + mapViewLayoutParams.f18624f;
                                    childAt.layout(i21, i22, measuredWidth3 + i21, measuredHeight3 + i22);
                                }
                            }
                        } else if (viewOnTouchListenerC4106y.m17792c()) {
                            m16820a(this.f18593j);
                            Point point2 = this.f18595l;
                            if (point2 == null) {
                                int height3 = (int) (((getHeight() - 15) * height) + this.f18584A);
                                int width3 = (int) (((getWidth() - 15) * width) + this.f18608y);
                                int measuredWidth4 = width3 - this.f18593j.getMeasuredWidth();
                                int measuredHeight4 = height3 - this.f18593j.getMeasuredHeight();
                                if (this.f18604u == 4) {
                                    height3 -= this.f18591h.getMeasuredHeight();
                                    measuredHeight4 -= this.f18591h.getMeasuredHeight();
                                }
                                this.f18593j.layout(measuredWidth4, measuredHeight4, width3, height3);
                            } else {
                                ViewOnTouchListenerC4106y viewOnTouchListenerC4106y2 = this.f18593j;
                                int i23 = point2.x;
                                viewOnTouchListenerC4106y2.layout(i23, point2.y, viewOnTouchListenerC4106y2.getMeasuredWidth() + i23, this.f18595l.y + this.f18593j.getMeasuredHeight());
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onPause() {
        this.f18589f.onPause();
    }

    public final void onResume() {
        this.f18589f.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f18590g) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        bundle.putBoolean("mZoomControlEnabled", this.f18605v);
        bundle.putBoolean("mScaleControlEnabled", this.f18606w);
        bundle.putInt("logoPosition", this.f18604u);
        bundle.putInt(DimenAttr.DIMEN_PADDING_LEFT, this.f18608y);
        bundle.putInt(DimenAttr.DIMEN_PADDING_TOP, this.f18584A);
        bundle.putInt(DimenAttr.DIMEN_PADDING_RIGHT, this.f18609z);
        bundle.putInt(DimenAttr.DIMEN_PADDING_BOTTOM, this.f18585B);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f18591h) {
            return;
        }
        if (m16833d()) {
            super.removeView(view);
        } else {
            MapTaskManager.postToMainThread(new RunnableC3811f(view), 0L);
        }
    }

    public void renderMap() {
    }

    public void setCustomStyleFilePathAndMode(String str, int i10) {
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.f18604u = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.f18604u = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            C4084c.m17711a().m17732a(this.f18600q, customMapStyleId, new C3807b(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        m16824a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    public void setMapCustomStyleEnable(boolean z10) {
        MapSurfaceView mapSurfaceView = this.f18589f;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        this.f18589f.getBaseMap().m17694r(z10);
    }

    public void setMapCustomStylePath(String str) {
        HashMap map = new HashMap();
        map.put(DeviceId.CUIDInfo.I_FIXED, "local");
        map.put("E", "1");
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "CS", "0", map);
        m16824a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f18608y = i10;
        this.f18584A = i11;
        this.f18609z = i12;
        this.f18585B = i13;
    }

    public void setScaleControlPosition(Point point) {
        int i10;
        if (point != null && (i10 = point.x) >= 0 && point.y >= 0 && i10 <= getWidth() && point.y <= getHeight()) {
            this.f18594k = point;
            requestLayout();
        }
    }

    public void setSupBackgroundDraw(boolean z10) {
        MapSurfaceView mapSurfaceView = this.f18589f;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.setSupBackgroundDraw(z10);
    }

    public void setUpViewEventToMapView(MotionEvent motionEvent) {
        this.f18589f.onTouchEvent(motionEvent);
    }

    public final void setZOrderMediaOverlay(boolean z10) {
        MapSurfaceView mapSurfaceView = this.f18589f;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.setZOrderMediaOverlay(z10);
    }

    public void setZoomControlsPosition(Point point) {
        int i10;
        if (point != null && (i10 = point.x) >= 0 && point.y >= 0 && i10 <= getWidth() && point.y <= getHeight()) {
            this.f18595l = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z10) {
        this.f18596m.setVisibility(z10 ? 0 : 8);
        this.f18606w = z10;
    }

    public void showZoomControls(boolean z10) {
        if (this.f18593j.m17792c()) {
            this.f18593j.setVisibility(z10 ? 0 : 8);
            this.f18605v = z10;
        }
    }

    public void updateScaleUI(float f10) {
        String str;
        MapSurfaceView mapSurfaceView = this.f18589f;
        if (mapSurfaceView == null || mapSurfaceView.getController() == null) {
            return;
        }
        int i10 = f18583e.get(Math.round(f10));
        int zoomUnitsInMeter = (int) (((double) i10) / this.f18589f.getController().getZoomUnitsInMeter());
        ImageView imageView = this.f18599p;
        if (imageView != null) {
            int i11 = zoomUnitsInMeter / 2;
            imageView.setPadding(i11, 0, i11, 0);
        }
        BaiduMap baiduMap = this.f18590g;
        if (i10 >= 1000) {
            str = baiduMap.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dkm ", Integer.valueOf(i10 / 1000)) : String.format(" %d公里 ", Integer.valueOf(i10 / 1000));
        } else {
            str = baiduMap.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dm ", Integer.valueOf(i10)) : String.format(" %d米 ", Integer.valueOf(i10));
        }
        TextView textView = this.f18597n;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f18598o;
        if (textView2 != null) {
            textView2.setText(str);
        }
        this.f18607x = f10;
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18601r = new Object();
        this.f18602s = false;
        this.f18603t = new C3806a();
        this.f18604u = LogoPosition.logoPostionleftBottom.ordinal();
        this.f18605v = true;
        this.f18606w = true;
        this.f18588E = false;
        m16818a(context, (BaiduMapOptions) null);
    }

    /* JADX INFO: renamed from: c */
    private boolean m16830c() {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public MapView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f18601r = new Object();
        this.f18602s = false;
        this.f18603t = new C3806a();
        this.f18604u = LogoPosition.logoPostionleftBottom.ordinal();
        this.f18605v = true;
        this.f18606w = true;
        this.f18588E = false;
        m16818a(context, (BaiduMapOptions) null);
    }

    public MapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.f18601r = new Object();
        this.f18602s = false;
        this.f18603t = new C3806a();
        this.f18604u = LogoPosition.logoPostionleftBottom.ordinal();
        this.f18605v = true;
        this.f18606w = true;
        this.f18588E = false;
        m16818a(context, baiduMapOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16823a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            m16824a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        m16824a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    /* JADX INFO: renamed from: a */
    private void m16819a(Context context, BaiduMapOptions baiduMapOptions, String str, int i10) {
        this.f18589f = new MapSurfaceView(context);
        if (baiduMapOptions != null) {
            this.f18590g = new BaiduMap(context, this.f18589f, baiduMapOptions.m16735a());
        } else {
            this.f18590g = new BaiduMap(context, this.f18589f, (C4098q) null);
        }
        addView(this.f18589f);
        C3808c c3808c = new C3808c();
        if (this.f18589f.getBaseMap() != null) {
            this.f18589f.getBaseMap().m17632a(c3808c);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16817a(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (bitmapLoadAssetsFile == null) {
            return;
        }
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f18592i = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix, true);
        } else if (densityDpi > 320) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f18592i = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix2, true);
        } else {
            this.f18592i = bitmapLoadAssetsFile;
        }
        if (this.f18592i != null) {
            ImageView imageView = new ImageView(context);
            this.f18591h = imageView;
            imageView.setImageBitmap(this.f18592i);
            addView(this.f18591h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16816a() {
        ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = this.f18593j;
        if (viewOnTouchListenerC4106y == null || !viewOnTouchListenerC4106y.m17792c() || this.f18589f.getBaseMap() == null) {
            return;
        }
        float f10 = this.f18589f.getBaseMap().m17707y().f20496a;
        this.f18593j.setIsZoomOutEnabled(f10 > this.f18589f.getBaseMap().f20400e);
        this.f18593j.setIsZoomInEnabled(f10 < this.f18589f.getBaseMap().f20399d);
    }

    /* JADX INFO: renamed from: a */
    private void m16820a(View view) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i10 = layoutParams.width;
        if (i10 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, MemoryConstants.f12967GB);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, MemoryConstants.f12967GB);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16824a(String str, String str2) {
        MapSurfaceView mapSurfaceView = this.f18589f;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f18579a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f18579a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f18579a, "customStyleFile does not exist , please check!");
        } else {
            this.f18589f.getBaseMap().m17635a(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m16826b() {
        this.f18590g.setMapLanguage(C7600b.m40629c().m40632b(), false);
    }
}
