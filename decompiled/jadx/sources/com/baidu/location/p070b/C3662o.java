package com.baidu.location.p070b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.o */
/* JADX INFO: loaded from: classes2.dex */
public class C3662o {

    /* JADX INFO: renamed from: j */
    private static long f17222j = 12000;

    /* JADX INFO: renamed from: a */
    public e f17223a;

    /* JADX INFO: renamed from: b */
    private Context f17224b;

    /* JADX INFO: renamed from: c */
    private WebView f17225c;

    /* JADX INFO: renamed from: d */
    private LocationClient f17226d;

    /* JADX INFO: renamed from: e */
    private a f17227e;

    /* JADX INFO: renamed from: f */
    private List<b> f17228f;

    /* JADX INFO: renamed from: g */
    private boolean f17229g;

    /* JADX INFO: renamed from: h */
    private long f17230h;

    /* JADX INFO: renamed from: i */
    private BDLocation f17231i;

    /* JADX INFO: renamed from: k */
    private f f17232k;

    /* JADX INFO: renamed from: l */
    private boolean f17233l;

    /* JADX INFO: renamed from: com.baidu.location.b.o$b */
    public class b {

        /* JADX INFO: renamed from: b */
        private String f17236b;

        /* JADX INFO: renamed from: c */
        private String f17237c;

        /* JADX INFO: renamed from: d */
        private long f17238d;

