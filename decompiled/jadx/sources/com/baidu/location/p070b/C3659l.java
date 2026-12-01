package com.baidu.location.p070b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3743e;
import com.baidu.p051a.C2884a;
import com.baidu.p051a.C2886b;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: renamed from: com.baidu.location.b.l */
/* JADX INFO: loaded from: classes2.dex */
public class C3659l {

    /* JADX INFO: renamed from: a */
    private boolean f17188a;

    /* JADX INFO: renamed from: b */
    private long f17189b;

    /* JADX INFO: renamed from: c */
    private Context f17190c;

    /* JADX INFO: renamed from: d */
    private C2884a f17191d;

    /* JADX INFO: renamed from: com.baidu.location.b.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C3659l f17192a = new C3659l();
    }

    /* JADX INFO: renamed from: com.baidu.location.b.l$b */
    public static class b implements Dns {

        /* JADX INFO: renamed from: a */
        private static b f17193a;

        /* JADX INFO: renamed from: b */
        private C2884a f17194b;

        private b(C2884a c2884a) {
            this.f17194b = c2884a;
        }

        /* JADX INFO: renamed from: a */
        public static b m15940a(C2884a c2884a) {
            if (f17193a == null) {
                f17193a = new b(c2884a);
            }
            return f17193a;
        }

        @Override // okhttp3.Dns
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            String str2;
            if (!C3742d.f17729a.equals(str)) {
                return Dns.SYSTEM.lookup(str);
            }
            C2886b c2886bM12610a = this.f17194b.m12610a(str, true);
            ArrayList<String> arrayListM12633d = c2886bM12610a.m12633d();
            ArrayList<String> arrayListM12632c = c2886bM12610a.m12632c();
            if (arrayListM12633d == null || arrayListM12633d.isEmpty()) {
                str2 = (arrayListM12632c == null || arrayListM12632c.isEmpty()) ? null : arrayListM12632c.get(0);
            } else {
                str2 = "[" + arrayListM12633d.get(0) + "]";
            }
            return str2 != null ? Arrays.asList(InetAddress.getAllByName(str2)) : Dns.SYSTEM.lookup(str);
        }
    }

    private C3659l() {
        this.f17188a = true;
        this.f17189b = 0L;
    }

    /* JADX INFO: renamed from: a */
    private void m15932a(BDLocation bDLocation, Context context) {
        double longitude;
        double latitude;
        String str;
        double[] dArrCoorEncrypt = new double[2];
        String coorType = bDLocation.getCoorType();
        if ("wgs84".equals(coorType)) {
            dArrCoorEncrypt[0] = bDLocation.getLongitude();
            dArrCoorEncrypt[1] = bDLocation.getLatitude();
        } else {
            double[] dArrCoorEncrypt2 = new double[2];
            if ("bd09ll".equals(coorType)) {
                longitude = bDLocation.getLongitude();
                latitude = bDLocation.getLatitude();
                str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
            } else {
                if ("bd09".equals(coorType)) {
                    longitude = bDLocation.getLongitude();
                    latitude = bDLocation.getLatitude();
                    str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                } else {
                    dArrCoorEncrypt2[0] = bDLocation.getLongitude();
                    dArrCoorEncrypt2[1] = bDLocation.getLatitude();
                }
                dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
            }
            dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, str);
            dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
        }
        boolean zM16453a = C3743e.m16451a().m16453a(dArrCoorEncrypt[0], dArrCoorEncrypt[1]);
        try {
            this.f17189b = System.currentTimeMillis();
            SharedPreferences sharedPreferencesM16033a = C3666s.m16033a(context);
            if (sharedPreferencesM16033a != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM16033a.edit();
                editorEdit.putBoolean("IsDomestic", zM16453a);
                editorEdit.putLong("update_result_time", this.f17189b);
                editorEdit.apply();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public String m15937b(String str) {
        String str2;
        if (this.f17188a) {
            return str;
        }
        try {
            String host = new URL(str).getHost();
            if (host != null && !host.isEmpty()) {
                C2886b c2886bM12610a = this.f17191d.m12610a(host, true);
                ArrayList<String> arrayListM12633d = c2886bM12610a.m12633d();
                ArrayList<String> arrayListM12632c = c2886bM12610a.m12632c();
                if (arrayListM12633d == null || arrayListM12633d.isEmpty()) {
                    str2 = (arrayListM12632c == null || arrayListM12632c.isEmpty()) ? null : arrayListM12632c.get(0);
                } else {
                    str2 = "[" + arrayListM12633d.get(0) + "]";
                }
                return str2 != null ? str.replaceFirst(host, str2) : str;
            }
            return str;
        } catch (MalformedURLException e10) {
            e10.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: c */
    public Dns m15938c() {
        return this.f17188a ? Dns.SYSTEM : b.m15940a(this.f17191d);
    }

    /* JADX INFO: renamed from: b */
    public int m15936b() {
        return this.f17188a ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public void m15933a(Context context) {
        if (C3650c.m15807b().f17026eb == 0) {
            return;
        }
        this.f17190c = context;
        this.f17188a = C3666s.m16033a(context).getBoolean("IsDomestic", true);
        this.f17189b = C3666s.m16033a(context).getLong("update_result_time", 0L);
        if (this.f17188a) {
            C3742d.m16450a();
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList("loc.map.baidu.com"));
        C2884a c2884aM12606a = C2884a.m12606a(context);
        this.f17191d = c2884aM12606a;
        try {
            c2884aM12606a.m12613a("110001");
            this.f17191d.m12618b("nHpsFU98hcqhzFWY17Ht");
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
        this.f17191d.m12615a(true);
        this.f17191d.m12616a(true, true);
        this.f17191d.m12612a(C2884a.a.POLICY_TOLERANT);
        this.f17191d.m12614a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m15934a(BDLocation bDLocation) {
        if (C3650c.m15807b().f17026eb != 1 || bDLocation.getLongitude() == Double.MIN_VALUE || bDLocation.getLatitude() == Double.MIN_VALUE || System.currentTimeMillis() - this.f17189b <= C3650c.m15807b().f17027ec) {
            return;
        }
        m15932a(bDLocation, this.f17190c);
    }

    /* JADX INFO: renamed from: a */
    public static C3659l m15931a() {
        return a.f17192a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m15935a(String str) {
        try {
            return !this.f17188a && C3742d.f17729a.equals(new URL(str).getHost());
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
