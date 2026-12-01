package com.baidu.navisdk.util.logic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import com.baidu.location.LocationConst;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.debug.commonui.C4656b;
import com.baidu.navisdk.debug.commonui.C4657c;
import com.baidu.navisdk.debug.commonui.InterfaceC4655a;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7290t;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.location.CoordinateUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k */
/* JADX INFO: loaded from: classes3.dex */
public class C7369k extends AbstractC7364f {

    /* JADX INFO: renamed from: K */
    private static C7369k f35140K;

    /* JADX INFO: renamed from: F */
    private Object f35146F;

    /* JADX INFO: renamed from: I */
    private final LocationListener f35149I;

    /* JADX INFO: renamed from: J */
    private final Runnable f35150J;

    /* JADX INFO: renamed from: g */
    private GpsStatus f35151g;

    /* JADX INFO: renamed from: h */
    private LocationManager f35152h = null;

    /* JADX INFO: renamed from: i */
    private int f35153i = 0;

    /* JADX INFO: renamed from: j */
    private int f35154j = 0;

    /* JADX INFO: renamed from: k */
    private volatile boolean f35155k = false;

    /* JADX INFO: renamed from: l */
    private volatile boolean f35156l = false;

    /* JADX INFO: renamed from: m */
    private boolean f35157m = true;

    /* JADX INFO: renamed from: n */
    private boolean f35158n = false;

    /* JADX INFO: renamed from: o */
    private long f35159o = 0;

    /* JADX INFO: renamed from: p */
    private int f35160p = 0;

    /* JADX INFO: renamed from: q */
    private boolean f35161q = false;

    /* JADX INFO: renamed from: r */
    private final List<Long> f35162r = new ArrayList(3);

    /* JADX INFO: renamed from: s */
    public boolean f35163s = false;

    /* JADX INFO: renamed from: t */
    private int f35164t = 0;

    /* JADX INFO: renamed from: u */
    private int f35165u = 0;

    /* JADX INFO: renamed from: v */
    private long f35166v = 0;

    /* JADX INFO: renamed from: w */
    private long f35167w = 0;

    /* JADX INFO: renamed from: x */
    private int f35168x = 2;

    /* JADX INFO: renamed from: y */
    private int f35169y = 0;

    /* JADX INFO: renamed from: z */
    private int f35170z = 0;

    /* JADX INFO: renamed from: A */
    private int f35141A = 0;

    /* JADX INFO: renamed from: B */
    private volatile boolean f35142B = false;

    /* JADX INFO: renamed from: C */
    public boolean f35143C = true;

    /* JADX INFO: renamed from: D */
    private final C4750d<Boolean> f35144D = new C4750d<>(Boolean.FALSE);

    /* JADX INFO: renamed from: E */
    private C7371m f35145E = null;

    /* JADX INFO: renamed from: G */
    private boolean f35147G = true;

