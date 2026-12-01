package com.baidu.platform.comapi.wnplatform.p208c;

import android.content.Context;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.MessageCenter;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p223p.C7851b;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.c.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7798d extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    private static GeoPoint f38011a = new GeoPoint(0.0d, 0.0d);

    /* JADX INFO: renamed from: b */
    public static int f38012b = 0;

    /* JADX INFO: renamed from: g */
    private List<InterfaceC7795a> f38017g;

    /* JADX INFO: renamed from: j */
    private InterfaceC7797c f38020j;

    /* JADX INFO: renamed from: k */
    private Handler f38021k;

    /* JADX INFO: renamed from: l */
    private Context f38022l;

    /* JADX INFO: renamed from: m */
    private long f38023m;

    /* JADX INFO: renamed from: c */
    private WLocData f38013c = null;

    /* JADX INFO: renamed from: d */
    private WLocData f38014d = new WLocData();

    /* JADX INFO: renamed from: e */
    private LocationManager f38015e = null;

    /* JADX INFO: renamed from: f */
    private ArrayList<InterfaceC7796b> f38016f = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private boolean f38018h = false;

    /* JADX INFO: renamed from: i */
    private boolean f38019i = false;

    /* JADX INFO: renamed from: n */
    private long f38024n = 0;

    /* JADX INFO: renamed from: o */
    private int f38025o = 2;

    /* JADX INFO: renamed from: p */
    private int f38026p = 0;

    /* JADX INFO: renamed from: q */
    private int f38027q = 0;

    /* JADX INFO: renamed from: r */
    private long f38028r = 0;

    /* JADX INFO: renamed from: s */
    private boolean f38029s = false;

    /* JADX INFO: renamed from: t */
    private GpsStatus.Listener f38030t = new a();

    /* JADX INFO: renamed from: u */
    private int f38031u = 0;

    /* JADX INFO: renamed from: v */
    private boolean f38032v = false;

    /* JADX INFO: renamed from: w */
    private Location f38033w = null;

    /* JADX INFO: renamed from: x */
    private LocationListener f38034x = new b();

    /* JADX INFO: renamed from: y */
    private LocationListener f38035y = new c();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.c.d$a */
    public class a implements GpsStatus.Listener {
        public a() {
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i10) {
            C7798d.this.f38025o = i10;
            if (C7798d.this.f38025o == 4) {
                C7798d.this.f38024n = SystemClock.elapsedRealtime();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.c.d$b */
    public class b implements LocationListener {
        public b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null || WorkModeConfig.m41893b().m41902f() || C7798d.this.f38019i) {
                return;
            }
            Location location2 = C7798d.this.f38033w;
            C7798d c7798d = C7798d.this;
            if (location2 != null) {
                if (c7798d.m42003a(location, c7798d.f38033w)) {
                    C7798d.this.f38033w = location;
                }
                C7798d c7798d2 = C7798d.this;
                c7798d2.m41987a(c7798d2.f38033w);
            } else {
                c7798d.m41987a(location);
            }
            C7798d c7798d3 = C7798d.this;
            c7798d3.m41989a(c7798d3.f38014d, "gps");
            C7798d.this.f38018h = true;
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            if (C7798d.this.f38017g == null) {
                return;
            }
            for (int i10 = 0; i10 < C7798d.this.f38017g.size(); i10++) {
                InterfaceC7795a interfaceC7795a = (InterfaceC7795a) C7798d.this.f38017g.get(i10);
                if (interfaceC7795a != null) {
                    interfaceC7795a.mo40263b(5);
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            if (C7798d.this.f38017g == null) {
                return;
            }
            for (int i10 = 0; i10 < C7798d.this.f38017g.size(); i10++) {
                InterfaceC7795a interfaceC7795a = (InterfaceC7795a) C7798d.this.f38017g.get(i10);
                if (interfaceC7795a != null) {
                    interfaceC7795a.mo40263b(4);
                }
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.c.d$c */
    public class c implements LocationListener {
        public c() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                Location location2 = C7798d.this.f38033w;
                C7798d c7798d = C7798d.this;
                if (location2 != null) {
                    if (c7798d.m42003a(location, c7798d.f38033w)) {
                        C7798d.this.f38033w = location;
                    }
                    C7798d c7798d2 = C7798d.this;
                    c7798d2.m41987a(c7798d2.f38033w);
                } else {
                    c7798d.m41987a(location);
                }
                C7798d c7798d3 = C7798d.this;
                c7798d3.m41989a(c7798d3.f38014d, "net");
                C7798d.this.f38018h = true;
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            if (C7798d.this.f38017g == null) {
                return;
            }
            for (int i10 = 0; i10 < C7798d.this.f38017g.size(); i10++) {
                InterfaceC7795a interfaceC7795a = (InterfaceC7795a) C7798d.this.f38017g.get(i10);
                if (interfaceC7795a != null) {
                    interfaceC7795a.mo40263b(5);
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            if (C7798d.this.f38017g == null) {
                return;
            }
            for (int i10 = 0; i10 < C7798d.this.f38017g.size(); i10++) {
                InterfaceC7795a interfaceC7795a = (InterfaceC7795a) C7798d.this.f38017g.get(i10);
                if (interfaceC7795a != null) {
                    interfaceC7795a.mo40263b(4);
                }
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m41989a(WLocData wLocData, String str) {
        GeoPoint geoPoint;
        ArrayList<InterfaceC7796b> arrayList;
        if (wLocData == null) {
            return;
        }
        try {
            this.f38013c = wLocData.m99669clone();
            int i10 = wLocData.coordType;
            if (i10 == 0) {
                geoPoint = C7851b.m42309a(wLocData.longitude, wLocData.latitude);
            } else if (i10 == 3) {
                geoPoint = new GeoPoint((int) (wLocData.latitude * 100000.0d), (int) (wLocData.longitude * 100000.0d));
            } else {
                geoPoint = i10 == 2 ? new GeoPoint(wLocData.latitude, wLocData.longitude) : null;
            }
            if (geoPoint != null) {
                f38011a.setLongitudeE6(geoPoint.getLongitudeE6());
                f38011a.setLatitudeE6(geoPoint.getLatitudeE6());
            }
            synchronized (this.f38016f) {
                arrayList = new ArrayList(this.f38016f);
            }
            for (InterfaceC7796b interfaceC7796b : arrayList) {
                if (interfaceC7796b != null) {
                    interfaceC7796b.mo41981a(this.f38013c);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    private void m41998f() {
        this.f38028r = 0L;
        this.f38027q = 0;
        this.f38026p = 0;
        this.f38024n = 0L;
        this.f38025o = 2;
    }

    /* JADX INFO: renamed from: b */
    public WLocData m42004b() {
        GeoPoint geoPointLl2mc;
        WLocData wLocData;
        synchronized (this.f38014d) {
            try {
                WLocData wLocData2 = this.f38014d;
                new GeoPoint(wLocData2.latitude, wLocData2.longitude);
                WLocData wLocData3 = this.f38014d;
                int i10 = wLocData3.coordType;
                if (i10 == 2) {
                    geoPointLl2mc = CoordUtil.ll2mc(new LatLng(wLocData3.latitude, wLocData3.longitude));
                } else if (i10 == 3) {
                    geoPointLl2mc = CoordUtil.ll2mc(CoordUtil.Coordinate_encryptEx((float) wLocData3.longitude, (float) wLocData3.latitude, "gcj02"));
                } else {
                    geoPointLl2mc = i10 == 0 ? CoordUtil.ll2mc(CoordUtil.Coordinate_encryptEx((float) wLocData3.longitude, (float) wLocData3.latitude, "wgs84")) : null;
                }
                WLocData wLocDataM99669clone = this.f38014d.m99669clone();
                this.f38013c = wLocDataM99669clone;
                if (geoPointLl2mc != null) {
                    wLocDataM99669clone.longitude = geoPointLl2mc.getLongitudeE6();
                    this.f38013c.latitude = geoPointLl2mc.getLatitudeE6();
                    this.f38013c.coordType = this.f38014d.coordType;
                }
                wLocData = this.f38013c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return wLocData;
    }

    /* JADX INFO: renamed from: c */
    public GeoPoint m42008c() {
        return new GeoPoint(f38011a.getLatitudeE6(), f38011a.getLongitudeE6());
    }

    /* JADX INFO: renamed from: d */
    public boolean m42010d() {
        LocationManager locationManager = this.f38015e;
        if (locationManager == null) {
            return false;
        }
        try {
            return locationManager.isProviderEnabled("gps");
        } catch (Exception e10) {
            C7799a.m42017b(e10.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m42012g() {
        try {
            LocationManager locationManager = this.f38015e;
            if (locationManager != null) {
                locationManager.removeUpdates(this.f38034x);
            }
        } catch (Exception unused) {
        }
        try {
            LocationManager locationManager2 = this.f38015e;
            if (locationManager2 != null) {
                locationManager2.removeGpsStatusListener(this.f38030t);
            }
        } catch (Exception e10) {
            C7799a.m42017b(e10.getMessage());
        }
        this.f38018h = false;
        this.f38034x = null;
        this.f38030t = null;
        this.f38015e = null;
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m42013h() {
        try {
            MessageCenter.unregistMessage(4103, this.f38021k);
            m42012g();
            ArrayList<InterfaceC7796b> arrayList = this.f38016f;
            if (arrayList != null) {
                arrayList.clear();
            }
            List<InterfaceC7795a> list = this.f38017g;
            if (list != null) {
                list.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m42013h();
        if (this.f38021k != null) {
            this.f38021k = null;
        }
        this.f38022l = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m42011e() {
        return this.f38029s;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.c.d$d */
    public class d extends Handler {
        private d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 4103) {
                if (C7798d.this.f38017g != null) {
                    for (InterfaceC7795a interfaceC7795a : C7798d.this.f38017g) {
                        if (interfaceC7795a != null) {
                            interfaceC7795a.mo40269d(message);
                        }
                    }
                }
                if (message.arg1 == 0) {
                    C7798d.this.f38018h = false;
                }
            }
        }

        public /* synthetic */ d(C7798d c7798d, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m42009c(Context context) {
        m41992b(context);
    }

    /* JADX INFO: renamed from: b */
    public void m42005b(InterfaceC7795a interfaceC7795a) {
        List<InterfaceC7795a> list = this.f38017g;
        if (list == null || interfaceC7795a == null) {
            return;
        }
        list.remove(interfaceC7795a);
    }

    /* JADX INFO: renamed from: b */
    public void m42006b(InterfaceC7796b interfaceC7796b) {
        this.f38016f.remove(interfaceC7796b);
    }

    /* JADX INFO: renamed from: b */
    private void m41992b(Context context) {
        if (context == null) {
            return;
        }
        try {
            this.f38018h = false;
            LocationManager locationManager = this.f38015e;
            if (locationManager == null) {
                this.f38015e = (LocationManager) context.getSystemService("location");
            } else {
                locationManager.removeUpdates(this.f38034x);
            }
            this.f38015e.requestLocationUpdates("gps", 0L, LlmConfig.TEMPERATURE_MIN, this.f38034x);
            this.f38015e.addGpsStatusListener(this.f38030t);
            m41998f();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m42000a(Context context) {
        try {
            this.f38022l = context;
            if (this.f38015e == null) {
                this.f38015e = (LocationManager) context.getSystemService("location");
            }
            d dVar = new d(this, null);
            this.f38021k = dVar;
            MessageCenter.registMessage(4103, dVar);
            this.f38023m = System.currentTimeMillis();
            this.f38029s = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42007b(WLocData wLocData) {
        InterfaceC7797c interfaceC7797c;
        this.f38019i = true;
        WorkModeConfig.m41893b().m41902f();
        if (wLocData.accuracy < 80.0f) {
            try {
                WLocData wLocDataM99669clone = wLocData.m99669clone();
                this.f38014d = wLocDataM99669clone;
                m41989a(wLocDataM99669clone, C11902a.f67836u);
                if (wLocData.isIndoorMode) {
                    int i10 = f38012b + 1;
                    f38012b = i10;
                    if (i10 <= 3 || (interfaceC7797c = this.f38020j) == null) {
                        return;
                    }
                    interfaceC7797c.m41982a();
                    return;
                }
                f38012b = 0;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42002a(InterfaceC7796b interfaceC7796b) {
        this.f38016f.add(interfaceC7796b);
    }

    /* JADX INFO: renamed from: a */
    public void m42001a(InterfaceC7795a interfaceC7795a) {
        if (this.f38017g == null) {
            this.f38017g = new LinkedList();
        }
        this.f38017g.add(interfaceC7795a);
    }

    /* JADX INFO: renamed from: a */
    public LatLng m41999a(WLocData wLocData) {
        if (wLocData == null) {
            return null;
        }
        int i10 = wLocData.coordType;
        if (i10 == 2) {
            return new LatLng(wLocData.latitude, wLocData.longitude);
        }
        if (i10 == 3) {
            return CoordUtil.Coordinate_encryptEx((float) wLocData.longitude, (float) wLocData.latitude, "gcj02");
        }
        if (i10 == 0) {
            return CoordUtil.Coordinate_encryptEx((float) wLocData.longitude, (float) wLocData.latitude, "wgs84");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m41987a(Location location) {
        WLocData wLocData;
        if (location == null || (wLocData = this.f38014d) == null) {
            return;
        }
        wLocData.latitude = location.getLatitude();
        this.f38014d.longitude = location.getLongitude();
        this.f38014d.speed = location.getSpeed();
        this.f38014d.accuracy = Math.min(2000.0f, location.getAccuracy());
        this.f38014d.direction = location.getBearing();
        this.f38014d.altitude = location.getAltitude();
        this.f38014d.coordType = 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42003a(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z10 = time > 120000;
        boolean z11 = time < -120000;
        boolean z12 = time > 0;
        if (z10) {
            return true;
        }
        if (z11) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z13 = accuracy > 0;
        boolean z14 = accuracy < 0;
        boolean z15 = accuracy > 200;
        boolean zM41991a = m41991a(location.getProvider(), location2.getProvider());
        if (z14) {
            return true;
        }
        if (!z12 || z13) {
            return z12 && !z15 && zM41991a;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m41991a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }
}
