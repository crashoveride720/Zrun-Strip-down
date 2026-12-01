package com.baidu.mapapi.map;

import android.annotation.SuppressLint;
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
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.artillery.ctc.uitls.MemoryConstants;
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
import com.baidu.platform.comapi.map.MapTextureView;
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
public final class TextureMapView extends ViewGroup {

    /* JADX INFO: renamed from: a */
    private static final String f19013a = "TextureMapView";

    /* JADX INFO: renamed from: b */
    private static String f19014b;

    /* JADX INFO: renamed from: c */
    private static int f19015c;

    /* JADX INFO: renamed from: d */
    private static int f19016d;

    /* JADX INFO: renamed from: e */
    private static final SparseArray<Integer> f19017e;

    /* JADX INFO: renamed from: A */
    private int f19018A;

    /* JADX INFO: renamed from: B */
    private int f19019B;

    /* JADX INFO: renamed from: C */
    private int f19020C;

    /* JADX INFO: renamed from: D */
    private int f19021D;

    /* JADX INFO: renamed from: E */
    private boolean f19022E;

    /* JADX INFO: renamed from: f */
    private MapTextureView f19023f;

    /* JADX INFO: renamed from: g */
    private BaiduMap f19024g;

    /* JADX INFO: renamed from: h */
    private ImageView f19025h;

    /* JADX INFO: renamed from: i */
    private Bitmap f19026i;

    /* JADX INFO: renamed from: j */
    private ViewOnTouchListenerC4106y f19027j;

    /* JADX INFO: renamed from: k */
    private Point f19028k;

    /* JADX INFO: renamed from: l */
    private Point f19029l;

    /* JADX INFO: renamed from: m */
    private RelativeLayout f19030m;

    /* JADX INFO: renamed from: n */
    private TextView f19031n;

    /* JADX INFO: renamed from: o */
    private TextView f19032o;

    /* JADX INFO: renamed from: p */
    private ImageView f19033p;

    /* JADX INFO: renamed from: q */
    private Context f19034q;

    /* JADX INFO: renamed from: r */
    private final Object f19035r;

    /* JADX INFO: renamed from: s */
    private boolean f19036s;

    /* JADX INFO: renamed from: t */
    private MapAuthListener f19037t;

    /* JADX INFO: renamed from: u */
    private float f19038u;

    /* JADX INFO: renamed from: v */
    private int f19039v;

    /* JADX INFO: renamed from: w */
    private boolean f19040w;

    /* JADX INFO: renamed from: x */
    private boolean f19041x;

    /* JADX INFO: renamed from: y */
    private int f19042y;

