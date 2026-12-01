package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.jni.nativeif.JNIMapInterface;
import com.baidu.navisdk.p159ui.util.C7082d;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.gesture.C7535b;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.l */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnKeyListenerC7547l implements View.OnKeyListener, InterfaceC7543h {

    /* JADX INFO: renamed from: o */
    private static final String f36292o = "l";

    /* JADX INFO: renamed from: p */
    private static long f36293p;

    /* JADX INFO: renamed from: q */
    private static float f36294q;

    /* JADX INFO: renamed from: r */
    private static float f36295r;

    /* JADX INFO: renamed from: s */
    private static boolean f36296s;

    /* JADX INFO: renamed from: t */
    private static boolean f36297t;

    /* JADX INFO: renamed from: a */
    public c f36298a;

    /* JADX INFO: renamed from: b */
    private int f36299b;

    /* JADX INFO: renamed from: c */
    private int f36300c;

    /* JADX INFO: renamed from: d */
    private boolean f36301d;

    /* JADX INFO: renamed from: e */
    private boolean f36302e;

    /* JADX INFO: renamed from: f */
    private C7550o f36303f;

    /* JADX INFO: renamed from: g */
    private int f36304g;

    /* JADX INFO: renamed from: h */
    private Rect f36305h;

    /* JADX INFO: renamed from: i */
    private final AbstractHandlerC4544d f36306i;

    /* JADX INFO: renamed from: j */
    private final C7535b f36307j;

    /* JADX INFO: renamed from: k */
    private boolean f36308k;

    /* JADX INFO: renamed from: l */
    private InterfaceC7560w f36309l;

    /* JADX INFO: renamed from: m */
    private final Bundle f36310m;

    /* JADX INFO: renamed from: n */
    private final Object f36311n;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.l$a */
    public class a extends AbstractHandlerC4544d {
        public a(Looper looper) {
            super(looper);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4197);
            observe(4198);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 4197) {
                if (ViewOnKeyListenerC7547l.this.m40146r() != null) {
                    ViewOnKeyListenerC7547l.this.m40146r().onMapNetworkingChanged(true);
                }
            } else if (i10 == 4198 && ViewOnKeyListenerC7547l.this.m40146r() != null) {
                ViewOnKeyListenerC7547l.this.m40146r().onMapNetworkingChanged(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.l$b */
    public enum b {
        eAnimationNone(0),
        eAnimationPos(1),
        eAnimationRotate(16),
        eAnimationOverlook(256),
        eAnimationLevel(4096),
        eAnimationAll(4369),
        eAnimationInelligent(268435456),
        eAnimationFrogleap(268435457),
        eAnimationArc(268435712),
        eAnimationViewall(268439552),
        eAnimationPoi(268500992);


        /* JADX INFO: renamed from: a */
        private final int f36325a;

        b(int i10) {
            this.f36325a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m40164a() {
            return this.f36325a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.l$c */
    public enum c {
        DEFAULT(1),
        INDOOR(2),
        STREET(3),
        STREET_WAITING(4);

        c(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.l$d */
    public enum d {
        Invalid(0),
        RoutePage(1),
        NaviNormal(2),
        NaviCruise(3);


        /* JADX INFO: renamed from: a */
        private final int f36336a;

        d(int i10) {
            this.f36336a = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.l$e */
    public static class e {
    }

    static {
        new e();
        f36293p = 0L;
        f36297t = true;
    }

    public ViewOnKeyListenerC7547l(Context context, C7550o c7550o) {
        this.f36298a = c.DEFAULT;
        this.f36301d = true;
        this.f36302e = true;
        this.f36303f = null;
        this.f36304g = -1;
        a aVar = new a(Looper.getMainLooper());
        this.f36306i = aVar;
        this.f36307j = new C7535b(this);
        this.f36308k = false;
        this.f36309l = null;
        this.f36310m = new Bundle();
        this.f36311n = new Object();
        this.f36303f = c7550o;
        c7550o.setOnKeyListener(this);
        C7439b.m39156a(aVar);
    }

    /* JADX INFO: renamed from: L */
    private boolean m40003L() {
        return f36295r <= ((float) ScreenUtil.getInstance().dip2px(40));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0097 A[Catch: Exception -> 0x011b, TryCatch #0 {Exception -> 0x011b, blocks: (B:7:0x003f, B:9:0x004a, B:10:0x0053, B:12:0x005a, B:14:0x0060, B:17:0x006d, B:24:0x008b, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:35:0x00cd, B:37:0x00d3, B:38:0x00da, B:40:0x00e0, B:41:0x00eb, B:43:0x00f1, B:44:0x00fb, B:46:0x0101, B:47:0x010a, B:49:0x0112, B:20:0x0078, B:23:0x0083), top: B:53:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6 A[Catch: Exception -> 0x011b, TryCatch #0 {Exception -> 0x011b, blocks: (B:7:0x003f, B:9:0x004a, B:10:0x0053, B:12:0x005a, B:14:0x0060, B:17:0x006d, B:24:0x008b, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:35:0x00cd, B:37:0x00d3, B:38:0x00da, B:40:0x00e0, B:41:0x00eb, B:43:0x00f1, B:44:0x00fb, B:46:0x0101, B:47:0x010a, B:49:0x0112, B:20:0x0078, B:23:0x0083), top: B:53:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3 A[Catch: Exception -> 0x011b, TryCatch #0 {Exception -> 0x011b, blocks: (B:7:0x003f, B:9:0x004a, B:10:0x0053, B:12:0x005a, B:14:0x0060, B:17:0x006d, B:24:0x008b, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:35:0x00cd, B:37:0x00d3, B:38:0x00da, B:40:0x00e0, B:41:0x00eb, B:43:0x00f1, B:44:0x00fb, B:46:0x0101, B:47:0x010a, B:49:0x0112, B:20:0x0078, B:23:0x0083), top: B:53:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0 A[Catch: Exception -> 0x011b, TryCatch #0 {Exception -> 0x011b, blocks: (B:7:0x003f, B:9:0x004a, B:10:0x0053, B:12:0x005a, B:14:0x0060, B:17:0x006d, B:24:0x008b, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:35:0x00cd, B:37:0x00d3, B:38:0x00da, B:40:0x00e0, B:41:0x00eb, B:43:0x00f1, B:44:0x00fb, B:46:0x0101, B:47:0x010a, B:49:0x0112, B:20:0x0078, B:23:0x0083), top: B:53:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1 A[Catch: Exception -> 0x011b, TryCatch #0 {Exception -> 0x011b, blocks: (B:7:0x003f, B:9:0x004a, B:10:0x0053, B:12:0x005a, B:14:0x0060, B:17:0x006d, B:24:0x008b, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:35:0x00cd, B:37:0x00d3, B:38:0x00da, B:40:0x00e0, B:41:0x00eb, B:43:0x00f1, B:44:0x00fb, B:46:0x0101, B:47:0x010a, B:49:0x0112, B:20:0x0078, B:23:0x0083), top: B:53:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0101 A[Catch: Exception -> 0x011b, TryCatch #0 {Exception -> 0x011b, blocks: (B:7:0x003f, B:9:0x004a, B:10:0x0053, B:12:0x005a, B:14:0x0060, B:17:0x006d, B:24:0x008b, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:35:0x00cd, B:37:0x00d3, B:38:0x00da, B:40:0x00e0, B:41:0x00eb, B:43:0x00f1, B:44:0x00fb, B:46:0x0101, B:47:0x010a, B:49:0x0112, B:20:0x0078, B:23:0x0083), top: B:53:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0112 A[Catch: Exception -> 0x011b, TRY_LEAVE, TryCatch #0 {Exception -> 0x011b, blocks: (B:7:0x003f, B:9:0x004a, B:10:0x0053, B:12:0x005a, B:14:0x0060, B:17:0x006d, B:24:0x008b, B:26:0x0097, B:27:0x00a0, B:29:0x00a6, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:35:0x00cd, B:37:0x00d3, B:38:0x00da, B:40:0x00e0, B:41:0x00eb, B:43:0x00f1, B:44:0x00fb, B:46:0x0101, B:47:0x010a, B:49:0x0112, B:20:0x0078, B:23:0x0083), top: B:53:0x003f }] */
    /* JADX INFO: renamed from: b */
    private void m40010b(String str, MapItem mapItem, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "handleClickUgcItem: " + str);
        }
        mapItem.mBundleParams = new Bundle();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(MapParams.PanoramaKeys.EVENT_TYPE)) {
                mapItem.mBundleParams.putInt(MapParams.PanoramaKeys.EVENT_TYPE, jSONObject.optInt(MapParams.PanoramaKeys.EVENT_TYPE));
            }
            int iOptInt = jSONObject.has("onroute") ? jSONObject.optInt("onroute", 0) : 0;
            mapItem.mBundleParams.putInt("click_source", i10);
            if (i10 != 2) {
                if (i10 == 1) {
                    mapItem.mBundleParams.putInt("source", 8);
                } else if (i10 == 4) {
                    mapItem.mBundleParams.putInt("source", 15);
                    iOptInt = 0;
                }
                mapItem.mBundleParams.putInt("onroute", iOptInt);
                if (jSONObject.has(MapItem.KEY_JAM_INDEX)) {
                    mapItem.mBundleParams.putInt(MapItem.KEY_JAM_INDEX, jSONObject.optInt(MapItem.KEY_JAM_INDEX, -1));
                }
                if (jSONObject.has("jamVersion")) {
                    mapItem.mBundleParams.putInt("jamVersion", jSONObject.optInt("jamVersion", -1));
                }
                if (jSONObject.has("x") && jSONObject.has("y")) {
                    mapItem.mBundleParams.putDouble("x", jSONObject.optDouble("x"));
                    mapItem.mBundleParams.putDouble("y", jSONObject.optDouble("y"));
                }
                if (jSONObject.has("eventId")) {
                    mapItem.mUid = jSONObject.optString("eventId", null);
                }
                if (jSONObject.has("routeMD5")) {
                    mapItem.mBundleParams.putString("routeMD5", jSONObject.optString("routeMD5", ""));
                }
                if (jSONObject.has("pass")) {
                    mapItem.mBundleParams.putBoolean("pass", jSONObject.optBoolean("pass", false));
                }
                if (jSONObject.has("ridx")) {
                    mapItem.mBundleParams.putInt("ridx", jSONObject.optInt("ridx", -1));
                }
                if (jSONObject.has("jumpAction")) {
                    mapItem.mBundleParams.putString("jumpAction", jSONObject.optString("jumpAction"));
                }
                m40146r().onClickedRouteUgcItem(mapItem);
            }
            mapItem.mBundleParams.putInt("source", 9);
            iOptInt = 1;
            mapItem.mBundleParams.putInt("onroute", iOptInt);
            if (jSONObject.has(MapItem.KEY_JAM_INDEX)) {
                mapItem.mBundleParams.putInt(MapItem.KEY_JAM_INDEX, jSONObject.optInt(MapItem.KEY_JAM_INDEX, -1));
            }
            if (jSONObject.has("jamVersion")) {
                mapItem.mBundleParams.putInt("jamVersion", jSONObject.optInt("jamVersion", -1));
            }
            if (jSONObject.has("x")) {
                mapItem.mBundleParams.putDouble("x", jSONObject.optDouble("x"));
                mapItem.mBundleParams.putDouble("y", jSONObject.optDouble("y"));
            }
            if (jSONObject.has("eventId")) {
                mapItem.mUid = jSONObject.optString("eventId", null);
            }
            if (jSONObject.has("routeMD5")) {
                mapItem.mBundleParams.putString("routeMD5", jSONObject.optString("routeMD5", ""));
            }
            if (jSONObject.has("pass")) {
                mapItem.mBundleParams.putBoolean("pass", jSONObject.optBoolean("pass", false));
            }
            if (jSONObject.has("ridx")) {
                mapItem.mBundleParams.putInt("ridx", jSONObject.optInt("ridx", -1));
            }
            if (jSONObject.has("jumpAction")) {
                mapItem.mBundleParams.putString("jumpAction", jSONObject.optString("jumpAction"));
            }
        } catch (Exception unused) {
        }
        m40146r().onClickedRouteUgcItem(mapItem);
    }

    /* JADX INFO: renamed from: n */
    public static int m40014n(int i10) {
        switch (i10) {
            case 1:
                return 10000000;
            case 2:
                return 5000000;
            case 3:
                return 2000000;
            case 4:
                return CrashStatKey.STATS_REPORT_FINISHED;
            case 5:
                return 500000;
            case 6:
                return 200000;
            case 7:
                return ComplexPt.TEN_THOUSAND;
            case 8:
                return 50000;
            case 9:
                return ErrorCode.ERROR_IVW_ENGINE_UNINI;
            case 10:
                return 20000;
            case 11:
                return 10000;
            case 12:
                return 5000;
            case 13:
                return 2000;
            case 14:
                return 1000;
            case 15:
                return 500;
            case 16:
                return 200;
            case 17:
                return 100;
            case 18:
                return 50;
            case 19:
                return 20;
            case 20:
                return 10;
            case 21:
                return 5;
            case 22:
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m40016A(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setOpenOneMapMode --> mapInterface is null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setShowOneMap to " + z10);
        }
        jNIMapInterfaceM40140o.setShowOneMap(z10);
    }

    /* JADX INFO: renamed from: B */
    public boolean m40018B(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        boolean simpleModeGuide = jNIMapInterfaceM40140o.setSimpleModeGuide(z10);
        LogUtil.m37974e(f36292o, "setSimpleModeGuide: isSimpleMode --> " + z10 + ",result --> " + simpleModeGuide);
        return simpleModeGuide;
    }

    /* JADX INFO: renamed from: C */
    public boolean m40019C() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.saveScreenToBuffer();
    }

    /* JADX INFO: renamed from: D */
    public boolean m40020D() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        jNIMapInterfaceM40140o.set2DCarLogo(1);
        return true;
    }

    /* JADX INFO: renamed from: E */
    public boolean m40021E() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        jNIMapInterfaceM40140o.set2DCarLogo(2);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public boolean m40022F() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setNaviCarPos();
    }

    /* JADX INFO: renamed from: G */
    public void m40023G() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "mapInterface is null");
        } else {
            jNIMapInterfaceM40140o.setSlightModeZoomToFullView();
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m40024H() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.stopAllAnimation();
    }

    /* JADX INFO: renamed from: I */
    public void m40025I() {
    }

    /* JADX INFO: renamed from: J */
    public boolean m40026J() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.zoomIn();
    }

    /* JADX INFO: renamed from: K */
    public boolean m40027K() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.zoomOut();
    }

    /* JADX INFO: renamed from: a */
    public boolean m40064a(String str, int i10, int i11) {
        MapItem mapItemM40005a = m40005a(str);
        if (mapItemM40005a == null || m40146r() == null) {
            return false;
        }
        int i12 = mapItemM40005a.mItemType;
        if (i12 == 16) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_FAVPOI");
            m40146r().onClickedFavPoiLayer(mapItemM40005a);
        } else if (i12 == 17) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_AVOIDLINE");
            }
            int i13 = mapItemM40005a.mOnlineType;
            if (i13 < 5 || i13 > 7) {
                return false;
            }
            m40146r().onClickIndoorParkspace(mapItemM40005a);
        } else if (i12 == 34) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> NE_Map_Layer_Type_MAP_UGC");
            m40146r().onClickedUgcItem(mapItemM40005a);
        } else if (i12 == 37) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "onMapItemClick: --> NE_MAP_LAYER_TYPE_TRAFFIC_LIGHT");
            }
            m40009b(str, mapItemM40005a);
        } else if (i12 == 200) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_ITEM");
        } else if (i12 == 1240) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_THROUGH_NODE");
            m40146r().onClickedThroughNodeLayer(mapItemM40005a, i10, i11);
        } else if (i12 == 6016) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_ROUTE_UGC");
            m40011c(str, mapItemM40005a);
        } else if (i12 == 6017) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_ELEMENT_AROUND_ROUTE");
            mapItemM40005a.mBundleParams = new Bundle();
            try {
                JSONObject jSONObject = new JSONObject(str);
                mapItemM40005a.mBundleParams.putInt("style_id", jSONObject.optInt("style_id", 0));
                mapItemM40005a.mBundleParams.putInt("dis", jSONObject.optInt("dis", 0));
                mapItemM40005a.mBundleParams.putString("geo", jSONObject.optString("geo", ""));
            } catch (Exception unused) {
                LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_ELEMENT_AROUND_ROUTE exception");
            }
            m40146r().onClickedRouteAroundElement(mapItemM40005a);
        } else if (i12 == 0) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_BASE_MAP");
            m40146r().onClickedBaseLayer();
        } else if (i12 == 1) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_START");
            m40146r().onClickedStartLayer(mapItemM40005a, i10, i11);
        } else if (i12 == 2) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_END");
            m40146r().onClickedEndLayer(mapItemM40005a, i10, i11);
        } else if (i12 == 3) {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_POI");
            m40146r().onClickedPOILayer(mapItemM40005a);
        } else if (i12 != 4) {
            switch (i12) {
                case 9:
                    LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_COMPASS");
                    m40146r().onClickedCompassLayer();
                    break;
                case 10:
                    int iM40004a = m40004a(str, mapItemM40005a.mClickType);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_ROUTE jsonStr: " + str + ", clickSource: " + iM40004a);
                    }
                    if (iM40004a == 3) {
                        m40146r().onClickedRoute(mapItemM40005a);
                    } else if (iM40004a == 5) {
                        m40146r().onClickedCarLogo(mapItemM40005a);
                    } else if (iM40004a == 6) {
                        m40012d(str, mapItemM40005a);
                    } else {
                        m40010b(str, mapItemM40005a, iM40004a);
                    }
                    return true;
                case 11:
                    LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_POPUP");
                    m40146r().onClickedPopupLayer();
                    break;
                case 12:
                    LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_BASE_POI");
                    m40146r().onClickedBasePOILayer(mapItemM40005a);
                    break;
                case 13:
                    int iM40004a2 = m40004a(str, mapItemM40005a.mClickType);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_ROUTE_SPEC jsonStr: " + str + ", clickSource: " + iM40004a2);
                    }
                    if (iM40004a2 == 3) {
                        m40146r().onClickedRouteSpecLayer(mapItemM40005a);
                    } else if (iM40004a2 == 5) {
                        m40146r().onClickedCarLogo(mapItemM40005a);
                    } else {
                        m40010b(str, mapItemM40005a, iM40004a2);
                    }
                    return true;
                default:
                    switch (i12) {
                        case MapParams.Const.LayerType.MAP_LAYER_TYPE_ELEMENT_RC_PRED /* 6020 */:
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_ELEMENT_RC_PRED");
                            }
                            m40146r().onClickedRcPredictionElement(mapItemM40005a);
                            break;
                        case MapParams.Const.LayerType.MAP_LAYER_TYPE_TRUCK_UGC /* 6021 */:
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_TRUCK_UGC");
                            }
                            m40010b(str, mapItemM40005a, 4);
                            break;
                        case MapParams.Const.LayerType.MAP_LAYER_TYPE_MG_DATA /* 6022 */:
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_MG_DATA");
                            }
                            int i14 = mapItemM40005a.mBzid;
                            if (i14 == 999) {
                                try {
                                    if (new JSONObject(new JSONObject(str).getString(MapItem.KEY_EXT)).optInt("ictype", -1) == 8) {
                                        m40008a(str, mapItemM40005a, 3);
                                    }
                                } catch (JSONException e10) {
                                    e10.printStackTrace();
                                }
                                break;
                            } else if (i14 == 992 || i14 == 978) {
                                m40008a(str, mapItemM40005a, 2);
                            } else {
                                m40146r().onClickedMgData(mapItemM40005a);
                            }
                            return true;
                        default:
                            return false;
                    }
                    break;
            }
        } else {
            LogUtil.m37974e(f36292o, "onMapItemClick: --> MAP_LAYER_TYPE_POI_BKG");
            mapItemM40005a.mBundleParams = new Bundle();
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                if (jSONObject2.has(MapParams.PoiSearchKey.KEY_BKG_CLICK_TYPE)) {
                    mapItemM40005a.mBundleParams.putInt(MapParams.PoiSearchKey.KEY_BKG_CLICK_TYPE, jSONObject2.getInt(MapParams.PoiSearchKey.KEY_BKG_CLICK_TYPE));
                }
                if (jSONObject2.has(MapParams.PoiSearchKey.KEY_BKG_ROUTE_VIA_FAST_LABEL)) {
                    mapItemM40005a.mBundleParams.putBoolean(MapParams.PoiSearchKey.KEY_BKG_ROUTE_VIA_FAST_LABEL, jSONObject2.getBoolean(MapParams.PoiSearchKey.KEY_BKG_ROUTE_VIA_FAST_LABEL));
                }
            } catch (Exception unused2) {
            }
            m40146r().onClickedPOIBkgLayer(mapItemM40005a);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m40094c(int i10, Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "setMapFuncInfoMapClass,mapInterface is null");
            return;
        }
        String str = f36292o;
        LogUtil.m37974e(str, "setMapFuncInfoMapClass --> mapClassType = " + i10 + ", bundle = " + bundle);
        boolean mapFuncInfoMapClass = jNIMapInterfaceM40140o.setMapFuncInfoMapClass(i10, bundle);
        StringBuilder sb2 = new StringBuilder("setMapFuncInfoMapClass --> ret = ");
        sb2.append(mapFuncInfoMapClass);
        LogUtil.m37974e(str, sb2.toString());
    }

    /* JADX INFO: renamed from: d */
    public boolean m40104d(MotionEvent motionEvent) {
        if (m40003L() || !f36297t || System.currentTimeMillis() - f36293p < 300) {
            return true;
        }
        float fAbs = Math.abs(motionEvent.getX() - f36294q);
        float fAbs2 = Math.abs(motionEvent.getY() - f36295r);
        double density = ScreenUtil.getInstance().getDensity();
        if (density > 1.5d) {
            density *= 1.5d;
        }
        float f10 = (float) density;
        if (f36296s && fAbs / f10 <= 3.0f && fAbs2 / f10 <= 3.0f) {
            return true;
        }
        f36296s = false;
        int x10 = (int) motionEvent.getX();
        m40029a(3, 0, (Math.max((int) motionEvent.getY(), 0) << 16) | Math.max(x10, 0));
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean m40109e(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        int iMax = Math.max(x10, 0);
        int iMax2 = Math.max(y10, 0);
        if (f36297t) {
            m40029a(5, 0, (iMax2 << 16) | iMax);
        }
        LogUtil.m37974e("Map", "_MAP_handleTouchUp: bFling " + this.f36308k);
        InterfaceC7560w interfaceC7560w = this.f36303f.f36339b;
        if (interfaceC7560w == null) {
            return true;
        }
        interfaceC7560w.onMapAnimationFinish();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m40114f(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setICarScreenMode --> mapInterface is null");
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setICarScreenMode to " + i10);
        }
        return jNIMapInterfaceM40140o.setICarScreenMode(i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40117g(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e(f36292o, "mapInterface is null");
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "mapInterface setLimitFrame" + i10);
        }
        return jNIMapInterfaceM40140o.setLimitFrame(i10);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    public C7504b getMapStatus() {
        return m40120h(true);
    }

    /* JADX INFO: renamed from: h */
    public C7504b m40120h(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        Bundle bundle2 = jNIMapInterfaceM40140o.getMapStatus(bundle, z10) ? bundle : null;
        String str = f36292o;
        StringBuilder sb2 = new StringBuilder("getMapStatus() --> bundle = ");
        sb2.append(bundle2 == null ? "null" : bundle2.toString());
        LogUtil.m37974e(str, sb2.toString());
        C7504b c7504b = new C7504b();
        if (bundle2 != null) {
            c7504b.f36056a = (float) bundle2.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
            c7504b.f36057b = (float) bundle2.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
            c7504b.f36058c = (int) bundle2.getDouble("overlooking");
            c7504b.f36059d = (int) bundle2.getDouble("centerptx");
            c7504b.f36060e = (int) bundle2.getDouble("centerpty");
            c7504b.f36062g.f36080a = bundle2.getInt("left");
            c7504b.f36062g.f36081b = bundle2.getInt("right");
            c7504b.f36062g.f36082c = bundle2.getInt("top");
            c7504b.f36062g.f36083d = bundle2.getInt("bottom");
            c7504b.f36063h.f36072a = bundle2.getLong("gleft");
            c7504b.f36063h.f36073b = bundle2.getLong("gright");
            c7504b.f36063h.f36074c = bundle2.getLong("gtop");
            c7504b.f36063h.f36075d = bundle2.getLong("gbottom");
            c7504b.f36063h.f36076e.m39796a(bundle2.getInt("lbx"));
            c7504b.f36063h.f36076e.m39800b(bundle2.getInt("lby"));
            c7504b.f36063h.f36077f.m39796a(bundle2.getInt("ltx"));
            c7504b.f36063h.f36077f.m39800b(bundle2.getInt("lty"));
            c7504b.f36063h.f36078g.m39796a(bundle2.getInt("rtx"));
            c7504b.f36063h.f36078g.m39800b(bundle2.getInt("rty"));
            c7504b.f36063h.f36079h.m39796a(bundle2.getInt("rbx"));
            c7504b.f36063h.f36079h.m39800b(bundle2.getInt("rby"));
            c7504b.f36064i = (long) bundle2.getFloat("xoffset");
            c7504b.f36065j = (long) bundle2.getFloat("yoffset");
            c7504b.f36070o = bundle2.getFloat("screen_xoffset");
            c7504b.f36071p = bundle2.getFloat("screen_yoffset");
            c7504b.f36066k = bundle2.getInt("bfpp") == 1;
        }
        C7504b.a aVar = c7504b.f36063h;
        if (aVar.f36072a <= -20037508) {
            aVar.f36072a = -20037508L;
        }
        if (aVar.f36073b >= 20037508) {
            aVar.f36073b = 20037508L;
        }
        if (aVar.f36074c >= 20037508) {
            aVar.f36074c = 20037508L;
        }
        if (aVar.f36075d <= -20037508) {
            aVar.f36075d = -20037508L;
        }
        return c7504b;
    }

    /* JADX INFO: renamed from: i */
    public PointF m40123i() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o != null) {
            return jNIMapInterfaceM40140o.getCurCarLogoOffsetXY();
        }
        EnumC7268i.MAP.m38116c(f36292o, "getCarLogoOffsetXY --> mapInterface is null");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m40127j(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setScreenState --> mapInterface is null");
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setScreenState to " + i10);
        }
        return jNIMapInterfaceM40140o.setScreenState(i10);
    }

    /* JADX INFO: renamed from: k */
    public float m40129k() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return -1.0f;
        }
        return jNIMapInterfaceM40140o.getCruiseDefaultOverLooking();
    }

    /* JADX INFO: renamed from: l */
    public boolean m40133l(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setTLCruiseMode --> mapInterface is null");
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setTLCruiseMode to " + i10);
        }
        return jNIMapInterfaceM40140o.setTLCruiseMode(i10);
    }

    /* JADX INFO: renamed from: m */
    public float m40135m() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return 18.0f;
        }
        return jNIMapInterfaceM40140o.getZoomLevel();
    }

    /* JADX INFO: renamed from: o */
    public void m40141o(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setEndNodeIconVisible --> mapInterface is null");
        } else {
            jNIMapInterfaceM40140o.setEndNodeIconVisible(z10);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public void m40143p(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setEndNodeNameVisible --> mapInterface is null");
        } else {
            jNIMapInterfaceM40140o.setEndNodeNameVisible(z10);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m40145q(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "mapInterface is null");
            return;
        }
        LogUtil.m37974e(f36292o, "setMapBClicked --> bClicked = " + z10);
        jNIMapInterfaceM40140o.setMapClickInfo(z10);
    }

    /* JADX INFO: renamed from: r */
    public boolean m40147r(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setMapForceSwitchStrategy(z10);
    }

    /* JADX INFO: renamed from: s */
    public void m40149s(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "mapInterface is null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "SetMapPoiScene(), isShow = " + z10);
        }
        jNIMapInterfaceM40140o.setMapPoiScene(z10);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    public void setDpiScale(float f10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        if (C4820j.m21710e()) {
            jNIMapInterfaceM40140o.setDpiScale(C3584a.m15515h().m15524b().getController().getBaseMap().GetId(), f10);
            return;
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            jNIMapInterfaceM40140o.setDpiScale(interfaceC4704lM21161k.mo19957N(), f10);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m40151t(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "setNightMode = " + z10);
        }
        return jNIMapInterfaceM40140o.setNightMode(z10);
    }

    /* JADX INFO: renamed from: u */
    public void m40153u(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setOpenOneMapMode --> mapInterface is null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setOpenOneMapMode to " + z10);
        }
        jNIMapInterfaceM40140o.setOpenOneMapMode(z10);
    }

    /* JADX INFO: renamed from: v */
    public boolean m40155v(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        boolean preFinishStatus = jNIMapInterfaceM40140o.setPreFinishStatus(z10);
        LogUtil.m37974e(f36292o, "setPreFinishStatus: preFinish --> " + z10 + ",result --> " + preFinishStatus);
        return preFinishStatus;
    }

    /* JADX INFO: renamed from: w */
    public boolean m40157w(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        LogUtil.m37974e(f36292o, "setPreRoutePlanStatus: bPreRoutePlanStatus --> " + z10);
        return jNIMapInterfaceM40140o.setPreRoutePlanStatus(z10);
    }

    /* JADX INFO: renamed from: x */
    public int m40158x() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return -1;
        }
        return jNIMapInterfaceM40140o.glDrawMinimap();
    }

    /* JADX INFO: renamed from: y */
    public boolean m40161y(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setRedLineRender(z10);
    }

    /* JADX INFO: renamed from: z */
    public boolean m40163z(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        boolean routeSearchStatus = jNIMapInterfaceM40140o.setRouteSearchStatus(z10);
        LogUtil.m37974e(f36292o, "setRouteSearchStatus: isHasNearbySearchResult --> " + z10 + ",result --> " + routeSearchStatus);
        return routeSearchStatus;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC7560w m40146r() {
        return this.f36309l;
    }

    /* JADX INFO: renamed from: x */
    public boolean m40159x(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setQuitMossPartZoom(z10);
    }

    /* JADX INFO: renamed from: y */
    public void m40160y() {
        InterfaceC7560w interfaceC7560w = this.f36303f.f36339b;
        if (interfaceC7560w != null) {
            interfaceC7560w.onDoubleFingerZoom();
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m40131k(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setSlightScreenStatus(i10);
    }

    /* JADX INFO: renamed from: m */
    public boolean m40137m(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.updateLayer(i10);
    }

    /* JADX INFO: renamed from: k */
    public void m40130k(boolean z10) {
        this.f36301d = z10;
    }

    /* JADX INFO: renamed from: m */
    public void m40136m(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.setAutoLevelEnable(z10);
    }

    /* JADX INFO: renamed from: o */
    public JNIMapInterface m40140o() {
        return DefaultJniNavControl.sInstance.getMapInterface();
    }

    /* JADX INFO: renamed from: p */
    public Rect m40142p() {
        return this.f36305h;
    }

    /* JADX INFO: renamed from: i */
    public boolean m40124i(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setRouteDetailIndex(i10);
    }

    /* JADX INFO: renamed from: i */
    public boolean m40125i(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.preNextRouteDetail(z10);
    }

    /* JADX INFO: renamed from: w */
    public double m40156w() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return 1.0d;
        }
        return Math.pow(2.0d, 18.0f - jNIMapInterfaceM40140o.getZoomLevel());
    }

    /* JADX INFO: renamed from: t */
    public int m40150t() {
        return this.f36300c;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC7557v m40144q() {
        return this.f36303f;
    }

    /* JADX INFO: renamed from: B */
    public void m40017B() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o != null) {
            jNIMapInterfaceM40140o.onResume();
        }
    }

    /* JADX INFO: renamed from: v */
    public int m40154v() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return 18;
        }
        return Math.round(jNIMapInterfaceM40140o.getZoomLevel());
    }

    /* JADX INFO: renamed from: z */
    public void m40162z() {
        if (m40146r() == null) {
            return;
        }
        m40146r().onMapAnimationFinish();
    }

    /* JADX INFO: renamed from: A */
    public void m40015A() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o != null) {
            jNIMapInterfaceM40140o.onPause();
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m40116g() {
        return this.f36301d;
    }

    /* JADX INFO: renamed from: s */
    public float m40148s() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return -1.0f;
        }
        return jNIMapInterfaceM40140o.getOverLooking();
    }

    /* JADX INFO: renamed from: u */
    public int m40152u() {
        return this.f36299b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m40118g(Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setScreenShow(bundle);
    }

    /* JADX INFO: renamed from: f */
    public void m40113f(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "mapInterface is null");
        } else {
            LogUtil.m37974e(f36292o, "SetStrategyVisible");
            jNIMapInterfaceM40140o.setStrategyVisible(z10);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m40128j(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.resetRouteDetailIndex(z10);
    }

    /* JADX INFO: renamed from: l */
    public boolean m40134l(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        LogUtil.m37974e(f36292o, "setAnimationGlobalSwitch: " + z10);
        return jNIMapInterfaceM40140o.setAnimationGlobalSwitch(z10);
    }

    /* JADX INFO: renamed from: g */
    public void m40115g(boolean z10) {
    }

    /* JADX INFO: renamed from: j */
    public float m40126j() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return -1.0f;
        }
        return jNIMapInterfaceM40140o.getCruiseDefaultLevel();
    }

    /* JADX INFO: renamed from: l */
    public float m40132l() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return 18.0f;
        }
        return jNIMapInterfaceM40140o.getZoomLevel();
    }

    /* JADX INFO: renamed from: f */
    public void m40111f() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "exitCarPlayMode mapInterface is null");
            }
        } else {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "exitCarPlayMode");
            }
            jNIMapInterfaceM40140o.exitCarPlayMode();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m40013f(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        f36294q = x10;
        f36295r = y10;
        m40029a(4, 0, (y10 << 16) | x10);
        f36296s = true;
    }

    /* JADX INFO: renamed from: e */
    public void m40107e(int i10, int i11) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.setHighLightRoute(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public void m40095c(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "initBaseMap(), b=" + bundle + ", hashCode()=" + hashCode());
        }
        this.f36299b = bundle.getInt("right");
        this.f36300c = bundle.getInt("bottom");
    }

    public ViewOnKeyListenerC7547l(Context context) {
        this.f36298a = c.DEFAULT;
        this.f36301d = true;
        this.f36302e = true;
        this.f36303f = null;
        this.f36304g = -1;
        a aVar = new a(Looper.getMainLooper());
        this.f36306i = aVar;
        this.f36307j = new C7535b(this);
        this.f36308k = false;
        this.f36309l = null;
        this.f36310m = new Bundle();
        this.f36311n = new Object();
        C7439b.m39156a(aVar);
    }

    /* JADX INFO: renamed from: e */
    public void m40105e() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        LogUtil.m37974e(f36292o, "destroyMiniMapControl(BaiduGLSurfaceView): --> ");
        jNIMapInterfaceM40140o.destroyMiniMapControl();
    }

    /* JADX INFO: renamed from: f */
    public void m40112f(Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.setPageStateToMap(bundle);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40097c(MotionEvent motionEvent) {
        this.f36307j.m39962a(motionEvent);
        if (motionEvent.getPointerCount() == 2) {
            f36297t = false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            m40013f(motionEvent);
        } else if (action == 1) {
            f36297t = true;
            m40109e(motionEvent);
        } else {
            if (action != 2) {
                return false;
            }
            m40104d(motionEvent);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m40110e(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e(f36292o, "SetCarLogoVisible,mapInterface is null");
            return false;
        }
        boolean carLogoVisible = jNIMapInterfaceM40140o.setCarLogoVisible(z10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "SetCarLogoVisible,show:" + z10 + ",ret:" + carLogoVisible);
        }
        return carLogoVisible;
    }

    /* JADX INFO: renamed from: e */
    public boolean m40108e(Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "mapInterface is null");
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setHDDataToMap(): " + bundle);
        }
        return jNIMapInterfaceM40140o.setHdDataToMap(bundle);
    }

    /* JADX INFO: renamed from: c */
    private void m40011c(String str, MapItem mapItem) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "handlerClickUgc: " + str + ", item:" + mapItem);
        }
        int iOptInt = 2;
        try {
            iOptInt = new JSONObject(str).optInt("ictype", 2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (iOptInt == 7) {
            m40007a(str, mapItem);
        } else {
            m40010b(str, mapItem, -1);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m40106e(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setACEParkViewVisible --> mapInterface is null");
        } else {
            jNIMapInterfaceM40140o.setACEParkViewMode(i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public c m40138n() {
        return this.f36298a;
    }

    /* JADX INFO: renamed from: n */
    public void m40139n(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.setDynamicEffects(z10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40096c(int i10, boolean z10) {
        LogUtil.m37974e(f36292o, "showLayer: layerType --> " + i10 + ", show: " + z10);
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null || !jNIMapInterfaceM40140o.showLayer(i10, z10)) {
            return false;
        }
        if (i10 != 13 || this.f36304g == -1 || z10) {
            return true;
        }
        this.f36304g = -1;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m40089c(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        LogUtil.m37974e(f36292o, "dynamicWindowShutDown: type --> " + i10);
        jNIMapInterfaceM40140o.dynamicWindowShutDown(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m40088c() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        LogUtil.m37974e(f36292o, "awakeDrawWaitEvent -->");
        jNIMapInterfaceM40140o.awakeDrawWaitEvent();
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    /* JADX INFO: renamed from: c */
    public void mo39996c(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "mapInterface is null");
        } else {
            LogUtil.m37974e(f36292o, "setCompassVisible");
            jNIMapInterfaceM40140o.setCompassVisible(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m40090c(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "resizeSecreen(), width=" + i10 + ", height=" + i11);
        }
        this.f36299b = i10;
        this.f36300c = i11;
    }

    /* JADX INFO: renamed from: c */
    public void m40091c(int i10, int i11, int i12) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "initMiniRenderEngine mapInterface is null");
                return;
            }
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "initMiniRenderEngine type:" + i10 + "width = " + i11 + " height = " + i12);
        }
        jNIMapInterfaceM40140o.initMiniRenderEngine(i10, i11, i12);
    }

    /* JADX INFO: renamed from: c */
    public void m40092c(int i10, int i11, long[] jArr, int[] iArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.showMGDataset(i10, i11, jArr, iArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m40093c(int i10, int i11, String[] strArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.showMGDatasetBySid(i10, i11, strArr);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m40012d(String str, MapItem mapItem) {
        try {
            String strOptString = new JSONObject(str).optString("eta");
            Bundle bundle = new Bundle();
            mapItem.mBundleParams = bundle;
            bundle.putString("eta", strOptString);
            m40146r().onClickDestNodeBubble(mapItem);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public float m40087c(long j10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        return jNIMapInterfaceM40140o == null ? LlmConfig.TEMPERATURE_MIN : jNIMapInterfaceM40140o.getDpiScale(j10);
    }

    /* JADX INFO: renamed from: d */
    public void m40101d(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o != null) {
            LogUtil.m37974e("MinimapTexture", "MapController ReleaseMinimap");
            jNIMapInterfaceM40140o.resetGLHandleWhenCreateOrDestroyContext(z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public GeoPoint m40098d(int i10, int i11) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return null;
        }
        String strScrPtToGeoPoint = jNIMapInterfaceM40140o.scrPtToGeoPoint(i10, i11);
        GeoPoint geoPoint = new GeoPoint(0, 0);
        if (strScrPtToGeoPoint != null) {
            try {
                JSONObject jSONObject = new JSONObject(strScrPtToGeoPoint);
                geoPoint.setLongitudeE6(jSONObject.getInt("geox"));
                geoPoint.setLatitudeE6(jSONObject.getInt("geoy"));
                return geoPoint;
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m40099d() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        LogUtil.m37974e(f36292o, "createMiniMapControl(BaiduGLSurfaceView): --> ");
        jNIMapInterfaceM40140o.createMiniMapControl();
    }

    /* JADX INFO: renamed from: d */
    public void m40100d(int i10, Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "setMapFuncInfoMapClass,mapInterface is null");
            return;
        }
        String str = f36292o;
        LogUtil.m37974e(str, "setMapFuncInfoMapStrategy --> mapStrategyType = " + i10 + ", bundle = " + bundle);
        boolean mapFuncInfoMapStrategy = jNIMapInterfaceM40140o.setMapFuncInfoMapStrategy(i10, bundle);
        StringBuilder sb2 = new StringBuilder("setMapFuncInfoMapStrategy --> ret = ");
        sb2.append(mapFuncInfoMapStrategy);
        LogUtil.m37974e(str, sb2.toString());
    }

    /* JADX INFO: renamed from: d */
    public boolean m40102d(int i10) {
        m40140o();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m40103d(Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "mapInterface is null");
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setBarrageInfo: " + bundle);
        }
        return jNIMapInterfaceM40140o.setBarrageInfo(bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m40081b(MotionEvent motionEvent) {
        float longitudeE6;
        float latitudeE6;
        if (this.f36302e) {
            GeoPoint geoPointM40098d = m40098d((int) motionEvent.getX(), (int) motionEvent.getY());
            if (geoPointM40098d != null) {
                longitudeE6 = geoPointM40098d.getLongitudeE6();
                latitudeE6 = geoPointM40098d.getLatitudeE6();
            } else {
                longitudeE6 = LlmConfig.TEMPERATURE_MIN;
                latitudeE6 = 0.0f;
            }
            float x10 = motionEvent.getX() - (m40152u() / 2);
            float y10 = (motionEvent.getY() - (m40150t() / 2)) * (-1.0f);
            C4591b.m20535f().m20541a(Math.min(m40154v() + 1, 20));
            m40030a(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.f36300c / 2) << 16) | (this.f36299b / 2), 0, 0, longitudeE6, latitudeE6, x10, y10);
            f36293p = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: b */
    public GeoPoint m40072b(int i10, int i11) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return null;
        }
        int[] iArr = {0};
        int[] iArr2 = {0};
        if (jNIMapInterfaceM40140o.getGeoPosByScreenPos(i10, i11, iArr, iArr2)) {
            return new GeoPoint(iArr[0], iArr2[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40084b(int i10, int i11, boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.focusItem(i10, i11, z10);
    }

    /* JADX INFO: renamed from: b */
    public void m40080b(Rect rect) {
        int i10;
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setMapShowScreenRect --> rect = " + rect);
        }
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (rect == null || jNIMapInterfaceM40140o == null) {
            return;
        }
        int i12 = rect.right;
        int i13 = rect.left;
        if (i12 >= i13 && (i10 = rect.bottom) >= (i11 = rect.top)) {
            this.f36305h = rect;
            jNIMapInterfaceM40140o.setMapShowScreenRect(i13, i11, i12, i10);
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setMapShowScreenRect --> rect error");
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m40085b(Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.getScreenShotImage(bundle);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40083b() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.allViewSerialAnimation();
    }

    /* JADX INFO: renamed from: b */
    public void m40073b(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.dynamicWindowDraw(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m40074b(int i10, int i11, int i12) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        LogUtil.m37974e(f36292o, "dynamicWindowChange: type --> " + i10 + ", width: " + i11 + ", height: " + i12);
        jNIMapInterfaceM40140o.dynamicWindowChange(i10, i11, i12);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    /* JADX INFO: renamed from: b */
    public void mo39995b(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "mapInterface is null");
            return;
        }
        LogUtil.m37974e(f36292o, "SetMap2DLook:" + z10);
        jNIMapInterfaceM40140o.setMap2DLook(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m40077b(int i10, Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "mapInterface is null");
            return;
        }
        LogUtil.m37974e(f36292o, "setMapFuncInfo --> mapElementType = " + i10 + ", mapElementAttr = " + bundle);
        jNIMapInterfaceM40140o.setMapFuncInfo(i10, bundle);
    }

    /* JADX INFO: renamed from: b */
    private void m40009b(String str, MapItem mapItem) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "handlerClickTrafficLight: " + str);
        }
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = new JSONObject(str);
            bundle.putInt(C11807bt.f67028aL, jSONObject.optInt(C11807bt.f67028aL, 0));
            bundle.putInt("wc", jSONObject.optInt("wc", -1));
            bundle.putInt("wt", jSONObject.optInt("wt", -1));
            bundle.putInt("wdis", jSONObject.optInt("wdis", -1));
            bundle.putInt("pdis", jSONObject.optInt("pdis", -1));
            bundle.putString("id", jSONObject.optString("id", null));
            bundle.putInt("iid", jSONObject.optInt("iid", -1));
            bundle.putInt(MapParams.PanoramaKeys.EVENT_TYPE, 4101);
            bundle.putInt("source", 11);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        mapItem.mBundleParams = bundle;
        m40146r().onClickedTrafficLightItem(mapItem);
    }

    /* JADX INFO: renamed from: b */
    public void m40082b(int[] iArr, boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "setMapFuncTruckUgcInfo mapInterface is null");
                return;
            }
            return;
        }
        if (LogUtil.LOGGABLE) {
            String str = f36292o;
            StringBuilder sb2 = new StringBuilder("mapInterface setMapFuncTruckUgcInfo isShow:");
            sb2.append(z10);
            sb2.append(iArr == null ? "ugcTypeArray == null" : Arrays.toString(iArr));
            LogUtil.m37974e(str, sb2.toString());
        }
        jNIMapInterfaceM40140o.setMapFuncTruckUgcInfo(iArr, z10);
    }

    /* JADX INFO: renamed from: b */
    public void m40079b(long j10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "enterCarPlayMode mapInterface is null");
            }
        } else {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "enterCarPlayMode --> baseMapAddr = " + j10);
            }
            jNIMapInterfaceM40140o.enterCarPlayMode(j10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40075b(int i10, int i11, long[] jArr, int[] iArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.reduceMGDataset(i10, i11, jArr, iArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40076b(int i10, int i11, String[] strArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.reduceMGDatasetBySid(i10, i11, strArr);
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m40122h(Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.zoomToBound(bundle);
    }

    /* JADX INFO: renamed from: h */
    public boolean m40121h(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e(f36292o, "setNaviMapMode,mapInterface is null");
            return false;
        }
        String str = f36292o;
        LogUtil.m37974e(str, "setNaviMapMode: mapMode --> " + i10);
        boolean naviMapMode = jNIMapInterfaceM40140o.setNaviMapMode(i10);
        LogUtil.m37974e(str, "setNaviMapMode: mapMode end--> ");
        return naviMapMode;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40086b(boolean z10, int i10, int i11, int i12) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setMapFuncInfoPartRouteZoom: " + z10 + ", " + i10 + ", " + i11 + ", " + i12);
        }
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setMapFuncInfoPartRouteZoom(z10, i10, i11, i12);
    }

    /* JADX INFO: renamed from: b */
    public void m40078b(int i10, boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setLabelBreathing isBreathing = " + z10);
        }
        jNIMapInterfaceM40140o.setLabelBreathing(i10, z10);
    }

    /* JADX INFO: renamed from: h */
    public Rect m40119h() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return null;
        }
        return jNIMapInterfaceM40140o.getCurCarLogoOffsetRegion();
    }

    /* JADX INFO: renamed from: a */
    private MapItem m40005a(String str) {
        double d10;
        double d11;
        String str2 = f36292o;
        LogUtil.m37974e(str2, "convert2MapItem: jsonStr --> " + str);
        if (str == null) {
            return null;
        }
        MapItem mapItem = new MapItem();
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                if (jSONObject.has("dataset")) {
                    return m40006a(jSONObject);
                }
                if (!(jSONObject.has(MapItem.KEY_IS_MAP_ITEM) ? jSONObject.getBoolean(MapItem.KEY_IS_MAP_ITEM) : false)) {
                    return null;
                }
                if (jSONObject.has("in")) {
                    mapItem.mItemID = jSONObject.getInt("in");
                }
                if (jSONObject.has(MapItem.KEY_ITEM_SID)) {
                    mapItem.mItemSID = jSONObject.getString(MapItem.KEY_ITEM_SID);
                }
                if (jSONObject.has("ty")) {
                    mapItem.mItemType = jSONObject.getInt("ty");
                }
                if (jSONObject.has("ud")) {
                    mapItem.mUid = jSONObject.getString("ud");
                }
                if (jSONObject.has("tx")) {
                    mapItem.mTitle = jSONObject.getString("tx");
                }
                if (jSONObject.has(MapItem.KEY_BZID)) {
                    mapItem.mBzid = jSONObject.getInt(MapItem.KEY_BZID);
                }
                if (jSONObject.has(MapItem.KEY_CLICK_TAG)) {
                    mapItem.mClickTag = jSONObject.getInt(MapItem.KEY_CLICK_TAG);
                }
                if (jSONObject.has(MapItem.KEY_LONGITUDE) && jSONObject.has(MapItem.KEY_LATITUDE)) {
                    d10 = jSONObject.getDouble(MapItem.KEY_LONGITUDE);
                    d11 = jSONObject.getDouble(MapItem.KEY_LATITUDE);
                } else {
                    d10 = Double.MIN_VALUE;
                    d11 = Double.MIN_VALUE;
                }
                if (d11 != Double.MIN_VALUE && d10 != Double.MIN_VALUE) {
                    mapItem.mLatitudeMc = d11;
                    mapItem.mLongitudeMc = d10;
                    Bundle bundleM38261b = C7286r.m38261b((int) d10, (int) d11);
                    mapItem.mLatitude = bundleM38261b.getInt("LLy");
                    mapItem.mLongitude = bundleM38261b.getInt("LLx");
                }
                if (jSONObject.has(MapItem.KEY_CUR_ROUTE_INDEX)) {
                    mapItem.mCurRouteIdx = jSONObject.getInt(MapItem.KEY_CUR_ROUTE_INDEX);
                }
                if (jSONObject.has(MapItem.KEY_CLICK_TYPE)) {
                    mapItem.mClickType = jSONObject.getInt(MapItem.KEY_CLICK_TYPE);
                }
                if (jSONObject.has(MapItem.KEY_IS_EXPAND)) {
                    mapItem.mIsExpand = jSONObject.getBoolean(MapItem.KEY_IS_EXPAND);
                }
                if (jSONObject.has(MapItem.KEY_LABEL_CLICK_TYPE)) {
                    mapItem.mLabelClickType = jSONObject.getInt(MapItem.KEY_LABEL_CLICK_TYPE);
                }
                if (jSONObject.has(MapItem.KEY_JAM_INDEX)) {
                    mapItem.mJamIndex = jSONObject.getInt(MapItem.KEY_JAM_INDEX);
                }
                if (jSONObject.has(MapItem.KEY_CHAT_ID)) {
                    mapItem.chatId = jSONObject.getString(MapItem.KEY_CHAT_ID);
                }
                if (jSONObject.has(MapItem.KEY_CLICK_INFO)) {
                    mapItem.clickInfo = jSONObject.getJSONObject(MapItem.KEY_CLICK_INFO);
                }
                LogUtil.m37974e(str2, "convert2MapItem: mapItem --> " + mapItem);
                return mapItem;
            } catch (JSONException e10) {
                e = e10;
                e.printStackTrace();
                return mapItem;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: a */
    private MapItem m40006a(JSONObject jSONObject) {
        Bundle bundleM21020b;
        MapItem mapItem = new MapItem();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONArray("dataset").getJSONObject(0);
            if (jSONObject2.has("ty")) {
                mapItem.mItemType = jSONObject2.getInt("ty");
            }
            if (jSONObject2.has("ud")) {
                mapItem.mUid = jSONObject2.getString("ud");
            }
            if (jSONObject2.has("tx")) {
                mapItem.mTitle = jSONObject2.getString("tx");
            }
            if (jSONObject2.has("geo") && (bundleM21020b = C4666b.m21020b(jSONObject2.getString("geo"))) != null) {
                mapItem.mLatitudeMc = bundleM21020b.getDouble("y");
                mapItem.mLongitudeMc = bundleM21020b.getDouble("x");
            }
            if (jSONObject2.has("indoorpoi")) {
                mapItem.mIsIndoorpoi = jSONObject2.getBoolean("indoorpoi");
            }
            if (jSONObject2.has("onlineType")) {
                mapItem.mOnlineType = jSONObject2.getInt("onlineType");
            }
            LogUtil.m37974e(f36292o, "convert2MapItem: mapItem --> " + mapItem);
            return mapItem;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return mapItem;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40048a(InterfaceC7560w interfaceC7560w) {
        this.f36309l = interfaceC7560w;
    }

    /* JADX INFO: renamed from: a */
    public void m40044a(MotionEvent motionEvent) {
        if (m40146r() != null) {
            m40146r().onClickedBackground((int) motionEvent.getX(), (int) motionEvent.getY());
        }
    }

    /* JADX INFO: renamed from: a */
    private int m40004a(String str, int i10) {
        int iOptInt;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "getRouteClickType: " + str + ", clickType: " + i10);
        }
        int i11 = i10 == 2 ? 5 : 3;
        if (!TextUtils.isEmpty(str)) {
            int iOptInt2 = 1;
            if (i10 == 1) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    iOptInt = jSONObject.has("routeClickType") ? jSONObject.optInt("routeClickType", 1) : 1;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                if (iOptInt == 2) {
                    return 1;
                }
                return i11;
            }
            if (i10 == 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    if (jSONObject2.has(MapItem.KEY_LABEL_CLICK_TYPE)) {
                        iOptInt2 = jSONObject2.optInt(MapItem.KEY_LABEL_CLICK_TYPE, 1);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (iOptInt2 == 2) {
                    return 2;
                }
                if (iOptInt2 == 3) {
                    return 6;
                }
                if (iOptInt2 == 4) {
                    return 7;
                }
                return i11;
            }
            if (i10 == 2) {
                return 5;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: a */
    private void m40008a(String str, MapItem mapItem, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "handleClickUgcFromMGData: " + str);
        }
        mapItem.mBundleParams = new Bundle();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(MapItem.KEY_EXT));
            if (jSONObject2.has("type")) {
                mapItem.mBundleParams.putInt(MapParams.PanoramaKeys.EVENT_TYPE, jSONObject2.optInt("type"));
            }
            mapItem.mBundleParams.putInt("onroute", jSONObject2.has("onRoute") ? jSONObject2.optInt("onRoute", 0) : 0);
            mapItem.mBundleParams.putInt("click_source", i10);
            if (jSONObject2.has(MapItem.KEY_JAM_INDEX)) {
                mapItem.mBundleParams.putInt(MapItem.KEY_JAM_INDEX, jSONObject2.optInt(MapItem.KEY_JAM_INDEX, -1));
            }
            if (jSONObject2.has("jamVersion")) {
                mapItem.mBundleParams.putInt("jamVersion", jSONObject2.optInt("jamVersion", -1));
            }
            if (jSONObject.has("x") && jSONObject.has("y")) {
                mapItem.mBundleParams.putDouble("x", jSONObject.optDouble("x"));
                mapItem.mBundleParams.putDouble("y", jSONObject.optDouble("y"));
            }
            if (jSONObject2.has("uid")) {
                mapItem.mUid = jSONObject2.optString("uid", null);
            }
            if (jSONObject.has("idl") && jSONObject.has("idh")) {
                long j10 = (jSONObject.getLong("idh") << 32) | jSONObject.getLong("idl");
                mapItem.mEventId = j10;
                mapItem.mBundleParams.putLong("event_id", j10);
            }
            if (jSONObject2.has("routeMD5")) {
                mapItem.mBundleParams.putString("routeMD5", jSONObject2.optString("routeMD5", ""));
            }
            if (jSONObject.has("pass")) {
                mapItem.mBundleParams.putBoolean("pass", jSONObject.optBoolean("pass", false));
            }
            if (jSONObject.has("routeindex")) {
                mapItem.mBundleParams.putInt("ridx", jSONObject.optInt("routeindex", -1));
            }
            mapItem.mBundleParams.putInt(MapItem.KEY_BZID, mapItem.mBzid);
            if (jSONObject2.has("ictype")) {
                mapItem.mBundleParams.putInt("clickType", jSONObject2.optInt("ictype", -1));
            }
            if (jSONObject2.has("nFrom")) {
                mapItem.mBundleParams.putInt("nFrom", jSONObject2.optInt("nFrom", 0));
            }
            if (jSONObject2.has("jumpAction")) {
                mapItem.mBundleParams.putString("jumpAction", jSONObject2.optString("jumpAction"));
            }
            if (jSONObject.has("elemType")) {
                mapItem.mBundleParams.putInt("elemType", jSONObject.optInt("elemType", 0));
            }
            if (!TextUtils.isEmpty(mapItem.chatId)) {
                mapItem.mBundleParams.putString("chatId", mapItem.chatId);
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.m37974e(f36292o, e10.toString());
            }
        }
        m40146r().onClickedRouteUgcItem(mapItem);
    }

    /* JADX INFO: renamed from: a */
    private void m40007a(String str, MapItem mapItem) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "handleClickRoutePanoramaIcon: " + str);
        }
        if (mapItem.mBundleParams == null) {
            mapItem.mBundleParams = new Bundle();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            mapItem.mBundleParams.putDouble("x", jSONObject.optDouble("x", Double.MIN_VALUE));
            mapItem.mBundleParams.putDouble("y", jSONObject.optDouble("y", Double.MIN_VALUE));
            mapItem.mBundleParams.putInt(MapParams.PanoramaKeys.EVENT_TYPE, jSONObject.optInt(MapParams.PanoramaKeys.EVENT_TYPE, 0));
            mapItem.mBundleParams.putString(MapParams.PanoramaKeys.PANO_URL, jSONObject.optString(MapParams.PanoramaKeys.PANO_URL, null));
            mapItem.mBundleParams.putString(MapParams.PanoramaKeys.DESC, jSONObject.optString(MapParams.PanoramaKeys.DESC, null));
            mapItem.mBundleParams.putString(MapParams.PanoramaKeys.ROAD_NAME, jSONObject.optString(MapParams.PanoramaKeys.ROAD_NAME, null));
        } catch (JSONException e10) {
            e10.printStackTrace();
            LogUtil.m37974e(f36292o, "");
        }
        m40146r().onClickedRoutePanItem(mapItem);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m40045a(C7504b c7504b, b bVar) {
        mo39992a(c7504b, bVar, -1, false);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m40046a(C7504b c7504b, b bVar, int i10) {
        mo39992a(c7504b, bVar, -1, false);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    /* JADX INFO: renamed from: a */
    public synchronized void mo39992a(C7504b c7504b, b bVar, int i10, boolean z10) {
        try {
            JNIMapInterface jNIMapInterfaceM40140o = m40140o();
            if (jNIMapInterfaceM40140o == null) {
                return;
            }
            this.f36310m.clear();
            this.f36310m.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, c7504b.f36056a);
            this.f36310m.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, c7504b.f36057b);
            this.f36310m.putDouble("overlooking", c7504b.f36058c);
            this.f36310m.putDouble("floatoverlooking", c7504b.f36069n);
            this.f36310m.putBoolean("useFloatOverLooking", c7504b.f36068m);
            this.f36310m.putDouble("centerptx", c7504b.f36059d);
            this.f36310m.putDouble("centerpty", c7504b.f36060e);
            this.f36310m.putInt("left", c7504b.f36062g.f36080a);
            this.f36310m.putInt("right", c7504b.f36062g.f36081b);
            this.f36310m.putInt("top", c7504b.f36062g.f36082c);
            this.f36310m.putInt("bottom", c7504b.f36062g.f36083d);
            this.f36310m.putInt("lbx", c7504b.f36063h.f36076e.m39801c());
            this.f36310m.putInt("lby", c7504b.f36063h.f36076e.m39802d());
            this.f36310m.putInt("ltx", c7504b.f36063h.f36077f.m39801c());
            this.f36310m.putInt("lty", c7504b.f36063h.f36077f.m39802d());
            this.f36310m.putInt("rtx", c7504b.f36063h.f36078g.m39801c());
            this.f36310m.putInt("rty", c7504b.f36063h.f36078g.m39802d());
            this.f36310m.putInt("rbx", c7504b.f36063h.f36079h.m39801c());
            this.f36310m.putInt("rby", c7504b.f36063h.f36079h.m39802d());
            this.f36310m.putFloat("yoffset", c7504b.f36065j);
            this.f36310m.putFloat("xoffset", c7504b.f36064i);
            this.f36310m.putInt("animation", bVar.m40164a());
            if (i10 < 0) {
                int iM40164a = bVar.m40164a();
                int iM40164a2 = b.eAnimationNone.m40164a();
                Bundle bundle = this.f36310m;
                if (iM40164a == iM40164a2) {
                    bundle.putInt("animatime", 0);
                } else {
                    bundle.putInt("animatime", 1000);
                }
            } else {
                this.f36310m.putInt("animatime", i10);
            }
            this.f36310m.putInt("bfpp", c7504b.f36066k ? 1 : 0);
            this.f36310m.putBoolean("useScreenOffset", z10);
            boolean mapStatus = jNIMapInterfaceM40140o.setMapStatus(this.f36310m);
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("SetMapStatus result:" + mapStatus + ",params=" + this.f36310m);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40054a(int i10, int i11) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setMinimapWinSize(i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m40041a(Rect rect, boolean z10, int i10, int i11, boolean z11) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (rect != null && jNIMapInterfaceM40140o != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("left", rect.left);
            bundle.putLong("top", rect.top);
            bundle.putLong("right", rect.right);
            bundle.putLong("bottom", rect.bottom);
            bundle.putInt("isVertical", z10 ? 1 : 0);
            bundle.putInt("heightPixels", i10);
            bundle.putInt("widthPixels", i11);
            bundle.putInt("needAnimForFullview", z11 ? 1 : 0);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "zoomToFullView->data=" + bundle);
            }
            jNIMapInterfaceM40140o.zoomToFullView(bundle);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "zoomToFullView->rect=" + rect + ", mapInterface=" + jNIMapInterfaceM40140o);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40053a(int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null || !jNIMapInterfaceM40140o.clearLayer(i10)) {
            return false;
        }
        if (i10 != 13) {
            return true;
        }
        this.f36304g = -1;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public C7505c m40031a(GeoPoint geoPoint) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return null;
        }
        int[] iArr = {0};
        int[] iArr2 = {0};
        if (jNIMapInterfaceM40140o.getScreenPosByGeoPos(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6(), iArr, iArr2)) {
            return new C7505c(iArr[0], iArr2[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m40029a(int i10, int i11, int i12) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return 0;
        }
        try {
            return jNIMapInterfaceM40140o.mapProc(i10, i11, i12, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m40030a(int i10, int i11, int i12, int i13, int i14, double d10, double d11, double d12, double d13) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return 0;
        }
        try {
            return jNIMapInterfaceM40140o.mapProc(i10, i11, i12, i13, i14, d10, d11, d12, d13);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40051a(boolean z10, boolean z11) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o != null) {
            jNIMapInterfaceM40140o.showTrafficMap(z10, z11);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40056a(int i10, int i11, int i12, Bitmap bitmap) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.getScreenShot(i10, i11, i12, bitmap);
    }

    /* JADX INFO: renamed from: a */
    public float m40028a(Bundle bundle, float f10, float f11) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return -1.0f;
        }
        return jNIMapInterfaceM40140o.getZoomToBound(bundle, f10, f11);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    /* JADX INFO: renamed from: a */
    public void mo39991a(int i10, int i11, int i12, int i13) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setMapShowScreenRect left:" + i10 + ",top:" + i11 + ",right:" + i12 + ",bottom:" + i13);
        }
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        if (i12 >= i10 && i13 >= i11) {
            if (this.f36305h == null) {
                this.f36305h = new Rect();
            }
            Rect rect = this.f36305h;
            rect.left = i10;
            rect.top = i11;
            rect.right = i12;
            rect.bottom = i13;
            jNIMapInterfaceM40140o.setMapShowScreenRect(i10, i11, i12, i13);
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setMapShowScreenRect --> data error");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40043a(Bundle bundle, boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.zoomToSlightNaviFullView(bundle, z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40055a(int i10, int i11, int i12, long j10, long j11, int i13) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setScreenShotParam(i10, i11, i12, j10, j11, i13);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40065a(String str, String str2) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "set3DCarLogoToMap filePath:" + str + ", configFileName:" + str2);
        }
        return jNIMapInterfaceM40140o.set3DCarLogoToMap(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40059a(int i10, String str, String str2) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        try {
            return jNIMapInterfaceM40140o.setDIYDataToMap(i10, str, str2);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "setDIYDataToMap " + e10.getMessage());
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40057a(int i10, int i11, int i12, byte[] bArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.setCarImageToMap(i10, i11, i12, bArr, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40058a(int i10, Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        boolean zDynamicWindowInit = jNIMapInterfaceM40140o.dynamicWindowInit(i10, bundle);
        String str = f36292o;
        StringBuilder sb2 = new StringBuilder("dynamicWindowInit: type --> ");
        sb2.append(i10);
        sb2.append(", params: ");
        Bundle string = bundle;
        if (bundle != null) {
            string = bundle.toString();
        }
        sb2.append(string);
        sb2.append(", ret: ");
        sb2.append(zDynamicWindowInit);
        LogUtil.m37974e(str, sb2.toString());
        return zDynamicWindowInit;
    }

    /* JADX INFO: renamed from: a */
    public void m40033a(int i10, int i11, int i12, int i13, int i14) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        if (EnumC7268i.MAP.m38120d()) {
            LogUtil.m37974e(f36292o, "setDynamicWindowShowSize: --> iVWidth: " + i10 + ", iVHeight: " + i11 + ", iHWidth: " + i12 + ", iHHeight: " + i13 + ", laneHeight:" + i14);
        }
        jNIMapInterfaceM40140o.setDynamicWindowShowSize(i10, i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40066a(ArrayList<Bundle> arrayList) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        boolean uIViewBound = jNIMapInterfaceM40140o.setUIViewBound(arrayList, 500);
        LogUtil.m37974e(f36292o, "setUIViewBound: array --> " + arrayList.toString() + ",result --> " + uIViewBound);
        return uIViewBound;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40067a(ArrayList<Bundle> arrayList, int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        boolean uIViewBound = jNIMapInterfaceM40140o.setUIViewBound(arrayList, i10);
        LogUtil.m37974e(f36292o, "setUIViewBound: array --> " + arrayList.toString() + ",result --> " + uIViewBound);
        return uIViewBound;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40070a(boolean z10, int i10, int i11, int i12) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e(f36292o, "setMapFuncInfoFastRoute,mapInterface is null");
            return false;
        }
        boolean mapFuncInfoFastRoute = jNIMapInterfaceM40140o.setMapFuncInfoFastRoute(z10, i10, i11, i12);
        if (LogUtil.LOGGABLE) {
            String str = f36292o;
            LogUtil.m37974e(str, "setMapFuncInfoFastRoute bShow = " + z10 + ", iIndex = " + i10 + ", iStartShapeIndex =" + i11 + ", iEndShapeIndex" + i12);
            StringBuilder sb2 = new StringBuilder("setMapFuncInfoFastRoute --> ret = ");
            sb2.append(mapFuncInfoFastRoute);
            LogUtil.m37974e(str, sb2.toString());
        }
        return mapFuncInfoFastRoute;
    }

    /* JADX INFO: renamed from: a */
    public void m40049a(boolean z10, int i10, int i11, String str, String str2) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "setJamMapClickInfo mapInterface is null");
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "setMapBClicked --> bClicked = " + z10 + ", jamIndex = " + i10 + ", jamVer = " + i11 + ", eventId = " + str + ", routeMd5 = " + str2);
        }
        jNIMapInterfaceM40140o.setMapJamClickInfo(z10, i10, i11, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m40050a(boolean z10, String str, int i10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            LogUtil.m37974e(f36292o, "setTrafficLightMapClickInfo mapInterface is null");
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "setTrafficLightMapClickInfo: " + z10 + ", lightId:" + str + ",iid: " + i10);
        }
        jNIMapInterfaceM40140o.setMapTrafficLightClickInfo(z10, str, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40060a(int i10, boolean z10) {
        m40140o();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m40052a(int[] iArr, boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f36292o, "setMapFuncTruckLimitInfo mapInterface is null");
                return;
            }
            return;
        }
        if (LogUtil.LOGGABLE) {
            String str = f36292o;
            StringBuilder sb2 = new StringBuilder("mapInterface setMapFuncTruckLimitInfo isShow:");
            sb2.append(z10);
            sb2.append(iArr == null ? "ugcTypeArray == null" : Arrays.toString(iArr));
            LogUtil.m37974e(str, sb2.toString());
        }
        jNIMapInterfaceM40140o.setMapFuncTruckLimitInfo(iArr, z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40061a(long j10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e(f36292o, "checkMapViewCameraAvailable mapInterface is null");
            return false;
        }
        boolean zCheckMapViewCameraAvailable = jNIMapInterfaceM40140o.checkMapViewCameraAvailable(j10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36292o, "checkMapViewCameraAvailable --> baseMapAddr = " + j10 + ", isMapViewCameraAvailable = " + zCheckMapViewCameraAvailable);
        }
        return zCheckMapViewCameraAvailable;
    }

    /* JADX INFO: renamed from: a */
    public void m40039a(int i10, ArrayList<Bundle> arrayList) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.setMGDataset(i10, arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40036a(int i10, int i11, long[] jArr, int[] iArr, int i12, int i13) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.zoomMGDataset(i10, i11, jArr, iArr, i12, i13);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40035a(int i10, int i11, long[] jArr, int[] iArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.focusMGDataset(i10, i11, jArr, iArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40034a(int i10, int i11, long[] jArr) {
        m40035a(i10, i11, jArr, (int[]) null);
    }

    /* JADX INFO: renamed from: a */
    public void m40038a(int i10, int i11, String[] strArr, int[] iArr, int i12, int i13) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.zoomMGDatasetBySid(i10, i11, strArr, iArr, i12, i13);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40037a(int i10, int i11, String[] strArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        synchronized (this.f36311n) {
            jNIMapInterfaceM40140o.focusMGDatasetBySid(i10, i11, strArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40032a(float f10, long j10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.setDpiScale(j10, f10);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    /* JADX INFO: renamed from: a */
    public float mo39990a() {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (C4820j.m21710e()) {
            return jNIMapInterfaceM40140o.getDpiScale(C3584a.m15515h().m15517a().getBaseMap().GetId());
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        return interfaceC4704lM21161k != null ? jNIMapInterfaceM40140o.getDpiScale(interfaceC4704lM21161k.mo19957N()) : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    /* JADX INFO: renamed from: a */
    public void mo39993a(boolean z10) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.notifyOrientation(z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40068a(List<Bundle> list) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return false;
        }
        return jNIMapInterfaceM40140o.set3DCarToMap(list);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40069a(List<Bitmap> list, int[] iArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null || list == null || iArr == null) {
            return false;
        }
        int size = list.size();
        int i10 = size / 16;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            Bitmap bitmap = list.get((i11 + i10) % size);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int byteCount = (bitmap.getByteCount() * 8) / (width * height);
            byte[] bArrM37817a = C7082d.m37817a(bitmap);
            Bundle bundle = new Bundle();
            bundle.putInt("imageWidth", width);
            bundle.putInt("imageHeight", height);
            bundle.putInt("imageLen", bitmap.getByteCount());
            bundle.putInt("bits", byteCount);
            bundle.putByteArray("imageBytes", bArrM37817a);
            arrayList.add(bundle);
        }
        return jNIMapInterfaceM40140o.setDIYImageToMap(arrayList, iArr);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40071a(int[] iArr) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "mapInterface is null");
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setDynamicLayerShowKeys --> keys = " + Arrays.toString(iArr));
        }
        return jNIMapInterfaceM40140o.setDynamicLayerShowKeys(iArr);
    }

    /* JADX INFO: renamed from: a */
    public void m40040a(long j10, String str, String str2) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            EnumC7268i.MAP.m38116c(f36292o, "setRealGraphInf --> mapInterface is null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("imageUrl", str);
        bundle.putString(TextBundle.TEXT_ENTRY, str2);
        bundle.putLong("eventId", j10);
        jNIMapInterfaceM40140o.setRealGraphInfo(bundle);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40062a(PointF pointF, Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setCarLogoOffset: " + pointF + SystemInfoUtil.COMMA + rect);
        }
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            enumC7268i.m38116c(f36292o, "setCarLogoOffset --> mapInterface is null");
            return false;
        }
        return jNIMapInterfaceM40140o.setCarLogoOffset(pointF, rect);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40063a(Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setCarLogoOffset：" + rect);
        }
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            enumC7268i.m38116c(f36292o, "setCarLogoOffsetRegion --> mapInterface is null");
            return false;
        }
        return jNIMapInterfaceM40140o.setCarLogoOffsetRegion(rect);
    }

    @Override // com.baidu.nplatform.comapi.map.InterfaceC7543h
    /* JADX INFO: renamed from: a */
    public boolean mo39994a(int i10, int i11, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f36292o, "setCarLogoOffsetXY: " + i10 + SystemInfoUtil.COMMA + i11 + SystemInfoUtil.COMMA + z10);
        }
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            enumC7268i.m38116c(f36292o, "setCarLogoOffsetXY --> mapInterface is null");
            return false;
        }
        return jNIMapInterfaceM40140o.setCarLogoOffsetXY(new PointF(i10, i11), z10);
    }

    /* JADX INFO: renamed from: a */
    public void m40042a(Bundle bundle) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.getCameraAndLightData(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m40047a(d dVar) {
        JNIMapInterface jNIMapInterfaceM40140o = m40140o();
        if (jNIMapInterfaceM40140o == null) {
            return;
        }
        jNIMapInterfaceM40140o.setMapIndicatorMonitorMode(dVar.f36336a);
    }
}