    /* JADX INFO: renamed from: H */
    private final GpsStatus.Listener f35148H = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k$a */
    public class a implements GpsStatus.Listener {
        public a() {
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onGpsStatusChanged event= " + i10);
            }
            C7369k.this.f35168x = i10;
            if (C7369k.this.f35168x == 4) {
                C7369k.this.f35167w = SystemClock.elapsedRealtime();
            }
            if (i10 == 1) {
                C7411b.m39083r().m39087a("3.w.3", "1", null, null);
            } else if (i10 == 2) {
                C7411b.m39083r().m39087a("3.w.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            } else if (i10 == 3) {
                C7411b.m39083r().m39087a("3.w.3", "3", null, null);
            } else if (i10 == 4 && C7369k.this.f35142B) {
                C7369k.this.m38772p();
            }
            HashMap mapM38755t = C7369k.this.m38755t();
            if (mapM38755t == null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e("onGpsStatusChanged return for satellitesMap is null.");
                    return;
                }
                return;
            }
            int iIntValue = ((Integer) mapM38755t.get("fixedSatellitesNum")).intValue();
            int iIntValue2 = ((Integer) mapM38755t.get("searchedSatellitesNum")).intValue();
            if (iIntValue != C7369k.this.f35154j) {
                C7369k.this.f35154j = iIntValue;
                if (enumC7268i.m38111a()) {
                    enumC7268i.m38104a("Gps e=" + i10 + ",fixedNum=" + C7369k.this.f35154j + ",sNum=" + iIntValue2);
                }
                C7369k c7369k = C7369k.this;
                c7369k.m38729a(c7369k.f35154j);
            }
            if (iIntValue2 != C7369k.this.f35153i) {
                C7369k.this.f35153i = iIntValue2;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e(" SearchedSatellitesNum=" + C7369k.this.f35153i);
                }
                C7369k c7369k2 = C7369k.this;
                c7369k2.m38729a(c7369k2.f35153i);
            }
            C7369k c7369k3 = C7369k.this;
            if (c7369k3.f35163s) {
                c7369k3.m38759x();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k$b */
    public class b extends GnssStatus.Callback {
        public b() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i10) {
            super.onFirstFix(i10);
            C7369k.this.f35168x = 3;
            C7411b.m39083r().m39087a("3.w.3", "3", null, null);
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            super.onSatelliteStatusChanged(gnssStatus);
            C7369k.this.f35168x = 4;
            C7371m c7371m = new C7371m(gnssStatus);
            C7369k.this.f35145E = c7371m;
            C7369k.this.f35167w = SystemClock.elapsedRealtime();
            if (C7369k.this.f35142B) {
                C7369k.this.m38772p();
            }
            HashMap mapM38728a = C7369k.this.m38728a(c7371m);
            Integer num = (Integer) mapM38728a.get("fixedSatellitesNum");
            Integer num2 = (Integer) mapM38728a.get("searchedSatellitesNum");
            int iIntValue = num == null ? 0 : num.intValue();
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            if (iIntValue != C7369k.this.f35154j) {
                C7369k.this.f35154j = iIntValue;
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38111a()) {
                    enumC7268i.m38104a("onSatelliteStatusChanged --> Gps fixedNum=" + C7369k.this.f35154j + ",sNum=" + iIntValue2);
                }
                C7369k c7369k = C7369k.this;
                c7369k.m38729a(c7369k.f35154j);
            }
            if (iIntValue2 != C7369k.this.f35153i) {
                C7369k.this.f35153i = iIntValue2;
                EnumC7268i enumC7268i2 = EnumC7268i.GPS;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38121e(" SearchedSatellitesNum=" + C7369k.this.f35153i);
                }
                C7369k c7369k2 = C7369k.this;
                c7369k2.m38729a(c7369k2.f35153i);
            }
            C7369k c7369k3 = C7369k.this;
            if (c7369k3.f35163s) {
                c7369k3.m38735b(c7371m);
            }
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            super.onStarted();
            C7369k.this.f35168x = 1;
            C7411b.m39083r().m39087a("3.w.3", "1", null, null);
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            super.onStopped();
            C7369k.this.f35168x = 2;
            C7411b.m39083r().m39087a("3.w.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k$c */
    public class c implements InterfaceC4655a {
        public c() {
        }

        @Override // com.baidu.navisdk.debug.commonui.InterfaceC4655a
        /* JADX INFO: renamed from: a */
        public String mo20885a() {
            return null;
        }

        @Override // com.baidu.navisdk.debug.commonui.InterfaceC4655a
        /* JADX INFO: renamed from: b */
        public List<C4657c.e> mo20886b() {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C7369k.this.f35161q ? "开 | " : "关 | ");
            sb2.append(C7369k.this.m38754s());
            arrayList.add(new C4657c.e("定位开关|状态", sb2.toString()));
            arrayList.add(new C4657c.e("卫星定位状态", C7369k.this.m38766j()));
            arrayList.add(new C4657c.e("卫星搜索|可用", C7369k.this.f35153i + " | " + C7369k.this.f35154j));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(C7369k.this.f35152h != null ? "1" : "0");
            sb3.append(" | ");
            sb3.append(C7369k.this.f35156l ? "1" : "0");
            arrayList.add(new C4657c.e("定位器|启动监听", sb3.toString()));
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k$d */
    public class d implements GpsStatus.Listener {
        public d(C7369k c7369k) {
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k$e */
    public class e implements LocationListener {
        public e() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            Bundle bundle;
            if (location == null || C7362d.m38677e().m38681b()) {
                return;
            }
            C4906l c4906lM38669a = C7361c.m38661l().m38669a(3, 2000);
            if (location.getExtras() != null && c4906lM38669a != null && (bundle = c4906lM38669a.f23375r) != null && bundle.getString(LocationConst.NaviConst.KEY_NAVI_LANE_INFO) != null) {
                location.getExtras().putString(LocationConst.NaviConst.KEY_NAVI_LANE_INFO, c4906lM38669a.f23375r.getString(LocationConst.NaviConst.KEY_NAVI_LANE_INFO));
            }
            C7369k.this.m38762a(location, g.SOURCE_RAW_GPS);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onProviderDisabled: " + str);
            }
            C7411b.m39083r().m39087a("3.w.4", "1", null, null);
            C7369k.this.f35161q = false;
            C7369k.this.f35155k = false;
            C7369k.this.m38697a(false, false);
            if (C7369k.this.f35157m && enumC7268i.m38111a()) {
                enumC7268i.m38104a("onProviderDisabled() provider=" + str);
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onProviderEnabled: " + str);
            }
            C7369k.this.f35161q = true;
            C7369k.this.f35155k = false;
            C7369k.this.m38697a(true, false);
            if (C7369k.this.f35157m && enumC7268i.m38111a()) {
                enumC7268i.m38104a("onProviderEnabled() provider=" + str);
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
            boolean z10 = false;
            int i11 = bundle != null ? bundle.getInt("satellites") : 0;
            C7369k.this.f35160p = i10;
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onStatusChanged: " + str + ", status " + i10 + ", satellites " + i11);
            }
            if (i10 == 1 || i10 == 2) {
                z10 = true;
            } else if (C7369k.this.f35157m && enumC7268i.m38111a()) {
                enumC7268i.m38104a("onStatusChanged provider=" + str + "status=" + i10 + ", satellites=" + i11);
            }
            if (TipTool.sShowDebugToast) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "Sys GPSStatusChanged, avail " + z10 + ", sat " + i11);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k$f */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7369k.this.m38724E();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.k$g */
    public enum g {
        SOURCE_RAW_GPS(0),
        SOURCE_HD_LOCATION(1),
        SOURCE_HD_WGS84(2),
        SOURCE_LOC_SDK_HD(3);

        g(int i10) {
        }
    }

    private C7369k() {
        this.f35146F = null;
        if (this.f35147G) {
            this.f35146F = new b();
        }
        new d(this);
        this.f35149I = new e();
        this.f35150J = new f();
    }

    /* JADX INFO: renamed from: A */
    private void m38720A() {
        InterfaceC4724i interfaceC4724iM37995i = C7255b0.m37995i();
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("resetcja() mReAddGpsLocation ");
            sb2.append(interfaceC4724iM37995i != null && interfaceC4724iM37995i.mo21297g());
            enumC7268i.m38121e(sb2.toString());
        }
        if (interfaceC4724iM37995i != null && interfaceC4724iM37995i.mo21297g()) {
            interfaceC4724iM37995i.mo21289c(false);
            return;
        }
        this.f35166v = 0L;
        this.f35165u = 0;
        this.f35164t = 0;
        this.f35167w = 0L;
        this.f35168x = 2;
        this.f35169y = 0;
        this.f35170z = 0;
        this.f35141A = 0;
        this.f35160p = 0;
        C7363e.m38686c().m38689b();
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: B */
    private synchronized boolean m38721B() {
        try {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38111a()) {
                StringBuilder sb2 = new StringBuilder("startLocate manager=null?");
                sb2.append(this.f35152h == null);
                sb2.append(", isStart=");
                sb2.append(this.f35156l);
                enumC7268i.m38104a(sb2.toString());
            }
            if (this.f35156l) {
                return true;
            }
            if (this.f35152h == null) {
                m38765b(C4665a.m20958c().m20959a());
            }
            if (this.f35152h == null || this.f35156l) {
                C7411b.m39083r().m39087a("7.2", "6", null, null);
                if (enumC7268i.m38111a()) {
                    enumC7268i.m38104a("startLocate()-6 error for null. mIsStarted=" + this.f35156l);
                }
                return false;
            }
            this.f35157m = true;
            try {
                int i10 = Build.VERSION.SDK_INT;
                LocationManager locationManager = this.f35152h;
                if (i10 >= 30) {
                    locationManager.requestLocationUpdates("gps", 0L, LlmConfig.TEMPERATURE_MIN, new ExecutorC7368j(C7372n.m38790d().m38199a().getLooper()), this.f35149I);
                } else {
                    locationManager.requestLocationUpdates("gps", 0L, LlmConfig.TEMPERATURE_MIN, this.f35149I, C7372n.m38790d().m38199a().getLooper());
                }
                if (this.f35147G) {
                    Object obj = this.f35146F;
                    if (obj instanceof GnssStatus.Callback) {
                        this.f35152h.registerGnssStatusCallback((GnssStatus.Callback) obj, (Handler) null);
                    }
                } else {
                    this.f35152h.addGpsStatusListener(this.f35148H);
                }
                m38720A();
                this.f35156l = true;
                m38722C();
                if (enumC7268i.m38111a()) {
                    enumC7268i.m38104a("startLocate() ok");
                }
                if (TipTool.sShowDebugToast) {
                    TipTool.onCreateDebugToast(C4665a.m20958c().m20959a(), "SysLoc: startLocate");
                }
                return true;
            } catch (Exception e10) {
                C7411b.m39083r().m39087a("7.2", "5", null, null);
                EnumC7268i enumC7268i2 = EnumC7268i.GPS;
                if (enumC7268i2.m38111a()) {
                    enumC7268i2.m38104a("startLocate-5 catch Exception = " + e10.getCause());
                    enumC7268i2.m38104a("startLocate-5 catch Exception = " + e10.getMessage());
                }
                C6433a.m31364m().m31367a(enumC7268i2, "startLocate Exception");
                return false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: C */
    private void m38722C() {
        if (C7282p.m38198d().m38199a() != null) {
            C7282p.m38198d().m38199a().postDelayed(this.f35150J, 30000L);
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("Location", "startLostLocationMonitor.");
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private synchronized boolean m38723D() {
        try {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38115c("stopLocate");
            }
            this.f35157m = true;
            try {
                if (this.f35152h == null || !this.f35156l) {
                    if (enumC7268i.m38117c()) {
                        enumC7268i.m38115c("stopLocate() error for null. mIsStarted=" + this.f35156l);
                    }
                    return false;
                }
                this.f35156l = false;
                LocationListener locationListener = this.f35149I;
                if (locationListener != null) {
                    this.f35152h.removeUpdates(locationListener);
                }
                if (this.f35147G) {
                    Object obj = this.f35146F;
                    if (obj instanceof GnssStatus.Callback) {
                        this.f35152h.unregisterGnssStatusCallback((GnssStatus.Callback) obj);
                    }
                } else {
                    this.f35152h.removeGpsStatusListener(this.f35148H);
                }
                m38752q();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e("stopLocate() ok");
                }
                return true;
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.GPS;
                if (enumC7268i2.m38114b()) {
                    enumC7268i2.m38108a("", e10);
                }
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38115c("stopLocate() error for ex=" + e10.getMessage());
                }
                return false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m38724E() {
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Location", "uploadLostLocationMonitor.");
        }
        if (m38768l()) {
            Bundle bundle = new Bundle();
            this.f35152h.sendExtraCommand("gps", "get_gps_data", bundle);
            int i10 = bundle.getInt("satellite_used ", -1);
            int i11 = bundle.getInt("report_number_5s", -1);
            int i12 = bundle.getInt("position_ok_number_5s", -1);
            if (enumC7268i.m38111a()) {
                enumC7268i.m38104a("from oppo satelliteUsed=" + i10 + ",reportNumberIn5s" + i11 + ", positionOkNumberIn5s" + i12);
            }
        }
        C6433a.m31364m().m31369a(32, 2, "卫星信号丢星自动上传");
    }

    /* JADX INFO: renamed from: q */
    private void m38752q() {
        if (C7282p.m38198d().m38199a() != null) {
            C7282p.m38198d().m38199a().removeCallbacks(this.f35150J);
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("Location", "cancelLostLocationMonitor.");
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static synchronized C7369k m38753r() {
        try {
            if (f35140K == null) {
                f35140K = new C7369k();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35140K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public String m38754s() {
        int i10 = this.f35160p;
        if (i10 != 1) {
            return i10 != 2 ? "out" : "ok";
        }
        return "tmp";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: t */
    public HashMap<String, Integer> m38755t() {
        HashMap<String, Integer> map = new HashMap<>();
        try {
            LocationManager locationManager = this.f35152h;
            if (locationManager != null) {
                GpsStatus gpsStatus = this.f35151g;
                if (gpsStatus == null) {
                    this.f35151g = locationManager.getGpsStatus(null);
                } else {
                    locationManager.getGpsStatus(gpsStatus);
                }
                boolean zEquals = Boolean.TRUE.equals(this.f35144D.getValue());
                int i10 = 0;
                int i11 = 0;
                for (GpsSatellite gpsSatellite : this.f35151g.getSatellites()) {
                    if (gpsSatellite.usedInFix()) {
                        i11++;
                    }
                    i10++;
                    if (!zEquals) {
                        int prn = gpsSatellite.getPrn();
                        if (prn >= 201 && prn <= 261) {
                            m38771o();
                            zEquals = true;
                        }
                        EnumC7268i enumC7268i = EnumC7268i.GPS;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38121e("hasBDSatellite =" + this.f35144D.getValue() + ",prn =" + prn);
                        }
                    }
                }
                map.put("fixedSatellitesNum", Integer.valueOf(i11));
                map.put("searchedSatellitesNum", Integer.valueOf(i10));
                return map;
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.GPS;
            if (enumC7268i2.m38111a()) {
                enumC7268i2.m38104a("BNSysLocationManager getSatellitesMap() ex=" + e10.getCause());
                enumC7268i2.m38104a("BNSysLocationManager getSatellitesMap() ex=" + e10.getMessage());
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.GPS;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38121e("getSatellitesMap() return null.");
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private boolean m38756u() {
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Location", "iscjaByLocationAndSatellieteStatus() gpsC=" + this.f35165u + ", totalC=" + this.f35164t);
        }
        int i10 = this.f35164t;
        if (i10 <= 0) {
            C7411b.m39083r().m39087a("7.3", "3", "" + this.f35165u, "" + this.f35164t);
            return true;
        }
        double d10 = ((double) this.f35165u) / ((double) i10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Location", "iscjaByLocationAndSatellieteStatus() percent :" + d10);
        }
        if (d10 >= C5044f.m23195c().f24119c.f24257E) {
            return false;
        }
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("Location", "iscjaByLocationAndSatellieteStatus() true gpsC=" + this.f35165u + ", totalC=" + this.f35164t);
            enumC7268i.m38105a("Location", "standar percent =" + C5044f.m23195c().f24119c.f24257E + ", current=" + d10);
        }
        C7411b.m39083r().m39087a("7.3", "3", "" + this.f35165u, "" + this.f35164t);
        return true;
    }

    /* JADX INFO: renamed from: v */
    private void m38757v() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f35157m) {
            this.f35157m = false;
            C7411b.m39083r().m39089b("8.3.7");
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("Location", "locationStatCheck() first location");
            }
            m38752q();
        } else if (jCurrentTimeMillis - this.f35159o > 3000) {
            C7411b.m39083r().m39087a("8.3.8", String.valueOf((int) ((jCurrentTimeMillis - this.f35159o) / 1000)), null, null);
            EnumC7268i enumC7268i2 = EnumC7268i.GPS;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("Location", "locationStatCheck() location-" + ((int) ((jCurrentTimeMillis - this.f35159o) / 1000)));
            }
        }
        this.f35159o = jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: w */
    private void m38758w() {
        if (SystemClock.elapsedRealtime() - this.f35166v > 10000) {
            if (SystemClock.elapsedRealtime() - this.f35167w < C5044f.m23195c().f24119c.f24258F) {
                this.f35165u++;
            }
            this.f35164t++;
            this.f35166v = SystemClock.elapsedRealtime();
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("cja() gpsC=" + this.f35165u + ", totalC=" + this.f35164t);
            }
            int i10 = this.f35160p;
            if (i10 == 0) {
                this.f35141A++;
            } else if (i10 == 1) {
                this.f35170z++;
            } else if (i10 == 2) {
                this.f35169y++;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("Location", "cja() ac=" + this.f35169y + ", tc=" + this.f35170z + ", uc=" + this.f35141A);
            }
        }
        C7363e.m38686c().m38687a(this.f35152h, this.f35145E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: x */
    public void m38759x() {
        LocationManager locationManager;
        try {
            Context contextM20959a = C4665a.m20958c().m20959a();
            if (contextM20959a == null || (locationManager = (LocationManager) contextM20959a.getSystemService("location")) == null) {
                return;
            }
            ArrayList<Bundle> arrayList = new ArrayList<>();
            int i10 = 0;
            int i11 = 0;
            for (GpsSatellite gpsSatellite : locationManager.getGpsStatus(null).getSatellites()) {
                if (gpsSatellite.usedInFix()) {
                    i10++;
                }
                i11++;
                Bundle bundle = new Bundle();
                bundle.putInt("nStarId", gpsSatellite.getPrn());
                bundle.putFloat("fUpAngle", gpsSatellite.getElevation());
                bundle.putFloat("fAngle", gpsSatellite.getAzimuth());
                bundle.putFloat("fSNR", gpsSatellite.getSnr());
                bundle.putBoolean("bIsUsed", gpsSatellite.usedInFix());
                bundle.putBoolean("bIsHaveAlmanac", gpsSatellite.hasAlmanac());
                bundle.putBoolean("bIsHaveEphemeris", gpsSatellite.hasEphemeris());
                arrayList.add(bundle);
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("SensorFinger", "starID=" + gpsSatellite.getPrn());
                }
                if (i11 == 60) {
                    break;
                }
            }
            BNRouteGuider.getInstance().triggerGPSStarInfoChange(i11, i10, arrayList);
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.GPS;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38115c("recordSensorFingerStarInfos Exception" + e10.getCause());
                enumC7268i2.m38115c("recordSensorFingerStarInfos Exception" + e10.getMessage());
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: y */
    private void m38760y() {
        if (C4665a.m20958c().m20959a() == null || this.f35152h == null) {
            return;
        }
        ArrayList<Bundle> arrayList = new ArrayList<>();
        int i10 = 0;
        int i11 = 0;
        for (GpsSatellite gpsSatellite : this.f35152h.getGpsStatus(null).getSatellites()) {
            if (gpsSatellite.usedInFix()) {
                i10++;
            }
            i11++;
            Bundle bundle = new Bundle();
            bundle.putInt("nStarId", gpsSatellite.getPrn());
            bundle.putFloat("fUpAngle", gpsSatellite.getElevation());
            bundle.putFloat("fAngle", gpsSatellite.getAzimuth());
            bundle.putFloat("fSNR", gpsSatellite.getSnr());
            bundle.putBoolean("bIsUsed", gpsSatellite.usedInFix());
            bundle.putBoolean("bIsHaveAlmanac", gpsSatellite.hasAlmanac());
            bundle.putBoolean("bIsHaveEphemeris", gpsSatellite.hasEphemeris());
            arrayList.add(bundle);
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "nStarId=" + gpsSatellite.getPrn());
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "fUpAngle=" + gpsSatellite.getElevation());
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "fAngle=" + gpsSatellite.getAzimuth());
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "fSNR=" + gpsSatellite.getSnr());
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "bIsUsed=" + gpsSatellite.usedInFix());
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "bIsHaveAlmanac=" + gpsSatellite.hasAlmanac());
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "bIsHaveEphemeris=" + gpsSatellite.hasEphemeris());
            }
            if (i11 == 60) {
                break;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.GPS;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("recordViaductStartNodeStarInfos:", "searchedSatellitesNum=" + i11);
            enumC7268i2.m38122e("recordViaductStartNodeStarInfos:", "fixedSatellitesNum=" + i10);
        }
        BNRouteGuider.getInstance().triggerGPSStarInfoChange(i11, i10, arrayList);
    }

    /* JADX INFO: renamed from: z */
    private void m38761z() {
        C7371m c7371m = this.f35145E;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        int iM38781a = c7371m.m38781a();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < iM38781a; i12++) {
            if (c7371m.m38789h(i12)) {
                i10++;
            }
            i11++;
            Bundle bundle = new Bundle();
            bundle.putInt("nConstellationType", c7371m.m38785d(i12));
            bundle.putFloat("fUpAngle", c7371m.m38786e(i12));
            bundle.putFloat("fAngle", c7371m.m38783b(i12));
            bundle.putFloat("fSNR", c7371m.m38784c(i12));
            bundle.putBoolean("bIsUsed", c7371m.m38789h(i12));
            bundle.putBoolean("bIsHaveAlmanac", c7371m.m38787f(i12));
            bundle.putBoolean("bIsHaveEphemeris", c7371m.m38788g(i12));
            arrayList.add(bundle);
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "nConstellationType=" + c7371m.m38785d(i12));
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "fUpAngle=" + c7371m.m38786e(i12));
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "fAngle=" + c7371m.m38783b(i12));
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "fSNR=" + c7371m.m38784c(i12));
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "bIsUsed=" + c7371m.m38789h(i12));
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "bIsHaveAlmanac=" + c7371m.m38787f(i12));
                enumC7268i.m38122e("recordViaductStartNodeStarInfos:", "bIsHaveEphemeris=" + c7371m.m38788g(i12));
            }
            if (i11 == 60) {
                break;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.GPS;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("recordViaductStartNodeStarInfos:", "searchedSatellitesNum=" + i11);
            enumC7268i2.m38122e("recordViaductStartNodeStarInfos:", "fixedSatellitesNum=" + i10);
        }
        BNRouteGuider.getInstance().triggerGPSStarInfoChange(i11, i10, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m38762a(Location location, g gVar) {
        double d10;
        double d11;
        String str;
        String str2;
        double d12;
        double d13;
        if (location == null || !C5098a.m23421a()) {
            return;
        }
        if (!this.f35155k && C5044f.m23195c().f24119c.f24262J && m38731a(location)) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("handleLocationWhenGpsLost=long:" + location.getLongitude() + ", lati:" + location.getLatitude() + ", speed:" + location.getSpeed() + ", accuracy:" + location.getAccuracy() + ", satellitesNum:" + this.f35154j);
                return;
            }
            return;
        }
        try {
            C4906l c4906l = new C4906l();
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            g gVar2 = g.SOURCE_HD_LOCATION;
            if (gVar == gVar2 || gVar == g.SOURCE_LOC_SDK_HD) {
                c4906l.f23358a = location.getLatitude();
                c4906l.f23359b = location.getLongitude();
                Bundle bundleM38264d = C7286r.m38264d(location.getLongitude(), location.getLatitude());
                double d14 = bundleM38264d.getDouble("LLy");
                double d15 = bundleM38264d.getDouble("LLx");
                d10 = d14;
                d11 = d15;
            } else {
                if (C4820j.m21710e()) {
                    d12 = latitude;
                    d13 = longitude;
                    GeoPoint geoPointM38266e = C7286r.m38266e(location.getLongitude(), location.getLatitude());
                    c4906l.f23358a = ((double) geoPointM38266e.getLatitudeE6()) / 100000.0d;
                    c4906l.f23359b = ((double) geoPointM38266e.getLongitudeE6()) / 100000.0d;
                } else {
                    d12 = latitude;
                    d13 = longitude;
                    Point pointWgs84Togcj02 = CoordinateUtil.wgs84Togcj02(location.getLongitude(), location.getLatitude());
                    if (pointWgs84Togcj02 != null) {
                        c4906l.f23358a = pointWgs84Togcj02.getDoubleY();
                        c4906l.f23359b = pointWgs84Togcj02.getDoubleX();
                    }
                }
                d10 = d12;
                d11 = d13;
            }
            c4906l.f23360c = location.getSpeed();
            c4906l.f23363f = Math.min(2000.0f, location.getAccuracy());
            c4906l.f23362e = location.getBearing();
            c4906l.f23364g = this.f35154j;
            c4906l.f23365h = location.getAltitude();
            c4906l.f23367j = location.getTime();
            c4906l.f23368k = 1;
            c4906l.f23375r = location.getExtras();
            Bundle extras = location.getExtras();
            int i10 = extras != null ? extras.getInt("SourceType", 0) : 0;
            if (gVar == gVar2) {
                c4906l.f23372o = 1;
                this.f35142B = true;
                if ((i10 & 8) == 0 && (i10 & 128) != 0) {
                    c4906l.f23372o = 2;
                    this.f35142B = false;
                }
            } else if (gVar == g.SOURCE_LOC_SDK_HD) {
                c4906l.f23372o = 3;
                this.f35142B = false;
            } else {
                this.f35142B = false;
                if (EnumC7268i.GPS.m38120d() && (i10 & 128) != 0 && C7290t.m38292h()) {
                    c4906l.f23372o = 2;
                }
            }
            C4906l c4906lM99643clone = c4906l.m99643clone();
            c4906lM99643clone.f23358a = d10;
            c4906lM99643clone.f23359b = d11;
            if (BNSettingManager.isVDREnabled() && C5367a.f26239a) {
                Bundle extras2 = location.getExtras();
                if (extras2 != null && extras2.containsKey("angle")) {
                    C7367i.m38717a().m38718a((int) extras2.getFloat("angle", -1.0f));
                }
                if (C5367a.m25756c(extras2 != null ? extras2.getInt("type", -1) : -1)) {
                    C5367a.m25743a(location);
                    return;
                } else if ((i10 & 8) != 0) {
                    c4906l.f23372o = 1;
                    c4906lM99643clone.f23372o = 1;
                    this.f35142B = true;
                } else {
                    this.f35142B = false;
                }
            }
            if (EnumC7268i.GPS.m38120d()) {
                SDKDebugFileUtil sDKDebugFileUtil = SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME);
                StringBuilder sb2 = new StringBuilder("sysloc=long:");
                double d16 = d11;
                sb2.append(location.getLongitude());
                sb2.append(", lati:");
                sb2.append(location.getLatitude());
                sb2.append(", transloc=long:");
                sb2.append(c4906l.f23359b);
                sb2.append(", lati:");
                sb2.append(c4906l.f23358a);
                sb2.append(", speed:");
                sb2.append(c4906l.f23360c);
                sb2.append(", direction:");
                sb2.append(c4906l.f23362e);
                str2 = ", accuracy:";
                sb2.append(str2);
                sb2.append(c4906l.f23363f);
                sb2.append(", locType:");
                sb2.append(c4906l.f23368k);
                str = ", satellitesNum:";
                sb2.append(str);
                sb2.append(c4906l.f23364g);
                sb2.append(", gpsType:");
                sb2.append(c4906l.f23372o);
                sb2.append(", sourceType:");
                sb2.append(i10);
                sb2.append(", latWgs:");
                sb2.append(d10);
                sb2.append(", lngWgs:");
                sb2.append(d16);
                sDKDebugFileUtil.add(sb2.toString());
                if (c4906l.f23372o == 2) {
                    return;
                } else {
                    c4906lM99643clone = c4906lM99643clone;
                }
            } else {
                str = ", satellitesNum:";
                str2 = r3;
            }
            m38694a(c4906lM99643clone, c4906l);
            m38693a(c4906l);
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19975a(c4906l);
            }
            m38758w();
            m38757v();
            if (BNSettingManager.isGPSDebug()) {
                C4656b.m20889b().m20894a("debug_module_location", "SYS ### long:" + c4906l.f23359b + ", lati:" + c4906l.f23358a + ", speed:" + c4906l.f23360c + ", direction:" + c4906l.f23362e + str2 + c4906l.f23363f + ", locType:" + c4906l.f23368k + str + c4906l.f23364g + ", gpsType:" + c4906l.f23372o + ", sourceType:" + i10);
            }
        } catch (Throwable th2) {
            EnumC7268i enumC7268i2 = EnumC7268i.GPS;
            enumC7268i2.m38115c("handleLocationChange carsh: " + th2.getLocalizedMessage() + ", cause:" + th2.getCause());
            if (enumC7268i2.m38120d()) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38765b(Context context) {
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("init");
        }
        boolean z10 = true;
        if (Build.VERSION.SDK_INT >= C5032a.m23099b().m23101a("min_gnss_ver", 30)) {
            this.f35147G = true;
        } else {
            this.f35147G = false;
        }
        C7362d.m38677e().m38678a();
        if (this.f35152h == null && context != null) {
            try {
                this.f35152h = (LocationManager) context.getSystemService("location");
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.GPS;
                if (enumC7268i2.m38111a()) {
                    enumC7268i2.m38104a("init fail :" + e10.getCause());
                    enumC7268i2.m38104a("init fail :" + e10);
                }
                C7411b.m39083r().m39087a("7.2", "7", null, null);
            }
        }
        if (this.f35152h == null) {
            this.f35143C = false;
            EnumC7268i enumC7268i3 = EnumC7268i.GPS;
            if (enumC7268i3.m38111a()) {
                enumC7268i3.m38104a("local init failed");
            }
        }
        if (!C4666b.m21032b0() && !EnumC7268i.f34754g0) {
            z10 = false;
        }
        this.f35158n = z10;
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: f */
    public boolean mo38644f() {
        int routeGuideMode = RouteGuideParams.getRouteGuideMode();
        boolean z10 = this.f35155k;
        if (routeGuideMode != 2) {
            return z10;
        }
        if (z10) {
            return System.currentTimeMillis() - m38753r().m38702e() < 3000;
        }
        return this.f35155k;
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: g */
    public boolean mo38645g() {
        try {
            LocationManager locationManager = this.f35152h;
            if (locationManager != null) {
                return locationManager.isProviderEnabled("gps");
            }
            return false;
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (!enumC7268i.m38117c()) {
                return false;
            }
            enumC7268i.m38116c("Location", e10.toString());
            return false;
        }
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: h */
    public boolean mo38646h() {
        if (this.f35164t >= C5044f.m23195c().f24119c.f24259G) {
            return m38756u() || C7363e.m38686c().m38688a();
        }
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("Location", "isMock false totalCount " + this.f35164t + " < " + C5044f.m23195c().f24119c.f24259G);
        }
        return false;
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: i */
    public synchronized void mo38676i() {
        try {
            if (BNSettingManager.isGpsNeverClose()) {
                return;
            }
            super.mo38676i();
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("Location", "stopNaviLocate");
            }
            C7411b.m39083r().m39087a("8.3.5", m38723D() ? "1" : "0", null, null);
            if (BNSettingManager.isShowJavaLog()) {
                SDKDebugFileUtil.end(null, SDKDebugFileUtil.SYSLOC_FILENAME);
                SDKDebugFileUtil.end(null, SDKDebugFileUtil.NAVING_SYSLOC_FILENAME);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public String m38766j() {
        int i10 = this.f35168x;
        if (i10 == 1) {
            return "开始定位";
        }
        if (i10 == 2) {
            return "停止定位";
        }
        if (i10 != 3) {
            return i10 != 4 ? "搜星中" : "卫星变化";
        }
        return "首次定位";
    }

    /* JADX INFO: renamed from: m */
    public boolean m38769m() {
        return this.f35155k && m38691a() != null;
    }

    /* JADX INFO: renamed from: n */
    public void m38770n() {
        if (this.f35152h != null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38127g("restartLocateModule");
        }
        m38765b(C4665a.m20958c().m20959a());
    }

    /* JADX INFO: renamed from: o */
    public void m38771o() {
        this.f35144D.setValue(Boolean.TRUE);
        if (BNSettingManager.supportBD()) {
            return;
        }
        BNSettingManager.setSupportBD(true);
    }

    /* JADX INFO: renamed from: p */
    public void m38772p() {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                m38761z();
            } else {
                m38760y();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    public AbstractC1063x<Boolean> m38767k() {
        return this.f35144D;
    }

    /* JADX INFO: renamed from: l */
    public boolean m38768l() {
        return this.f35158n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m38735b(C7371m c7371m) {
        int iM38781a = c7371m.m38781a();
        ArrayList<Bundle> arrayList = new ArrayList<>();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < iM38781a; i12++) {
            if (c7371m.m38789h(i12)) {
                i10++;
            }
            i11++;
            Bundle bundle = new Bundle();
            bundle.putInt("nConstellationType", c7371m.m38785d(i12));
            bundle.putFloat("fUpAngle", c7371m.m38786e(i12));
            bundle.putFloat("fAngle", c7371m.m38783b(i12));
            bundle.putFloat("fSNR", c7371m.m38784c(i12));
            bundle.putBoolean("bIsUsed", c7371m.m38789h(i12));
            bundle.putBoolean("bIsHaveAlmanac", c7371m.m38787f(i12));
            bundle.putBoolean("bIsHaveEphemeris", c7371m.m38788g(i12));
            arrayList.add(bundle);
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("SensorFinger", "constellationType=" + c7371m.m38782a(c7371m.m38785d(i12)));
            }
            if (i11 == 60) {
                break;
            }
        }
        BNRouteGuider.getInstance().triggerGPSStarInfoChange(i11, i10, arrayList);
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo38670a(Context context) {
        boolean zM38721B;
        try {
            super.mo38670a(context);
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("Location", "startNaviLocate");
            }
            zM38721B = m38721B();
            C7411b.m39083r().m39087a("8.3.4", zM38721B ? "1" : "0", null, null);
        } catch (Throwable th2) {
            throw th2;
        }
        return zM38721B;
    }

    /* JADX INFO: renamed from: a */
    public void m38763a(ViewGroup viewGroup) {
        if (BNSettingManager.isGPSDebug()) {
            C4656b.m20889b().m20893a("debug_module_location", new c(), viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38729a(int i10) {
        if (this.f35155k && i10 == 0) {
            this.f35155k = false;
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("notifyGpsStatusWithSatellitesChanged: mGpsAvailable=" + this.f35155k);
            }
            m38697a(true, false);
            return;
        }
        if (this.f35155k || i10 <= 0) {
            return;
        }
        this.f35155k = true;
        EnumC7268i enumC7268i2 = EnumC7268i.GPS;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38121e("notifyGpsStatusWithSatellitesChanged: mGpsAvailable=" + this.f35155k);
        }
        m38697a(true, true);
        this.f35162r.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public HashMap<String, Integer> m38728a(C7371m c7371m) {
        HashMap<String, Integer> map = new HashMap<>();
        int iM38781a = c7371m.m38781a();
        boolean zEquals = Boolean.TRUE.equals(this.f35144D.getValue());
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < iM38781a; i12++) {
            if (c7371m.m38789h(i12)) {
                i11++;
            }
            i10++;
            if (!zEquals) {
                int iM38785d = c7371m.m38785d(i12);
                if (c7371m.m38785d(i12) == 5) {
                    m38771o();
                    zEquals = true;
                }
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e("getSatellitesMap --> hasBDSatellite =" + this.f35144D.getValue() + ",type =" + c7371m.m38782a(iM38785d));
                }
            }
        }
        map.put("fixedSatellitesNum", Integer.valueOf(i11));
        map.put("searchedSatellitesNum", Integer.valueOf(i10));
        return map;
    }

    /* JADX INFO: renamed from: a */
    private boolean m38731a(Location location) {
        long jLongValue;
        if (location == null) {
            return true;
        }
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Location", "handleLocationWhenGpsLost");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f35162r.isEmpty()) {
                jLongValue = jCurrentTimeMillis;
            } else {
                List<Long> list = this.f35162r;
                jLongValue = list.get(list.size() - 1).longValue();
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.GPS;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("Location", "handleLocationWhenGpsLost e:" + e10.toString());
            }
        }
        long j10 = jCurrentTimeMillis - jLongValue;
        List<Long> list2 = this.f35162r;
        if (j10 <= 1500) {
            list2.add(Long.valueOf(jCurrentTimeMillis));
            EnumC7268i enumC7268i3 = EnumC7268i.GPS;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("Location", "GpsLost: add new location, size " + this.f35162r.size());
            }
            if (this.f35162r.size() >= 3) {
                this.f35155k = true;
                m38697a(true, true);
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("Location", "GpsLost: unavailable ----> available");
                }
                this.f35162r.clear();
                return false;
            }
        } else {
            list2.clear();
            EnumC7268i enumC7268i4 = EnumC7268i.GPS;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("Location", "GpsLost: > interval, clear all");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m38764a(String str, String str2, Bundle bundle) {
        LocationManager locationManager = this.f35152h;
        if (locationManager == null) {
            return false;
        }
        try {
            locationManager.sendExtraCommand(str, str2, bundle);
            return true;
        } catch (Throwable th2) {
            if (!EnumC7268i.GPS.m38117c()) {
                return true;
            }
            EnumC7268i.GPS.m38115c(th2.toString());
            return true;
        }
    }
}