    /* JADX INFO: renamed from: z */
    private int f19043z;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.TextureMapView$a */
    public class C3819a implements MapAuthListener {
        public C3819a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.MapAuthListener
        public void setAuthParam(String str) {
            synchronized (TextureMapView.this.f19035r) {
                try {
                    if (TextureMapView.this.f19036s) {
                        return;
                    }
                    if (str != null) {
                        C7695h.m40993b().m40995a(str, EnumC7881a.ParkingSpace.m42469a() | EnumC7881a.WaterMark.m42469a());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.TextureMapView$b */
    public class C3820b implements C4084c.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CustomMapStyleCallBack f19045a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MapCustomStyleOptions f19046b;

        public C3820b(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f19045a = customMapStyleCallBack;
            this.f19046b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onCustomMapStyleLoadFailed(int i10, String str, String str2) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f19045a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i10, str, str2)) && !TextureMapView.this.f19022E) {
                TextureMapView.this.m16888a(str2, this.f19046b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onCustomMapStyleLoadSuccess(boolean z10, String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f19045a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z10, str)) && !TextUtils.isEmpty(str)) {
                TextureMapView.this.m16889a(str, "");
                TextureMapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f19045a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                TextureMapView.this.m16888a(str, this.f19046b);
                TextureMapView.this.f19022E = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.TextureMapView$c */
    public class C3821c implements InterfaceC7677v {
        public C3821c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16706a(C4100s c4100s) {
            if (TextureMapView.this.f19023f == null || TextureMapView.this.f19023f.getController() == null) {
                return;
            }
            float zoomLevel = TextureMapView.this.f19023f.getZoomLevel();
            float f10 = TextureMapView.this.f19023f.getController().mMinZoomLevel;
            TextureMapView textureMapView = TextureMapView.this;
            if (zoomLevel < f10) {
                zoomLevel = textureMapView.f19023f.getController().mMinZoomLevel;
            } else if (zoomLevel > textureMapView.f19023f.getController().mMaxZoomLevel) {
                zoomLevel = TextureMapView.this.f19023f.getController().mMaxZoomLevel;
            }
            if (Math.abs(TextureMapView.this.f19038u - zoomLevel) > LlmConfig.TEMPERATURE_MIN) {
                TextureMapView.this.updateScaleUI(zoomLevel);
            }
            TextureMapView.this.m16881a();
            TextureMapView.this.requestLayout();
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

    /* JADX INFO: renamed from: com.baidu.mapapi.map.TextureMapView$d */
    public class ViewOnClickListenerC3822d implements View.OnClickListener {
        public ViewOnClickListenerC3822d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = TextureMapView.this.f19023f.getZoomLevel();
            float fFloor = zoomLevel - 1.0f;
            double d10 = zoomLevel;
            if (Math.floor(d10) != d10) {
                fFloor = (float) Math.floor(d10);
            }
            float fMax = Math.max(fFloor, TextureMapView.this.f19023f.getController().mMinZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            TextureMapView.this.f19023f.setZoomLevel(fMax);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.TextureMapView$e */
    public class ViewOnClickListenerC3823e implements View.OnClickListener {
        public ViewOnClickListenerC3823e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = TextureMapView.this.f19023f.getZoomLevel();
            float fCeil = 1.0f + zoomLevel;
            double d10 = zoomLevel;
            if (((int) Math.ceil(d10)) != ((int) zoomLevel)) {
                fCeil = (float) Math.ceil(d10);
            }
            float fMin = Math.min(fCeil, TextureMapView.this.f19023f.getController().mMaxZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            TextureMapView.this.f19023f.setZoomLevel(fMin);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.TextureMapView$f */
    public class RunnableC3824f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f19051a;

        public RunnableC3824f(View view) {
            this.f19051a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextureMapView.this.removeView(this.f19051a);
        }
    }

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        f19017e = sparseArray;
        sparseArray.append(3, 2000000);
        sparseArray.append(4, Integer.valueOf(CrashStatKey.STATS_REPORT_FINISHED));
        sparseArray.append(5, 500000);
        sparseArray.append(6, 200000);
        sparseArray.append(7, Integer.valueOf(ComplexPt.TEN_THOUSAND));
        sparseArray.append(8, 50000);
        sparseArray.append(9, Integer.valueOf(ErrorCode.ERROR_IVW_ENGINE_UNINI));
        sparseArray.append(10, 20000);
        sparseArray.append(11, 10000);
        sparseArray.append(12, 5000);
        sparseArray.append(13, 2000);
        sparseArray.append(14, 1000);
        sparseArray.append(15, 500);
        sparseArray.append(16, 200);
        sparseArray.append(17, 100);
        sparseArray.append(18, 50);
        sparseArray.append(19, 20);
        sparseArray.append(20, 10);
        sparseArray.append(21, 5);
        sparseArray.append(22, 2);
    }

    public TextureMapView(Context context) {
        super(context);
        this.f19035r = new Object();
        this.f19036s = false;
        this.f19037t = new C3819a();
        this.f19039v = LogoPosition.logoPostionleftBottom.ordinal();
        this.f19040w = true;
        this.f19041x = true;
        this.f19022E = false;
        m16883a(context, (BaiduMapOptions) null);
    }

    /* JADX INFO: renamed from: a */
    private void m16883a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        setBackgroundColor(-1);
        this.f19034q = context;
        C4086e.m17736c();
        BMapManager.init();
        if (SysOSUtil.getAuthToken() != null) {
            synchronized (this.f19035r) {
                C7695h.m40993b().m40995a(SysOSUtil.getAuthToken(), EnumC7881a.ParkingSpace.m42469a());
                this.f19036s = false;
            }
        } else {
            BMapManagerInternal.getInstance().setMapAuthListener(this.f19037t);
            PermissionCheck.permissionCheck();
        }
        m16884a(context, baiduMapOptions, f19014b, f19016d);
        m16882a(context);
        m16894c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f18292h) {
            this.f19027j.setVisibility(4);
        }
        m16891b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f18293i) {
            this.f19030m.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.f18294j) != null) {
            this.f19039v = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f18296l) != null) {
            this.f19029l = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.f18295k) != null) {
            this.f19028k = point;
        }
        m16898d();
    }

    /* JADX INFO: renamed from: b */
    private void m16891b(Context context) {
        this.f19030m = new RelativeLayout(context);
        this.f19030m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f19031n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f19031n.setTextColor(Color.parseColor("#FFFFFF"));
        this.f19031n.setTextSize(2, 11.0f);
        TextView textView = this.f19031n;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f19031n.setLayoutParams(layoutParams);
        this.f19031n.setId(Integer.MAX_VALUE);
        this.f19030m.addView(this.f19031n);
        this.f19032o = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f19032o.setTextColor(Color.parseColor("#000000"));
        this.f19032o.setTextSize(2, 11.0f);
        this.f19032o.setLayoutParams(layoutParams2);
        this.f19030m.addView(this.f19032o);
        this.f19033p = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f19031n.getId());
        this.f19033p.setLayoutParams(layoutParams3);
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile("icon_scale.9.png", context);
        byte[] ninePatchChunk = bitmapLoadAssetsFile.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        this.f19033p.setBackgroundDrawable(new NinePatchDrawable(bitmapLoadAssetsFile, ninePatchChunk, new Rect(), null));
        this.f19030m.addView(this.f19033p);
        addView(this.f19030m);
    }

