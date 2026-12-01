package com.baidu.location.p070b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.p069a.C3645a;
import com.baidu.location.p071c.C3674a;
import com.baidu.location.p071c.C3715c;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p071c.C3723k;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3746h;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.hjq.permissions.Permission;
import com.zijun.voicelib.llm.LlmConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3654g {

    /* JADX INFO: renamed from: s */
    private static char[] f17074s = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.".toCharArray();

    /* JADX INFO: renamed from: a */
    String f17075a;

    /* JADX INFO: renamed from: b */
    String f17076b;

    /* JADX INFO: renamed from: d */
    private Context f17078d;

    /* JADX INFO: renamed from: e */
    private TelephonyManager f17079e;

    /* JADX INFO: renamed from: g */
    private WifiManager f17081g;

    /* JADX INFO: renamed from: i */
    private String f17083i;

    /* JADX INFO: renamed from: j */
    private String f17084j;

    /* JADX INFO: renamed from: k */
    private LocationClientOption f17085k;

    /* JADX INFO: renamed from: l */
    private a f17086l;

    /* JADX INFO: renamed from: n */
    private String f17088n;

    /* JADX INFO: renamed from: o */
    private String f17089o;

    /* JADX INFO: renamed from: p */
    private boolean f17090p;

    /* JADX INFO: renamed from: f */
    private C3674a f17080f = new C3674a();

    /* JADX INFO: renamed from: h */
    private C3723k f17082h = null;

    /* JADX INFO: renamed from: m */
    private String f17087m = null;

    /* JADX INFO: renamed from: c */
    b f17077c = new b();

    /* JADX INFO: renamed from: q */
    private String f17091q = null;

    /* JADX INFO: renamed from: r */
    private long f17092r = 0;

    /* JADX INFO: renamed from: t */
    private boolean f17093t = false;

    /* JADX INFO: renamed from: u */
    private long f17094u = 0;

    /* JADX INFO: renamed from: v */
    private boolean f17095v = false;

    /* JADX INFO: renamed from: com.baidu.location.b.g$a */
    public interface a {
        void onReceiveLocation(BDLocation bDLocation);
    }

    /* JADX INFO: renamed from: com.baidu.location.b.g$c */
    public class c {

        /* JADX INFO: renamed from: a */
        public String f17105a;

        /* JADX INFO: renamed from: b */
        public int f17106b;

        public c(String str, int i10) {
            this.f17105a = str;
            this.f17106b = i10;
        }
    }

    public C3654g(Context context, LocationClientOption locationClientOption, a aVar, String str, boolean z10) {
        StringBuilder sb2;
        String str2;
        this.f17078d = null;
        this.f17079e = null;
        this.f17081g = null;
        this.f17083i = null;
        this.f17084j = null;
        this.f17088n = null;
        this.f17089o = null;
        this.f17075a = null;
        this.f17076b = null;
        this.f17090p = false;
        Context applicationContext = context.getApplicationContext();
        this.f17078d = applicationContext;
        try {
            C3746h.f17869aw = applicationContext.getPackageName();
        } catch (Exception unused) {
        }
        this.f17090p = true;
        this.f17085k = new LocationClientOption(locationClientOption);
        this.f17086l = aVar;
        this.f17075a = this.f17078d.getPackageName();
        this.f17076b = null;
        try {
            this.f17079e = (TelephonyManager) this.f17078d.getSystemService("phone");
            this.f17081g = (WifiManager) this.f17078d.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
        } catch (Exception unused2) {
        }
        if (this.f17085k.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
            C3718f.m16318a().m16342a(this.f17078d);
        }
        this.f17084j = "&" + this.f17075a + "&null";
        try {
            this.f17076b = LBSAuthManager.getInstance(this.f17078d).getCUID();
        } catch (Throwable unused3) {
            this.f17076b = null;
            this.f17079e = null;
            this.f17081g = null;
        }
        if (this.f17076b != null) {
            C3746h.f17889n = "" + this.f17076b;
            sb2 = new StringBuilder("&prod=");
            sb2.append(this.f17085k.prodName);
            sb2.append(SystemInfoUtil.COLON);
            sb2.append(this.f17075a);
            sb2.append("|&cu=");
            sb2.append(this.f17076b);
            str2 = "&coor=";
        } else {
            sb2 = new StringBuilder("&prod=");
            sb2.append(this.f17085k.prodName);
            sb2.append(SystemInfoUtil.COLON);
            sb2.append(this.f17075a);
            str2 = "|&im=null&coor=";
        }
        sb2.append(str2);
        sb2.append(locationClientOption.getCoorType());
        this.f17083i = sb2.toString();
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&fw=9.643&sdk=9.643&lt=1&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=12");
        locationClientOption.getAddrType();
        if (locationClientOption.getAddrType() != null && locationClientOption.getAddrType().equals("all")) {
            this.f17083i += "&addr=allj2";
            if (locationClientOption.isNeedNewVersionRgc) {
                stringBuffer.append("&adtp=n2");
            }
        }
        if (locationClientOption.isNeedAptag || locationClientOption.isNeedAptagd) {
            this.f17083i += "&sema=";
            if (locationClientOption.isNeedAptag) {
                this.f17083i += "aptag|";
            }
            if (locationClientOption.isNeedAptagd) {
                this.f17083i += "aptagd2|";
            }
            this.f17088n = C3645a.m15737b(this.f17078d);
            this.f17089o = C3645a.m15738c(this.f17078d);
        }
        stringBuffer.append("&first=1");
        if (z10) {
            stringBuffer.append("&state=fore");
        }
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        this.f17083i += stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m15840a(int i10) {
        String strConcat;
        String strM16341a;
        C3674a c3674a;
        try {
            C3674a c3674aM16335a = C3718f.m16318a().m16335a(this.f17080f, this.f17079e);
            this.f17080f = c3674aM16335a;
            strConcat = (c3674aM16335a == null || !c3674aM16335a.m16115b()) ? null : C3718f.m16318a().m16348b(this.f17080f);
            try {
                if (!TextUtils.isEmpty(strConcat) && (c3674a = this.f17080f) != null && c3674a.f17407n != null) {
                    strConcat = strConcat + this.f17080f.f17407n;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strConcat = null;
        }
        try {
            this.f17082h = null;
            if (!m15846a(this.f17081g) || this.f17085k.priority == 4) {
                strM16341a = null;
            } else {
                this.f17082h = new C3723k(this.f17081g.getScanResults(), 0L);
                strM16341a = C3718f.m16318a().m16341a(this.f17082h, i10, m15866h(), this.f17093t, C3646a.m15746a().f16716b);
                try {
                    LocationClientOption locationClientOption = this.f17085k;
                    if (locationClientOption != null && locationClientOption.isOnceLocation()) {
                        this.f17081g.startScan();
                    }
                } catch (Exception unused3) {
                }
            }
        } catch (Exception unused4) {
        }
        if (strConcat == null && strM16341a == null) {
            this.f17087m = null;
            return null;
        }
        if (strM16341a != null) {
            strConcat = strConcat == null ? strM16341a : strConcat.concat(strM16341a);
        }
        if (strConcat == null) {
            return null;
        }
        this.f17087m = strConcat;
        if (this.f17083i != null) {
            this.f17087m += this.f17083i;
        }
        m15857j();
        return strConcat + this.f17083i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m15851b(int i10) {
        LocationClientOption locationClientOption = this.f17085k;
        if (locationClientOption == null || !locationClientOption.isOnceLocation()) {
            return;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLocType(i10);
        bDLocation.setLocationID(Jni.en1(this.f17075a + ";" + this.f17076b + ";" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()))));
        a aVar = this.f17086l;
        if (aVar != null) {
            aVar.onReceiveLocation(bDLocation);
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m15856i() {
        if (C3646a.m15746a().f16718d == 0) {
            return false;
        }
        SharedPreferences sharedPreferences = this.f17078d.getApplicationContext().getSharedPreferences("cuidRelate", 0);
        if (!sharedPreferences.contains("isInstalled")) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (!C3746h.m16481b(this.f17078d, "com.baidu.map.location")) {
                editorEdit.putInt("isInstalled", 0);
                return false;
            }
            editorEdit.putInt("isInstalled", 1);
            editorEdit.apply();
        } else if (sharedPreferences.getInt("isInstalled", -1) == 0) {
            return false;
        }
        return sharedPreferences.getInt("cuidoc", 1) != 0 && (System.currentTimeMillis() - sharedPreferences.getLong("reqtime", 0L)) / 1000 >= sharedPreferences.getLong("cuidfreq", 60L) && C3746h.m16478b(this.f17078d) >= 2 && m15846a(this.f17081g) && this.f17082h.m16399a() > 3;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0067  */
    /* JADX INFO: renamed from: j */
    private void m15857j() {
        String strM16471a;
        if (!m15856i()) {
            this.f17093t = false;
            return;
        }
        this.f17093t = true;
        C3723k c3723k = this.f17082h;
        if (c3723k == null) {
            strM16471a = null;
        } else if (c3723k.m16399a() >= 10) {
            String strM16341a = C3718f.m16318a().m16341a(this.f17082h, 9, m15866h(), this.f17093t, C3646a.m15746a().f16716b);
            if (TextUtils.isEmpty(strM16341a)) {
                strM16471a = null;
            } else {
                strM16471a = C3746h.m16471a(strM16341a.getBytes(), false);
            }
        } else {
            C3718f c3718fM16318a = C3718f.m16318a();
            C3723k c3723k2 = this.f17082h;
            String strM16341a2 = c3718fM16318a.m16341a(c3723k2, c3723k2.m16399a(), m15866h(), this.f17093t, C3646a.m15746a().f16716b);
            if (TextUtils.isEmpty(strM16341a2)) {
                strM16471a = null;
            } else {
                strM16471a = C3746h.m16471a(strM16341a2.getBytes(), false);
            }
        }
        String strM15842a = m15842a(m15858k());
        String strM16471a2 = TextUtils.isEmpty(strM15842a) ? null : C3746h.m16471a(strM15842a.getBytes(), false);
        if (TextUtils.isEmpty(strM16471a)) {
            this.f17093t = false;
        } else {
            this.f17087m += "&swf5=" + strM16471a;
            this.f17093t = true;
        }
        if (TextUtils.isEmpty(strM16471a2)) {
            return;
        }
        this.f17087m += "&hwf5=" + strM16471a2;
        this.f17093t = true;
    }

    /* JADX INFO: renamed from: k */
    private List<WifiConfiguration> m15858k() {
        try {
            WifiManager wifiManager = this.f17081g;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15861c() {
        int i10;
        if (this.f17087m == null) {
            int iM16493g = C3746h.m16493g(this.f17078d);
            if (iM16493g == -1) {
                i10 = 69;
            } else if (iM16493g == -2) {
                i10 = 70;
            } else {
                i10 = iM16493g == 0 ? 71 : 62;
            }
            if (!m15847a(this.f17085k)) {
                m15851b(i10);
                return;
            }
        }
        if (m15847a(this.f17085k)) {
            C3715c c3715cM16225a = C3715c.m16225a();
            String strM16230b = c3715cM16225a.m16230b(c3715cM16225a.m16233c());
            C3715c.m16225a().m16231b();
            if (strM16230b == null) {
                m15851b(62);
                return;
            }
            this.f17087m = strM16230b + this.f17083i + "&per_c=1";
        }
        if (this.f17090p) {
            if (this.f17078d != null) {
                C3652e.m15824a().m15832a(this.f17078d);
                this.f17087m += C3652e.m15824a().m15834b();
            }
            String strM15741b = C3645a.m15736a().m15741b();
            if (strM15741b != null) {
                this.f17087m += "&ak=" + strM15741b + "&aks=lbs_locsdk";
            }
            String str = this.f17087m + "&cnloc=" + C3659l.m15931a().m15936b();
            this.f17087m = str;
            this.f17077c.m15872a(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m15862d() {
        if ((this.f17081g.isWifiEnabled() || this.f17081g.isScanAlwaysAvailable()) && this.f17085k.priority != 4) {
            C3718f.m16318a().m16336a(0);
        }
        if (C3746h.m16463a(this.f17078d, Permission.ACCESS_FINE_LOCATION) == 1) {
            C3718f.m16318a().m16356f();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m15863e() {
        C3718f.m16318a().m16353c();
    }

    /* JADX INFO: renamed from: f */
    public void m15864f() {
        C3718f.m16318a().m16354d();
    }

    /* JADX INFO: renamed from: g */
    public String m15865g() {
        WifiInfo connectionInfo;
        if (this.f17081g == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f17092r > 1000 && (connectionInfo = this.f17081g.getConnectionInfo()) != null) {
            this.f17091q = connectionInfo.getBSSID();
            this.f17092r = jCurrentTimeMillis;
        }
        return this.f17091q;
    }

    /* JADX INFO: renamed from: h */
    public String m15866h() {
        try {
            String strM15865g = m15865g();
            String strReplace = strM15865g != null ? strM15865g.replace(SystemInfoUtil.COLON, "") : null;
            if (strReplace == null || strReplace.length() == 12) {
                return new String(strReplace);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public String m15860b() {
        try {
            return m15840a(15);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private Object m15839a(Object obj, String str) throws Exception {
        return obj.getClass().getField(str).get(obj);
    }

    /* JADX INFO: renamed from: a */
    private String m15842a(List<WifiConfiguration> list) {
        ArrayList<c> arrayList;
        int iIntValue;
        int i10 = 0;
        if (list == null || list.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (WifiConfiguration wifiConfiguration : list) {
                String str = wifiConfiguration.SSID;
                try {
                    iIntValue = ((Integer) m15839a(wifiConfiguration, "numAssociation")).intValue();
                } catch (Throwable unused) {
                    iIntValue = 0;
                }
                if (iIntValue > 0 && !TextUtils.isEmpty(str)) {
                    arrayList.add(new c(str, iIntValue));
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList, new Comparator<c>() { // from class: com.baidu.location.b.g.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(c cVar, c cVar2) {
                    int i11 = cVar.f17106b;
                    int i12 = cVar2.f17106b;
                    if (i11 > i12) {
                        return -1;
                    }
                    return i11 == i12 ? 0 : 1;
                }
            });
        }
        StringBuffer stringBuffer = new StringBuffer(200);
        for (c cVar : arrayList) {
            stringBuffer.append(cVar.f17105a);
            stringBuffer.append(SystemInfoUtil.COMMA);
            stringBuffer.append(cVar.f17106b);
            stringBuffer.append("|");
            i10++;
            if (i10 == 4) {
                break;
            }
        }
        if (arrayList.size() >= 5) {
            stringBuffer.append(((c) arrayList.get(4)).f17105a);
            stringBuffer.append(SystemInfoUtil.COMMA);
            stringBuffer.append(((c) arrayList.get(4)).f17106b);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m15859a() {
        m15860b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15845a(String str) {
        String[] strArrSplit;
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("content");
            String string = jSONObject.has("ideocfre") ? jSONObject.getString("ideocfre") : null;
            if (TextUtils.isEmpty(string) || !string.contains("|") || (strArrSplit = string.split("\\|")) == null || strArrSplit.length < 2) {
                return;
            }
            int i10 = Integer.parseInt(strArrSplit[0]);
            long j10 = Long.parseLong(strArrSplit[1]);
            SharedPreferences.Editor editorEdit = this.f17078d.getSharedPreferences("cuidRelate", 0).edit();
            editorEdit.putInt("cuidoc", i10);
            editorEdit.putLong("cuidfreq", j10);
            editorEdit.apply();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15846a(WifiManager wifiManager) {
        try {
            return wifiManager.isWifiEnabled() || wifiManager.isScanAlwaysAvailable();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m15847a(LocationClientOption locationClientOption) {
        return locationClientOption != null && locationClientOption.isOnceLocation() && C3746h.m16496h(this.f17078d);
    }

    /* JADX INFO: renamed from: com.baidu.location.b.g$b */
    public class b extends AbstractC3744f {

        /* JADX INFO: renamed from: b */
        LocationManager f17098b;

        /* JADX INFO: renamed from: c */
        a f17099c;

        /* JADX INFO: renamed from: a */
        String f17097a = null;

        /* JADX INFO: renamed from: d */
        boolean f17100d = false;

        /* JADX INFO: renamed from: com.baidu.location.b.g$b$a */
        public class a implements LocationListener {
            private a() {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                b.this.m15871c();
                b.this.f17100d = true;
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i10, Bundle bundle) {
            }
        }

        public b() {
            this.f17767el = new HashMap();
        }

        /* JADX INFO: renamed from: b */
        private void m15870b() {
            try {
                this.f17098b = (LocationManager) C3654g.this.f17078d.getSystemService("location");
                a aVar = new a();
                this.f17099c = aVar;
                LocationManager locationManager = this.f17098b;
                if (locationManager != null) {
                    try {
                        locationManager.requestLocationUpdates("network", 1000L, LlmConfig.TEMPERATURE_MIN, aVar, Looper.getMainLooper());
                    } catch (SecurityException e10) {
                        e10.printStackTrace();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m15871c() {
            LocationManager locationManager;
            a aVar = this.f17099c;
            if (aVar == null || (locationManager = this.f17098b) == null) {
                return;
            }
            try {
                locationManager.removeUpdates(aVar);
            } catch (Exception unused) {
            }
        }

        /* JADX WARN: Code duplicated, block: B:36:0x009e A[Catch: Exception -> 0x0019, TryCatch #2 {Exception -> 0x0019, blocks: (B:6:0x000c, B:8:0x0014, B:24:0x0062, B:26:0x006a, B:29:0x0078, B:33:0x008f, B:34:0x0092, B:36:0x009e, B:37:0x00a3, B:32:0x0089, B:38:0x00ea, B:23:0x005a, B:11:0x001c, B:18:0x003d, B:13:0x0024, B:15:0x002f, B:19:0x0040, B:21:0x0056), top: B:50:0x000c, inners: #0, #1 }] */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
        
            r6 = r5.f17765ej;
         */
        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo15756a(boolean z10) {
            String strM15950b;
            BDLocation bDLocation;
            String str;
            C3654g c3654g;
            if (!z10 || strM15950b == null) {
                C3654g.this.m15851b(63);
            } else {
                try {
                    if (strM15950b.contains("enc3")) {
                        strM15950b = C3746h.m16488d(strM15950b);
                    } else if (strM15950b.contains("\"enc\"")) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM15950b);
                            if (jSONObject.has("enc")) {
                                strM15950b = C3661n.m15948a().m15950b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strM15950b);
                        C3654g.this.m15845a(strM15950b);
                        if (!C3654g.this.f17085k.isOnceLocation()) {
                            m15868a(bDLocation);
                        }
                    } catch (Exception unused) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(63);
                    }
                    if (bDLocation.getLocType() == 161) {
                        boolean zEquals = "wgs84".equals(bDLocation.getCoorType());
                        C3654g c3654g2 = C3654g.this;
                        if (zEquals) {
                            if (c3654g2.f17085k.coorType.equals("bd09")) {
                                str = "wgs84mc";
                            }
                            c3654g = C3654g.this;
                            if (c3654g.m15847a(c3654g.f17085k)) {
                                bDLocation.setLocType(160);
                            }
                            C3659l.m15931a().m15934a(bDLocation);
                            bDLocation.setLocationID(Jni.en1(C3654g.this.f17075a + ";" + C3654g.this.f17076b + ";" + bDLocation.getTime()));
                            bDLocation.setRoadLocString(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, null, null);
                            C3654g.this.f17095v = true;
                            C3654g.this.f17086l.onReceiveLocation(bDLocation);
                        } else {
                            str = c3654g2.f17085k.coorType;
                        }
                        bDLocation.setCoorType(str);
                        c3654g = C3654g.this;
                        if (c3654g.m15847a(c3654g.f17085k)) {
                            bDLocation.setLocType(160);
                        }
                        C3659l.m15931a().m15934a(bDLocation);
                        bDLocation.setLocationID(Jni.en1(C3654g.this.f17075a + ";" + C3654g.this.f17076b + ";" + bDLocation.getTime()));
                        bDLocation.setRoadLocString(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, null, null);
                        C3654g.this.f17095v = true;
                        C3654g.this.f17086l.onReceiveLocation(bDLocation);
                    } else {
                        C3654g.this.m15851b(bDLocation.getLocType());
                    }
                } catch (Exception e11) {
                    C3654g.this.m15851b(63);
                    e11.printStackTrace();
                }
            }
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
        }

        /* JADX INFO: renamed from: a */
        private void m15868a(BDLocation bDLocation) {
            try {
                if (bDLocation.hasAddr()) {
                    Address address = bDLocation.getAddress();
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(address.country);
                    stringBuffer.append(";");
                    stringBuffer.append(address.countryCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.province);
                    stringBuffer.append(";");
                    stringBuffer.append(address.city);
                    stringBuffer.append(";");
                    stringBuffer.append(address.cityCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.district);
                    stringBuffer.append(";");
                    stringBuffer.append(address.street);
                    stringBuffer.append(";");
                    stringBuffer.append(address.streetNumber);
                    stringBuffer.append(";");
                    stringBuffer.append(address.adcode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.town);
                    stringBuffer.append(";");
                    stringBuffer.append(address.townCode);
                    String strEncodeToString = Base64.encodeToString((System.currentTimeMillis() + JNISearchConst.LAYER_ID_DIVIDER + stringBuffer.toString()).getBytes("UTF-8"), 0);
                    SharedPreferences sharedPreferencesM16033a = C3666s.m16033a(C3654g.this.f17078d);
                    if (sharedPreferencesM16033a != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferencesM16033a.edit();
                        editorEdit.putString("FirstLocAddr", strEncodeToString);
                        editorEdit.apply();
                    }
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public void m15872a(String str) {
            this.f17097a = str;
            m16460b(C3742d.f17733e);
            if (C3654g.this.f17093t) {
                m15870b();
                final Timer timer = new Timer();
                timer.schedule(new TimerTask() { // from class: com.baidu.location.b.g.b.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        b bVar = b.this;
                        if (!bVar.f17100d) {
                            bVar.m15871c();
                        }
                        timer.cancel();
                        timer.purge();
                    }
                }, 10000L);
                SharedPreferences.Editor editorEdit = C3654g.this.f17078d.getSharedPreferences("cuidRelate", 0).edit();
                editorEdit.putLong("reqtime", System.currentTimeMillis());
                editorEdit.apply();
            }
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            if (C3654g.this.f17088n != null && C3654g.this.f17089o != null) {
                this.f17097a += String.format(Locale.CHINA, "&ki=%s&sn=%s", C3654g.this.f17088n, C3654g.this.f17089o);
            }
            String str = this.f17097a + "&enc=2";
            this.f17097a = str;
            String strEncodeTp4 = Jni.encodeTp4(str);
            this.f17097a = null;
            this.f17767el.put("bloc", strEncodeTp4);
            this.f17767el.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }
    }
}