        public b(String str) {
            this.f17236b = null;
            this.f17237c = null;
            this.f17238d = 0L;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(C11902a.f67838w)) {
                    this.f17236b = jSONObject.getString(C11902a.f67838w);
                }
                if (jSONObject.has("callback")) {
                    this.f17237c = jSONObject.getString("callback");
                }
                if (jSONObject.has("timeout")) {
                    long j10 = jSONObject.getLong("timeout");
                    if (j10 >= 1000) {
                        long unused = C3662o.f17222j = j10;
                    }
                }
                this.f17238d = System.currentTimeMillis();
            } catch (Exception unused2) {
                this.f17236b = null;
                this.f17237c = null;
            }
        }

        /* JADX INFO: renamed from: a */
        public String m15975a() {
            return this.f17236b;
        }

        /* JADX INFO: renamed from: b */
        public String m15976b() {
            return this.f17237c;
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.o$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private static final C3662o f17239a = new C3662o();
    }

    /* JADX INFO: renamed from: com.baidu.location.b.o$d */
    public class d {
        private d() {
        }

        @JavascriptInterface
        public void sendMessage(String str) {
            if (str == null || !C3662o.this.f17229g) {
                return;
            }
            b bVar = C3662o.this.new b(str);
            if (bVar.m15975a() == null || !bVar.m15975a().equals("requestLoc") || C3662o.this.f17227e == null) {
                return;
            }
            Message messageObtainMessage = C3662o.this.f17227e.obtainMessage(1);
            messageObtainMessage.obj = bVar;
            messageObtainMessage.sendToTarget();
        }

        @JavascriptInterface
        public void showLog(String str) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.o$e */
    public class e extends BDAbstractLocationListener {
        public e() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            Message messageObtainMessage;
            String str;
            if (!C3662o.this.f17229g || bDLocation == null) {
                return;
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            int locType = bDLocation2.getLocType();
            String coorType = bDLocation2.getCoorType();
            if (locType == 61 || locType == 161 || locType == 66) {
                if (coorType != null) {
                    if (coorType.equals("gcj02")) {
                        bDLocation2 = LocationClient.getBDLocationInCoorType(bDLocation2, "gcj2wgs");
                    } else {
                        if (coorType.equals("bd09")) {
                            str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                        } else if (coorType.equals("bd09ll")) {
                            str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
                        }
                        bDLocation2 = LocationClient.getBDLocationInCoorType(LocationClient.getBDLocationInCoorType(bDLocation2, str), "gcj2wgs");
                    }
                }
                C3662o.this.f17230h = System.currentTimeMillis();
                C3662o.this.f17231i = new BDLocation(bDLocation2);
                messageObtainMessage = C3662o.this.f17227e.obtainMessage(2);
                messageObtainMessage.obj = bDLocation2;
            } else {
                messageObtainMessage = C3662o.this.f17227e.obtainMessage(5);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.o$f */
    public class f implements Runnable {
        private f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3662o.this.f17233l = false;
            C3662o.this.f17227e.obtainMessage(6).sendToTarget();
        }
    }

    private C3662o() {
        this.f17224b = null;
        this.f17226d = null;
        this.f17223a = new e();
        this.f17227e = null;
        this.f17228f = null;
        this.f17229g = false;
        this.f17230h = 0L;
        this.f17231i = null;
        this.f17232k = null;
        this.f17233l = false;
    }

    /* JADX INFO: renamed from: a */
    public void m15971a(Context context, WebView webView, LocationClient locationClient) {
        if (this.f17229g) {
            return;
        }
        this.f17224b = context;
        this.f17225c = webView;
        this.f17226d = locationClient;
        a aVar = new a(Looper.getMainLooper());
        this.f17227e = aVar;
        aVar.obtainMessage(3).sendToTarget();
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        this.f17225c.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f17225c.removeJavascriptInterface("accessibility");
        this.f17225c.removeJavascriptInterface("accessibilityTraversal");
        m15959a(this.f17225c);
        this.f17229g = true;
    }

    /* JADX INFO: renamed from: b */
    public void m15972b() {
        if (this.f17229g) {
            this.f17227e.obtainMessage(4).sendToTarget();
            this.f17229g = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3662o m15957a() {
        return c.f17239a;
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    /* JADX INFO: renamed from: a */
    private void m15959a(WebView webView) {
        webView.addJavascriptInterface(new d(), "BaiduLocAssistant");
    }

    /* JADX INFO: renamed from: com.baidu.location.b.o$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        private String m15973a(BDLocation bDLocation) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", bDLocation.getLatitude());
                jSONObject.put("longitude", bDLocation.getLongitude());
                jSONObject.put("radius", bDLocation.getRadius());
                jSONObject.put("errorcode", 1);
                if (bDLocation.hasAltitude()) {
                    jSONObject.put("altitude", bDLocation.getAltitude());
                }
                if (bDLocation.hasSpeed()) {
                    jSONObject.put(RouteGuideParams.RGKey.AssistInfo.Speed, bDLocation.getSpeed() / 3.6f);
                }
                if (bDLocation.getLocType() == 61) {
                    jSONObject.put("direction", bDLocation.getDirection());
                }
                if (bDLocation.getBuildingName() != null) {
                    jSONObject.put("buildingname", bDLocation.getBuildingName());
                }
                if (bDLocation.getBuildingID() != null) {
                    jSONObject.put("buildingid", bDLocation.getBuildingID());
                }
                if (bDLocation.getFloor() != null) {
                    jSONObject.put("floor", bDLocation.getFloor());
                }
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.baidu.location.b.o$1] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string = 0;
            string = 0;
            switch (message.what) {
                case 1:
                    b bVar = (b) message.obj;
                    if (C3662o.this.f17228f != null) {
                        C3662o.this.f17228f.add(bVar);
                    }
                    if (C3662o.this.f17226d != null) {
                        if (C3662o.this.f17226d.requestLocation() != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - C3662o.this.f17230h;
                            if (C3662o.this.f17231i != null && jCurrentTimeMillis <= 10000) {
                                Message messageObtainMessage = C3662o.this.f17227e.obtainMessage(2);
                                messageObtainMessage.obj = C3662o.this.f17231i;
                                messageObtainMessage.sendToTarget();
                                return;
                            }
                        }
                        if (C3662o.this.f17233l) {
                            C3662o.this.f17227e.removeCallbacks(C3662o.this.f17232k);
                            C3662o.this.f17233l = false;
                        }
                        if (C3662o.this.f17232k == null) {
                            C3662o c3662o = C3662o.this;
                            c3662o.f17232k = new f();
                        }
                        C3662o.this.f17227e.postDelayed(C3662o.this.f17232k, C3662o.f17222j);
                        C3662o.this.f17233l = true;
                        return;
                    }
                    return;
                case 2:
                    m15974a(m15973a((BDLocation) message.obj));
                    return;
                case 3:
                    List list = C3662o.this.f17228f;
                    C3662o c3662o2 = C3662o.this;
                    if (list == null) {
                        c3662o2.f17228f = new ArrayList();
                    } else {
                        c3662o2.f17228f.clear();
                    }
                    C3662o.this.f17226d.registerLocationListener(C3662o.this.f17223a);
                    return;
                case 4:
                    if (C3662o.this.f17228f != null) {
                        C3662o.this.f17228f.clear();
                        C3662o.this.f17228f = null;
                    }
                    C3662o.this.f17226d.unRegisterLocationListener(C3662o.this.f17223a);
                    C3662o.this.f17230h = 0L;
                    C3662o.this.f17231i = null;
                    if (C3662o.this.f17232k != null && C3662o.this.f17233l) {
                        C3662o.this.f17227e.removeCallbacks(C3662o.this.f17232k);
                    }
                    C3662o.this.f17233l = false;
                    C3662o.this.f17225c.removeJavascriptInterface("BaiduLocAssistant");
                    return;
                case 5:
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("errorcode", 0);
                        string = jSONObject.toString();
                        break;
                    } catch (Exception unused) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                case 6:
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("errorcode", 2);
                        string = jSONObject2.toString();
                        break;
                    } catch (Exception unused2) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            m15974a(string);
        }

        /* JADX INFO: renamed from: a */
        private void m15974a(String str) {
            if (C3662o.this.f17233l) {
                C3662o.this.f17227e.removeCallbacks(C3662o.this.f17232k);
                C3662o.this.f17233l = false;
            }
            if (C3662o.this.f17228f == null || C3662o.this.f17228f.size() <= 0) {
                return;
            }
            Iterator it = C3662o.this.f17228f.iterator();
            while (it.hasNext()) {
                try {
                    b bVar = (b) it.next();
                    if (bVar.m15976b() != null) {
                        C3662o.this.f17225c.loadUrl("javascript:" + bVar.m15976b() + "('" + str + "')");
                    }
                    it.remove();
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }
}
