package com.baidu.location.p070b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p069a.C3645a;
import com.baidu.location.p071c.C3674a;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p071c.C3723k;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3746h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3660m {

    /* JADX INFO: renamed from: d */
    public static String f17195d;

    /* JADX INFO: renamed from: e */
    public a f17199e;

    /* JADX INFO: renamed from: a */
    public C3723k f17196a = null;

    /* JADX INFO: renamed from: b */
    public C3674a f17197b = null;

    /* JADX INFO: renamed from: c */
    public HashSet<String> f17198c = null;

    /* JADX INFO: renamed from: g */
    private boolean f17201g = true;

    /* JADX INFO: renamed from: h */
    private boolean f17202h = true;

    /* JADX INFO: renamed from: i */
    private boolean f17203i = false;

    /* JADX INFO: renamed from: j */
    private long f17204j = 0;

    /* JADX INFO: renamed from: f */
    final Handler f17200f = new b();

    /* JADX INFO: renamed from: k */
    private String f17205k = null;

    /* JADX INFO: renamed from: l */
    private String f17206l = null;

    /* JADX INFO: renamed from: m */
    private boolean f17207m = false;

    /* JADX INFO: renamed from: n */
    private long f17208n = 0;

    /* JADX INFO: renamed from: o */
    private int f17209o = 0;

    /* JADX INFO: renamed from: com.baidu.location.b.m$b */
    public class b extends Handler {
        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (ServiceC3747f.isServing) {
                int i10 = message.what;
                if (i10 == 21) {
                    AbstractC3660m.this.mo15945a(message);
                } else if (i10 == 62 || i10 == 63) {
                    AbstractC3660m.this.mo15944a();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX INFO: renamed from: a */
    public String m15943a(String str) {
        C3723k c3723k;
        String strM16365o;
        if (this.f17205k == null) {
            this.f17205k = C3645a.m15737b(ServiceC3747f.getServiceContext());
        }
        if (this.f17206l == null) {
            this.f17206l = C3645a.m15738c(ServiceC3747f.getServiceContext());
        }
        C3674a c3674a = this.f17197b;
        if (c3674a == null || !c3674a.m16113a()) {
            this.f17197b = C3718f.m16318a().m16356f();
        }
        C3723k c3723k2 = this.f17196a;
        if (c3723k2 == null || !c3723k2.m16402b()) {
            this.f17196a = C3718f.m16318a().m16368r();
        }
        Location locationM16307g = C3716d.m16239a().m16310j() ? C3716d.m16239a().m16307g() : null;
        C3674a c3674a2 = this.f17197b;
        if ((c3674a2 == null || c3674a2.m16117d() || this.f17197b.m16116c()) && (((c3723k = this.f17196a) == null || c3723k.m16399a() == 0) && locationM16307g == null)) {
            return null;
        }
        String strM15946b = m15946b();
        if (C3658k.m15917a().m15928d() == -2) {
            strM15946b = strM15946b + "&imo=1";
        }
        int iM16478b = C3746h.m16478b(ServiceC3747f.getServiceContext());
        if (iM16478b >= 0) {
            String str2 = strM15946b + "&lmd=" + iM16478b;
            if (Build.VERSION.SDK_INT < 28 || this.f17207m) {
                strM15946b = str2;
            } else {
                this.f17207m = true;
                try {
                    if (ServiceC3747f.getServiceContext().getPackageManager().hasSystemFeature("android.hardware.wifi.rtt")) {
                        strM15946b = str2.concat("&rtt=1");
                    } else {
                        strM15946b = str2;
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        C3723k c3723k3 = this.f17196a;
        if ((c3723k3 == null || c3723k3.m16399a() == 0) && (strM16365o = C3718f.m16318a().m16365o()) != null) {
            strM15946b = strM16365o + strM15946b;
        }
        if (C3718f.m16318a().m16363m()) {
            strM15946b = strM15946b + "&wf_freq=1";
        }
        String str3 = strM15946b;
        if (!this.f17202h) {
            return C3746h.m16467a(this.f17197b, this.f17196a, locationM16307g, str3, 0);
        }
        this.f17202h = false;
        return C3746h.m16468a(this.f17197b, this.f17196a, locationM16307g, str3, 0, true);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo15944a();

    /* JADX INFO: renamed from: a */
    public abstract void mo15945a(Message message);

    /* JADX INFO: renamed from: b */
    public String m15946b() {
        String strM15785c = C3649b.m15771a().m15785c();
        String strConcat = C3718f.m16318a().m16362l() ? "&cn=32" : String.format(Locale.CHINA, "&cn=%d", Integer.valueOf(C3718f.m16318a().m16357g()));
        if (System.currentTimeMillis() - this.f17208n > 60000) {
            this.f17208n = System.currentTimeMillis();
            String strM16484c = C3746h.m16484c();
            if (!TextUtils.isEmpty(strM16484c)) {
                strConcat = strConcat + "&qcip6c=" + strM16484c;
            }
        }
        if (this.f17201g) {
            this.f17201g = false;
        } else if (!this.f17203i) {
            String strM16108e = C3673z.m16108e();
            if (strM16108e != null) {
                strConcat = strConcat.concat(strM16108e);
            }
            this.f17203i = true;
        }
        return strConcat + strM15785c;
    }

    /* JADX INFO: renamed from: com.baidu.location.b.m$a */
    public static class a extends AbstractC3744f {

        /* JADX INFO: renamed from: a */
        private long f17210a;

        /* JADX INFO: renamed from: b */
        private int f17211b;

        public a() {
            this.f17767el = new HashMap();
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append("os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            stringBuffer.append("&prod=");
            stringBuffer.append(C3738b.f17688e);
            stringBuffer.append("&resid=12&mapver=");
            String str = C3738b.f17692i;
            if (str == null) {
                str = "";
            }
            stringBuffer.append(str);
            stringBuffer.append(C3746h.m16490e(ServiceC3747f.getServiceContext()));
            stringBuffer.append("&cu=");
            stringBuffer.append(C3738b.m16430a().m16437b());
            stringBuffer.append("&error=");
            stringBuffer.append(this.f17211b);
            if (this.f17210a > 0) {
                stringBuffer.append("&tm=");
                stringBuffer.append(this.f17210a);
            }
            this.f17767el.put("info", Jni.encodeTp4(stringBuffer.toString()));
            this.f17767el.put("qt", "monitor");
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15756a(boolean z10) {
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.m$c */
    public class c extends AbstractC3744f {

        /* JADX INFO: renamed from: a */
        String f17213a = null;

        /* JADX INFO: renamed from: b */
        String f17214b = null;

        /* JADX INFO: renamed from: c */
        long f17215c = 0;

        /* JADX INFO: renamed from: d */
        long f17216d = 0;

        /* JADX INFO: renamed from: e */
        long f17217e = 0;

        public c() {
            this.f17767el = new HashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            r12 = r11.f17765ej;
         */
        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo15756a(boolean z10) {
            String strM15950b;
            BDLocation bDLocation;
            Message messageObtainMessage;
            if (!z10 || strM15950b == null) {
                Message messageObtainMessage2 = AbstractC3660m.this.f17200f.obtainMessage(63);
                messageObtainMessage2.obj = "HttpStatus error";
                messageObtainMessage2.sendToTarget();
            } else {
                try {
                    AbstractC3660m.f17195d = strM15950b;
                    if (strM15950b.contains("enc3")) {
                        strM15950b = C3746h.m16488d(strM15950b);
                    } else if (strM15950b.contains("enc") && C3661n.m15948a().m15951b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM15950b);
                            if (jSONObject.has("enc")) {
                                strM15950b = C3661n.m15948a().m15950b(jSONObject.getString("enc"));
                            }
                        } catch (Exception unused) {
                        }
                    }
                    int iOptInt = 1;
                    if (strM15950b.contains("net_loc_save")) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(strM15950b);
                            JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                            if (jSONObject3 != null && jSONObject3.has("net_loc_save")) {
                                iOptInt = jSONObject3.optInt("net_loc_save", 1);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strM15950b);
                        bDLocation.getLocType();
                        if (C3746h.m16496h(ServiceC3747f.getServiceContext()) && bDLocation.getLocType() == 161) {
                            bDLocation.setLocType(160);
                            bDLocation.setRadius(2000.0f);
                        }
                        if (bDLocation.getLocType() == 161) {
                            C3658k.m15917a().m15925a(strM15950b);
                        }
                        if (C3668u.m16062a().m16066d()) {
                            bDLocation.setDirection(C3668u.m16062a().m16067e());
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(0);
                    }
                    this.f17213a = null;
                    if (bDLocation.getLocType() == 0 && bDLocation.getLatitude() == Double.MIN_VALUE && bDLocation.getLongitude() == Double.MIN_VALUE) {
                        messageObtainMessage = AbstractC3660m.this.f17200f.obtainMessage(63);
                        messageObtainMessage.obj = "HttpStatus error";
                    } else {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f17216d) / 1000;
                        if (jCurrentTimeMillis < 0) {
                            jCurrentTimeMillis = 0;
                        }
                        if (this.f17215c < 0) {
                            this.f17215c = 0L;
                        }
                        bDLocation.setDelayTime(this.f17215c + jCurrentTimeMillis);
                        messageObtainMessage = AbstractC3660m.this.f17200f.obtainMessage(21);
                        messageObtainMessage.obj = bDLocation;
                        messageObtainMessage.arg1 = iOptInt;
                    }
                    messageObtainMessage.sendToTarget();
                } catch (Exception unused3) {
                    Message messageObtainMessage3 = AbstractC3660m.this.f17200f.obtainMessage(63);
                    messageObtainMessage3.obj = "HttpStatus error";
                    messageObtainMessage3.sendToTarget();
                }
            }
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m15947a(String str, long j10) {
            this.f17214b = str;
            this.f17216d = System.currentTimeMillis();
            this.f17215c = j10;
            ExecutorService executorServiceM16082b = C3671x.m16081a().m16082b();
            if (C3746h.m16480b()) {
                m16459a(executorServiceM16082b, false, null);
            } else if (executorServiceM16082b != null) {
                m16458a(executorServiceM16082b, C3742d.f17733e);
            } else {
                m16460b(C3742d.f17733e);
            }
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            if ((C3746h.f17882g || C3746h.f17884i) && AbstractC3660m.this.f17205k != null && AbstractC3660m.this.f17206l != null) {
                this.f17214b += String.format(Locale.CHINA, "&ki=%s&sn=%s", AbstractC3660m.this.f17205k, AbstractC3660m.this.f17206l);
            }
            if (C3661n.m15948a().m15951b()) {
                this.f17214b += "&enc=2";
            }
            String strM16367q = C3718f.m16318a().m16367q();
            if (strM16367q != null) {
                this.f17773er = Jni.encodeTp4(strM16367q);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f17214b);
            this.f17214b = null;
            if (this.f17213a == null) {
                this.f17213a = C3673z.m16103b();
            }
            this.f17767el.put("bloc", strEncodeTp4);
            String str = this.f17213a;
            if (str != null) {
                this.f17767el.put("up", str);
            }
            this.f17767el.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
            this.f17774es = 0L;
        }
    }
}