    /* JADX INFO: renamed from: c */
    private void m16894c(Context context) {
        ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = new ViewOnTouchListenerC4106y(context);
        this.f19027j = viewOnTouchListenerC4106y;
        if (viewOnTouchListenerC4106y.m17792c()) {
            this.f19027j.setOnZoomOutClickListener(new ViewOnClickListenerC3822d());
            this.f19027j.setOnZoomInClickListener(new ViewOnClickListenerC3823e());
            addView(this.f19027j);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m16898d() {
        HashMap map = new HashMap();
        if (m16892b()) {
            map.put("T", "1");
        } else {
            map.put("T", "0");
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0.1", map);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            C3552j.m15396a("BDMapSDKException: customMapStylePath String is illegal");
        } else if (new File(str).exists()) {
            f19014b = str;
        } else {
            C3552j.m15396a("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
    }

    @Deprecated
    public static void setIconCustom(int i10) {
        f19016d = i10;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i10) {
        f19015c = i10;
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

    public final LogoPosition getLogoPosition() {
        int i10 = this.f19039v;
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
        BaiduMap baiduMap = this.f19024g;
        baiduMap.f18237i0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f19017e.get((int) this.f19023f.getBaseMap().m17707y().f20496a).intValue();
    }

    public Point getScaleControlPosition() {
        return this.f19028k;
    }

    public int getScaleControlViewHeight() {
        return this.f19020C;
    }

    public int getScaleControlViewWidth() {
        return this.f19021D;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.f19028k != null) {
            this.f19028k = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f19029l != null) {
            this.f19029l = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f19040w = bundle.getBoolean("mZoomControlEnabled");
        this.f19041x = bundle.getBoolean("mScaleControlEnabled");
        this.f19039v = bundle.getInt("logoPosition");
        setPadding(bundle.getInt(DimenAttr.DIMEN_PADDING_LEFT), bundle.getInt(DimenAttr.DIMEN_PADDING_TOP), bundle.getInt(DimenAttr.DIMEN_PADDING_RIGHT), bundle.getInt(DimenAttr.DIMEN_PADDING_BOTTOM));
    }

    public final void onDestroy() {
        synchronized (this.f19035r) {
            try {
                if (this.f19034q != null) {
                    this.f19023f.onDestroy();
                }
                C7695h.m40992a();
                this.f19036s = true;
                Bitmap bitmap = this.f19026i;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.f19026i.recycle();
                }
                BMapManagerInternal.getInstance().removeMapAuthListener(this.f19037t);
                this.f19027j.m17793d();
                BMapManager.destroy();
                C4086e.m17734a();
                this.f19034q = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"NewApi"})
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float width;
        float height;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        m16885a(this.f19025h);
        if (((getWidth() - this.f19042y) - this.f19043z) - this.f19025h.getMeasuredWidth() <= 0 || ((getHeight() - this.f19018A) - this.f19019B) - this.f19025h.getMeasuredHeight() <= 0) {
            this.f19042y = 0;
            this.f19043z = 0;
            this.f19019B = 0;
            this.f19018A = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.f19042y) - this.f19043z) / getWidth();
            height = ((getHeight() - this.f19018A) - this.f19019B) / getHeight();
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt != null) {
                MapTextureView mapTextureView = this.f19023f;
                if (childAt == mapTextureView) {
                    mapTextureView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.f19025h;
                    if (childAt == imageView) {
                        float f10 = width * 5.0f;
                        int width2 = (int) (this.f19042y + f10);
                        int i15 = (int) (this.f19043z + f10);
                        float f11 = 5.0f * height;
                        int measuredHeight2 = (int) (this.f19018A + f11);
                        int i16 = (int) (this.f19019B + f11);
                        int i17 = this.f19039v;
                        if (i17 == 1) {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.f19025h.getMeasuredWidth() + width2;
                        } else if (i17 == 2) {
                            measuredHeight = getHeight() - i16;
                            measuredHeight2 = measuredHeight - this.f19025h.getMeasuredHeight();
                            width2 = (((getWidth() - this.f19025h.getMeasuredWidth()) + this.f19042y) - this.f19043z) / 2;
                            measuredWidth = (((getWidth() + this.f19025h.getMeasuredWidth()) + this.f19042y) - this.f19043z) / 2;
                        } else if (i17 != 3) {
                            if (i17 == 4) {
                                measuredHeight = getHeight() - i16;
                                measuredHeight2 = measuredHeight - this.f19025h.getMeasuredHeight();
                                measuredWidth = getWidth() - i15;
                                measuredWidth2 = this.f19025h.getMeasuredWidth();
                            } else if (i17 != 5) {
                                measuredHeight = getHeight() - i16;
                                measuredWidth = this.f19025h.getMeasuredWidth() + width2;
                                measuredHeight2 = measuredHeight - this.f19025h.getMeasuredHeight();
                            } else {
                                measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                measuredWidth = getWidth() - i15;
                                measuredWidth2 = this.f19025h.getMeasuredWidth();
                            }
                            width2 = measuredWidth - measuredWidth2;
                        } else {
                            measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                            width2 = (((getWidth() - this.f19025h.getMeasuredWidth()) + this.f19042y) - this.f19043z) / 2;
                            measuredWidth = (((getWidth() + this.f19025h.getMeasuredWidth()) + this.f19042y) - this.f19043z) / 2;
                        }
                        this.f19025h.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = this.f19027j;
                        if (childAt != viewOnTouchListenerC4106y) {
                            RelativeLayout relativeLayout = this.f19030m;
                            if (childAt == relativeLayout) {
                                m16885a(relativeLayout);
                                Point point = this.f19028k;
                                if (point == null) {
                                    int i18 = (int) (this.f19019B + (height * 5.0f) + 56.0f);
                                    this.f19021D = this.f19030m.getMeasuredWidth();
                                    this.f19020C = this.f19030m.getMeasuredHeight();
                                    int i19 = (int) (this.f19042y + (5.0f * width));
                                    int height2 = (getHeight() - i18) - this.f19025h.getMeasuredHeight();
                                    this.f19030m.layout(i19, height2, this.f19021D + i19, this.f19020C + height2);
                                } else {
                                    RelativeLayout relativeLayout2 = this.f19030m;
                                    int i20 = point.x;
                                    relativeLayout2.layout(i20, point.y, relativeLayout2.getMeasuredWidth() + i20, this.f19028k.y + this.f19030m.getMeasuredHeight());
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    Point pointM17609a = mapViewLayoutParams.f18621c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.f18620b : this.f19023f.getBaseMap() != null ? this.f19023f.getBaseMap().m17609a(CoordUtil.ll2mc(mapViewLayoutParams.f18619a)) : new Point();
                                    m16885a(childAt);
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
                            m16885a(this.f19027j);
                            Point point2 = this.f19029l;
                            if (point2 == null) {
                                int height3 = (int) (((getHeight() - 15) * height) + this.f19018A);
                                int width3 = (int) (((getWidth() - 15) * width) + this.f19042y);
                                int measuredWidth4 = width3 - this.f19027j.getMeasuredWidth();
                                int measuredHeight4 = height3 - this.f19027j.getMeasuredHeight();
                                if (this.f19039v == 4) {
                                    height3 -= this.f19025h.getMeasuredHeight();
                                    measuredHeight4 -= this.f19025h.getMeasuredHeight();
                                }
                                this.f19027j.layout(measuredWidth4, measuredHeight4, width3, height3);
                            } else {
                                ViewOnTouchListenerC4106y viewOnTouchListenerC4106y2 = this.f19027j;
                                int i23 = point2.x;
                                viewOnTouchListenerC4106y2.layout(i23, point2.y, viewOnTouchListenerC4106y2.getMeasuredWidth() + i23, this.f19029l.y + this.f19027j.getMeasuredHeight());
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onPause() {
        this.f19023f.onPause();
    }

    public final void onResume() {
        this.f19023f.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f19024g) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        Point point = this.f19028k;
        if (point != null) {
            bundle.putParcelable("scalePosition", point);
        }
        Point point2 = this.f19029l;
        if (point2 != null) {
            bundle.putParcelable("zoomPosition", point2);
        }
        bundle.putBoolean("mZoomControlEnabled", this.f19040w);
        bundle.putBoolean("mScaleControlEnabled", this.f19041x);
        bundle.putInt("logoPosition", this.f19039v);
        bundle.putInt(DimenAttr.DIMEN_PADDING_LEFT, this.f19042y);
        bundle.putInt(DimenAttr.DIMEN_PADDING_TOP, this.f19018A);
        bundle.putInt(DimenAttr.DIMEN_PADDING_RIGHT, this.f19043z);
        bundle.putInt(DimenAttr.DIMEN_PADDING_BOTTOM, this.f19019B);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f19025h) {
            return;
        }
        if (m16895c()) {
            super.removeView(view);
        } else {
            MapTaskManager.postToMainThread(new RunnableC3824f(view), 0L);
        }
    }

    public void setCustomStyleFilePathAndMode(String str, int i10) {
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.f19039v = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.f19039v = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            C4084c.m17711a().m17732a(this.f19034q, customMapStyleId, new C3820b(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        m16889a(localCustomStyleFilePath, "");
    }

    public void setMapCustomStyleEnable(boolean z10) {
        MapTextureView mapTextureView = this.f19023f;
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        this.f19023f.getBaseMap().m17694r(z10);
    }

    public void setMapCustomStylePath(String str) {
        m16889a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f19042y = i10;
        this.f19018A = i11;
        this.f19043z = i12;
        this.f19019B = i13;
    }

    public void setScaleControlPosition(Point point) {
        int i10;
        if (point != null && (i10 = point.x) >= 0 && point.y >= 0 && i10 <= getWidth() && point.y <= getHeight()) {
            this.f19028k = point;
            requestLayout();
        }
    }

    public void setZoomControlsPosition(Point point) {
        int i10;
        if (point != null && (i10 = point.x) >= 0 && point.y >= 0 && i10 <= getWidth() && point.y <= getHeight()) {
            this.f19029l = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z10) {
        this.f19030m.setVisibility(z10 ? 0 : 8);
        this.f19041x = z10;
    }

    public void showZoomControls(boolean z10) {
        if (this.f19027j.m17792c()) {
            this.f19027j.setVisibility(z10 ? 0 : 8);
            this.f19040w = z10;
        }
    }

    public void updateScaleUI(float f10) {
        String str;
        MapTextureView mapTextureView = this.f19023f;
        if (mapTextureView == null || mapTextureView.getController() == null) {
            return;
        }
        Integer num = f19017e.get(Math.round(f10));
        int iIntValue = num.intValue();
        int zoomUnitsInMeter = (int) (((double) iIntValue) / this.f19023f.getController().getZoomUnitsInMeter());
        ImageView imageView = this.f19033p;
        if (imageView != null) {
            int i10 = zoomUnitsInMeter / 2;
            imageView.setPadding(i10, 0, i10, 0);
        }
        BaiduMap baiduMap = this.f19024g;
        if (iIntValue >= 1000) {
            str = baiduMap.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dkm ", Integer.valueOf(iIntValue / 1000)) : String.format(" %d公里 ", Integer.valueOf(iIntValue / 1000));
        } else {
            str = baiduMap.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dm ", num) : String.format(" %d米 ", num);
        }
        TextView textView = this.f19031n;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f19032o;
        if (textView2 != null) {
            textView2.setText(str);
        }
        this.f19038u = f10;
    }

    public TextureMapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19035r = new Object();
        this.f19036s = false;
        this.f19037t = new C3819a();
        this.f19039v = LogoPosition.logoPostionleftBottom.ordinal();
        this.f19040w = true;
        this.f19041x = true;
        this.f19022E = false;
        m16883a(context, (BaiduMapOptions) null);
    }

    /* JADX INFO: renamed from: c */
    private boolean m16895c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public TextureMapView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f19035r = new Object();
        this.f19036s = false;
        this.f19037t = new C3819a();
        this.f19039v = LogoPosition.logoPostionleftBottom.ordinal();
        this.f19040w = true;
        this.f19041x = true;
        this.f19022E = false;
        m16883a(context, (BaiduMapOptions) null);
    }

    public TextureMapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.f19035r = new Object();
        this.f19036s = false;
        this.f19037t = new C3819a();
        this.f19039v = LogoPosition.logoPostionleftBottom.ordinal();
        this.f19040w = true;
        this.f19041x = true;
        this.f19022E = false;
        m16883a(context, baiduMapOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16888a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            m16889a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        m16889a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    /* JADX INFO: renamed from: a */
    private void m16884a(Context context, BaiduMapOptions baiduMapOptions, String str, int i10) {
        MapTextureView mapTextureView = new MapTextureView(context);
        this.f19023f = mapTextureView;
        addView(mapTextureView);
        if (baiduMapOptions != null) {
            this.f19024g = new BaiduMap(context, this.f19023f, baiduMapOptions.m16735a());
        } else {
            this.f19024g = new BaiduMap(context, this.f19023f, (C4098q) null);
        }
        this.f19023f.getBaseMap().m17632a(new C3821c());
    }

    /* JADX INFO: renamed from: a */
    private void m16882a(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f19026i = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix, true);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f19026i = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix2, true);
        } else {
            this.f19026i = bitmapLoadAssetsFile;
        }
        if (this.f19026i != null) {
            ImageView imageView = new ImageView(context);
            this.f19025h = imageView;
            imageView.setImageBitmap(this.f19026i);
            addView(this.f19025h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16881a() {
        ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = this.f19027j;
        if (viewOnTouchListenerC4106y == null || !viewOnTouchListenerC4106y.m17792c()) {
            return;
        }
        float f10 = this.f19023f.getBaseMap().m17707y().f20496a;
        this.f19027j.setIsZoomOutEnabled(f10 > this.f19023f.getBaseMap().f20400e);
        this.f19027j.setIsZoomInEnabled(f10 < this.f19023f.getBaseMap().f20399d);
    }

    /* JADX INFO: renamed from: a */
    private void m16885a(View view) {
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
    public void m16889a(String str, String str2) {
        MapTextureView mapTextureView = this.f19023f;
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f19013a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f19013a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f19013a, "customStyleFile does not exist , please check!");
        } else {
            this.f19023f.getBaseMap().m17635a(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m16892b() {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterTextureMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
