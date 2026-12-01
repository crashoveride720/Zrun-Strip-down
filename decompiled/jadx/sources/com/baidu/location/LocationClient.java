package com.baidu.location;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.p069a.C3645a;
import com.baidu.location.p070b.C3646a;
import com.baidu.location.p070b.C3654g;
import com.baidu.location.p070b.C3662o;
import com.baidu.location.p071c.C3715c;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p075e.C3746h;
import com.baidu.p055ar.auth.FeatureCodes;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationClient implements C3654g.a {
    public static final int CONNECT_HOT_SPOT_FALSE = 0;
    public static final int CONNECT_HOT_SPOT_TRUE = 1;
    public static final int CONNECT_HOT_SPOT_UNKNOWN = -1;

    /* JADX INFO: renamed from: I */
    private static boolean f16635I = false;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION = 10;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_GPS = 1;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_WIFI = 2;
    public static final int LOC_DIAGNOSTIC_TYPE_COARSE_FAIL = 11;
    public static final int LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN = 9;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_LOC_PERMISSION = 4;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_NET = 3;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CLOSE_FLYMODE = 7;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_INSERT_SIMCARD_OR_OPEN_WIFI = 6;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_OPEN_PHONE_LOC_SWITCH = 5;
    public static final int LOC_DIAGNOSTIC_TYPE_SERVER_FAIL = 8;

    /* JADX INFO: renamed from: x */
    private static String f16636x;

    /* JADX INFO: renamed from: A */
    private Boolean f16637A;

    /* JADX INFO: renamed from: B */
    private Boolean f16638B;

    /* JADX INFO: renamed from: C */
    private Boolean f16639C;

    /* JADX INFO: renamed from: D */
    private boolean f16640D;

    /* JADX INFO: renamed from: E */
    private C3654g f16641E;

    /* JADX INFO: renamed from: F */
    private boolean f16642F;

    /* JADX INFO: renamed from: G */
    private boolean f16643G;

    /* JADX INFO: renamed from: H */
    private boolean f16644H;

    /* JADX INFO: renamed from: J */
    private String f16645J;

    /* JADX INFO: renamed from: K */
    private ServiceConnection f16646K;

    /* JADX INFO: renamed from: c */
    private LocationClientOption f16649c;

    /* JADX INFO: renamed from: d */
    private LocationClientOption f16650d;

    /* JADX INFO: renamed from: f */
    private Context f16652f;

    /* JADX INFO: renamed from: h */
    private HandlerC3638a f16654h;

    /* JADX INFO: renamed from: i */
    private final Messenger f16655i;

    /* JADX INFO: renamed from: w */
    private String f16669w;

    /* JADX INFO: renamed from: a */
    private long f16647a = 0;

    /* JADX INFO: renamed from: b */
    private String f16648b = null;

    /* JADX INFO: renamed from: e */
    private boolean f16651e = false;

    /* JADX INFO: renamed from: g */
    private Messenger f16653g = null;

    /* JADX INFO: renamed from: j */
    private ArrayList<BDLocationListener> f16656j = null;

    /* JADX INFO: renamed from: k */
    private ArrayList<BDAbstractLocationListener> f16657k = null;

    /* JADX INFO: renamed from: l */
    private BDLocation f16658l = null;

    /* JADX INFO: renamed from: m */
    private BDLocation f16659m = null;

    /* JADX INFO: renamed from: n */
    private boolean f16660n = false;

    /* JADX INFO: renamed from: o */
    private boolean f16661o = false;

    /* JADX INFO: renamed from: p */
    private boolean f16662p = false;

    /* JADX INFO: renamed from: q */
    private RunnableC3639b f16663q = null;

    /* JADX INFO: renamed from: r */
    private boolean f16664r = false;

    /* JADX INFO: renamed from: s */
    private final Object f16665s = new Object();

    /* JADX INFO: renamed from: t */
    private long f16666t = 0;

    /* JADX INFO: renamed from: u */
    private long f16667u = 0;

    /* JADX INFO: renamed from: v */
    private String f16668v = null;

    /* JADX INFO: renamed from: y */
    private boolean f16670y = false;

    /* JADX INFO: renamed from: z */
    private boolean f16671z = true;

    /* JADX INFO: renamed from: com.baidu.location.LocationClient$a */
    public static class HandlerC3638a extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference<LocationClient> f16674a;

        public HandlerC3638a(Looper looper, LocationClient locationClient) {
            super(looper);
            this.f16674a = new WeakReference<>(locationClient);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            LocationClient locationClient = this.f16674a.get();
            if (locationClient == null) {
                return;
            }
            int i10 = message.what;
            if (i10 == 21) {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                if (!locationClient.f16643G && locationClient.f16642F && bDLocation.getLocType() == 66) {
                    return;
                }
                if (!locationClient.f16643G && locationClient.f16642F) {
                    locationClient.f16643G = true;
                    return;
                }
                if (!locationClient.f16643G) {
                    locationClient.f16643G = true;
                }
                locationClient.m15688a(message, 21);
                return;
            }
            try {
                if (i10 == 303) {
                    Bundle data2 = message.getData();
                    int i11 = data2.getInt("loctype");
                    int i12 = data2.getInt("diagtype");
                    byte[] byteArray = data2.getByteArray("diagmessage");
                    if (i11 <= 0 || i12 <= 0 || byteArray == null || locationClient.f16657k == null) {
                        return;
                    }
                    Iterator it = locationClient.f16657k.iterator();
                    while (it.hasNext()) {
                        ((BDAbstractLocationListener) it.next()).onLocDiagnosticMessage(i11, i12, new String(byteArray, "UTF-8"));
                    }
                    return;
                }
                if (i10 == 406) {
                    Bundle data3 = message.getData();
                    byte[] byteArray2 = data3.getByteArray("mac");
                    String str = byteArray2 != null ? new String(byteArray2, "UTF-8") : null;
                    int i13 = data3.getInt("hotspot", -1);
                    if (locationClient.f16657k != null) {
                        Iterator it2 = locationClient.f16657k.iterator();
                        while (it2.hasNext()) {
                            ((BDAbstractLocationListener) it2.next()).onConnectHotSpotMessage(str, i13);
                        }
                        return;
                    }
                    return;
                }
                if (i10 == 701) {
                    locationClient.m15698b((BDLocation) message.obj);
                    return;
                }
                if (i10 == 1300) {
                    locationClient.m15704c(message);
                    return;
                }
                if (i10 == 1400) {
                    locationClient.m15709d(message);
                    return;
                }
                if (i10 == 54) {
                    if (locationClient.f16649c.location_change_notify) {
                        locationClient.f16664r = true;
                        return;
                    }
                    return;
                }
                if (i10 == 55) {
                    if (locationClient.f16649c.location_change_notify) {
                        locationClient.f16664r = false;
                        return;
                    }
                    return;
                }
                if (i10 == 703) {
                    Bundle data4 = message.getData();
                    int i14 = data4.getInt("id", 0);
                    if (i14 > 0) {
                        locationClient.m15686a(i14, (Notification) data4.getParcelable("notification"));
                        return;
                    }
                    return;
                }
                if (i10 == 704) {
                    locationClient.m15694a(message.getData().getBoolean("removenotify"));
                    return;
                }
                switch (i10) {
                    case 1:
                        locationClient.m15684a();
                        break;
                    case 2:
                        locationClient.m15696b();
                        break;
                    case 3:
                        locationClient.m15687a(message);
                        break;
                    case 4:
                        locationClient.m15713e();
                        break;
                    case 5:
                        locationClient.m15697b(message);
                        break;
                    case 6:
                        locationClient.m15714e(message);
                        break;
                    default:
                        super.handleMessage(message);
                        break;
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.LocationClient$b */
    public class RunnableC3639b implements Runnable {
        private RunnableC3639b() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x004b A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:24:0x0055, B:26:0x005b, B:27:0x0065, B:30:0x007f, B:16:0x0036, B:18:0x003e, B:28:0x007d), top: B:33:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:24:0x0055, B:26:0x005b, B:27:0x0065, B:30:0x007f, B:16:0x0036, B:18:0x003e, B:28:0x007d), top: B:33:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x005b A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:24:0x0055, B:26:0x005b, B:27:0x0065, B:30:0x007f, B:16:0x0036, B:18:0x003e, B:28:0x007d), top: B:33:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:24:0x0055, B:26:0x005b, B:27:0x0065, B:30:0x007f, B:16:0x0036, B:18:0x003e, B:28:0x007d), top: B:33:0x0007 }] */
        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            LocationClient locationClient;
            synchronized (LocationClient.this.f16665s) {
                try {
                    LocationClient.this.f16662p = false;
                    if (LocationClient.this.f16653g != null && LocationClient.this.f16655i != null) {
                        if (LocationClient.this.f16656j != null && LocationClient.this.f16656j.size() >= 1) {
                            z10 = LocationClient.this.f16661o;
                            locationClient = LocationClient.this;
                            if (z10) {
                                if (locationClient.f16663q == null) {
                                    LocationClient locationClient2 = LocationClient.this;
                                    locationClient2.f16663q = locationClient2.new RunnableC3639b();
                                }
                                LocationClient.this.f16654h.postDelayed(LocationClient.this.f16663q, LocationClient.this.f16649c.scanSpan);
                            } else {
                                locationClient.f16654h.obtainMessage(4).sendToTarget();
                            }
                        } else if (LocationClient.this.f16657k != null && LocationClient.this.f16657k.size() >= 1) {
                            z10 = LocationClient.this.f16661o;
                            locationClient = LocationClient.this;
                            if (z10) {
                                if (locationClient.f16663q == null) {
                                    LocationClient locationClient3 = LocationClient.this;
                                    locationClient3.f16663q = locationClient3.new RunnableC3639b();
                                }
                                LocationClient.this.f16654h.postDelayed(LocationClient.this.f16663q, LocationClient.this.f16649c.scanSpan);
                            } else {
                                locationClient.f16654h.obtainMessage(4).sendToTarget();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.LocationClient$c */
    public class C3640c extends Thread {
        private C3640c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (LocationClient.this.f16650d.isOnceLocation()) {
                    C3715c.m16225a().m16232b(LocationClient.this.f16652f);
                }
                C3645a.m15736a().m15743d();
                if (LocationClient.this.f16639C.booleanValue()) {
                    if (LocationClient.this.f16641E == null) {
                        C3718f.m16318a().m16349b();
                        LocationClient.this.f16641E = new C3654g(LocationClient.this.f16652f, LocationClient.this.f16650d, LocationClient.this, null, false);
                    }
                    LocationClient locationClient = LocationClient.this;
                    locationClient.f16645J = locationClient.f16641E.m15865g();
                    if (LocationClient.this.f16650d.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
                        LocationClient.this.f16641E.m15862d();
                        LocationClient.this.f16641E.m15863e();
                    }
                }
                LocationClient.this.f16654h.obtainMessage(1).sendToTarget();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public LocationClient(Context context) throws Exception {
        this.f16649c = new LocationClientOption();
        this.f16650d = new LocationClientOption();
        this.f16652f = null;
        Boolean bool = Boolean.FALSE;
        this.f16637A = bool;
        this.f16638B = bool;
        this.f16639C = Boolean.TRUE;
        this.f16641E = null;
        this.f16642F = false;
        this.f16643G = false;
        this.f16644H = false;
        this.f16645J = null;
        this.f16646K = new ServiceConnection() { // from class: com.baidu.location.LocationClient.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                LocationClient.this.f16653g = new Messenger(iBinder);
                if (LocationClient.this.f16653g == null) {
                    return;
                }
                LocationClient.this.f16651e = true;
                if (LocationClient.this.f16671z) {
                    LocationClient.this.f16654h.obtainMessage(2).sendToTarget();
                    return;
                }
                try {
                    Message messageObtain = Message.obtain((Handler) null, 11);
                    messageObtain.replyTo = LocationClient.this.f16655i;
                    messageObtain.setData(LocationClient.this.m15707d());
                    LocationClient.this.f16653g.send(messageObtain);
                    LocationClient.this.f16651e = true;
                    if (LocationClient.this.f16649c != null) {
                        LocationClient.this.f16639C.getClass();
                        LocationClient.this.f16654h.obtainMessage(4).sendToTarget();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LocationClient.this.f16653g = null;
                LocationClient.this.f16651e = false;
            }
        };
        m15703c();
        this.f16652f = context;
        this.f16649c = new LocationClientOption();
        this.f16650d = new LocationClientOption();
        this.f16654h = new HandlerC3638a(Looper.getMainLooper(), this);
        this.f16655i = new Messenger(this.f16654h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15684a() {
        if (this.f16651e) {
            return;
        }
        if (this.f16639C.booleanValue()) {
            boolean zM16485c = C3746h.m16485c(this.f16652f);
            if (this.f16650d.isOnceLocation()) {
                zM16485c = true;
            }
            if (zM16485c) {
                try {
                    new Thread() { // from class: com.baidu.location.LocationClient.2
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            try {
                                if (LocationClient.this.f16641E != null) {
                                    if (C3746h.m16493g(LocationClient.this.f16652f) > 0) {
                                        LocationClient.this.f16641E.m15859a();
                                    }
                                    LocationClient.this.f16641E.m15861c();
                                }
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                    }.start();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f16650d.isOnceLocation()) {
            return;
        }
        this.f16639C = Boolean.FALSE;
        this.f16648b = this.f16652f.getPackageName();
        this.f16668v = this.f16648b + "_bdls_v2.9";
        Intent intent = new Intent(this.f16652f, (Class<?>) ServiceC3747f.class);
        try {
            intent.putExtra("debug_dev", this.f16640D);
        } catch (Exception unused2) {
        }
        if (this.f16649c == null) {
            this.f16649c = new LocationClientOption();
        }
        intent.putExtra("cache_exception", this.f16649c.isIgnoreCacheException);
        intent.putExtra("kill_process", this.f16649c.isIgnoreKillProcess);
        intent.putExtra("auth_key", f16636x);
        intent.putExtra("proxyHost", this.f16649c.mProxyHost);
        intent.putExtra("proxyPort", this.f16649c.mProxyPort);
        intent.putExtra("username", this.f16649c.mUsername);
        intent.putExtra("password", this.f16649c.mPassword);
        intent.putExtra("cuid", LBSAuthManager.getInstance(this.f16652f).getCUID());
        try {
            this.f16652f.bindService(intent, this.f16646K, 1);
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f16651e = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m15698b(BDLocation bDLocation) {
        if (this.f16671z) {
            return;
        }
        this.f16658l = bDLocation;
        if (!this.f16643G && bDLocation.getLocType() == 161) {
            this.f16642F = true;
            C3646a.m15746a().m15751a(bDLocation.getLatitude(), bDLocation.getLongitude(), bDLocation.getCoorType());
        }
        if (bDLocation == null || bDLocation.getLocType() != 161 || C3645a.m15736a().m15742c()) {
            ArrayList<BDLocationListener> arrayList = this.f16656j;
            if (arrayList != null) {
                Iterator<BDLocationListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onReceiveLocation(bDLocation);
                }
            }
            ArrayList<BDAbstractLocationListener> arrayList2 = this.f16657k;
            if (arrayList2 != null) {
                Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().onReceiveLocation(bDLocation);
                }
                return;
            }
            return;
        }
        if (this.f16659m == null) {
            BDLocation bDLocation2 = new BDLocation();
            this.f16659m = bDLocation2;
            bDLocation2.setLocType(505);
        }
        ArrayList<BDLocationListener> arrayList3 = this.f16656j;
        if (arrayList3 != null) {
            Iterator<BDLocationListener> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                it3.next().onReceiveLocation(this.f16659m);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList4 = this.f16657k;
        if (arrayList4 != null) {
            Iterator<BDAbstractLocationListener> it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                it4.next().onReceiveLocation(this.f16659m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m15704c(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        if (this.f16657k == null) {
            this.f16657k = new ArrayList<>();
        }
        if (this.f16657k.contains(bDAbstractLocationListener)) {
            return;
        }
        this.f16657k.add(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public Bundle m15707d() {
        if (this.f16649c == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("packName", this.f16648b);
        bundle.putString("prodName", this.f16649c.prodName);
        bundle.putString("coorType", this.f16649c.coorType);
        bundle.putString("addrType", this.f16649c.addrType);
        bundle.putBoolean("openGPS", this.f16649c.openGps);
        bundle.putBoolean("location_change_notify", this.f16649c.location_change_notify);
        bundle.putInt("scanSpan", this.f16649c.scanSpan);
        bundle.putBoolean("enableSimulateGps", this.f16649c.enableSimulateGps);
        bundle.putInt("timeOut", this.f16649c.timeOut);
        bundle.putInt("priority", this.f16649c.priority);
        bundle.putBoolean("map", this.f16637A.booleanValue());
        bundle.putBoolean("import", this.f16638B.booleanValue());
        bundle.putBoolean("needDirect", this.f16649c.mIsNeedDeviceDirect);
        bundle.putBoolean("isneedaptag", this.f16649c.isNeedAptag);
        bundle.putBoolean("isneedpoiregion", this.f16649c.isNeedPoiRegion);
        bundle.putBoolean("isneedregular", this.f16649c.isNeedRegular);
        bundle.putBoolean("isneedaptagd", this.f16649c.isNeedAptagd);
        bundle.putBoolean("isneedaltitude", this.f16649c.isNeedAltitude);
        bundle.putBoolean("isneednewrgc", this.f16649c.isNeedNewVersionRgc);
        bundle.putInt("autoNotifyMaxInterval", this.f16649c.m15734a());
        bundle.putInt("autoNotifyMinTimeInterval", this.f16649c.getAutoNotifyMinTimeInterval());
        bundle.putInt("autoNotifyMinDistance", this.f16649c.getAutoNotifyMinDistance());
        bundle.putFloat("autoNotifyLocSensitivity", this.f16649c.m15735b());
        bundle.putInt("wifitimeout", this.f16649c.wifiCacheTimeOut);
        bundle.putInt("wfnum", C3646a.m15746a().f16716b);
        bundle.putBoolean("ischeckper", C3646a.m15746a().f16715a);
        bundle.putFloat("wfsm", (float) C3646a.m15746a().f16717c);
        bundle.putDouble("gnmcrm", C3646a.m15746a().f16720f);
        bundle.putInt("gnmcon", C3646a.m15746a().f16721g);
        bundle.putInt("iupl", C3646a.m15746a().f16722h);
        bundle.putInt("lpcs", C3646a.m15746a().f16719e);
        bundle.putInt("hpdts", C3646a.m15746a().f16729o);
        bundle.putInt("oldts", C3646a.m15746a().f16730p);
        bundle.putInt("onic", C3646a.m15746a().f16731q);
        bundle.putInt("nlcs", C3646a.m15746a().f16732r);
        bundle.putFloat("ncsr", C3646a.m15746a().f16733s);
        bundle.putFloat("cscr", C3646a.m15746a().f16734t);
        bundle.putString("connectBssid", this.f16645J);
        bundle.putInt("cls", C3646a.m15746a().f16735u);
        bundle.putIntArray("ocs", C3646a.m15746a().f16736v);
        bundle.putInt("topCellNumber", C3646a.m15746a().f16737w);
        bundle.putInt("locStrLength", C3646a.m15746a().f16738x);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m15713e() {
        int i10;
        if (this.f16653g == null) {
            return;
        }
        int iM16493g = C3746h.m16493g(this.f16652f);
        if ((System.currentTimeMillis() - this.f16666t > 3000 || !this.f16649c.location_change_notify || this.f16661o) && iM16493g == 1) {
            if (!this.f16670y || System.currentTimeMillis() - this.f16667u > 20000 || this.f16661o) {
                Message messageObtain = Message.obtain((Handler) null, 22);
                if (this.f16661o) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isWaitingLocTag", this.f16661o);
                    this.f16661o = false;
                    messageObtain.setData(bundle);
                }
                try {
                    messageObtain.replyTo = this.f16655i;
                    this.f16653g.send(messageObtain);
                    this.f16647a = System.currentTimeMillis();
                    this.f16660n = true;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } else if (iM16493g < 1) {
            BDLocation bDLocation = new BDLocation();
            if (iM16493g == -1) {
                i10 = 69;
            } else if (iM16493g == -2) {
                i10 = 70;
            } else {
                if (iM16493g == 0) {
                    i10 = 71;
                }
                m15689a(bDLocation);
            }
            bDLocation.setLocType(i10);
            m15689a(bDLocation);
        }
        synchronized (this.f16665s) {
            try {
                LocationClientOption locationClientOption = this.f16649c;
                if (locationClientOption != null && locationClientOption.scanSpan >= 1000 && !this.f16662p) {
                    if (this.f16663q == null) {
                        this.f16663q = new RunnableC3639b();
                    }
                    this.f16654h.postDelayed(this.f16663q, this.f16649c.scanSpan);
                    this.f16662p = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m15718f() {
        LocationClientOption locationClientOption = this.f16650d;
        if (locationClientOption == null) {
            return;
        }
        C3746h.f17846aZ = locationClientOption.mProxyHost;
        C3746h.f17874ba = locationClientOption.mProxyPort;
        C3746h.f17875bb = locationClientOption.mUsername;
        C3746h.f17876bc = locationClientOption.mPassword;
    }

    /* JADX INFO: renamed from: g */
    private void m15720g() {
        LBSAuthManager.getInstance(this.f16652f.getApplicationContext()).setPrivacyMode(f16635I);
        C3645a.m15736a().m15740a(this.f16652f, f16636x);
        C3645a.m15736a().m15739a(this.f16652f);
    }

    public static BDLocation getBDLocationInCoorType(BDLocation bDLocation, String str) {
        BDLocation bDLocation2 = new BDLocation(bDLocation);
        double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), str);
        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
        return bDLocation2;
    }

    public static void setAgreePrivacy(boolean z10) {
        f16635I = z10;
    }

    public static void setKey(String str) {
        f16636x = str;
    }

    public void disableAssistantLocation() {
        C3662o.m15957a().m15972b();
    }

    public void disableLocInForeground(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("removenotify", z10);
        Message messageObtainMessage = this.f16654h.obtainMessage(704);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public void enableAssistantLocation(WebView webView) {
        C3662o.m15957a().m15971a(this.f16652f, webView, this);
    }

    public void enableLocInForeground(int i10, Notification notification) {
        if (i10 <= 0 || notification == null) {
            Log.e("baidu_location_Client", "can not startLocInForeground if the param is unlegal");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("id", i10);
        bundle.putParcelable("notification", notification);
        Message messageObtainMessage = this.f16654h.obtainMessage(703);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public String getAccessKey() {
        try {
            String strM15737b = C3645a.m15737b(this.f16652f);
            this.f16669w = strM15737b;
            if (TextUtils.isEmpty(strM15737b)) {
                throw new IllegalStateException("please setting key from Manifest.xml");
            }
            return String.format("KEY=%s", this.f16669w);
        } catch (Exception unused) {
            return null;
        }
    }

    public BDLocation getLastKnownLocation() {
        return this.f16658l;
    }

    public LocationClientOption getLocOption() {
        return this.f16649c;
    }

    public String getVersion() {
        return "9.6.4.3";
    }

    public boolean isStarted() {
        return this.f16651e;
    }

    public void onReceiveLightLocString(String str) {
    }

    @Override // com.baidu.location.p070b.C3654g.a
    public void onReceiveLocation(BDLocation bDLocation) {
        if ((!this.f16643G || this.f16642F) && bDLocation != null) {
            Message messageObtainMessage = this.f16654h.obtainMessage(701);
            messageObtainMessage.obj = bDLocation;
            messageObtainMessage.sendToTarget();
        }
    }

    public void registerLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            C18248r0.m88772a("please set a non-null listener");
            return;
        }
        Message messageObtainMessage = this.f16654h.obtainMessage(FeatureCodes.f14127VO);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean requestHotSpotState() {
        if (this.f16653g != null && this.f16651e) {
            try {
                this.f16653g.send(Message.obtain((Handler) null, 406));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int requestLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.f16653g == null || this.f16655i == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.f16656j;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.f16657k) == null || arrayList.size() < 1)) {
            return 2;
        }
        if (System.currentTimeMillis() - this.f16647a < 1000) {
            return 6;
        }
        this.f16661o = true;
        Message messageObtainMessage = this.f16654h.obtainMessage(4);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.sendToTarget();
        return 0;
    }

    public void restart() {
        stop();
        this.f16671z = false;
        this.f16654h.sendEmptyMessageDelayed(1, 1000L);
    }

    public void setLocOption(LocationClientOption locationClientOption) {
        if (locationClientOption == null) {
            locationClientOption = new LocationClientOption();
        }
        if (locationClientOption.m15734a() > 0) {
            locationClientOption.setScanSpan(0);
            locationClientOption.setLocationNotify(true);
        }
        this.f16650d = new LocationClientOption(locationClientOption);
        Message messageObtainMessage = this.f16654h.obtainMessage(3);
        messageObtainMessage.obj = locationClientOption;
        messageObtainMessage.sendToTarget();
    }

    public void start() {
        this.f16671z = false;
        m15718f();
        m15720g();
        LBSAuthManager.getInstance(this.f16652f.getApplicationContext()).setPrivacyMode(f16635I);
        C3646a.m15746a().m15752a(this.f16652f, this.f16650d, (String) null);
        new C3640c().start();
    }

    public void stop() {
        this.f16671z = true;
        this.f16654h.obtainMessage(2).sendToTarget();
        C3654g c3654g = this.f16641E;
        if (c3654g != null) {
            c3654g.m15864f();
            this.f16641E = null;
        }
    }

    public void unRegisterLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            C18248r0.m88772a("please set a non-null listener");
            return;
        }
        Message messageObtainMessage = this.f16654h.obtainMessage(FeatureCodes.POSE);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean updateLocation(Location location) {
        if (this.f16653g == null || this.f16655i == null || location == null) {
            return false;
        }
        try {
            Message messageObtain = Message.obtain((Handler) null, 57);
            messageObtain.obj = location;
            this.f16653g.send(messageObtain);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return true;
        }
    }

    public void registerLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            C18248r0.m88772a("please set a non-null listener");
            return;
        }
        Message messageObtainMessage = this.f16654h.obtainMessage(5);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void unRegisterLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            C18248r0.m88772a("please set a non-null listener");
            return;
        }
        Message messageObtainMessage = this.f16654h.obtainMessage(6);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: renamed from: c */
    private void m15703c() throws Exception {
        if (f16635I) {
            return;
        }
        Log.e("baidu_location_Client", "The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
        throw new Exception("The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
    }

    public LocationClient(Context context, LocationClientOption locationClientOption) throws Exception {
        this.f16649c = new LocationClientOption();
        this.f16650d = new LocationClientOption();
        this.f16652f = null;
        Boolean bool = Boolean.FALSE;
        this.f16637A = bool;
        this.f16638B = bool;
        this.f16639C = Boolean.TRUE;
        this.f16641E = null;
        this.f16642F = false;
        this.f16643G = false;
        this.f16644H = false;
        this.f16645J = null;
        this.f16646K = new ServiceConnection() { // from class: com.baidu.location.LocationClient.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                LocationClient.this.f16653g = new Messenger(iBinder);
                if (LocationClient.this.f16653g == null) {
                    return;
                }
                LocationClient.this.f16651e = true;
                if (LocationClient.this.f16671z) {
                    LocationClient.this.f16654h.obtainMessage(2).sendToTarget();
                    return;
                }
                try {
                    Message messageObtain = Message.obtain((Handler) null, 11);
                    messageObtain.replyTo = LocationClient.this.f16655i;
                    messageObtain.setData(LocationClient.this.m15707d());
                    LocationClient.this.f16653g.send(messageObtain);
                    LocationClient.this.f16651e = true;
                    if (LocationClient.this.f16649c != null) {
                        LocationClient.this.f16639C.getClass();
                        LocationClient.this.f16654h.obtainMessage(4).sendToTarget();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LocationClient.this.f16653g = null;
                LocationClient.this.f16651e = false;
            }
        };
        m15703c();
        this.f16652f = context;
        this.f16649c = locationClientOption;
        this.f16650d = new LocationClientOption(locationClientOption);
        this.f16654h = new HandlerC3638a(Looper.getMainLooper(), this);
        this.f16655i = new Messenger(this.f16654h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m15697b(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        if (this.f16656j == null) {
            this.f16656j = new ArrayList<>();
        }
        if (this.f16656j.contains(bDLocationListener)) {
            return;
        }
        this.f16656j.add(bDLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m15696b() {
        if (!this.f16651e || this.f16653g == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 12);
        messageObtain.replyTo = this.f16655i;
        try {
            this.f16653g.send(messageObtain);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            this.f16652f.unbindService(this.f16646K);
            if (this.f16644H) {
                try {
                    this.f16652f.stopService(new Intent(this.f16652f, (Class<?>) ServiceC3747f.class));
                } catch (Exception unused) {
                }
                this.f16644H = false;
            }
        } catch (Exception unused2) {
        }
        synchronized (this.f16665s) {
            try {
                if (this.f16662p) {
                    this.f16654h.removeCallbacks(this.f16663q);
                    this.f16662p = false;
                }
            } catch (Exception unused3) {
            }
        }
        this.f16653g = null;
        this.f16661o = false;
        this.f16670y = false;
        this.f16651e = false;
        this.f16642F = false;
        this.f16643G = false;
        this.f16639C = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m15714e(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        ArrayList<BDLocationListener> arrayList = this.f16656j;
        if (arrayList == null || !arrayList.contains(bDLocationListener)) {
            return;
        }
        this.f16656j.remove(bDLocationListener);
    }

    /* JADX INFO: renamed from: a */
    private void m15685a(int i10) {
        if (this.f16658l.getCoorType() == null) {
            this.f16658l.setCoorType(this.f16649c.coorType);
        }
        if (this.f16660n || ((this.f16649c.location_change_notify && this.f16658l.getLocType() == 61) || this.f16658l.getLocType() == 66 || this.f16658l.getLocType() == 67 || this.f16670y || this.f16658l.getLocType() == 161)) {
            ArrayList<BDLocationListener> arrayList = this.f16656j;
            if (arrayList != null) {
                Iterator<BDLocationListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onReceiveLocation(this.f16658l);
                }
            }
            ArrayList<BDAbstractLocationListener> arrayList2 = this.f16657k;
            if (arrayList2 != null) {
                Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().onReceiveLocation(this.f16658l);
                }
            }
            if (this.f16658l.getLocType() == 66 || this.f16658l.getLocType() == 67) {
                return;
            }
            this.f16660n = false;
            this.f16667u = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15686a(int i10, Notification notification) {
        try {
            Intent intent = new Intent(this.f16652f, (Class<?>) ServiceC3747f.class);
            intent.putExtra("notification", notification);
            intent.putExtra("id", i10);
            intent.putExtra("command", 1);
            this.f16652f.startForegroundService(intent);
            this.f16644H = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15687a(Message message) {
        Object obj;
        this.f16661o = false;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        LocationClientOption locationClientOption = (LocationClientOption) obj;
        if (this.f16649c.optionEquals(locationClientOption)) {
            return;
        }
        if (this.f16649c.scanSpan != locationClientOption.scanSpan) {
            try {
                synchronized (this.f16665s) {
                    try {
                        if (this.f16662p) {
                            this.f16654h.removeCallbacks(this.f16663q);
                            this.f16662p = false;
                        }
                        if (locationClientOption.scanSpan >= 1000 && !this.f16662p) {
                            if (this.f16663q == null) {
                                this.f16663q = new RunnableC3639b();
                            }
                            this.f16654h.postDelayed(this.f16663q, locationClientOption.scanSpan);
                            this.f16662p = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.f16649c = new LocationClientOption(locationClientOption);
        if (this.f16653g != null && C3746h.m16493g(this.f16652f) >= 1) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 15);
                messageObtain.replyTo = this.f16655i;
                messageObtain.setData(m15707d());
                this.f16653g.send(messageObtain);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15688a(Message message, int i10) {
        if (this.f16651e) {
            try {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                this.f16658l = bDLocation;
                if (bDLocation.getLocType() == 61) {
                    this.f16666t = System.currentTimeMillis();
                }
                if (this.f16658l.getLocType() == 61 || this.f16658l.getLocType() == 161) {
                    C3646a.m15746a().m15751a(this.f16658l.getLatitude(), this.f16658l.getLongitude(), this.f16658l.getCoorType());
                }
                m15685a(i10);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15689a(BDLocation bDLocation) {
        ArrayList<BDLocationListener> arrayList = this.f16656j;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.f16657k;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15694a(boolean z10) {
        try {
            Intent intent = new Intent(this.f16652f, (Class<?>) ServiceC3747f.class);
            intent.putExtra("removenotify", z10);
            intent.putExtra("command", 2);
            this.f16652f.startService(intent);
            this.f16644H = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m15709d(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        ArrayList<BDAbstractLocationListener> arrayList = this.f16657k;
        if (arrayList == null || !arrayList.contains(bDAbstractLocationListener)) {
            return;
        }
        this.f16657k.remove(bDAbstractLocationListener);
    }
}
