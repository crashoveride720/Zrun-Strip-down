package com.baidu.location.p070b;

import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p069a.C3645a;
import com.baidu.location.p071c.C3674a;
import com.baidu.location.p071c.C3715c;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p071c.C3723k;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3746h;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.C3050d0;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.location.b.p */
/* JADX INFO: loaded from: classes2.dex */
public class C3663p extends AbstractC3660m {

    /* JADX INFO: renamed from: h */
    public static String f17243h = "0";

    /* JADX INFO: renamed from: j */
    public static boolean f17244j = false;

    /* JADX INFO: renamed from: k */
    private static C3663p f17245k;

    /* JADX INFO: renamed from: B */
    private long f17247B;

    /* JADX INFO: renamed from: F */
    private double f17251F;

    /* JADX INFO: renamed from: G */
    private double f17252G;

    /* JADX INFO: renamed from: g */
    public AbstractC3660m.c f17274g;

    /* JADX INFO: renamed from: l */
    private boolean f17276l = true;

    /* JADX INFO: renamed from: m */
    private String f17277m = null;

    /* JADX INFO: renamed from: n */
    private BDLocation f17278n = null;

    /* JADX INFO: renamed from: o */
    private BDLocation f17279o = null;

    /* JADX INFO: renamed from: p */
    private Location f17280p = null;

    /* JADX INFO: renamed from: q */
    private C3723k f17281q = null;

    /* JADX INFO: renamed from: r */
    private C3674a f17282r = null;

    /* JADX INFO: renamed from: s */
    private HashSet<String> f17283s = null;

    /* JADX INFO: renamed from: t */
    private C3723k f17284t = null;

    /* JADX INFO: renamed from: u */
    private C3674a f17285u = null;

    /* JADX INFO: renamed from: v */
    private boolean f17286v = true;

    /* JADX INFO: renamed from: w */
    private volatile boolean f17287w = false;

    /* JADX INFO: renamed from: x */
    private boolean f17288x = false;

    /* JADX INFO: renamed from: y */
    private long f17289y = 0;

    /* JADX INFO: renamed from: z */
    private long f17290z = 0;

    /* JADX INFO: renamed from: A */
    private Address f17246A = null;

    /* JADX INFO: renamed from: C */
    private String f17248C = null;

    /* JADX INFO: renamed from: D */
    private List<Poi> f17249D = null;

    /* JADX INFO: renamed from: E */
    private PoiRegion f17250E = null;

    /* JADX INFO: renamed from: H */
    private boolean f17253H = false;

    /* JADX INFO: renamed from: I */
    private long f17254I = 0;

    /* JADX INFO: renamed from: J */
    private long f17255J = 0;

    /* JADX INFO: renamed from: K */
    private a f17256K = null;

    /* JADX INFO: renamed from: L */
    private boolean f17257L = false;

    /* JADX INFO: renamed from: M */
    private boolean f17258M = false;

    /* JADX INFO: renamed from: N */
    private boolean f17259N = true;

    /* JADX INFO: renamed from: i */
    public final Handler f17275i = new AbstractC3660m.b();

    /* JADX INFO: renamed from: O */
    private boolean f17260O = false;

    /* JADX INFO: renamed from: P */
    private boolean f17261P = false;

    /* JADX INFO: renamed from: Q */
    private b f17262Q = null;

    /* JADX INFO: renamed from: R */
    private boolean f17263R = false;

    /* JADX INFO: renamed from: S */
    private int f17264S = 0;

    /* JADX INFO: renamed from: T */
    private long f17265T = 0;

    /* JADX INFO: renamed from: U */
    private boolean f17266U = false;

    /* JADX INFO: renamed from: V */
    private String f17267V = null;

    /* JADX INFO: renamed from: W */
    private boolean f17268W = false;

    /* JADX INFO: renamed from: X */
    private boolean f17269X = false;

    /* JADX INFO: renamed from: Y */
    private boolean f17270Y = false;

