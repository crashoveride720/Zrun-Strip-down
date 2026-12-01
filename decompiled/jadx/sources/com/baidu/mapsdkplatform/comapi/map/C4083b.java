package com.baidu.mapsdkplatform.comapi.map;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.map.MapLayer;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.ParticleEffectType;
import com.baidu.mapapi.map.PoiTagType;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.map.p086z.C4107a;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p057b.p065d.C3573d;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.map.C7648c;
import com.baidu.platform.comapi.map.InterfaceC7677v;
import com.baidu.platform.comapi.map.InterfaceC7678w;
import com.baidu.platform.comapi.map.LocationOverlay;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.baidu.platform.comapi.util.C7694g;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.b */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class C4083b implements MapSDKLayerDataInterface {

    /* JADX INFO: renamed from: a */
    public static float f20371a = 1096.0f;

    /* JADX INFO: renamed from: b */
    private static int f20372b;

    /* JADX INFO: renamed from: c */
    private static int f20373c;

    /* JADX INFO: renamed from: A */
    private BmLayer f20374A;

    /* JADX INFO: renamed from: B */
    private C4107a f20375B;

    /* JADX INFO: renamed from: D */
    private C4088g f20377D;

    /* JADX INFO: renamed from: E */
    private C4090i f20378E;

    /* JADX INFO: renamed from: F */
    private InterfaceC4089h f20379F;

    /* JADX INFO: renamed from: G */
    private int f20380G;

    /* JADX INFO: renamed from: H */
    private int f20381H;

    /* JADX INFO: renamed from: S */
    private MapController f20392S;

    /* JADX INFO: renamed from: T */
    private LocationOverlay f20393T;

    /* JADX INFO: renamed from: U */
    private C7648c f20394U;

    /* JADX INFO: renamed from: W */
    public Point f20396W;

    /* JADX INFO: renamed from: X */
    public Point f20397X;

    /* JADX INFO: renamed from: g */
    private boolean f20402g;

    /* JADX INFO: renamed from: h */
    private boolean f20403h;

    /* JADX INFO: renamed from: t */
    private C4105x f20415t;

    /* JADX INFO: renamed from: u */
    private InterfaceC4104w f20416u;

    /* JADX INFO: renamed from: w */
    AppBaseMap f20418w;

    /* JADX INFO: renamed from: x */
    private List<AbstractC4082a> f20419x;

    /* JADX INFO: renamed from: y */
    private HashMap<MapLayer, AbstractC4082a> f20420y;

    /* JADX INFO: renamed from: z */
    private C4103v f20421z;

    /* JADX INFO: renamed from: d */
    public float f20399d = 22.0f;

    /* JADX INFO: renamed from: e */
    public float f20400e = 4.0f;

    /* JADX INFO: renamed from: f */
    public float f20401f = 22.0f;

    /* JADX INFO: renamed from: i */
    private boolean f20404i = true;

    /* JADX INFO: renamed from: j */
    private boolean f20405j = false;

    /* JADX INFO: renamed from: k */
    private boolean f20406k = false;

    /* JADX INFO: renamed from: l */
    private boolean f20407l = false;

    /* JADX INFO: renamed from: m */
    private boolean f20408m = false;

    /* JADX INFO: renamed from: n */
    private boolean f20409n = true;

    /* JADX INFO: renamed from: o */
    boolean f20410o = true;

    /* JADX INFO: renamed from: p */
    boolean f20411p = true;

    /* JADX INFO: renamed from: q */
    boolean f20412q = false;

    /* JADX INFO: renamed from: r */
    private boolean f20413r = true;

    /* JADX INFO: renamed from: s */
    private boolean f20414s = false;

    /* JADX INFO: renamed from: C */
    private boolean f20376C = false;

    /* JADX INFO: renamed from: I */
    private boolean f20382I = false;

    /* JADX INFO: renamed from: J */
    private boolean f20383J = false;

    /* JADX INFO: renamed from: K */
    private long f20384K = 0;

    /* JADX INFO: renamed from: L */
    private long f20385L = 0;

    /* JADX INFO: renamed from: M */
    private boolean f20386M = false;

    /* JADX INFO: renamed from: N */
    private Queue<b> f20387N = new LinkedList();

    /* JADX INFO: renamed from: O */
    public MapStatusUpdate f20388O = null;

    /* JADX INFO: renamed from: P */
    private boolean f20389P = false;

    /* JADX INFO: renamed from: Q */
    private boolean f20390Q = false;

    /* JADX INFO: renamed from: R */
    private boolean f20391R = false;

    /* JADX INFO: renamed from: V */
    private boolean f20395V = false;

    /* JADX INFO: renamed from: Y */
    private boolean f20398Y = false;

    /* JADX INFO: renamed from: v */
    public List<InterfaceC7677v> f20417v = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20422a;

        static {
            int[] iArr = new int[MapLayer.values().length];
            f20422a = iArr;
            try {
                iArr[MapLayer.MAP_LAYER_LOCATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20422a[MapLayer.MAP_LAYER_OVERLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20422a[MapLayer.BM_LAYER_OVERLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20422a[MapLayer.MAP_LAYER_HEATMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20422a[MapLayer.MAP_LAYER_HEXAGONMAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20422a[MapLayer.MAP_LAYER_TRACE_OVERLAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public Bundle f20423a;

        public b(Bundle bundle) {
            this.f20423a = bundle;
        }
    }

    public C4083b(Context context, MapSurfaceView mapSurfaceView, C4098q c4098q, String str, int i10) {
        MapController mapController = new MapController();
        this.f20392S = mapController;
        mapController.initAppBaseMap();
        m17571a(this.f20392S);
        mapSurfaceView.setMapController(this.f20392S);
        this.f20418w = this.f20392S.getBaseMap();
        m17572a("com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap", "setId", this.f20392S.getMapId());
        m17565I();
        m17570a(c4098q);
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.SetSDKLayerCallback(this);
        }
        this.f20392S.onResume();
    }

    /* JADX INFO: renamed from: H */
    private void m17564H() {
        try {
            f20372b = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            f20373c = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("x", f20372b);
            jSONObject2.put("y", f20372b);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
            C7648c c7648c = this.f20394U;
            if (c7648c != null) {
                c7648c.setData(jSONObject.toString());
                this.f20394U.UpdateOverlay();
            }
        } catch (JSONException e10) {
            C3573d.m15456a(e10);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m17565I() {
        this.f20419x = new CopyOnWriteArrayList();
        this.f20420y = new HashMap<>();
        C4103v c4103v = new C4103v();
        this.f20421z = c4103v;
        m17569a(c4103v);
        this.f20420y.put(MapLayer.MAP_LAYER_OVERLAY, this.f20421z);
        m17582D(false);
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(false);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m17566T() {
        MapController mapController = this.f20392S;
        if (mapController == null || mapController.mIsMoving) {
            return;
        }
        mapController.mIsMoving = true;
        mapController.mIsAnimating = false;
        if (this.f20417v != null) {
            C4100s c4100sM17707y = m17707y();
            for (int i10 = 0; i10 < this.f20417v.size(); i10++) {
                InterfaceC7677v interfaceC7677v = this.f20417v.get(i10);
                if (interfaceC7677v != null) {
                    interfaceC7677v.mo16722c(c4100sM17707y);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m17573h(Bundle bundle) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.addSDKTileData(bundle);
    }

    /* JADX INFO: renamed from: m */
    private boolean m17574m(Bundle bundle) {
        AppBaseMap appBaseMap;
        if (bundle == null || (appBaseMap = this.f20418w) == null) {
            return false;
        }
        boolean zUpdateSDKTile = appBaseMap.updateSDKTile(bundle);
        if (zUpdateSDKTile) {
            m17579C(zUpdateSDKTile);
            this.f20418w.UpdateLayers(this.f20415t.f20367a);
        }
        return zUpdateSDKTile;
    }

    /* JADX INFO: renamed from: A */
    public float m17575A() {
        MapController mapController = this.f20392S;
        return mapController != null ? mapController.mMaxZoomLevel : this.f20399d;
    }

    /* JADX INFO: renamed from: B */
    public void m17577B(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setEnableZoom(z10);
        this.f20411p = z10;
    }

    /* JADX INFO: renamed from: C */
    public void m17579C(boolean z10) {
        C4105x c4105x;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4105x = this.f20415t) == null) {
            return;
        }
        appBaseMap.ShowLayers(c4105x.f20367a, z10);
    }

    /* JADX INFO: renamed from: D */
    public void m17582D(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        if (z10) {
            this.f20399d = 22.0f;
            this.f20401f = 22.0f;
            MapController mapController = this.f20392S;
            if (mapController != null) {
                mapController.mMaxZoomLevel = 22.0f;
            }
        } else {
            this.f20399d = 22.0f;
            this.f20401f = 22.0f;
            MapController mapController2 = this.f20392S;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 22.0f;
            }
        }
        appBaseMap.ShowBaseIndoorMap(z10);
    }

    /* JADX INFO: renamed from: E */
    public void m17584E(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("poiindoormarklayer"), z10);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m17585F() {
        if (this.f20418w == null) {
            return;
        }
        synchronized (this.f20419x) {
            try {
                Iterator<AbstractC4082a> it = this.f20419x.iterator();
                while (it.hasNext()) {
                    this.f20418w.ShowLayers(it.next().f20367a, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m17588G() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("poiindoormarklayer"));
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public boolean m17592J(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return false;
        }
        long layerIDByTag = appBaseMap.getLayerIDByTag("carnavinode");
        long layerIDByTag2 = this.f20418w.getLayerIDByTag(MapController.ANDROID_SDK_LAYER_TAG);
        if (layerIDByTag != 0 && layerIDByTag2 != 0) {
            boolean z11 = this.f20391R;
            if (z10) {
                if (!z11) {
                    boolean zSwitchLayer = this.f20418w.SwitchLayer(layerIDByTag, layerIDByTag2);
                    this.f20391R = true;
                    return zSwitchLayer;
                }
            } else if (z11) {
                boolean zSwitchLayer2 = this.f20418w.SwitchLayer(layerIDByTag2, layerIDByTag);
                this.f20391R = false;
                return zSwitchLayer2;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public boolean m17593K() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.IsBaseIndoorMapMode();
    }

    /* JADX INFO: renamed from: L */
    public boolean m17594L() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basemap"));
    }

    /* JADX INFO: renamed from: M */
    public boolean m17595M() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.getDrawHouseHeightEnable();
    }

    /* JADX INFO: renamed from: N */
    public boolean m17596N() {
        return this.f20409n;
    }

    /* JADX INFO: renamed from: O */
    public boolean m17597O() {
        return this.f20413r;
    }

    /* JADX INFO: renamed from: P */
    public boolean m17598P() {
        return this.f20403h;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m17599Q() {
        return this.f20410o;
    }

    /* JADX INFO: renamed from: R */
    public boolean m17600R() {
        return this.f20402g;
    }

    /* JADX INFO: renamed from: S */
    public boolean m17601S() {
        return this.f20411p;
    }

    /* JADX INFO: renamed from: U */
    public boolean m17602U() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basepoi"));
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    public void m17603V() {
        C4105x c4105x;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4105x = this.f20415t) == null) {
            return;
        }
        appBaseMap.RemoveLayer(c4105x.f20367a);
        this.f20419x.remove(this.f20415t);
    }

    /* JADX INFO: renamed from: W */
    public void m17604W() {
        if (this.f20418w == null) {
            return;
        }
        synchronized (this.f20419x) {
            try {
                for (AbstractC4082a abstractC4082a : this.f20419x) {
                    boolean z10 = abstractC4082a instanceof C4088g;
                    AppBaseMap appBaseMap = this.f20418w;
                    if (z10) {
                        appBaseMap.ShowLayers(abstractC4082a.f20367a, false);
                    } else {
                        appBaseMap.ShowLayers(abstractC4082a.f20367a, true);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f20418w.ShowTrafficMap(false);
    }

    /* JADX INFO: renamed from: X */
    public void m17605X() {
        C4088g c4088g;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4088g = this.f20377D) == null) {
            return;
        }
        appBaseMap.startHeatMapFrameAnimation(c4088g.f20367a);
    }

    /* JADX INFO: renamed from: Y */
    public void m17606Y() {
        C4088g c4088g;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4088g = this.f20377D) == null) {
            return;
        }
        appBaseMap.stopHeatMapFrameAnimation(c4088g.f20367a);
    }

    /* JADX INFO: renamed from: Z */
    public void m17607Z() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.updateBaseLayers();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17617a(Bitmap bitmap) {
        Bundle bundle;
        if (this.f20418w == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", 0);
            jSONObject2.put("x", f20372b);
            jSONObject2.put("y", f20373c);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (bitmap == null) {
            bundle = null;
        } else {
            Bundle bundle2 = new Bundle();
            Bundle bundle3 = new Bundle();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            bundle3.putByteArray("imgData", byteBufferAllocate.array());
            bundle3.putString("imgKey", bitmap.hashCode() + JNISearchConst.LAYER_ID_DIVIDER + System.currentTimeMillis());
            bundle3.putInt("imgH", bitmap.getHeight());
            bundle3.putInt("imgW", bitmap.getWidth());
            bundle3.putInt("hasIcon", 1);
            bundle2.putBundle("iconData", bundle3);
            bundle = bundle2;
        }
        if (this.f20394U != null) {
            if (!TextUtils.isEmpty(jSONObject.toString())) {
                this.f20394U.setData(jSONObject.toString());
            }
            if (bundle != null) {
                this.f20394U.setParam(bundle);
            }
            this.f20394U.UpdateOverlay();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m17643b() {
        MapController mapController = this.f20392S;
        if (mapController == null || mapController.mIsMoving || mapController.mIsAnimating) {
            return;
        }
        mapController.mIsAnimating = true;
        if (this.f20417v == null) {
            return;
        }
        C4100s c4100sM17707y = m17707y();
        for (int i10 = 0; i10 < this.f20417v.size(); i10++) {
            InterfaceC7677v interfaceC7677v = this.f20417v.get(i10);
            if (interfaceC7677v != null) {
                interfaceC7677v.mo16722c(c4100sM17707y);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m17653c(Bundle bundle) {
        if (bundle.get("param") == null) {
            int i10 = bundle.getInt("type");
            if (i10 == EnumC4085d.ground.ordinal()) {
                bundle.putLong("layer_addr", this.f20421z.f20367a);
                return;
            }
            if (i10 >= EnumC4085d.arc.ordinal()) {
                bundle.putLong("layer_addr", this.f20421z.f20367a);
                return;
            }
            int iOrdinal = EnumC4085d.popup.ordinal();
            C4103v c4103v = this.f20421z;
            if (i10 == iOrdinal) {
                bundle.putLong("layer_addr", c4103v.f20367a);
                return;
            } else {
                bundle.putLong("layer_addr", c4103v.f20367a);
                return;
            }
        }
        Bundle bundle2 = (Bundle) bundle.get("param");
        int i11 = bundle2.getInt("type");
        if (i11 == EnumC4085d.ground.ordinal()) {
            bundle2.putLong("layer_addr", this.f20421z.f20367a);
            return;
        }
        if (i11 >= EnumC4085d.arc.ordinal()) {
            bundle2.putLong("layer_addr", this.f20421z.f20367a);
            return;
        }
        int iOrdinal2 = EnumC4085d.popup.ordinal();
        C4103v c4103v2 = this.f20421z;
        if (i11 == iOrdinal2) {
            bundle2.putLong("layer_addr", c4103v2.f20367a);
        } else {
            bundle2.putLong("layer_addr", c4103v2.f20367a);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17658d(Bundle bundle) {
        if (this.f20418w == null) {
            return;
        }
        m17653c(bundle);
        m17618a(bundle);
        this.f20418w.addOneOverlayItem(bundle);
    }

    /* JADX INFO: renamed from: e */
    public boolean m17662e(Bundle bundle) {
        if (this.f20418w == null) {
            return false;
        }
        C4105x c4105x = new C4105x();
        this.f20415t = c4105x;
        long jAddLayer = this.f20418w.AddLayer(c4105x.f20369c, c4105x.f20370d, c4105x.f20368b);
        if (jAddLayer != 0) {
            this.f20415t.f20367a = jAddLayer;
            synchronized (this.f20419x) {
                this.f20419x.add(this.f20415t);
            }
            bundle.putLong("sdktileaddr", jAddLayer);
            if (m17573h(bundle) && m17574m(bundle)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public LatLngBounds m17663f(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int i10 = bundle.getInt("type");
        String string = bundle.getString("encodedPoints");
        LatLngBounds latLngBoundsBuild = new LatLngBounds.Builder().build();
        int i11 = bundle.getInt("encodePointType");
        if (string == null || string.length() <= 0 || !(i10 == EnumC4085d.prism.ordinal() || i10 == EnumC4085d.polygon.ordinal())) {
            return latLngBoundsBuild;
        }
        ArrayList<LatLng> arrayListM40989a = C7694g.m40986a().m40989a(string, i11);
        if (arrayListM40989a == null || arrayListM40989a.size() <= 0) {
            return null;
        }
        int size = arrayListM40989a.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i12 = 0; i12 < size; i12++) {
            GeoPoint geoPointLl2mcDirect = CoordUtil.ll2mcDirect(arrayListM40989a.get(i12));
            dArr[i12] = geoPointLl2mcDirect.getLongitudeE6();
            dArr2[i12] = geoPointLl2mcDirect.getLatitudeE6();
        }
        Point point = new Point();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(arrayListM40989a.get(0));
        Rect rect = new Rect((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6(), (int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6());
        for (int i13 = 1; i13 < size; i13++) {
            int i14 = (int) dArr[i13];
            point.x = i14;
            point.y = (int) dArr2[i13];
            rect.set(Math.min(rect.left, i14), Math.max(rect.top, point.y), Math.max(rect.right, point.x), Math.min(rect.bottom, point.y));
        }
        GeoPoint geoPoint = new GeoPoint(rect.bottom, rect.left);
        GeoPoint geoPoint2 = new GeoPoint(rect.top, rect.right);
        return new LatLngBounds.Builder().include(CoordUtil.mc2ll(geoPoint)).include(CoordUtil.mc2ll(geoPoint2)).build();
    }

    /* JADX INFO: renamed from: g */
    public void m17667g(Bundle bundle) {
        C4088g c4088g;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4088g = this.f20377D) == null) {
            return;
        }
        appBaseMap.initHeatMapData(c4088g.f20367a, bundle);
    }

    @Override // com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface, com.baidu.platform.comjni.map.basemap.InterfaceC7897a
    public boolean hasLayer(long j10) {
        synchronized (this.f20419x) {
            try {
                Iterator<AbstractC4082a> it = this.f20419x.iterator();
                while (it.hasNext()) {
                    if (it.next().f20367a == j10) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m17672i(Bundle bundle) {
        if (this.f20418w == null) {
            return;
        }
        m17653c(bundle);
        this.f20418w.removeOneOverlayItem(bundle);
    }

    /* JADX INFO: renamed from: j */
    public void m17674j(Bundle bundle) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setMapBackgroundImage(bundle);
    }

    /* JADX INFO: renamed from: k */
    public void m17677k(Bundle bundle) {
        C4088g c4088g;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4088g = this.f20377D) == null) {
            return;
        }
        appBaseMap.updateHeatMapData(c4088g.f20367a, bundle);
    }

    /* JADX INFO: renamed from: l */
    public void m17681l(Bundle bundle) {
        if (this.f20418w == null || bundle == null) {
            return;
        }
        m17653c(bundle);
        m17618a(bundle);
        this.f20418w.updateOneOverlayItem(bundle);
    }

    @Override // com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface, com.baidu.platform.comjni.map.basemap.InterfaceC7897a
    public int mapLayerDataReq(Bundle bundle, long j10, int i10) {
        C4088g c4088g = this.f20377D;
        if (c4088g != null && j10 == c4088g.f20367a && this.f20379F != null) {
            int i11 = bundle.getInt("zoom");
            bundle.putBundle("param", this.f20379F.mo16731a(bundle.getInt("index"), i11));
            return this.f20377D.f20524e;
        }
        C4105x c4105x = this.f20415t;
        if (c4105x == null || j10 != c4105x.f20367a) {
            return 0;
        }
        bundle.putBundle("param", this.f20416u.mo16732a(bundle.getInt("x"), bundle.getInt("y"), bundle.getInt("zoom"), null));
        return this.f20415t.f20524e;
    }

    /* JADX INFO: renamed from: n */
    public void m17686n(boolean z10) {
        if (this.f20418w == null) {
            return;
        }
        if (this.f20377D == null) {
            C4088g c4088g = new C4088g();
            this.f20377D = c4088g;
            m17569a(c4088g);
        }
        this.f20406k = z10;
        this.f20418w.ShowLayers(this.f20377D.f20367a, z10);
    }

    /* JADX INFO: renamed from: o */
    public MapBaseIndoorMapInfo m17687o() {
        String strGetFocusedBaseIndoorMapInfo;
        String str;
        String strOptString;
        String strOptString2 = "";
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (strGetFocusedBaseIndoorMapInfo = appBaseMap.GetFocusedBaseIndoorMapInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        try {
            JSONObject jSONObject = new JSONObject(strGetFocusedBaseIndoorMapInfo);
            strOptString = jSONObject.optString("focusindoorid");
            try {
                strOptString2 = jSONObject.optString("curfloor");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("floorlist");
                if (jSONArrayOptJSONArray != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        arrayList.add(jSONArrayOptJSONArray.get(i10).toString());
                    }
                }
            } catch (JSONException e10) {
                e = e10;
                str = strOptString2;
                strOptString2 = strOptString;
                e.printStackTrace();
                String str2 = str;
                strOptString = strOptString2;
                strOptString2 = str2;
            }
        } catch (JSONException e11) {
            e = e11;
            str = "";
        }
        return new MapBaseIndoorMapInfo(strOptString, strOptString2, arrayList);
    }

    /* JADX INFO: renamed from: p */
    public int m17689p() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return 1;
        }
        appBaseMap.getFontSizeLevel();
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public void m17692q(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        this.f20405j = z10;
        LocationOverlay locationOverlay = this.f20393T;
        if (locationOverlay != null) {
            appBaseMap.ShowLayers(locationOverlay.mLayerID, z10);
            return;
        }
        MapViewInterface mapView = this.f20392S.getMapView();
        if (mapView != null) {
            LocationOverlay locationOverlay2 = new LocationOverlay(this.f20418w);
            this.f20393T = locationOverlay2;
            mapView.addOverlay(locationOverlay2);
        }
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m17694r(boolean z10) {
        if (this.f20418w != null && m17703w() != MapLanguage.ENGLISH.ordinal() && !this.f20398Y) {
            this.f20395V = z10;
            this.f20418w.setCustomStyleEnable(z10);
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("CustomMap setMapCustomEnable enable = " + z10);
            }
            return;
        }
        Log.e("baidumapsdk", "Opening custom map is not support after setting English map , or map has been destroyed");
    }

    /* JADX INFO: renamed from: s */
    public void m17695s(boolean z10) {
        this.f20414s = z10;
    }

    /* JADX INFO: renamed from: t */
    public void m17698t(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        boolean z11 = this.f20389P;
        if (z10) {
            if (z11) {
                return;
            }
            appBaseMap.SwitchLayer(appBaseMap.getLayerIDByTag(C11869f.f67379F), this.f20421z.f20367a);
            this.f20389P = true;
            return;
        }
        if (z11) {
            appBaseMap.SwitchLayer(this.f20421z.f20367a, appBaseMap.getLayerIDByTag("indoorlayer"));
            this.f20389P = false;
        }
    }

    /* JADX INFO: renamed from: u */
    public void m17700u(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setOverlookGestureEnable(z10);
        this.f20409n = z10;
    }

    /* JADX INFO: renamed from: v */
    public void m17701v(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.set3DGestureEnable(z10);
        this.f20413r = z10;
    }

    /* JADX INFO: renamed from: w */
    public int m17703w() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.getMapLanguage();
    }

    /* JADX INFO: renamed from: x */
    public void m17706x(boolean z10) {
        if (this.f20418w == null) {
            return;
        }
        this.f20403h = z10;
        m17568a();
        this.f20418w.ShowSatelliteMap(this.f20403h);
        MapController mapController = this.f20392S;
        if (mapController != null) {
            if (z10) {
                mapController.setMapTheme(2, new Bundle());
            } else {
                mapController.setMapTheme(1, new Bundle());
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public C4100s m17707y() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus();
        C4100s c4100s = new C4100s();
        c4100s.m17778a(bundleGetMapStatus);
        return c4100s;
    }

    /* JADX INFO: renamed from: z */
    public LatLngBounds m17709z() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle mapStatusLimits = appBaseMap.getMapStatusLimits();
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        int i10 = mapStatusLimits.getInt("maxCoorx");
        int i11 = mapStatusLimits.getInt("minCoorx");
        builder.include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("minCoory"), i10))).include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("maxCoory"), i11)));
        return builder.build();
    }

    /* JADX INFO: renamed from: s */
    public boolean m17696s() {
        return this.f20405j;
    }

    /* JADX INFO: renamed from: j */
    public boolean m17676j() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public void m17690p(boolean z10) {
        this.f20392S.setInertialAnimation(z10);
    }

    /* JADX INFO: renamed from: A */
    public void m17576A(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setTwoTouchClickZoomEnabled(z10);
    }

    /* JADX INFO: renamed from: j */
    public void m17675j(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickMoveZoomEnable(z10);
    }

    /* JADX INFO: renamed from: B */
    public float[] m17578B() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getProjectionMatrix();
    }

    /* JADX INFO: renamed from: h */
    public void m17670h(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(z10);
        }
    }

    /* JADX INFO: renamed from: u */
    public String m17699u() {
        return this.f20395V ? "" : "长地万方\nMapbox\nMapKin\n樂客LocalKing PalmCit\nESO DigitalGlobal spaceview\nOSRM Copyright ©2017, Project OSRMcontributors, all rights reserved\nHERE© 2019 HERE, all rights reserved\nOpenStreetMap© OpenStreetMapContributor;(OSMF)";
    }

    /* JADX INFO: renamed from: v */
    public boolean m17702v() {
        return this.f20395V;
    }

    /* JADX INFO: renamed from: w */
    public void m17704w(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController != null) {
            mapController.setSDKLayerBelowBmLayer(z10);
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m17669h() {
        this.f20398Y = true;
    }

    /* JADX INFO: renamed from: E */
    public double m17583E() {
        return m17707y().f20508m;
    }

    /* JADX INFO: renamed from: i */
    public AppBaseMap m17671i() {
        return this.f20418w;
    }

    /* JADX INFO: renamed from: C */
    public float[] m17580C() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getViewMatrix();
    }

    /* JADX INFO: renamed from: g */
    public void m17668g(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.setCustomTrafficColorEnable(z10);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m17673i(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickGesturesCenter(z10);
    }

    /* JADX INFO: renamed from: k */
    public boolean m17679k() {
        return this.f20404i;
    }

    /* JADX INFO: renamed from: k */
    public void m17678k(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickZoom(z10);
    }

    /* JADX INFO: renamed from: G */
    public void m17587G(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ShowLayers(6L, z10);
    }

    /* JADX INFO: renamed from: d */
    public void m17656d() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ClearSDKLayer(this.f20421z.f20367a);
    }

    /* JADX INFO: renamed from: g */
    public void m17666g() {
        LocationOverlay locationOverlay = this.f20393T;
        if (locationOverlay != null) {
            locationOverlay.clearLocationLayerData(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17659d(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        this.f20408m = z10;
        appBaseMap.ShowHotMap(z10, 0);
    }

    /* JADX INFO: renamed from: l */
    public String m17680l() {
        return null;
    }

    /* JADX INFO: renamed from: y */
    public void m17708y(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setCanTouchMove(z10);
        this.f20410o = z10;
    }

    /* JADX INFO: renamed from: l */
    public void m17682l(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setEnlargeCenterWithDoubleClickEnable(z10);
    }

    /* JADX INFO: renamed from: d */
    public void m17657d(int i10) {
        C4088g c4088g;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4088g = this.f20377D) == null) {
            return;
        }
        appBaseMap.setHeatMapFrameAnimationIndex(c4088g.f20367a, i10);
    }

    /* JADX INFO: renamed from: m */
    public boolean m17684m() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            return appBaseMap.getCustomTrafficColorEnable();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public void m17683m(boolean z10) {
        MapController mapController = this.f20392S;
        if (mapController == null) {
            return;
        }
        mapController.setFlingEnable(z10);
    }

    /* JADX INFO: renamed from: n */
    public C4100s m17685n() {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus(false);
        C4100s c4100s = new C4100s();
        c4100s.m17778a(bundleGetMapStatus);
        return c4100s;
    }

    /* JADX INFO: renamed from: D */
    public int m17581D() {
        return this.f20380G;
    }

    /* JADX INFO: renamed from: q */
    public int m17691q() {
        return this.f20381H;
    }

    /* JADX INFO: renamed from: F */
    public void m17586F(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ShowLayers(10L, z10);
    }

    /* JADX INFO: renamed from: x */
    public String m17705x() {
        return this.f20395V ? "" : "甲测资字11111342";
    }

    /* JADX INFO: renamed from: I */
    public void m17590I(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.showTrafficUGCMap(z10);
        }
    }

    /* JADX INFO: renamed from: t */
    public String m17697t() {
        return this.f20395V ? "" : "GS(2022)460号";
    }

    /* JADX INFO: renamed from: b */
    public boolean m17650b(ParticleEffectType particleEffectType) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            return appBaseMap.showParticleEffectByType(particleEffectType.getType());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m17644b(int i10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setBackgroundColor(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m17648b(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setDrawHouseHeightEnable(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m17649b(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.removeOverlayItems(bundleArr);
    }

    /* JADX INFO: renamed from: J */
    public boolean m17591J() {
        return this.f20408m;
    }

    /* JADX INFO: renamed from: b */
    public boolean m17651b(String str, String str2) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.SwitchBaseIndoorMapFloor(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m17647b(Bundle bundle) {
        C4090i c4090i;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4090i = this.f20378E) == null) {
            return;
        }
        appBaseMap.addHexagonMapData(c4090i.f20367a, bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m17646b(Point point) {
        MapController mapController = this.f20392S;
        if (mapController == null || point == null) {
            return;
        }
        mapController.setPointGesturesCenter(point);
    }

    /* JADX INFO: renamed from: b */
    public void m17645b(int i10, int i11) {
        this.f20380G = i10;
        this.f20381H = i11;
    }

    /* JADX INFO: renamed from: e */
    public void m17661e(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basemap"), z10);
    }

    /* JADX INFO: renamed from: z */
    public void m17710z(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        this.f20402g = z10;
        appBaseMap.ShowTrafficMap(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m17660e() {
        C4088g c4088g;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4088g = this.f20377D) == null) {
            return;
        }
        appBaseMap.clearHeatMapLayerCache(c4088g.f20367a);
        this.f20418w.UpdateLayers(this.f20377D.f20367a);
    }

    /* JADX INFO: renamed from: r */
    public MapStatusUpdate m17693r() {
        return this.f20388O;
    }

    /* JADX INFO: renamed from: o */
    public void m17688o(boolean z10) {
        if (this.f20418w == null) {
            return;
        }
        if (this.f20378E == null) {
            C4090i c4090i = new C4090i();
            this.f20378E = c4090i;
            m17569a(c4090i);
        }
        this.f20407l = z10;
        this.f20418w.ShowLayers(this.f20378E.f20367a, z10);
    }

    /* JADX INFO: renamed from: H */
    public void m17589H(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basepoi"), z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m17655c() {
        AppBaseMap appBaseMap;
        C4105x c4105x = this.f20415t;
        if (c4105x == null || (appBaseMap = this.f20418w) == null) {
            return false;
        }
        return appBaseMap.cleanSDKTileDataCache(c4105x.f20367a);
    }

    /* JADX INFO: renamed from: c */
    public void m17654c(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        if (this.f20394U == null) {
            this.f20394U = new C7648c(appBaseMap);
            MapViewInterface mapView = this.f20392S.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f20394U);
                m17564H();
            }
        }
        this.f20418w.ShowLayers(this.f20394U.mLayerID, z10);
    }

    public C4083b(Context context, MapTextureView mapTextureView, C4098q c4098q, String str, int i10) {
        MapController mapController = new MapController();
        this.f20392S = mapController;
        mapController.initAppBaseMap();
        m17571a(this.f20392S);
        mapTextureView.attachBaseMapController(this.f20392S);
        this.f20418w = this.f20392S.getBaseMap();
        m17565I();
        m17570a(c4098q);
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.SetSDKLayerCallback(this);
        }
        this.f20392S.onResume();
    }

    /* JADX INFO: renamed from: c */
    public void m17652c(int i10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.setFontSizeLevel(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17630a(C4107a c4107a) {
        this.f20375B = c4107a;
    }

    /* JADX INFO: renamed from: a */
    private void m17571a(MapController mapController) {
        if (!JNIInitializer.isResourceInited()) {
            synchronized (JNIInitializer.class) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt("animation", 1);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, 12.0d);
        bundle.putDouble("centerptx", 1.295815798E7d);
        bundle.putDouble("centerpty", 4825999.74d);
        bundle.putDouble("centerptz", 0.0d);
        bundle.putInt("left", 0);
        bundle.putInt("top", 0);
        int screenHeight = SysOSUtil.getInstance().getScreenHeight();
        bundle.putInt("right", SysOSUtil.getInstance().getScreenWidth());
        bundle.putInt("bottom", screenHeight);
        bundle.putString("modulePath", SysOSUtil.getInstance().getOutputDirPath());
        bundle.putString("appSdcardPath", SysOSUtil.getInstance().getExternalFilesDir());
        bundle.putString("appCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putString("appSecondCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putInt("mapTmpMax", EnvironmentUtilities.getMapTmpStgMax());
        bundle.putInt("domTmpMax", EnvironmentUtilities.getDomTmpStgMax());
        bundle.putInt("itsTmpMax", EnvironmentUtilities.getItsTmpStgMax());
        bundle.putInt("ssgTmpMax", EnvironmentUtilities.getSsgTmpStgMax());
        mapController.initMapResources(bundle);
    }

    /* JADX INFO: renamed from: a */
    private void m17572a(String str, String str2, long j10) {
        try {
            Class<?> cls = Class.forName(str);
            cls.getMethod(str2, Long.TYPE).invoke(cls.newInstance(), Long.valueOf(j10));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17570a(C4098q c4098q) {
        if (c4098q == null) {
            c4098q = new C4098q();
        }
        boolean z10 = c4098q.f20490f;
        this.f20409n = z10;
        this.f20413r = c4098q.f20488d;
        this.f20410o = c4098q.f20489e;
        this.f20411p = c4098q.f20491g;
        m17700u(z10);
        m17701v(this.f20413r);
        m17708y(this.f20410o);
        m17577B(this.f20411p);
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.SetMapControlMode(EnumC4097p.DEFAULT.ordinal());
        boolean z11 = c4098q.f20486b;
        this.f20404i = z11;
        if (z11) {
            if (this.f20394U == null) {
                this.f20394U = new C7648c(this.f20418w);
                MapViewInterface mapView = this.f20392S.getMapView();
                if (mapView != null) {
                    mapView.addOverlay(this.f20394U);
                    m17564H();
                }
            }
            this.f20418w.ShowLayers(this.f20394U.mLayerID, true);
            this.f20418w.ResetImageRes();
        }
        int i10 = c4098q.f20487c;
        if (i10 == 2) {
            m17706x(true);
        }
        if (i10 == 3) {
            if (m17602U()) {
                m17589H(false);
            }
            if (m17588G()) {
                m17584E(false);
            }
            m17661e(false);
            m17582D(false);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m17665f(boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        this.f20404i = z10;
        if (this.f20394U == null) {
            this.f20394U = new C7648c(appBaseMap);
            MapViewInterface mapView = this.f20392S.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f20394U);
                m17564H();
            }
        }
        this.f20418w.ShowLayers(this.f20394U.mLayerID, z10);
    }

    /* JADX INFO: renamed from: f */
    public void m17664f() {
        C4090i c4090i;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || (c4090i = this.f20378E) == null) {
            return;
        }
        appBaseMap.clearHexagonLayerCache(c4090i.f20367a);
        this.f20418w.UpdateLayers(this.f20378E.f20367a);
    }

    /* JADX INFO: renamed from: a */
    public boolean m17639a(Point point) {
        int i10;
        int i11;
        if (point != null && this.f20418w != null && (i10 = point.x) >= 0 && (i11 = point.y) >= 0) {
            f20372b = i10;
            f20373c = i11;
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("x", f20372b);
                jSONObject2.put("y", f20373c);
                jSONObject2.put("hidetime", 1000);
                jSONArray.put(jSONObject2);
                jSONObject.put("dataset", jSONArray);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (this.f20394U != null) {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    this.f20394U.setData(jSONObject.toString());
                }
                this.f20394U.UpdateOverlay();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m17631a(BmLayer bmLayer) {
        this.f20374A = bmLayer;
    }

    /* JADX INFO: renamed from: a */
    public void m17612a(float f10, float f11) {
        this.f20399d = f10;
        this.f20401f = f10;
        this.f20400e = f11;
        MapController mapController = this.f20392S;
        if (mapController != null) {
            mapController.setMaxAndMinZoomLevel(f10, f11);
        }
        if (this.f20418w != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("maxLevel", (int) f10);
            bundle.putInt("minLevel", (int) f11);
            this.f20418w.setMaxAndMinZoomLevel(bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17568a() {
        if (!this.f20406k && !this.f20403h && !this.f20402g && !this.f20408m) {
            float f10 = this.f20401f;
            this.f20399d = f10;
            MapController mapController = this.f20392S;
            if (mapController != null) {
                mapController.mMaxZoomLevel = f10;
                return;
            }
            return;
        }
        if (this.f20399d > 20.0f) {
            this.f20399d = 20.0f;
            MapController mapController2 = this.f20392S;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 20.0f;
            }
        }
        if (m17707y().f20496a > 20.0f) {
            C4100s c4100sM17707y = m17707y();
            c4100sM17707y.f20496a = 20.0f;
            m17627a(c4100sM17707y);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17614a(int i10, int i11, int i12, int i13) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.setCustomTrafficColor(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17623a(PoiTagType poiTagType, boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.setPoiTagEnable(poiTagType.ordinal(), z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m17642a(PoiTagType poiTagType) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            return appBaseMap.getPoiTagEnable(poiTagType.ordinal());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m17622a(ParticleEffectType particleEffectType) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            appBaseMap.closeParticleEffectByType(particleEffectType.getType());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m17641a(ParticleEffectType particleEffectType, Bundle bundle) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null) {
            return appBaseMap.customParticleEffectByType(particleEffectType.getType(), bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m17569a(AbstractC4082a abstractC4082a) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        abstractC4082a.f20367a = appBaseMap.AddLayer(abstractC4082a.f20369c, abstractC4082a.f20370d, abstractC4082a.f20368b);
        synchronized (this.f20419x) {
            this.f20419x.add(abstractC4082a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17637a(boolean z10) {
        LocationOverlay locationOverlay;
        LocationOverlay locationOverlay2;
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        boolean z11 = this.f20390Q;
        if (z10) {
            if (z11 || (locationOverlay2 = this.f20393T) == null) {
                return;
            }
            appBaseMap.SwitchLayer(this.f20421z.f20367a, locationOverlay2.mLayerID);
            this.f20390Q = true;
            return;
        }
        if (!z11 || (locationOverlay = this.f20393T) == null) {
            return;
        }
        appBaseMap.SwitchLayer(locationOverlay.mLayerID, this.f20421z.f20367a);
        this.f20390Q = false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m17640a(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.f20418w == null) {
            return false;
        }
        long jM17567a = m17567a(mapLayer);
        long jM17567a2 = m17567a(mapLayer2);
        if (jM17567a == -1 || jM17567a2 == -1) {
            return false;
        }
        boolean zSwitchLayer = this.f20418w.SwitchLayer(jM17567a, jM17567a2);
        this.f20418w.UpdateLayers(jM17567a2);
        return zSwitchLayer;
    }

    /* JADX INFO: renamed from: a */
    public void m17620a(MapLayer mapLayer, boolean z10) {
        if (this.f20418w == null) {
            return;
        }
        long jM17567a = m17567a(mapLayer);
        if (jM17567a == -1) {
            return;
        }
        this.f20418w.SetLayersClickable(jM17567a, z10);
    }

    /* JADX INFO: renamed from: a */
    private long m17567a(MapLayer mapLayer) {
        if (this.f20418w == null) {
            return -1L;
        }
        switch (a.f20422a[mapLayer.ordinal()]) {
            case 1:
                LocationOverlay locationOverlay = this.f20393T;
                if (locationOverlay != null) {
                    return locationOverlay.mLayerID;
                }
                return -1L;
            case 2:
                C4103v c4103v = this.f20421z;
                if (c4103v != null) {
                    return c4103v.f20367a;
                }
                return -1L;
            case 3:
                BmLayer bmLayer = this.f20374A;
                if (bmLayer != null) {
                    return bmLayer.m40485c();
                }
                return -1L;
            case 4:
                if (this.f20421z != null) {
                    return this.f20377D.f20367a;
                }
                return -1L;
            case 5:
                if (this.f20421z != null) {
                    return this.f20378E.f20367a;
                }
                return -1L;
            case 6:
                C4107a c4107a = this.f20375B;
                if (c4107a != null) {
                    return c4107a.mLayerID;
                }
                return -1L;
            default:
                return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17613a(int i10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.cleanCache(i10, true);
    }

    /* JADX INFO: renamed from: a */
    public void m17629a(InterfaceC4104w interfaceC4104w) {
        this.f20416u = interfaceC4104w;
    }

    /* JADX INFO: renamed from: a */
    public GeoPoint m17611a(int i10, int i11) {
        return this.f20392S.getMapView().getProjection().fromPixels(i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public Point m17609a(GeoPoint geoPoint) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f20392S.getMapView().getProjection().toPixels(geoPoint, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    /* JADX INFO: renamed from: a */
    public Point m17610a(GeoPoint geoPoint, int i10) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f20392S.getMapView().getProjection().toPixels(geoPoint, i10, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    /* JADX INFO: renamed from: a */
    public void m17618a(Bundle bundle) {
        if (bundle != null && bundle.containsKey("encodedPoints") && bundle.containsKey("encodePointType")) {
            int i10 = bundle.getInt("encodePointType");
            if (i10 == EncodePointType.BUILDINGINFO.ordinal() || i10 == EncodePointType.AOI.ordinal() || i10 == EncodePointType.RECOGNIZE_AOI.ordinal()) {
                m17619a(bundle, bundle.getString("encodedPoints"));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17619a(Bundle bundle, String str) {
        if (bundle == null || str == null || str.length() <= 0) {
            return;
        }
        ArrayList<LatLng> arrayListM40989a = C7694g.m40986a().m40989a(str, bundle.getInt("encodePointType"));
        if (arrayListM40989a == null || arrayListM40989a.size() <= 0) {
            return;
        }
        int size = arrayListM40989a.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            GeoPoint geoPointLl2mcDirect = CoordUtil.ll2mcDirect(arrayListM40989a.get(i10));
            dArr[i10] = geoPointLl2mcDirect.getLongitudeE6();
            dArr2[i10] = geoPointLl2mcDirect.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
        GeoPoint geoPointLl2mcDirect2 = CoordUtil.ll2mcDirect(arrayListM40989a.get(0));
        bundle.putDouble("location_x", geoPointLl2mcDirect2.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mcDirect2.getLatitudeE6());
        if (bundle.getInt("has_dotted_stroke") == 1) {
            bundle.putDouble("dotted_stroke_location_x", geoPointLl2mcDirect2.getLongitudeE6());
            bundle.putDouble("dotted_stroke_location_y", geoPointLl2mcDirect2.getLatitudeE6());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17638a(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null || bundleArr == null) {
            return;
        }
        appBaseMap.addOverlayItems(bundleArr, bundleArr.length);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m17635a(String str, String str2) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap != null && !this.f20398Y) {
            appBaseMap.initCustomStyle(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17615a(int i10, int i11, int i12, int i13, boolean z10) {
        AppBaseMap appBaseMap = this.f20418w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setCustomTrafficColor(i10, i11, i12, i13, z10);
    }

    /* JADX INFO: renamed from: a */
    public float m17608a(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (!this.f20392S.mIsMapLoadFinish) {
            return 12.0f;
        }
        if (this.f20418w == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", i10);
        bundle.putInt("right", i12);
        bundle.putInt("bottom", i13);
        bundle.putInt("top", i11);
        bundle.putInt("hasHW", 1);
        bundle.putInt("width", i14);
        bundle.putInt("height", i15);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("left", 0);
        bundle2.putInt("bottom", i15);
        bundle2.putInt("right", i14);
        bundle2.putInt("top", 0);
        return this.f20418w.GetFZoomToBoundF(bundle, bundle2);
    }

    /* JADX INFO: renamed from: a */
    public void m17636a(List<OverlayLocationData> list) {
        LocationOverlay locationOverlay = this.f20393T;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setLocationLayerData(list);
        this.f20393T.UpdateOverlay();
    }

    /* JADX INFO: renamed from: a */
    public void m17634a(String str, Bundle bundle) {
        LocationOverlay locationOverlay = this.f20393T;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setData(str);
        this.f20393T.setParam(bundle);
        this.f20393T.UpdateOverlay();
    }

    /* JADX INFO: renamed from: a */
    public void m17624a(LatLng latLng) {
        MapController mapController = this.f20392S;
        if (mapController == null || latLng == null) {
            return;
        }
        mapController.setLatLngGesturesCenter(latLng);
    }

    /* JADX INFO: renamed from: a */
    public void m17632a(InterfaceC7677v interfaceC7677v) {
        if (interfaceC7677v == null || this.f20417v == null) {
            return;
        }
        this.f20392S.registMapViewListener(interfaceC7677v);
        this.f20417v.add(interfaceC7677v);
    }

    /* JADX INFO: renamed from: a */
    public void m17633a(InterfaceC7678w interfaceC7678w) {
        if (interfaceC7678w == null) {
            return;
        }
        this.f20392S.setOverlayListener(interfaceC7678w);
    }

    /* JADX INFO: renamed from: a */
    public void m17626a(InterfaceC4089h interfaceC4089h) {
        this.f20379F = interfaceC4089h;
    }

    /* JADX INFO: renamed from: a */
    public void m17627a(C4100s c4100s) {
        if (this.f20418w == null || c4100s == null) {
            return;
        }
        Bundle bundleM17777a = c4100s.m17777a(this);
        bundleM17777a.putInt("animation", 0);
        bundleM17777a.putInt("animatime", 0);
        m17566T();
        this.f20418w.SetMapStatus(bundleM17777a);
    }

    /* JADX INFO: renamed from: a */
    public void m17628a(C4100s c4100s, int i10) {
        if (this.f20418w == null || c4100s == null) {
            return;
        }
        Bundle bundleM17777a = c4100s.m17777a(this);
        bundleM17777a.putInt("animation", 1);
        bundleM17777a.putInt("animatime", i10);
        if (this.f20386M) {
            this.f20387N.add(new b(bundleM17777a));
        } else {
            m17643b();
            this.f20418w.SetMapStatus(bundleM17777a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17625a(LatLngBounds latLngBounds) {
        if (latLngBounds == null || this.f20418w == null) {
            return;
        }
        LatLng latLng = latLngBounds.northeast;
        LatLng latLng2 = latLngBounds.southwest;
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLng2);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc2.getLatitudeE6();
        int longitudeE7 = (int) geoPointLl2mc2.getLongitudeE6();
        int latitudeE7 = (int) geoPointLl2mc.getLatitudeE6();
        Bundle bundle = new Bundle();
        bundle.putInt("maxCoorx", longitudeE6);
        bundle.putInt("minCoory", latitudeE6);
        bundle.putInt("minCoorx", longitudeE7);
        bundle.putInt("maxCoory", latitudeE7);
        this.f20418w.setMapStatusLimits(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m17621a(MapStatusUpdate mapStatusUpdate) {
        this.f20388O = mapStatusUpdate;
    }

    /* JADX INFO: renamed from: a */
    public void m17616a(int i10, boolean z10) {
        if (this.f20418w != null && (!this.f20395V || i10 != MapLanguage.ENGLISH.ordinal())) {
            this.f20418w.setMapLanguage(i10, z10);
        } else {
            Log.e("baidumapsdk", "Opening English map is not supported after setting custom map");
        }
    }
}
