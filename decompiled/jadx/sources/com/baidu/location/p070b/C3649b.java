package com.baidu.location.p070b;

import android.content.Intent;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.LruCache;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationConst;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p069a.C3645a;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3746h;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3649b {

    /* JADX INFO: renamed from: c */
    public static long f16752c = 0;

    /* JADX INFO: renamed from: d */
    public static int f16753d = -1;

    /* JADX INFO: renamed from: a */
    public boolean f16754a;

    /* JADX INFO: renamed from: b */
    boolean f16755b;

    /* JADX INFO: renamed from: e */
    int f16756e;

    /* JADX INFO: renamed from: f */
    private ArrayList<a> f16757f;

    /* JADX INFO: renamed from: g */
    private boolean f16758g;

    /* JADX INFO: renamed from: h */
    private boolean f16759h;

    /* JADX INFO: renamed from: i */
    private BDLocation f16760i;

    /* JADX INFO: renamed from: j */
    private BDLocation f16761j;

    /* JADX INFO: renamed from: k */
    private Object f16762k;

    /* JADX INFO: renamed from: l */
    private long f16763l;

    /* JADX INFO: renamed from: m */
    private LruCache<String, JSONObject> f16764m;

    /* JADX INFO: renamed from: n */
    private String f16765n;

    /* JADX INFO: renamed from: o */
    private String f16766o;

    /* JADX INFO: renamed from: p */
    private String f16767p;

    /* JADX INFO: renamed from: q */
    private final String[] f16768q;

    /* JADX INFO: renamed from: r */
    private BDLocation f16769r;

    /* JADX INFO: renamed from: s */
    private boolean f16770s;

    /* JADX INFO: renamed from: t */
    private boolean f16771t;

    /* JADX INFO: renamed from: u */
    private c f16772u;

    /* JADX INFO: renamed from: com.baidu.location.b.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C3649b f16779a = new C3649b();
    }

    /* JADX INFO: renamed from: com.baidu.location.b.b$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3649b f16780a;

        /* JADX INFO: renamed from: b */
        private int f16781b;

        /* JADX INFO: renamed from: c */
        private boolean f16782c;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f16782c) {
                return;
            }
            this.f16781b++;
            this.f16780a.f16771t = false;
        }
    }

    private C3649b() {
        this.f16757f = null;
        this.f16758g = false;
        this.f16759h = true;
        this.f16754a = false;
        this.f16755b = false;
        this.f16760i = null;
        this.f16761j = null;
        this.f16762k = new Object();
        this.f16763l = -1L;
        this.f16765n = null;
        this.f16766o = null;
        this.f16767p = null;
        this.f16768q = new String[]{"name", "mac", "onLng", "onLat", "onLocType", "onTime", "offLng", "offLat", "offLocType", "offTime"};
        this.f16756e = 0;
        this.f16769r = null;
        this.f16770s = false;
        this.f16771t = false;
        this.f16772u = null;
        this.f16757f = new ArrayList<>();
        this.f16764m = new LruCache<>(3);
        this.f16766o = C3666s.m16034a().m16036a("sp_loc_map_end_str", "");
        this.f16765n = C3666s.m16034a().m16036a("sp_loc_navi_end_str", "");
        this.f16767p = C3666s.m16034a().m16036a("sp_loc_last_navi_end_str", "");
        String strM16036a = C3666s.m16034a().m16036a("sp_bluetooth_info", "");
        if (strM16036a == null || "".equals(strM16036a)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM16036a);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                this.f16764m.put(jSONObject.getString("mac"), jSONObject);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private a m15770a(Messenger messenger) {
        if (this.f16757f == null) {
            return null;
        }
        try {
            synchronized (this.f16762k) {
                try {
                    for (a aVar : this.f16757f) {
                        if (aVar.f16774b.equals(messenger)) {
                            return aVar;
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m15776f() throws Throwable {
        boolean z10 = false;
        try {
            try {
                synchronized (this.f16762k) {
                    try {
                        Iterator<a> it = this.f16757f.iterator();
                        z10 = false;
                        while (it.hasNext()) {
                            LocationClientOption locationClientOption = it.next().f16775c;
                            if (locationClientOption.openGps) {
                                z10 = true;
                            }
                            if (locationClientOption.location_change_notify) {
                                z10 = true;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th;
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                C3746h.f17820a = z10;
                if (this.f16758g != z10 || (!C3716d.m16239a().m16311k() && this.f16758g)) {
                    this.f16758g = z10;
                    C3716d.m16239a().m16301a(this.f16758g);
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m15777g() {
        try {
            Iterator<a> it = this.f16757f.iterator();
            while (it.hasNext()) {
                C3746h.f17881f = Math.min(C3746h.f17881f, it.next().f16775c.priority);
            }
            if (ServiceC3747f.isServing) {
                return;
            }
            C3746h.f17881f = 4;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m15784b(BDLocation bDLocation) {
        BDLocation bDLocation2;
        if (bDLocation == null || bDLocation.getLocType() != 161 || C3645a.m15736a().m15742c()) {
            synchronized (this.f16762k) {
                Iterator<a> it = this.f16757f.iterator();
                while (it.hasNext()) {
                    try {
                        a next = it.next();
                        next.m15803a(bDLocation);
                        if (next.f16776d > 4) {
                            it.remove();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            if (this.f16761j == null) {
                BDLocation bDLocation3 = new BDLocation();
                this.f16761j = bDLocation3;
                bDLocation3.setLocType(505);
            }
            synchronized (this.f16762k) {
                Iterator<a> it2 = this.f16757f.iterator();
                while (it2.hasNext()) {
                    try {
                        a next2 = it2.next();
                        next2.m15803a(this.f16761j);
                        if (next2.f16776d > 4) {
                            it2.remove();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (bDLocation != null && (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
            C3650c.m15807b().m15815a(bDLocation.getLatitude(), bDLocation.getLongitude());
            C3650c.m15807b().m15816a(bDLocation.getCityCode());
        }
        boolean z10 = C3663p.f17244j;
        if (z10) {
            C3663p.f17244j = false;
        }
        if (C3746h.f17816W >= 10000) {
            if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66) {
                BDLocation bDLocation4 = this.f16760i;
                if (bDLocation4 != null) {
                    float[] fArr = new float[1];
                    Location.distanceBetween(bDLocation4.getLatitude(), this.f16760i.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                    if (fArr[0] <= C3746h.f17818Y && !z10) {
                        return;
                    }
                    this.f16760i = null;
                    bDLocation2 = new BDLocation(bDLocation);
                } else {
                    bDLocation2 = new BDLocation(bDLocation);
                }
                this.f16760i = bDLocation2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m15787c(Message message) {
        a aVarM15770a = m15770a(message.replyTo);
        boolean z10 = false;
        if (aVarM15770a == null) {
            return false;
        }
        LocationClientOption locationClientOption = aVarM15770a.f16775c;
        int i10 = locationClientOption.scanSpan;
        locationClientOption.scanSpan = message.getData().getInt("scanSpan", aVarM15770a.f16775c.scanSpan);
        if (aVarM15770a.f16775c.scanSpan < 1000) {
            C3668u.m16062a().m16065c();
            this.f16754a = false;
        } else {
            this.f16754a = true;
        }
        LocationClientOption locationClientOption2 = aVarM15770a.f16775c;
        if (locationClientOption2.scanSpan > 999 && i10 < 1000) {
            if (locationClientOption2.mIsNeedDeviceDirect || locationClientOption2.isNeedAltitude) {
                C3668u.m16062a().m16063a(aVarM15770a.f16775c.mIsNeedDeviceDirect);
                C3668u.m16062a().m16064b();
            }
            this.f16755b = this.f16755b || aVarM15770a.f16775c.isNeedAltitude;
            z10 = true;
        }
        aVarM15770a.f16775c.openGps = message.getData().getBoolean("openGPS", aVarM15770a.f16775c.openGps);
        String string = message.getData().getString("coorType");
        LocationClientOption locationClientOption3 = aVarM15770a.f16775c;
        if (string == null || string.equals("")) {
            string = aVarM15770a.f16775c.coorType;
        }
        locationClientOption3.coorType = string;
        String string2 = message.getData().getString("addrType");
        LocationClientOption locationClientOption4 = aVarM15770a.f16775c;
        if (string2 == null || string2.equals("")) {
            string2 = aVarM15770a.f16775c.addrType;
        }
        locationClientOption4.addrType = string2;
        if (!C3746h.f17880e.equals(aVarM15770a.f16775c.addrType)) {
            C3663p.m15989c().m16016k();
        }
        aVarM15770a.f16775c.timeOut = message.getData().getInt("timeOut", aVarM15770a.f16775c.timeOut);
        aVarM15770a.f16775c.location_change_notify = message.getData().getBoolean("location_change_notify", aVarM15770a.f16775c.location_change_notify);
        aVarM15770a.f16775c.priority = message.getData().getInt("priority", aVarM15770a.f16775c.priority);
        C3746h.f17881f = aVarM15770a.f16775c.priority;
        int i11 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
        if (i11 < C3746h.f17852af) {
            C3746h.f17852af = i11;
        }
        m15775e();
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public void m15789d() {
        try {
            synchronized (this.f16762k) {
                try {
                    Iterator<a> it = this.f16757f.iterator();
                    while (it.hasNext()) {
                        it.next().m15802a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public int m15791e(Message message) {
        Messenger messenger;
        a aVarM15770a;
        LocationClientOption locationClientOption;
        if (message == null || (messenger = message.replyTo) == null || (aVarM15770a = m15770a(messenger)) == null || (locationClientOption = aVarM15770a.f16775c) == null) {
            return 1000;
        }
        return locationClientOption.scanSpan;
    }

    /* JADX INFO: renamed from: e */
    private void m15775e() throws Throwable {
        m15776f();
        m15789d();
        m15777g();
    }

    /* JADX INFO: renamed from: d */
    public int m15788d(Message message) {
        Messenger messenger;
        a aVarM15770a;
        if (message == null || (messenger = message.replyTo) == null || (aVarM15770a = m15770a(messenger)) == null || aVarM15770a.f16775c == null) {
            return 1;
        }
        return C3746h.f17881f;
    }

    /* JADX INFO: renamed from: d */
    public void m15790d(BDLocation bDLocation) {
        m15786c(bDLocation);
    }

    /* JADX INFO: renamed from: a */
    public static C3649b m15771a() {
        return b.f16779a;
    }

    /* JADX INFO: renamed from: a */
    public void m15778a(Bundle bundle, int i10) {
        synchronized (this.f16762k) {
            Iterator<a> it = this.f16757f.iterator();
            while (it.hasNext()) {
                try {
                    a next = it.next();
                    next.m15795a(i10, bundle);
                    if (next.f16776d > 4) {
                        it.remove();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15779a(Message message) {
        if (message == null || message.replyTo == null) {
            return;
        }
        f16752c = System.currentTimeMillis();
        this.f16754a = true;
        C3718f.m16318a().m16359i();
        m15772a(new a(message));
        m15775e();
        if (this.f16770s) {
            m15773a("start");
            this.f16756e = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15780a(BDLocation bDLocation) {
        m15784b(bDLocation);
    }

    /* JADX INFO: renamed from: a */
    private void m15772a(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.f16762k) {
            try {
                if (m15770a(aVar.f16774b) != null) {
                    aVar.m15794a(14);
                } else {
                    this.f16757f.add(aVar);
                    aVar.m15794a(13);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15773a(String str) {
        Intent intent = new Intent("com.baidu.location.flp.log");
        intent.setPackage("com.baidu.baidulocationdemo");
        intent.putExtra("data", str);
        intent.putExtra("pack", C3738b.f17688e);
        intent.putExtra(MapItem.KEY_CLICK_TAG, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        ServiceC3747f.getServiceContext().sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m15781a(boolean z10) {
        this.f16754a = z10;
        f16753d = z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public void m15783b(Message message) {
        synchronized (this.f16762k) {
            try {
                a aVarM15770a = m15770a(message.replyTo);
                if (aVarM15770a != null) {
                    this.f16757f.remove(aVarM15770a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3668u.m16062a().m16065c();
        m15775e();
        if (this.f16770s) {
            m15773a("stop");
            this.f16756e = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m15782b() {
        synchronized (this.f16762k) {
            try {
                ArrayList<a> arrayList = this.f16757f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            } catch (Throwable unused) {
            }
        }
        this.f16760i = null;
        m15775e();
    }

    /* JADX INFO: renamed from: com.baidu.location.b.b$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f16773a;

        /* JADX INFO: renamed from: b */
        public Messenger f16774b;

        /* JADX INFO: renamed from: c */
        public LocationClientOption f16775c = new LocationClientOption();

        /* JADX INFO: renamed from: d */
        public int f16776d = 0;

        /* JADX INFO: renamed from: e */
        public int f16777e;

        public a(Message message) {
            this.f16773a = null;
            this.f16774b = null;
            this.f16777e = 1;
            this.f16774b = message.replyTo;
            this.f16777e = message.arg1;
            this.f16773a = message.getData().getString("packName");
            this.f16775c.prodName = message.getData().getString("prodName");
            C3738b.m16430a().m16436a(this.f16775c.prodName, this.f16773a);
            this.f16775c.coorType = message.getData().getString("coorType");
            this.f16775c.addrType = message.getData().getString("addrType");
            this.f16775c.enableSimulateGps = message.getData().getBoolean("enableSimulateGps", false);
            C3746h.f17887l = C3746h.f17887l || this.f16775c.enableSimulateGps;
            if (!C3746h.f17880e.equals("all")) {
                C3746h.f17880e = this.f16775c.addrType;
            }
            this.f16775c.openGps = message.getData().getBoolean("openGPS");
            this.f16775c.scanSpan = message.getData().getInt("scanSpan");
            this.f16775c.timeOut = message.getData().getInt("timeOut");
            this.f16775c.priority = message.getData().getInt("priority");
            this.f16775c.location_change_notify = message.getData().getBoolean("location_change_notify");
            this.f16775c.mIsNeedDeviceDirect = message.getData().getBoolean("needDirect", false);
            this.f16775c.isNeedAltitude = message.getData().getBoolean("isneedaltitude", false);
            this.f16775c.isNeedNewVersionRgc = message.getData().getBoolean("isneednewrgc", false);
            C3746h.f17883h = C3746h.f17883h || this.f16775c.isNeedNewVersionRgc;
            C3746h.f17882g = C3746h.f17882g || message.getData().getBoolean("isneedaptag", false);
            C3746h.f17884i = C3746h.f17884i || message.getData().getBoolean("isneedaptagd", false);
            C3746h.f17811R = message.getData().getFloat("autoNotifyLocSensitivity", 0.5f);
            int i10 = message.getData().getInt("wfnum", C3746h.f17871ay);
            float f10 = message.getData().getFloat("wfsm", C3746h.f17821aA);
            int i11 = message.getData().getInt("gnmcon", C3746h.f17823aC);
            double d10 = message.getData().getDouble("gnmcrm", C3746h.f17822aB);
            int i12 = message.getData().getInt("iupl", 1);
            C3746h.f17838aR = message.getData().getInt("ct", 10);
            C3746h.f17839aS = message.getData().getInt("suci", 3);
            C3746h.f17841aU = message.getData().getDoubleArray("cgs");
            C3746h.f17842aV = message.getData().getInt("ums", 1);
            C3746h.f17840aT = message.getData().getInt("smn", 40);
            if (i12 <= 0) {
                C3746h.f17837aQ = 0;
            } else if (C3746h.f17837aQ == -1) {
                C3746h.f17837aQ = 1;
            }
            if (message.getData().getInt("opetco", 1) == 0) {
                C3746h.f17843aW = 0;
            }
            if (message.getData().getInt("lpcs", C3746h.f17844aX) == 0) {
                C3746h.f17844aX = 0;
            }
            if (i11 == 1) {
                C3746h.f17823aC = 1;
            }
            if (d10 > C3746h.f17822aB) {
                C3746h.f17822aB = d10;
            }
            C3746h.f17870ax = C3746h.f17870ax || message.getData().getBoolean("ischeckper", false);
            boolean z10 = message.getData().getBoolean("isEnableBeidouMode", false);
            if (Build.VERSION.SDK_INT >= 28) {
                C3746h.f17845aY = C3746h.f17845aY || z10;
            }
            if (i10 > C3746h.f17871ay) {
                C3746h.f17871ay = i10;
            }
            if (f10 > C3746h.f17821aA) {
                C3746h.f17821aA = f10;
            }
            int i13 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
            if (i13 < C3746h.f17852af) {
                C3746h.f17852af = i13;
            }
            int i14 = message.getData().getInt("autoNotifyMaxInterval", 0);
            if (i14 >= C3746h.f17816W) {
                C3746h.f17816W = i14;
            }
            int i15 = message.getData().getInt("autoNotifyMinDistance", 0);
            if (i15 >= C3746h.f17818Y) {
                C3746h.f17818Y = i15;
            }
            int i16 = message.getData().getInt("autoNotifyMinTimeInterval", 0);
            if (i16 >= C3746h.f17817X) {
                C3746h.f17817X = i16;
            }
            LocationClientOption locationClientOption = this.f16775c;
            if (locationClientOption.mIsNeedDeviceDirect || locationClientOption.isNeedAltitude) {
                C3668u.m16062a().m16063a(this.f16775c.mIsNeedDeviceDirect);
                C3668u.m16062a().m16064b();
            }
            C3649b.this.f16755b = C3649b.this.f16755b || this.f16775c.isNeedAltitude;
            if (message.getData().getInt("hpdts", C3746h.f17824aD) == 1) {
                C3746h.f17824aD = 1;
            } else {
                C3746h.f17824aD = 0;
            }
            if (message.getData().getInt("oldts", C3746h.f17825aE) == 1) {
                C3746h.f17825aE = 1;
            } else {
                C3746h.f17825aE = 0;
            }
            int i17 = message.getData().getInt("onic", C3746h.f17826aF);
            if (i17 == 0) {
                C3746h.f17826aF = i17;
            }
            int i18 = message.getData().getInt("nlcs", C3746h.f17827aG);
            if (i18 == 1) {
                C3746h.f17827aG = i18;
            }
            C3746h.f17828aH = message.getData().getFloat("ncsr", C3746h.f17828aH);
            C3746h.f17829aI = message.getData().getFloat("cscr", C3746h.f17829aI);
            C3746h.f17830aJ = message.getData().getInt("cls", C3746h.f17830aJ);
            int[] intArray = message.getData().getIntArray("ocs");
            C3746h.f17831aK = intArray;
            C3746h.f17832aL = C3746h.m16476a(intArray);
            C3746h.f17833aM = message.getData().getInt("topCellNumber");
            C3746h.f17834aN = message.getData().getInt("locStrLength");
            C3746h.f17835aO = message.getData().getInt("hils");
            C3718f.m16318a().m16339a((WifiInfo) null, message.getData().getString("connectBssid", null));
        }

        /* JADX INFO: renamed from: a */
        private double m15792a(boolean z10, BDLocation bDLocation, BDLocation bDLocation2) {
            double d10;
            double latitude;
            double longitude;
            double latitude2;
            double longitude2;
            double dM16461a;
            double[] dArrCoorEncrypt;
            double[] dArrCoorEncrypt2;
            if (z10) {
                if (!TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                    if (TextUtils.equals("wgs84", bDLocation.getCoorType())) {
                        dArrCoorEncrypt = new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                    } else {
                        if (TextUtils.equals("bd09", bDLocation.getCoorType())) {
                            dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        } else {
                            dArrCoorEncrypt2 = TextUtils.equals("bd09ll", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02) : new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                        }
                        dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
                    }
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                    d10 = dArrCoorEncrypt[0];
                    bDLocation.setLongitude(d10);
                    bDLocation.setTime(C3746h.m16466a());
                    bDLocation.setCoorType("wgs84");
                } else if (TextUtils.equals("bd09", bDLocation2.getCoorType())) {
                    double[] dArrCoorEncrypt3 = Jni.coorEncrypt(bDLocation2.getLongitude(), bDLocation2.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    double[] dArrCoorEncrypt4 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    latitude = dArrCoorEncrypt3[1];
                    longitude = dArrCoorEncrypt3[0];
                    latitude2 = dArrCoorEncrypt4[1];
                    longitude2 = dArrCoorEncrypt4[0];
                    dM16461a = C3746h.m16461a(latitude, longitude, latitude2, longitude2);
                }
                dM16461a = C3746h.m16461a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            } else if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                latitude = bDLocation2.getLatitude();
                longitude = bDLocation2.getLongitude();
                latitude2 = bDLocation.getLatitude();
                longitude2 = bDLocation.getLongitude();
                dM16461a = C3746h.m16461a(latitude, longitude, latitude2, longitude2);
            } else {
                double[] dArrCoorEncrypt5 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), "gcj2wgs");
                bDLocation.setLatitude(dArrCoorEncrypt5[1]);
                d10 = dArrCoorEncrypt5[0];
                bDLocation.setLongitude(d10);
                bDLocation.setTime(C3746h.m16466a());
                bDLocation.setCoorType("wgs84");
                dM16461a = C3746h.m16461a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            }
            bDLocation2.setDisToRealLocation(dM16461a);
            if (bDLocation != null) {
                bDLocation2.setReallLocation(bDLocation);
            }
            return dM16461a;
        }

        /* JADX INFO: renamed from: b */
        private BDLocation m15799b() {
            BDLocation bDLocationM16308h = C3716d.m16239a().m16308h();
            if (bDLocationM16308h == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM16308h.getLongitude(), bDLocationM16308h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            double[] dArrCoorEncrypt2 = Jni.coorEncrypt(dArrCoorEncrypt[0], dArrCoorEncrypt[1], this.f16775c.coorType);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt2[0]);
            bDLocation.setLatitude(dArrCoorEncrypt2[1]);
            bDLocation.setTime(C3746h.m16466a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType(this.f16775c.coorType);
            return bDLocation;
        }

        /* JADX INFO: renamed from: c */
        private BDLocation m15800c() {
            BDLocation bDLocationM16308h = C3716d.m16239a().m16308h();
            if (bDLocationM16308h == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationM16308h.getLongitude(), bDLocationM16308h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt[0]);
            bDLocation.setLatitude(dArrCoorEncrypt[1]);
            bDLocation.setTime(C3746h.m16466a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType("gcj02");
            return bDLocation;
        }

        /* JADX INFO: renamed from: a */
        private int m15793a(double d10) {
            if (d10 >= 0.0d && d10 <= 10.0d) {
                return 0;
            }
            if (d10 <= 10.0d || d10 > 100.0d) {
                return (d10 <= 100.0d || d10 > 200.0d) ? 3 : 2;
            }
            return 1;
        }

        /* JADX INFO: renamed from: a */
        public int m15801a(int i10, boolean z10, BDLocation bDLocation) {
            double dM15792a;
            if (i10 == 100) {
                if (z10) {
                    BDLocation bDLocationM15799b = m15799b();
                    if (bDLocationM15799b == null) {
                        return 3;
                    }
                    m15792a(true, bDLocationM15799b, bDLocation);
                    return 3;
                }
                BDLocation bDLocationM15800c = m15800c();
                if (bDLocationM15800c == null) {
                    return 3;
                }
                m15792a(false, bDLocationM15800c, bDLocation);
                return 3;
            }
            if (i10 == 200 || i10 == 300) {
                return 1;
            }
            if (i10 != 400) {
                return i10 == 500 ? 1 : 0;
            }
            if (z10) {
                BDLocation bDLocationM15799b2 = m15799b();
                if (bDLocationM15799b2 == null) {
                    return -1;
                }
                dM15792a = m15792a(true, bDLocationM15799b2, bDLocation);
            } else {
                BDLocation bDLocationM15800c2 = m15800c();
                if (bDLocationM15800c2 == null) {
                    return -1;
                }
                dM15792a = m15792a(false, bDLocationM15800c2, bDLocation);
            }
            return m15793a(dM15792a);
        }

        /* JADX INFO: renamed from: a */
        public void m15802a() {
            if (this.f16775c.location_change_notify) {
                m15794a(C3746h.f17873b ? 54 : 55);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m15794a(int i10) {
            Message messageObtain = Message.obtain((Handler) null, i10);
            try {
                Messenger messenger = this.f16774b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f16776d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f16776d++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m15795a(int i10, Bundle bundle) {
            Message messageObtain = Message.obtain((Handler) null, i10);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f16774b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f16776d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f16776d++;
                }
                e10.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        private void m15796a(int i10, String str, BDLocation bDLocation) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(str, bDLocation);
            bundle.setClassLoader(BDLocation.class.getClassLoader());
            Message messageObtain = Message.obtain((Handler) null, i10);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f16774b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f16776d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f16776d++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m15803a(BDLocation bDLocation) {
            m15804a(bDLocation, 21);
        }

        /* JADX INFO: renamed from: a */
        public void m15804a(BDLocation bDLocation, int i10) {
            int iM15801a;
            String str;
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            if (i10 == 21) {
                m15796a(27, "locStr", bDLocation2);
            }
            String str2 = this.f16775c.coorType;
            if (str2 != null && !str2.equals("gcj02")) {
                double longitude = bDLocation2.getLongitude();
                double latitude = bDLocation2.getLatitude();
                if (longitude != Double.MIN_VALUE && latitude != Double.MIN_VALUE) {
                    if ((bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("gcj02")) || bDLocation2.getCoorType() == null) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.f16775c.coorType);
                        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
                        str = this.f16775c.coorType;
                    } else if (bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("wgs84") && !this.f16775c.coorType.equals("bd09ll")) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, "wgs842mc");
                        bDLocation2.setLongitude(dArrCoorEncrypt2[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt2[1]);
                        str = "wgs84mc";
                    }
                    bDLocation2.setCoorType(str);
                }
                if (!C3746h.f17887l && bDLocation2.getMockGpsStrategy() > 0) {
                    iM15801a = m15801a(bDLocation2.getMockGpsStrategy(), true, bDLocation2);
                    bDLocation2.setMockGpsProbability(iM15801a);
                }
            } else if (!C3746h.f17887l && bDLocation2.getMockGpsStrategy() > 0) {
                iM15801a = m15801a(bDLocation2.getMockGpsStrategy(), false, bDLocation2);
                bDLocation2.setMockGpsProbability(iM15801a);
            }
            m15796a(i10, "locStr", bDLocation2);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15786c(BDLocation bDLocation) {
        Address addressM16005a = C3663p.m15989c().m16005a(bDLocation);
        String strM16011f = C3663p.m15989c().m16011f();
        List<Poi> listM16012g = C3663p.m15989c().m16012g();
        PoiRegion poiRegionM16013h = C3663p.m15989c().m16013h();
        if (addressM16005a != null) {
            bDLocation.setAddr(addressM16005a);
        }
        if (strM16011f != null) {
            bDLocation.setLocationDescribe(strM16011f);
        }
        if (listM16012g != null) {
            bDLocation.setPoiList(listM16012g);
        }
        if (poiRegionM16013h != null) {
            bDLocation.setPoiRegion(poiRegionM16013h);
        }
        m15780a(bDLocation);
        C3663p.m15989c().m16008c(bDLocation);
    }

    /* JADX INFO: renamed from: c */
    public String m15785c() {
        StringBuilder sb2;
        StringBuffer stringBuffer = new StringBuffer(256);
        if (this.f16757f.isEmpty()) {
            sb2 = new StringBuilder("&prod=");
        } else {
            String string = stringBuffer.toString();
            try {
                a aVar = this.f16757f.get(0);
                String str = aVar.f16775c.prodName;
                if (str != null) {
                    stringBuffer.append(str);
                }
                if (aVar.f16773a != null) {
                    stringBuffer.append(SystemInfoUtil.COLON);
                    stringBuffer.append(aVar.f16773a);
                    stringBuffer.append("|");
                }
                if (string != null && !string.equals("")) {
                    return "&prod=".concat(string);
                }
                return "&prod=" + C3738b.f17689f + SystemInfoUtil.COLON + C3738b.f17688e;
            } catch (Exception unused) {
                sb2 = new StringBuilder("&prod=");
            }
        }
        sb2.append(C3738b.f17689f);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(C3738b.f17688e);
        return sb2.toString();
    }
}