    /* JADX INFO: renamed from: Z */
    private long f17271Z = 0;

    /* JADX INFO: renamed from: aa */
    private Address f17272aa = null;

    /* JADX INFO: renamed from: ab */
    private boolean f17273ab = true;

    /* JADX INFO: renamed from: com.baidu.location.b.p$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3663p f17292a;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f17292a.f17257L) {
                this.f17292a.f17257L = false;
                boolean unused = this.f17292a.f17258M;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.p$b */
    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3663p.this.f17263R) {
                C3663p.this.f17263R = false;
            }
            if (C3663p.this.f17288x) {
                C3663p.this.f17288x = false;
                C3663p.this.m16000h(null);
            }
        }
    }

    private C3663p() {
        this.f17274g = null;
        this.f17274g = new AbstractC3660m.c();
        this.f17199e = new AbstractC3660m.a();
    }

    /* JADX INFO: renamed from: c */
    private void m15990c(Message message) {
        if (!C3746h.m16485c(ServiceC3747f.getServiceContext())) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(62);
            C3649b.m15771a().m15780a(bDLocation);
            return;
        }
        if (C3746h.m16480b()) {
            Log.d("baidu_location_service", "isInforbiddenTime on request location ...");
        }
        if (message.getData().getBoolean("isWaitingLocTag", false)) {
            f17244j = true;
        }
        C3715c.m16225a().m16227a(ServiceC3747f.getServiceContext());
        int iM15788d = C3649b.m15771a().m15788d(message);
        if (iM15788d == 1) {
            m15993d(message);
            return;
        }
        if (iM15788d == 2) {
            if (C3716d.m16239a().m16310j()) {
                m15996e(message);
            }
        } else if (iM15788d == 3 || iM15788d == 4) {
            m15999g(message);
        } else {
            C3050d0.m13405a("this type %d is illegal", new Object[]{Integer.valueOf(iM15788d)});
        }
    }

    /* JADX INFO: renamed from: d */
    private void m15993d(Message message) {
        if (C3716d.m16239a().m16310j()) {
            m15996e(message);
            C3668u.m16062a().m16065c();
        } else {
            m15999g(message);
            C3668u.m16062a().m16064b();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m15996e(Message message) {
        BDLocation bDLocation = new BDLocation(C3716d.m16239a().m16306f());
        Location locationM16307g = C3716d.m16239a().m16307g();
        if (locationM16307g != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM16307g.getProvider())) {
            bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
        }
        if (locationM16307g != null) {
            bDLocation.setExtrainfo(locationM16307g.getExtras());
        }
        if (C3746h.f17880e.equals("all") || C3746h.f17882g || C3746h.f17884i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f17252G, this.f17251F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0f) {
                Address address = this.f17246A;
                if (address != null) {
                    bDLocation.setAddr(address);
                }
                String str = this.f17248C;
                if (str != null) {
                    bDLocation.setLocationDescribe(str);
                }
                List<Poi> list = this.f17249D;
                if (list != null) {
                    bDLocation.setPoiList(list);
                }
                PoiRegion poiRegion = this.f17250E;
                if (poiRegion != null) {
                    bDLocation.setPoiRegion(poiRegion);
                }
            } else {
                this.f17253H = true;
                m15999g(null);
            }
        }
        this.f17278n = bDLocation;
        this.f17279o = null;
        m15994d(bDLocation);
    }

    /* JADX INFO: renamed from: f */
    private void m15998f(Message message) {
        b bVar;
        if (!C3718f.m16318a().m16361k()) {
            m16000h(message);
            return;
        }
        this.f17288x = true;
        if (this.f17262Q == null) {
            this.f17262Q = new b();
        }
        if (this.f17263R && (bVar = this.f17262Q) != null) {
            this.f17275i.removeCallbacks(bVar);
        }
        this.f17275i.postDelayed(this.f17262Q, 3500L);
        this.f17263R = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m15999g(Message message) {
        this.f17264S = 0;
        if (!this.f17286v) {
            m15998f(message);
            this.f17255J = SystemClock.uptimeMillis();
            return;
        }
        this.f17264S = 1;
        this.f17255J = SystemClock.uptimeMillis();
        if (C3718f.m16318a().m16350b(C3746h.f17852af)) {
            m15998f(message);
        } else {
            m16000h(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX INFO: renamed from: h */
    public void m16000h(Message message) {
        Location locationM16233c;
        boolean zM16229a;
        String strConcat;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f17289y;
        if (!this.f17287w || jCurrentTimeMillis2 > 12000) {
            if (System.currentTimeMillis() - this.f17289y > 0 && System.currentTimeMillis() - this.f17289y < 1000) {
                if (this.f17278n != null) {
                    C3649b.m15771a().m15780a(this.f17278n);
                }
                m16003n();
                return;
            }
            this.f17287w = true;
            this.f17276l = m15982a(this.f17282r, this.f17283s);
            boolean zM15983a = m15983a(this.f17281q);
            boolean zM16496h = C3746h.m16496h(ServiceC3747f.getServiceContext());
            if (zM16496h) {
                locationM16233c = C3715c.m16225a().m16233c();
                zM16229a = C3715c.m16225a().m16229a(this.f17280p, locationM16233c);
            } else {
                locationM16233c = null;
                zM16229a = false;
            }
            if (!zM15983a && !this.f17276l && this.f17278n != null && !this.f17253H && !C3718f.m16318a().m16363m() && !zM16229a) {
                if (this.f17279o != null && System.currentTimeMillis() - this.f17290z > 30000) {
                    this.f17278n = this.f17279o;
                    this.f17279o = null;
                }
                if (C3668u.m16062a().m16066d()) {
                    this.f17278n.setDirection(C3668u.m16062a().m16067e());
                }
                if (this.f17278n.getLocType() == 62) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.f17265T;
                    if (jCurrentTimeMillis <= 0) {
                        jCurrentTimeMillis = 0;
                    }
                } else {
                    jCurrentTimeMillis = 0;
                }
                if (this.f17278n.getLocType() == 61 || this.f17278n.getLocType() == 161 || this.f17278n.getLocType() == 160 || (this.f17278n.getLocType() == 62 && jCurrentTimeMillis < BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS)) {
                    C3649b.m15771a().m15780a(this.f17278n);
                    m16003n();
                    return;
                }
            }
            this.f17289y = System.currentTimeMillis();
            String strM15943a = m15943a((String) null);
            this.f17261P = false;
            if (strM15943a == null) {
                this.f17261P = true;
                this.f17265T = System.currentTimeMillis();
                String[] strArrM16002m = new String[2];
                try {
                    strArrM16002m = m16002m();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (jCurrentTimeMillis3 - this.f17254I > 60000) {
                    this.f17254I = jCurrentTimeMillis3;
                }
                String strM16365o = C3718f.m16318a().m16365o();
                if (strM16365o != null) {
                    strConcat = strM16365o + m15946b() + strArrM16002m[0];
                } else {
                    strConcat = "" + m15946b() + strArrM16002m[0];
                }
                if (this.f17197b != null && C3718f.m16318a().m16348b(this.f17197b) != null) {
                    strConcat = C3718f.m16318a().m16348b(this.f17197b) + strConcat;
                }
                String strM16432a = C3738b.m16430a().m16432a(true);
                if (strM16432a != null) {
                    strConcat = strConcat.concat(strM16432a);
                }
            } else {
                strConcat = strM15943a + C3746h.m16487d(ServiceC3747f.getServiceContext());
            }
            String strM15741b = C3645a.m15736a().m15741b();
            if (strM15741b != null) {
                strConcat = strConcat + "&ak=" + strM15741b + "&aks=lbs_locsdk";
            }
            if (zM16496h) {
                String strM16230b = C3715c.m16225a().m16230b(locationM16233c);
                if (strM16230b != null) {
                    strConcat = strConcat + strM16230b + "&per_c=1";
                }
                this.f17280p = locationM16233c;
            }
            if (this.f17277m != null) {
                strConcat = strConcat + this.f17277m;
                this.f17277m = null;
            }
            String str = (strConcat + C3652e.m15824a().m15835c()) + "&cnloc=" + C3659l.m15931a().m15936b();
            long jM16347b = this.f17196a != null ? C3718f.m16318a().m16347b(this.f17196a) : 0L;
            if (str.length() > C3746h.f17834aN) {
                String[] strArrSplit = str.split("&cl_list=");
                if (strArrSplit.length == 2) {
                    String[] strArrSplit2 = strArrSplit[1].split("&", 2);
                    if (strArrSplit2.length == 2) {
                        str = strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                    } else {
                        str = strArrSplit[0] + "&cl_list=null";
                    }
                }
            }
            this.f17274g.m15947a(str, jM16347b);
            this.f17282r = this.f17197b;
            this.f17283s = this.f17198c;
            this.f17281q = this.f17196a;
            if (this.f17286v) {
                this.f17286v = false;
                if (C3718f.m16318a().m16362l() && message != null) {
                    C3649b.m15771a().m15791e(message);
                }
            }
            int i10 = this.f17264S;
            if (i10 > 0) {
                if (i10 == 2) {
                    C3718f.m16318a().m16361k();
                }
                this.f17264S = 0;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m16001l() {
        try {
            String str = null;
            String strM16036a = C3666s.m16034a().m16036a("FirstLocAddr", (String) null);
            if (strM16036a != null) {
                String[] strArrSplit = new String(Base64.decode(strM16036a.getBytes(), 0)).split(JNISearchConst.LAYER_ID_DIVIDER);
                if (strArrSplit.length == 2) {
                    this.f17271Z = Long.parseLong(strArrSplit[0]);
                    str = strArrSplit[1];
                }
                if (str != null) {
                    String[] strArrSplit2 = str.split(";");
                    if (strArrSplit2.length == 11) {
                        this.f17272aa = new Address.Builder().country(strArrSplit2[0]).countryCode(strArrSplit2[1]).province(strArrSplit2[2]).city(strArrSplit2[3]).cityCode(strArrSplit2[4]).district(strArrSplit2[5]).street(strArrSplit2[6]).streetNumber(strArrSplit2[7]).adcode(strArrSplit2[8]).town(strArrSplit2[9]).townCode(strArrSplit2[10]).build();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: m */
    private String[] m16002m() {
        boolean z10;
        String[] strArr = {"", "Location failed beacuse we can not get any loc information!"};
        StringBuffer stringBuffer = new StringBuffer("&apl=");
        int iM16462a = C3746h.m16462a(ServiceC3747f.getServiceContext());
        if (iM16462a == 1) {
            strArr[1] = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        }
        stringBuffer.append(iM16462a);
        String strM16487d = C3746h.m16487d(ServiceC3747f.getServiceContext());
        if (strM16487d.contains("per=0|0|")) {
            strArr[1] = "Location failed beacuse we can not get any loc information without any location permission!";
        }
        stringBuffer.append(strM16487d);
        stringBuffer.append("&loc=");
        int iM16478b = C3746h.m16478b(ServiceC3747f.getServiceContext());
        if (iM16478b == 0) {
            strArr[1] = "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!";
            z10 = true;
        } else {
            z10 = false;
        }
        stringBuffer.append(iM16478b);
        stringBuffer.append("&lmd=");
        int iM16478b2 = C3746h.m16478b(ServiceC3747f.getServiceContext());
        if (iM16478b2 >= 0) {
            stringBuffer.append(iM16478b2);
        }
        String strM16358h = C3718f.m16318a().m16358h();
        String strM16364n = C3718f.m16318a().m16364n();
        stringBuffer.append(strM16364n);
        stringBuffer.append(strM16358h);
        stringBuffer.append(C3746h.m16490e(ServiceC3747f.getServiceContext()));
        if (iM16462a == 1) {
            C3653f.m15837a().m15838a(62, 7, "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!");
        } else if (strM16487d.contains("per=0|0|")) {
            C3653f.m15837a().m15838a(62, 4, "Location failed beacuse we can not get any loc information without any location permission!");
        } else if (z10) {
            C3653f.m15837a().m15838a(62, 5, "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!");
        } else if (strM16358h != null && strM16364n != null && strM16358h.equals("&sim=1") && !strM16364n.equals("&wifio=1")) {
            C3653f.m15837a().m15838a(62, 6, "Location failed beacuse we can not get any loc information , you can insert a sim card or open wifi and try again!");
        } else if (!C3746h.m16496h(ServiceC3747f.getServiceContext())) {
            C3653f.m15837a().m15838a(62, 9, "Location failed beacuse we can not get any loc information!");
        }
        strArr[0] = stringBuffer.toString();
        return strArr;
    }

    /* JADX INFO: renamed from: n */
    private void m16003n() {
        this.f17287w = false;
        this.f17258M = false;
        this.f17259N = false;
        this.f17253H = false;
        m16004o();
        if (this.f17273ab) {
            this.f17273ab = false;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m16004o() {
        if (this.f17278n == null || !C3718f.m16318a().m16362l()) {
            return;
        }
        C3647aa.m15758a().m15763d();
    }

    @Override // com.baidu.location.p070b.AbstractC3660m
    /* JADX INFO: renamed from: a */
    public void mo15944a() {
        a aVar = this.f17256K;
        if (aVar != null && this.f17257L) {
            this.f17257L = false;
            this.f17275i.removeCallbacks(aVar);
        }
        if (C3716d.m16239a().m16310j()) {
            BDLocation bDLocation = new BDLocation(C3716d.m16239a().m16306f());
            Location locationM16307g = C3716d.m16239a().m16307g();
            if (locationM16307g != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM16307g.getProvider())) {
                bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationM16307g != null) {
                bDLocation.setExtrainfo(locationM16307g.getExtras());
            }
            if (C3746h.f17880e.equals("all") || C3746h.f17882g || C3746h.f17884i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f17252G, this.f17251F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address = this.f17246A;
                    if (address != null) {
                        bDLocation.setAddr(address);
                    }
                    String str = this.f17248C;
                    if (str != null) {
                        bDLocation.setLocationDescribe(str);
                    }
                    List<Poi> list = this.f17249D;
                    if (list != null) {
                        bDLocation.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f17250E;
                    if (poiRegion != null) {
                        bDLocation.setPoiRegion(poiRegion);
                    }
                }
            }
            C3649b.m15771a().m15780a(bDLocation);
        } else {
            if (this.f17258M) {
                m16003n();
                return;
            }
            if (this.f17276l || this.f17278n == null) {
                BDLocation bDLocation2 = new BDLocation();
                bDLocation2.setLocType(63);
                this.f17278n = null;
                C3649b.m15771a().m15780a(bDLocation2);
            } else {
                C3649b.m15771a().m15780a(this.f17278n);
            }
            this.f17279o = null;
        }
        m16003n();
    }

    /* JADX INFO: renamed from: b */
    public void m16007b(BDLocation bDLocation) {
        C3653f c3653fM15837a;
        int i10;
        String str;
        String strM16364n;
        BDLocation bDLocation2;
        String str2;
        new BDLocation(bDLocation);
        if (bDLocation.hasAddr()) {
            Address address = bDLocation.getAddress();
            this.f17246A = address;
            if (address != null && (str2 = address.cityCode) != null) {
                f17243h = str2;
                this.f17247B = System.currentTimeMillis();
            }
            this.f17251F = bDLocation.getLongitude();
            this.f17252G = bDLocation.getLatitude();
        }
        if (bDLocation.getLocationDescribe() != null) {
            this.f17248C = bDLocation.getLocationDescribe();
            this.f17251F = bDLocation.getLongitude();
            this.f17252G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiList() != null) {
            this.f17249D = bDLocation.getPoiList();
            this.f17251F = bDLocation.getLongitude();
            this.f17252G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiRegion() != null) {
            this.f17250E = bDLocation.getPoiRegion();
            this.f17251F = bDLocation.getLongitude();
            this.f17252G = bDLocation.getLatitude();
        }
        boolean z10 = false;
        if (C3716d.m16239a().m16310j()) {
            BDLocation bDLocation3 = new BDLocation(C3716d.m16239a().m16306f());
            Location locationM16307g = C3716d.m16239a().m16307g();
            if (locationM16307g != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM16307g.getProvider())) {
                bDLocation3.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationM16307g != null) {
                bDLocation3.setExtrainfo(locationM16307g.getExtras());
            }
            if (C3746h.f17880e.equals("all") || C3746h.f17882g || C3746h.f17884i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f17252G, this.f17251F, bDLocation3.getLatitude(), bDLocation3.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address2 = this.f17246A;
                    if (address2 != null) {
                        bDLocation3.setAddr(address2);
                    }
                    String str3 = this.f17248C;
                    if (str3 != null) {
                        bDLocation3.setLocationDescribe(str3);
                    }
                    List<Poi> list = this.f17249D;
                    if (list != null) {
                        bDLocation3.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f17250E;
                    if (poiRegion != null) {
                        bDLocation3.setPoiRegion(poiRegion);
                    }
                }
            }
            m15994d(bDLocation3);
        } else {
            if (this.f17258M) {
                float[] fArr2 = new float[2];
                BDLocation bDLocation4 = this.f17278n;
                if (bDLocation4 != null) {
                    Location.distanceBetween(bDLocation4.getLatitude(), this.f17278n.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr2);
                }
                if (fArr2[0] > 10.0f) {
                    this.f17278n = bDLocation;
                    if (!this.f17259N) {
                        this.f17259N = false;
                        C3649b.m15771a().m15780a(bDLocation);
                    }
                } else if (bDLocation.getUserIndoorState() > -1) {
                    this.f17278n = bDLocation;
                    C3649b.m15771a().m15780a(bDLocation);
                }
                m16003n();
                return;
            }
            if (bDLocation.getLocType() == 167) {
                C3653f.m15837a().m15838a(BDLocation.TypeServerError, 8, "NetWork location failed because baidu location service can not caculate the location!");
            } else if (bDLocation.getLocType() == 161) {
                int iM16478b = C3746h.m16478b(ServiceC3747f.getServiceContext());
                if (iM16478b == 0 || iM16478b == 2) {
                    C3653f.m15837a().m15838a(161, 1, "NetWork location successful, open gps will be better!");
                } else if (bDLocation.getRadius() >= 100.0f && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && (strM16364n = C3718f.m16318a().m16364n()) != null && !strM16364n.equals("&wifio=1")) {
                    C3653f.m15837a().m15838a(161, 2, "NetWork location successful, open wifi will be better!");
                }
            } else {
                int i11 = 160;
                if (bDLocation.getLocType() == 160) {
                    c3653fM15837a = C3653f.m15837a();
                    i10 = 10;
                    str = "Coarse location successful, open Accurately locate permission will be better!";
                } else if (C3746h.m16496h(ServiceC3747f.getServiceContext())) {
                    i11 = 62;
                    if (bDLocation.getLocType() == 62) {
                        c3653fM15837a = C3653f.m15837a();
                        i10 = 11;
                        str = "Coarse location failed because we can not get any loc result";
                    }
                }
                c3653fM15837a.m15838a(i11, i10, str);
            }
            this.f17279o = null;
            if (bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && (bDLocation2 = this.f17278n) != null && bDLocation2.getLocType() == 161 && "wf".equals(this.f17278n.getNetworkLocationType()) && System.currentTimeMillis() - this.f17290z < 30000) {
                this.f17279o = bDLocation;
                z10 = true;
            }
            C3649b c3649bM15771a = C3649b.m15771a();
            if (z10) {
                c3649bM15771a.m15780a(this.f17278n);
            } else {
                c3649bM15771a.m15780a(bDLocation);
                this.f17290z = System.currentTimeMillis();
            }
            if (!C3746h.m16475a(bDLocation)) {
                this.f17278n = null;
            } else if (!z10) {
                this.f17278n = bDLocation;
            }
            int iM16465a = C3746h.m16465a(AbstractC3660m.f17195d, "ssid\":\"", "\"");
            if (iM16465a == Integer.MIN_VALUE || this.f17281q == null) {
                this.f17277m = null;
            } else {
                this.f17277m = C3718f.m16318a().m16337a(iM16465a, this.f17281q);
            }
            C3718f.m16318a().m16362l();
        }
        m16003n();
    }

    /* JADX INFO: renamed from: i */
    public void m16014i() {
        if (this.f17288x) {
            m16000h(null);
            this.f17288x = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m16015j() {
        return this.f17270Y;
    }

    /* JADX INFO: renamed from: k */
    public void m16016k() {
        this.f17278n = null;
    }

    /* JADX INFO: renamed from: d */
    public void m16009d() {
        this.f17286v = true;
        this.f17287w = false;
        this.f17260O = true;
        m16001l();
    }

    /* JADX INFO: renamed from: d */
    private void m15994d(BDLocation bDLocation) {
        if (C3746h.f17887l || bDLocation.getMockGpsStrategy() <= 0) {
            C3649b.m15771a().m15780a(bDLocation);
        } else {
            C3649b.m15771a().m15786c(bDLocation);
        }
    }

    /* JADX INFO: renamed from: g */
    public List<Poi> m16012g() {
        return this.f17249D;
    }

    /* JADX INFO: renamed from: f */
    public String m16011f() {
        return this.f17248C;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C3663p m15989c() {
        try {
            if (f17245k == null) {
                f17245k = new C3663p();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f17245k;
    }

    /* JADX INFO: renamed from: c */
    public void m16008c(BDLocation bDLocation) {
        this.f17278n = new BDLocation(bDLocation);
    }

    /* JADX INFO: renamed from: e */
    public void m16010e() {
        this.f17287w = false;
        this.f17288x = false;
        this.f17258M = false;
        this.f17259N = true;
        m16016k();
        this.f17260O = false;
    }

    /* JADX INFO: renamed from: e */
    private void m15997e(BDLocation bDLocation) {
        this.f17270Y = bDLocation != null && bDLocation.isInIndoorPark();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
    /* JADX INFO: renamed from: a */
    public Address m16005a(BDLocation bDLocation) {
        Address addressBuild;
        if (C3746h.f17880e.equals("all") || C3746h.f17882g || C3746h.f17884i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f17252G, this.f17251F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            float f10 = fArr[0];
            double d10 = f10;
            Address address = this.f17246A;
            if (d10 >= 100.0d) {
                if (address == null) {
                    if (System.currentTimeMillis() - this.f17271Z < 3000) {
                        addressBuild = this.f17272aa;
                    } else {
                        addressBuild = null;
                    }
                } else if (f10 < 1000.0d) {
                    addressBuild = new Address.Builder().country(this.f17246A.country).countryCode(this.f17246A.countryCode).province(this.f17246A.province).city(this.f17246A.city).cityCode(this.f17246A.cityCode).district(this.f17246A.district).adcode(this.f17246A.adcode).town(this.f17246A.town).townCode(this.f17246A.townCode).build();
                } else {
                    addressBuild = null;
                }
                this.f17248C = null;
                this.f17249D = null;
                this.f17250E = null;
                this.f17253H = true;
                this.f17275i.post(new Runnable() { // from class: com.baidu.location.b.p.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C3663p.this.m15999g(null);
                    }
                });
                return addressBuild;
            }
            if (address != null) {
                return address;
            }
        }
        return null;
    }

    @Override // com.baidu.location.p070b.AbstractC3660m
    /* JADX INFO: renamed from: a */
    public void mo15945a(Message message) {
        a aVar = this.f17256K;
        if (aVar != null && this.f17257L) {
            this.f17257L = false;
            this.f17275i.removeCallbacks(aVar);
        }
        BDLocation bDLocation = (BDLocation) message.obj;
        int i10 = message.arg1;
        if (bDLocation != null && bDLocation.getLocType() == 161) {
            m15986b(bDLocation.getTraffic());
            m15997e(bDLocation);
            if (i10 == 1) {
                C3652e.m15824a().m15833a(bDLocation, "gcj02", null);
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 167 && this.f17261P) {
            bDLocation.setLocType(62);
        }
        if (!this.f17266U && bDLocation != null && bDLocation.getLocType() == 161) {
            String cityCode = bDLocation.getCityCode();
            if (!TextUtils.isEmpty(cityCode)) {
                C3666s.m16034a().m16039b("mapcity", cityCode);
                C3650c.m15807b().m15816a(cityCode);
                this.f17266U = true;
            }
        }
        if (bDLocation != null) {
            C3659l.m15931a().m15934a(bDLocation);
        }
        m16007b(bDLocation);
    }

    /* JADX INFO: renamed from: a */
    private boolean m15981a(C3674a c3674a, C3674a c3674a2) {
        if (c3674a2 == c3674a) {
            return false;
        }
        if (c3674a2 == null || c3674a == null) {
            return true;
        }
        return !c3674a.m16114a(c3674a2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m15982a(C3674a c3674a, HashSet<String> hashSet) {
        C3674a c3674aM16356f = C3718f.m16318a().m16356f();
        this.f17197b = c3674aM16356f;
        boolean zM15981a = m15981a(c3674a, c3674aM16356f);
        if (C3746h.f17827aG == 0) {
            return zM15981a;
        }
        boolean z10 = zM15981a || C3718f.m16318a().m16345a(c3674a, this.f17197b);
        HashSet<String> hashSetM16352c = C3718f.m16318a().m16352c(this.f17197b);
        this.f17198c = hashSetM16352c;
        return z10 || m15984a(hashSet, hashSetM16352c);
    }

    /* JADX INFO: renamed from: a */
    private boolean m15983a(C3723k c3723k) {
        C3723k c3723kM16368r = C3718f.m16318a().m16368r();
        this.f17196a = c3723kM16368r;
        if (c3723k == c3723kM16368r) {
            return false;
        }
        if (c3723kM16368r == null || c3723k == null) {
            return true;
        }
        return !C3718f.m16318a().m16346a(this.f17196a, c3723k, C3746h.f17821aA);
    }

    /* JADX INFO: renamed from: a */
    private boolean m15984a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        if ((hashSet == null || hashSet.isEmpty()) && (hashSet2 == null || hashSet2.isEmpty())) {
            return false;
        }
        if (hashSet == null || hashSet.isEmpty() || hashSet2 == null || hashSet2.isEmpty()) {
            return true;
        }
        int size = hashSet.size();
        Iterator<String> it = hashSet.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (hashSet2.contains(it.next())) {
                i10++;
            }
        }
        return ((float) i10) < ((float) size) * C3746h.f17828aH;
    }

    /* JADX INFO: renamed from: b */
    public void m16006b(Message message) {
        if (this.f17260O) {
            m15990c(message);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15986b(String str) {
        this.f17269X = str != null && "subway".equals(str.toLowerCase());
    }

    /* JADX INFO: renamed from: h */
    public PoiRegion m16013h() {
        return this.f17250E;
    }
}
