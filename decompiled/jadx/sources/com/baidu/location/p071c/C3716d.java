package com.baidu.location.p071c;

import android.annotation.TargetApi;
import android.content.Context;
import android.location.GnssMeasurementsEvent;
import android.location.GnssNavigationMessage;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p070b.C3647aa;
import com.baidu.location.p070b.C3649b;
import com.baidu.location.p070b.C3650c;
import com.baidu.location.p070b.C3652e;
import com.baidu.location.p070b.C3655h;
import com.baidu.location.p070b.C3663p;
import com.baidu.location.p070b.C3669v;
import com.baidu.location.p070b.C3673z;
import com.baidu.location.p075e.C3741c;
import com.baidu.location.p075e.C3743e;
import com.baidu.location.p075e.C3746h;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import com.hjq.permissions.Permission;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.baidu.location.c.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3716d {

    /* JADX INFO: renamed from: A */
    private static int f17481A = 0;

    /* JADX INFO: renamed from: B */
    private static int f17482B = 0;

    /* JADX INFO: renamed from: C */
    private static int f17483C = 0;

    /* JADX INFO: renamed from: D */
    private static long f17484D = 0;

    /* JADX INFO: renamed from: R */
    private static String f17485R = null;

    /* JADX INFO: renamed from: T */
    private static double f17486T = 100.0d;

    /* JADX INFO: renamed from: W */
    private static float f17487W = -1.0f;

    /* JADX INFO: renamed from: a */
    public static int f17488a = 0;

    /* JADX INFO: renamed from: al */
    private static final Lock f17489al = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public static String f17490b = "";

    /* JADX INFO: renamed from: c */
    public static String f17491c = "";

    /* JADX INFO: renamed from: f */
    private static C3716d f17492f = null;

    /* JADX INFO: renamed from: j */
    private static Location f17493j = null;

    /* JADX INFO: renamed from: k */
    private static int f17494k = -1;

    /* JADX INFO: renamed from: u */
    private static int f17495u;

    /* JADX INFO: renamed from: v */
    private static int f17496v;

    /* JADX INFO: renamed from: w */
    private static int f17497w;

    /* JADX INFO: renamed from: x */
    private static int f17498x;

    /* JADX INFO: renamed from: y */
    private static int f17499y;

    /* JADX INFO: renamed from: z */
    private static int f17500z;

    /* JADX INFO: renamed from: ar */
    private BDLocation f17546ar;

    /* JADX INFO: renamed from: av */
    private String f17550av;

    /* JADX INFO: renamed from: g */
    private Context f17557g;

    /* JADX INFO: renamed from: i */
    private Location f17559i;

    /* JADX INFO: renamed from: n */
    private GpsStatus f17562n;

    /* JADX INFO: renamed from: o */
    private c f17563o;

    /* JADX INFO: renamed from: p */
    private boolean f17564p;

    /* JADX INFO: renamed from: r */
    private boolean f17566r;

    /* JADX INFO: renamed from: h */
    private LocationManager f17558h = null;

    /* JADX INFO: renamed from: l */
    private f f17560l = null;

    /* JADX INFO: renamed from: m */
    private h f17561m = null;

    /* JADX INFO: renamed from: q */
    private d f17565q = null;

    /* JADX INFO: renamed from: s */
    private GpsStatus.NmeaListener f17567s = null;

    /* JADX INFO: renamed from: t */
    private OnNmeaMessageListener f17568t = null;

    /* JADX INFO: renamed from: E */
    private long f17501E = 0;

    /* JADX INFO: renamed from: F */
    private boolean f17502F = false;

    /* JADX INFO: renamed from: G */
    private boolean f17503G = false;

    /* JADX INFO: renamed from: H */
    private String f17504H = null;

    /* JADX INFO: renamed from: I */
    private boolean f17505I = false;

    /* JADX INFO: renamed from: J */
    private long f17506J = 0;

    /* JADX INFO: renamed from: K */
    private long f17507K = 0;

    /* JADX INFO: renamed from: L */
    private double f17508L = -1.0d;

    /* JADX INFO: renamed from: M */
    private double f17509M = 0.0d;

    /* JADX INFO: renamed from: N */
    private double f17510N = 0.0d;

    /* JADX INFO: renamed from: O */
    private long f17511O = 0;

    /* JADX INFO: renamed from: P */
    private long f17512P = 0;

    /* JADX INFO: renamed from: Q */
    private long f17513Q = 0;

    /* JADX INFO: renamed from: S */
    private e f17514S = null;

    /* JADX INFO: renamed from: U */
    private long f17515U = 0;

    /* JADX INFO: renamed from: V */
    private long f17516V = 0;

    /* JADX INFO: renamed from: X */
    private a f17517X = null;

    /* JADX INFO: renamed from: Y */
    private b f17518Y = null;

    /* JADX INFO: renamed from: d */
    public ArrayList<ArrayList<Float>> f17555d = new ArrayList<>();

    /* JADX INFO: renamed from: Z */
    private ArrayList<ArrayList<Float>> f17519Z = new ArrayList<>();

    /* JADX INFO: renamed from: aa */
    private ArrayList<ArrayList<Float>> f17530aa = new ArrayList<>();

    /* JADX INFO: renamed from: ab */
    private ArrayList<ArrayList<Float>> f17531ab = new ArrayList<>();

    /* JADX INFO: renamed from: ac */
    private ArrayList<ArrayList<Float>> f17532ac = new ArrayList<>();

    /* JADX INFO: renamed from: ad */
    private ArrayList<ArrayList<Float>> f17533ad = new ArrayList<>();

    /* JADX INFO: renamed from: ae */
    private ArrayList<ArrayList<Float>> f17534ae = new ArrayList<>();

    /* JADX INFO: renamed from: af */
    private ArrayList<ArrayList<Float>> f17535af = new ArrayList<>();

    /* JADX INFO: renamed from: ag */
    private String f17536ag = null;

    /* JADX INFO: renamed from: ah */
    private long f17537ah = 0;

    /* JADX INFO: renamed from: ai */
    private ArrayList<Integer> f17538ai = new ArrayList<>();

    /* JADX INFO: renamed from: aj */
    private final LinkedHashMap<String, Float> f17539aj = new LinkedHashMap<>();

    /* JADX INFO: renamed from: ak */
    private long f17540ak = 0;

    /* JADX INFO: renamed from: am */
    private String f17541am = null;

    /* JADX INFO: renamed from: an */
    private String f17542an = null;

    /* JADX INFO: renamed from: ao */
    private long f17543ao = 0;

    /* JADX INFO: renamed from: ap */
    private long f17544ap = -1;

    /* JADX INFO: renamed from: aq */
    private long f17545aq = -1;

    /* JADX INFO: renamed from: as */
    private boolean f17547as = false;

    /* JADX INFO: renamed from: at */
    private boolean f17548at = false;

    /* JADX INFO: renamed from: au */
    private long f17549au = 0;

    /* JADX INFO: renamed from: aw */
    private long f17551aw = 0;

    /* JADX INFO: renamed from: ax */
    private boolean f17552ax = false;

    /* JADX INFO: renamed from: ay */
    private boolean f17553ay = false;

    /* JADX INFO: renamed from: az */
    private boolean f17554az = false;

    /* JADX INFO: renamed from: aA */
    private StringBuilder f17520aA = new StringBuilder();

    /* JADX INFO: renamed from: aB */
    private String f17521aB = "";

    /* JADX INFO: renamed from: aC */
    private long f17522aC = -1;

    /* JADX INFO: renamed from: aD */
    private long f17523aD = 0;

    /* JADX INFO: renamed from: aE */
    private long f17524aE = 0;

    /* JADX INFO: renamed from: aF */
    private boolean f17525aF = false;

    /* JADX INFO: renamed from: aG */
    private long f17526aG = 0;

    /* JADX INFO: renamed from: aH */
    private long f17527aH = 0;

    /* JADX INFO: renamed from: aI */
    private long f17528aI = 0;

    /* JADX INFO: renamed from: aJ */
    private long f17529aJ = 0;

    /* JADX INFO: renamed from: e */
    public long f17556e = 0;

    /* JADX INFO: renamed from: com.baidu.location.c.d$a */
    @TargetApi(24)
    public class a extends GnssMeasurementsEvent.Callback {

        /* JADX INFO: renamed from: a */
        public int f17570a;

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(GnssMeasurementsEvent gnssMeasurementsEvent) {
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(int i10) {
            this.f17570a = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.d$b */
    @TargetApi(24)
    public class b extends GnssNavigationMessage.Callback {

        /* JADX INFO: renamed from: a */
        public int f17571a;

        private b() {
            this.f17571a = 0;
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onGnssNavigationMessageReceived(GnssNavigationMessage gnssNavigationMessage) {
            C3647aa c3647aaM15758a;
            long jCurrentTimeMillis;
            if (C3716d.this.f17513Q != 0) {
                c3647aaM15758a = C3647aa.m15758a();
                jCurrentTimeMillis = C3716d.this.f17513Q;
            } else {
                c3647aaM15758a = C3647aa.m15758a();
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            }
            c3647aaM15758a.m15759a(gnssNavigationMessage, jCurrentTimeMillis);
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onStatusChanged(int i10) {
            this.f17571a = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.d$c */
    @TargetApi(24)
    public class c extends GnssStatus.Callback {
        private c() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i10) {
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (C3716d.this.f17558h == null || gnssStatus == null) {
                return;
            }
            C3716d.this.f17516V = System.currentTimeMillis();
            int satelliteCount = gnssStatus.getSatelliteCount();
            C3716d.this.f17532ac.clear();
            C3716d.this.f17533ad.clear();
            C3716d.this.f17534ae.clear();
            C3716d.this.f17535af.clear();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < satelliteCount; i13++) {
                i10++;
                ArrayList arrayList2 = new ArrayList();
                int constellationType = gnssStatus.getConstellationType(i13);
                arrayList2.add(Float.valueOf(gnssStatus.getAzimuthDegrees(i13)));
                arrayList2.add(Float.valueOf(gnssStatus.getElevationDegrees(i13)));
                arrayList2.add(Float.valueOf(gnssStatus.getCn0DbHz(i13)));
                if (gnssStatus.usedInFix(i13)) {
                    i11++;
                    arrayList2.add(fValueOf);
                    if (constellationType == 1) {
                        i12++;
                    }
                } else {
                    arrayList2.add(Float.valueOf(LlmConfig.TEMPERATURE_MIN));
                }
                arrayList2.add(Float.valueOf(gnssStatus.getSvid(i13)));
                if (constellationType == 1) {
                    arrayList2.add(fValueOf);
                    arrayList = C3716d.this.f17532ac;
                } else {
                    if (constellationType == 5) {
                        arrayList2.add(Float.valueOf(2.0f));
                        C3716d.this.f17533ad.add(arrayList2);
                        C3716d.this.f17523aD = System.currentTimeMillis();
                    } else if (constellationType == 3) {
                        arrayList2.add(Float.valueOf(3.0f));
                        arrayList = C3716d.this.f17534ae;
                    } else if (constellationType == 6) {
                        arrayList2.add(Float.valueOf(4.0f));
                        arrayList = C3716d.this.f17535af;
                    }
                }
                arrayList.add(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(C3716d.this.f17532ac);
            arrayList3.addAll(C3716d.this.f17533ad);
            arrayList3.addAll(C3716d.this.f17534ae);
            arrayList3.addAll(C3716d.this.f17535af);
            C3716d.this.m16261b((ArrayList<ArrayList<Float>>) arrayList3);
            C3716d c3716d = C3716d.this;
            c3716d.f17519Z = c3716d.m16245a(true, false, false, false, true, -1.0f);
            C3716d c3716d2 = C3716d.this;
            C3716d.f17490b = c3716d2.m16241a((ArrayList<ArrayList<Float>>) c3716d2.f17519Z);
            C3716d c3716d3 = C3716d.this;
            c3716d3.f17530aa = c3716d3.m16245a(true, true, true, true, true, -1.0f);
            C3716d c3716d4 = C3716d.this;
            c3716d4.f17531ab = c3716d4.m16245a(true, true, true, true, false, -1.0f);
            C3716d c3716d5 = C3716d.this;
            C3716d.f17491c = c3716d5.m16241a((ArrayList<ArrayList<Float>>) c3716d5.f17531ab);
            if (C3650c.m15807b().f16889bZ == 1) {
                C3655h.m15874a().m15878a(C3716d.this.f17531ab);
            }
            C3716d.f17488a = i11;
            int unused = C3716d.f17495u = i12;
            int unused2 = C3716d.f17483C = i10;
            long unused3 = C3716d.f17484D = System.currentTimeMillis();
            C3716d c3716d6 = C3716d.this;
            int unused4 = C3716d.f17496v = c3716d6.m16244a((ArrayList<ArrayList<Float>>) c3716d6.f17534ae, true, -1.0f).size();
            C3716d c3716d7 = C3716d.this;
            int unused5 = C3716d.f17497w = c3716d7.m16244a((ArrayList<ArrayList<Float>>) c3716d7.f17535af, true, -1.0f).size();
            C3716d c3716d8 = C3716d.this;
            int unused6 = C3716d.f17498x = c3716d8.m16244a((ArrayList<ArrayList<Float>>) c3716d8.f17533ad, true, -1.0f).size();
            C3716d c3716d9 = C3716d.this;
            int unused7 = C3716d.f17499y = c3716d9.m16244a((ArrayList<ArrayList<Float>>) c3716d9.f17532ac, false, -1.0f).size();
            C3716d c3716d10 = C3716d.this;
            int unused8 = C3716d.f17500z = c3716d10.m16244a((ArrayList<ArrayList<Float>>) c3716d10.f17534ae, false, -1.0f).size();
            C3716d c3716d11 = C3716d.this;
            int unused9 = C3716d.f17481A = c3716d11.m16244a((ArrayList<ArrayList<Float>>) c3716d11.f17535af, false, -1.0f).size();
            C3716d c3716d12 = C3716d.this;
            int unused10 = C3716d.f17482B = c3716d12.m16244a((ArrayList<ArrayList<Float>>) c3716d12.f17533ad, false, -1.0f).size();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            C3716d.this.m16280e((Location) null);
            C3716d.this.m16262b(false);
            C3716d.f17488a = 0;
            int unused = C3716d.f17495u = 0;
            int unused2 = C3716d.f17496v = 0;
            int unused3 = C3716d.f17497w = 0;
            int unused4 = C3716d.f17498x = 0;
            int unused5 = C3716d.f17499y = 0;
            int unused6 = C3716d.f17500z = 0;
            int unused7 = C3716d.f17481A = 0;
            int unused8 = C3716d.f17482B = 0;
            int unused9 = C3716d.f17483C = 0;
            int unused10 = C3716d.f17494k = -1;
            Location unused11 = C3716d.f17493j = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.d$d */
    public class d implements GpsStatus.Listener {

        /* JADX INFO: renamed from: b */
        private long f17575b;

        private d() {
            this.f17575b = 0L;
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i10) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (C3716d.this.f17558h == null) {
                return;
            }
            int i11 = 0;
            if (i10 == 2) {
                C3716d.this.m16280e((Location) null);
                C3716d.this.m16262b(false);
                C3716d.f17488a = 0;
                int unused = C3716d.f17495u = 0;
                int unused2 = C3716d.f17496v = 0;
                int unused3 = C3716d.f17497w = 0;
                int unused4 = C3716d.f17498x = 0;
                return;
            }
            if (i10 == 4 && C3716d.this.f17503G) {
                try {
                    GpsStatus gpsStatus = C3716d.this.f17562n;
                    C3716d c3716d = C3716d.this;
                    if (gpsStatus == null) {
                        c3716d.f17562n = c3716d.f17558h.getGpsStatus(null);
                    } else {
                        c3716d.f17558h.getGpsStatus(C3716d.this.f17562n);
                    }
                    C3716d.this.f17516V = System.currentTimeMillis();
                    C3716d.this.f17532ac.clear();
                    C3716d.this.f17533ad.clear();
                    C3716d.this.f17534ae.clear();
                    C3716d.this.f17535af.clear();
                    int i12 = 0;
                    for (GpsSatellite gpsSatellite : C3716d.this.f17562n.getSatellites()) {
                        ArrayList arrayList2 = new ArrayList();
                        int prn = gpsSatellite.getPrn();
                        arrayList2.add(Float.valueOf(gpsSatellite.getAzimuth()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getElevation()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getSnr()));
                        if (gpsSatellite.usedInFix()) {
                            i11++;
                            arrayList2.add(fValueOf);
                            if (prn >= 1 && prn <= 32) {
                                i12++;
                            }
                        } else {
                            arrayList2.add(Float.valueOf(LlmConfig.TEMPERATURE_MIN));
                        }
                        arrayList2.add(Float.valueOf(prn));
                        if (prn >= 1 && prn <= 32) {
                            arrayList2.add(fValueOf);
                            arrayList = C3716d.this.f17532ac;
                        } else if (prn >= 201 && prn <= 261) {
                            arrayList2.add(Float.valueOf(2.0f));
                            arrayList = C3716d.this.f17533ad;
                        } else if (prn >= 65 && prn <= 96) {
                            arrayList2.add(Float.valueOf(3.0f));
                            arrayList = C3716d.this.f17534ae;
                        } else if (prn >= 301 && prn <= 336) {
                            arrayList2.add(Float.valueOf(4.0f));
                            arrayList = C3716d.this.f17535af;
                        }
                        arrayList.add(arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(C3716d.this.f17532ac);
                    arrayList3.addAll(C3716d.this.f17533ad);
                    arrayList3.addAll(C3716d.this.f17534ae);
                    arrayList3.addAll(C3716d.this.f17535af);
                    C3716d.this.m16261b((ArrayList<ArrayList<Float>>) arrayList3);
                    C3716d c3716d2 = C3716d.this;
                    c3716d2.f17519Z = c3716d2.m16245a(true, false, false, false, true, -1.0f);
                    C3716d c3716d3 = C3716d.this;
                    C3716d.f17490b = c3716d3.m16241a((ArrayList<ArrayList<Float>>) c3716d3.f17519Z);
                    C3716d c3716d4 = C3716d.this;
                    c3716d4.f17530aa = c3716d4.m16245a(true, true, true, true, true, -1.0f);
                    C3716d c3716d5 = C3716d.this;
                    c3716d5.f17531ab = c3716d5.m16245a(true, true, true, true, false, -1.0f);
                    C3716d c3716d6 = C3716d.this;
                    C3716d.f17491c = c3716d6.m16241a((ArrayList<ArrayList<Float>>) c3716d6.f17531ab);
                    if (C3650c.m15807b().f16889bZ == 1) {
                        C3655h.m15874a().m15878a(C3716d.this.f17531ab);
                    }
                    if (i12 > 0) {
                        int unused5 = C3716d.f17495u = i12;
                    }
                    if (i11 > 0 || System.currentTimeMillis() - this.f17575b > 100) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f17575b = jCurrentTimeMillis;
                        C3716d.f17488a = i11;
                    }
                    long unused6 = C3716d.f17484D = System.currentTimeMillis();
                } catch (Exception unused7) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.d$e */
    public static class e extends Handler {

        /* JADX INFO: renamed from: a */
        WeakReference<C3716d> f17576a;

        /* JADX INFO: renamed from: b */
        C3716d f17577b;

        public e(C3716d c3716d) {
            this.f17576a = new WeakReference<>(c3716d);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (ServiceC3747f.isServing) {
                C3716d c3716d = this.f17576a.get();
                this.f17577b = c3716d;
                if (c3716d == null) {
                    return;
                }
                int i10 = message.what;
                if (i10 == 1) {
                    Location location = (Location) message.obj;
                    this.f17577b.m16246a(location, C3650c.m15807b().f16889bZ == 1 ? C3655h.m15874a().m15877a(location) : -1);
                } else if (i10 == 3) {
                    c3716d.m16255a("&og=1", (Location) message.obj);
                } else if (i10 == 4) {
                    c3716d.m16255a("&og=2", (Location) message.obj);
                } else {
                    if (i10 != 5) {
                        return;
                    }
                    c3716d.m16253a((String) message.obj);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.d$f */
    public class f implements LocationListener {
        private f() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null && C3746h.f17881f == 4) {
                return;
            }
            if (C3746h.m16496h(ServiceC3747f.getServiceContext())) {
                C3715c.m16225a().m16228a(location);
                return;
            }
            if (!C3746h.m16474a(location) && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d) {
                C3716d.this.f17513Q = location.getTime() / 1000;
                C3716d.this.f17544ap = System.currentTimeMillis();
                if (C3716d.this.f17512P != 0) {
                    C3716d.this.f17511O = System.currentTimeMillis() - C3716d.this.f17512P;
                }
                C3716d.this.f17512P = System.currentTimeMillis();
                int i10 = C3716d.f17488a;
                if (i10 == 0) {
                    try {
                        i10 = location.getExtras().getInt("satellites");
                    } catch (Exception unused) {
                    }
                }
                if (i10 == 0 || C3663p.m15989c().m16015j()) {
                    System.currentTimeMillis();
                    long unused2 = C3716d.this.f17516V;
                }
                C3716d.this.m16262b(true);
                C3716d.this.m16280e(location);
                C3716d.this.f17502F = false;
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            C3716d.this.m16280e((Location) null);
            C3716d.this.m16262b(false);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
            if (i10 == 0) {
                C3716d.this.m16280e((Location) null);
                C3716d.this.m16262b(false);
            } else if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                C3716d.this.f17502F = false;
            } else {
                C3716d.this.f17501E = System.currentTimeMillis();
                C3716d.this.f17502F = true;
                C3716d.this.m16262b(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.d$g */
    public class g implements GpsStatus.NmeaListener {
        private g() {
        }

        @Override // android.location.GpsStatus.NmeaListener
        public void onNmeaReceived(long j10, String str) {
            if (C3716d.this.f17514S != null) {
                C3716d.this.f17514S.sendMessage(C3716d.this.f17514S.obtainMessage(5, str));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.d$h */
    public class h implements LocationListener {

        /* JADX INFO: renamed from: b */
        private long f17581b;

        private h() {
            this.f17581b = 0L;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (!(C3716d.this.f17503G && C3746h.f17881f == 4) && location != null && TextUtils.equals(location.getProvider(), "gps") && System.currentTimeMillis() - this.f17581b >= 10000 && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d && C3673z.m16101a(location, false)) {
                this.f17581b = System.currentTimeMillis();
                if (C3716d.this.f17514S != null) {
                    C3716d.this.f17556e = System.currentTimeMillis();
                    C3716d.this.f17514S.sendMessage(C3716d.this.f17514S.obtainMessage(4, location));
                }
            }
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

    private C3716d() {
        this.f17564p = false;
        this.f17566r = false;
        this.f17550av = null;
        try {
            Class.forName("android.location.GnssStatus");
            this.f17564p = true;
        } catch (ClassNotFoundException unused) {
            this.f17564p = false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                this.f17550av = Build.MANUFACTURER;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        this.f17566r = false;
    }

    /* JADX INFO: renamed from: a */
    public static String m16240a(Location location) {
        if (location == null) {
            return null;
        }
        float speed = (float) (((double) location.getSpeed()) * 3.6d);
        if (!location.hasSpeed()) {
            speed = -1.0f;
        }
        int accuracy = (int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f);
        double altitude = location.hasAltitude() ? location.getAltitude() : 555.0d;
        float bearing = location.hasBearing() ? location.getBearing() : -1.0f;
        String str = f17487W < -0.01f ? String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f17488a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f17488a), Integer.valueOf(f17495u), Integer.valueOf(f17496v), Integer.valueOf(f17497w), Integer.valueOf(f17498x), Integer.valueOf(f17483C), Integer.valueOf(f17499y), Integer.valueOf(f17500z), Integer.valueOf(f17481A), Integer.valueOf(f17482B), Double.valueOf(f17486T)) : String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f&ll_bp=%.2f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f17488a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f17488a), Integer.valueOf(f17495u), Integer.valueOf(f17496v), Integer.valueOf(f17497w), Integer.valueOf(f17498x), Integer.valueOf(f17483C), Integer.valueOf(f17499y), Integer.valueOf(f17500z), Integer.valueOf(f17481A), Integer.valueOf(f17482B), Double.valueOf(f17486T), Float.valueOf(f17487W));
        try {
            if (f17494k == 2 && f17493j != null) {
                return str.concat(String.format(Locale.CHINA, "&ll_fake=%d|%.5f|%.5f|%d", Integer.valueOf(f17494k), Double.valueOf(f17493j.getLongitude()), Double.valueOf(f17493j.getLatitude()), Long.valueOf(f17493j.getTime() / 1000)));
            }
            return str + "&ll_fake=" + f17494k;
        } catch (Exception e10) {
            e10.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16261b(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        if (arrayList == null || arrayList.size() <= 0) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder(100);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f17532ac);
            sb2.append(C3741c.m16448g(arrayList2));
            sb2.append("|");
            sb2.append(C3741c.m16447f(arrayList2));
            sb2.append("|");
            sb2.append(C3741c.m16442a(arrayList2));
            sb2.append("|");
            sb2.append(C3741c.m16449h(arrayList2));
            sb2.append("|");
            sb2.append(C3741c.m16443b(arrayList2));
            sb2.append("|");
            sb2.append(C3741c.m16444c(arrayList2));
            sb2.append("|");
            sb2.append(C3741c.m16446e(arrayList2));
            sb2.append("|");
            sb2.append(C3741c.m16445d(arrayList2));
            string = sb2.toString();
        }
        this.f17536ag = string;
        this.f17537ah = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: l */
    public static String m16296l() {
        long jCurrentTimeMillis = System.currentTimeMillis() - f17484D;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis >= 3000) {
            return null;
        }
        return String.format(Locale.US, "&gsvn=%d&gsfn=%d", Integer.valueOf(f17483C), Integer.valueOf(f17488a));
    }

    /* JADX INFO: renamed from: c */
    public void m16303c() {
        if (this.f17503G) {
            return;
        }
        try {
            if (!this.f17564p) {
                d dVar = new d();
                this.f17565q = dVar;
                this.f17558h.addGpsStatusListener(dVar);
            } else if (C3746h.m16463a(this.f17557g, Permission.ACCESS_FINE_LOCATION) == 1) {
                c cVar = new c();
                this.f17563o = cVar;
                this.f17558h.registerGnssStatusCallback(cVar);
            }
            h hVar = new h();
            this.f17561m = hVar;
            this.f17558h.requestLocationUpdates("passive", 9000L, LlmConfig.TEMPERATURE_MIN, hVar);
        } catch (Exception unused) {
        }
        try {
            this.f17560l = new f();
            try {
                if (C3746h.m16463a(this.f17557g, "android.permission.ACCESS_LOCATION_EXTRA_COMMANDS") == 1) {
                    this.f17558h.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
                }
            } catch (Exception unused2) {
            }
            if (C3746h.m16463a(this.f17557g, Permission.ACCESS_FINE_LOCATION) == 1) {
                this.f17558h.requestLocationUpdates("gps", 1000L, LlmConfig.TEMPERATURE_MIN, this.f17560l);
                this.f17525aF = true;
            }
            if (this.f17564p && this.f17518Y == null && C3746h.f17823aC == 1 && new Random().nextDouble() < C3746h.f17822aB) {
                this.f17518Y = new b();
            }
            b bVar = this.f17518Y;
            if (bVar != null) {
                this.f17558h.registerGnssNavigationMessageCallback(bVar);
            }
            this.f17515U = System.currentTimeMillis();
            if (!C3746h.f17887l && C3746h.f17844aX == 1) {
                OnNmeaMessageListener onNmeaMessageListener = new OnNmeaMessageListener() { // from class: com.baidu.location.c.d.1
                    @Override // android.location.OnNmeaMessageListener
                    public void onNmeaMessage(String str, long j10) {
                        if (C3716d.this.f17514S != null) {
                            C3716d.this.f17514S.sendMessage(C3716d.this.f17514S.obtainMessage(5, str));
                        }
                    }
                };
                this.f17568t = onNmeaMessageListener;
                this.f17558h.addNmeaListener(onNmeaMessageListener);
            }
            this.f17503G = true;
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: renamed from: d */
    public void m16304d() {
        c cVar;
        if (this.f17503G) {
            LocationManager locationManager = this.f17558h;
            if (locationManager != null) {
                try {
                    d dVar = this.f17565q;
                    if (dVar != null) {
                        locationManager.removeGpsStatusListener(dVar);
                        this.f17565q = null;
                    }
                    if (this.f17564p && (cVar = this.f17563o) != null) {
                        this.f17558h.unregisterGnssStatusCallback(cVar);
                        this.f17563o = null;
                    }
                    h hVar = this.f17561m;
                    if (hVar != null) {
                        this.f17558h.removeUpdates(hVar);
                        this.f17561m = null;
                    }
                } catch (Exception unused) {
                }
                try {
                    f fVar = this.f17560l;
                    if (fVar != null) {
                        this.f17558h.removeUpdates(fVar);
                        this.f17525aF = false;
                    }
                    OnNmeaMessageListener onNmeaMessageListener = this.f17568t;
                    if (onNmeaMessageListener != null) {
                        this.f17558h.removeNmeaListener(onNmeaMessageListener);
                    }
                    if (this.f17567s != null) {
                        Class.forName("android.location.LocationManager").getMethod("removeNmeaListener", GpsStatus.NmeaListener.class).invoke(this.f17558h, this.f17567s);
                    }
                    b bVar = this.f17518Y;
                    if (bVar != null) {
                        this.f17558h.unregisterGnssNavigationMessageCallback(bVar);
                    }
                    m16299a(0);
                } catch (Exception unused2) {
                }
            }
            C3746h.f17879d = 0;
            C3746h.f17896u = 0;
            this.f17560l = null;
            this.f17503G = false;
            m16262b(false);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m16305e() {
        m16304d();
        if (this.f17558h == null) {
            return;
        }
        try {
            e eVar = this.f17514S;
            if (eVar != null) {
                eVar.removeCallbacksAndMessages(null);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f17558h = null;
        if (C3650c.m15807b().f16889bZ == 1 && C3655h.m15874a().m15879b()) {
            C3655h.m15874a().m15880c();
        }
    }

    /* JADX INFO: renamed from: f */
    public String m16306f() {
        boolean z10;
        if (this.f17559i == null) {
            return null;
        }
        String str = "{\"result\":{\"time\":\"" + C3746h.m16466a() + "\",\"error\":\"61\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%d\",\"d\":\"%f\",\"s\":\"%f\",\"n\":\"%d\"";
        int accuracy = (int) (this.f17559i.hasAccuracy() ? this.f17559i.getAccuracy() : 10.0f);
        float speed = (float) (((double) this.f17559i.getSpeed()) * 3.6d);
        if (!this.f17559i.hasSpeed()) {
            speed = -1.0f;
        }
        double[] dArrCoorEncrypt = new double[2];
        boolean zM16453a = C3743e.m16451a().m16453a(this.f17559i.getLongitude(), this.f17559i.getLatitude());
        Location location = this.f17559i;
        if (zM16453a) {
            dArrCoorEncrypt = Jni.coorEncrypt(location.getLongitude(), this.f17559i.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            if (dArrCoorEncrypt[0] <= 0.0d && dArrCoorEncrypt[1] <= 0.0d) {
                dArrCoorEncrypt[0] = this.f17559i.getLongitude();
                dArrCoorEncrypt[1] = this.f17559i.getLatitude();
            }
            z10 = true;
        } else {
            dArrCoorEncrypt[0] = location.getLongitude();
            double latitude = this.f17559i.getLatitude();
            dArrCoorEncrypt[1] = latitude;
            if (dArrCoorEncrypt[0] <= 0.0d && latitude <= 0.0d) {
                dArrCoorEncrypt[0] = this.f17559i.getLongitude();
                dArrCoorEncrypt[1] = this.f17559i.getLatitude();
            }
            z10 = false;
        }
        Locale locale = Locale.CHINA;
        String strConcat = String.format(locale, str, Double.valueOf(dArrCoorEncrypt[0]), Double.valueOf(dArrCoorEncrypt[1]), Integer.valueOf(accuracy), Float.valueOf(this.f17559i.getBearing()), Float.valueOf(speed), Integer.valueOf(f17488a));
        if (!z10) {
            strConcat = strConcat.concat(",\"in_cn\":\"0\"");
        }
        if (!C3746h.f17887l) {
            strConcat = strConcat.concat(String.format(locale, ",\"is_mock\":%d", Integer.valueOf(m16282f(this.f17559i))));
        }
        return strConcat.concat(this.f17559i.hasAltitude() ? String.format(locale, ",\"h\":%.2f}}", Double.valueOf(this.f17559i.getAltitude())) : "}}");
    }

    /* JADX INFO: renamed from: g */
    public Location m16307g() {
        if (this.f17559i != null && Math.abs(System.currentTimeMillis() - this.f17559i.getTime()) <= 60000) {
            return this.f17559i;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public BDLocation m16308h() {
        if (this.f17546ar != null && Math.abs(System.currentTimeMillis() - this.f17545aq) <= 3000) {
            return this.f17546ar;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m16309i() {
        try {
            System.currentTimeMillis();
            if (f17488a == 0) {
                try {
                    this.f17559i.getExtras().getInt("satellites");
                } catch (Exception unused) {
                }
            }
            Location location = this.f17559i;
            return (location == null || location.getLatitude() == 0.0d || this.f17559i.getLongitude() == 0.0d) ? false : true;
        } catch (Exception unused2) {
            Location location2 = this.f17559i;
            return (location2 == null || location2.getLatitude() == 0.0d || this.f17559i.getLongitude() == 0.0d) ? false : true;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m16310j() {
        if (!m16309i() || C3746h.m16496h(ServiceC3747f.getServiceContext()) || System.currentTimeMillis() - this.f17506J > 10000) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f17502F || jCurrentTimeMillis - this.f17501E >= 3000) {
            return this.f17505I;
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public synchronized String m16312m() {
        String str;
        str = "-2";
        try {
            if (Math.abs(System.currentTimeMillis() - this.f17537ah) < 3000) {
                String str2 = this.f17536ag;
                str = str2 == null ? "0" : str2;
            } else {
                str = "-1";
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return "&gnsf=" + str;
    }

    /* JADX INFO: renamed from: k */
    public boolean m16311k() {
        return this.f17525aF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m16280e(Location location) {
        if (this.f17514S == null || System.currentTimeMillis() - this.f17551aw <= 3000) {
            return;
        }
        this.f17514S.sendMessage(this.f17514S.obtainMessage(1, location));
    }

    /* JADX INFO: renamed from: b */
    public static String m16259b(Location location) {
        String strM16240a = m16240a(location);
        return strM16240a != null ? strM16240a.concat("&g_tp=0") : strM16240a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m16302b() {
        if (ServiceC3747f.isServing) {
            Context serviceContext = ServiceC3747f.getServiceContext();
            this.f17557g = serviceContext;
            try {
                this.f17558h = (LocationManager) serviceContext.getSystemService("location");
            } catch (Exception unused) {
            }
            this.f17514S = new e(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16262b(boolean z10) {
        this.f17505I = z10;
        f17487W = -1.0f;
    }

    /* JADX INFO: renamed from: b */
    private boolean m16265b(String str) {
        int i10;
        if (str.indexOf("*") != -1 && str.indexOf("$") != -1 && str.indexOf("$") <= str.indexOf("*") && str.length() >= str.indexOf("*")) {
            byte[] bytes = str.substring(0, str.indexOf("*")).getBytes();
            int i11 = bytes[1];
            for (int i12 = 2; i12 < bytes.length; i12++) {
                i11 ^= bytes[i12];
            }
            String str2 = String.format("%02x", Integer.valueOf(i11));
            int iIndexOf = str.indexOf("*");
            if (iIndexOf != -1 && str.length() >= (i10 = iIndexOf + 3) && str2.equalsIgnoreCase(str.substring(iIndexOf + 1, i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static String m16269c(Location location) {
        String strM16240a = m16240a(location);
        if (strM16240a == null) {
            return strM16240a;
        }
        return strM16240a + f17485R;
    }

    /* JADX INFO: renamed from: f */
    private int m16282f(Location location) {
        if (location == null) {
            return 0;
        }
        try {
            if (location.isFromMockProvider()) {
                return 100;
            }
            if (Math.abs(this.f17544ap - this.f17545aq) >= 3000) {
                this.f17545aq = -1L;
                this.f17548at = false;
                this.f17547as = false;
                this.f17546ar = null;
            } else if (this.f17546ar == null) {
                if (!this.f17547as) {
                    return 200;
                }
                if (this.f17548at) {
                    return 300;
                }
            } else if (!this.f17548at && this.f17547as) {
                return UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
            }
            if (this.f17544ap > 0 && this.f17545aq == -1) {
                return 500;
            }
        } catch (Error | Exception unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C3716d m16239a() {
        try {
            if (f17492f == null) {
                f17492f = new C3716d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f17492f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m16241a(ArrayList<ArrayList<Float>> arrayList) {
        StringBuilder sb2 = new StringBuilder();
        if (arrayList.size() == 0) {
            return sb2.toString();
        }
        boolean z10 = true;
        for (ArrayList<Float> arrayList2 : arrayList) {
            if (arrayList2.size() == 6) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append("|");
                }
                sb2.append(String.format("%.1f;", arrayList2.get(0)));
                sb2.append(String.format("%.1f;", arrayList2.get(1)));
                sb2.append(String.format("%.1f;", arrayList2.get(2)));
                sb2.append(String.format("%.0f;", arrayList2.get(3)));
                sb2.append(String.format("%.0f;", arrayList2.get(4)));
                sb2.append(String.format("%.0f", arrayList2.get(5)));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public ArrayList<ArrayList<Float>> m16244a(ArrayList<ArrayList<Float>> arrayList, boolean z10, float f10) {
        ArrayList<ArrayList<Float>> arrayList2 = new ArrayList<>();
        if (arrayList.size() <= 40 && arrayList.size() != 0) {
            for (ArrayList<Float> arrayList3 : arrayList) {
                if (arrayList3.size() == 6) {
                    float fFloatValue = arrayList3.get(3).floatValue();
                    float fFloatValue2 = arrayList3.get(2).floatValue();
                    if (!z10 || fFloatValue >= 1.0f) {
                        if (f10 <= LlmConfig.TEMPERATURE_MIN || fFloatValue2 >= f10) {
                            arrayList2.add(arrayList3);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public ArrayList<ArrayList<Float>> m16245a(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, float f10) {
        ArrayList<ArrayList<Float>> arrayList = new ArrayList<>();
        if (z10) {
            arrayList.addAll(m16244a(this.f17532ac, z14, f10));
        }
        if (z11) {
            arrayList.addAll(m16244a(this.f17533ad, z14, f10));
        }
        if (z12) {
            arrayList.addAll(m16244a(this.f17534ae, z14, f10));
        }
        if (z13) {
            arrayList.addAll(m16244a(this.f17535af, z14, f10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m16299a(int i10) {
        a aVar;
        LocationManager locationManager;
        if (i10 != 0) {
            if (i10 == 2) {
                this.f17554az = false;
            } else if (i10 == 1) {
            }
            if (!this.f17553ay || this.f17554az || !this.f17564p || (aVar = this.f17517X) == null || (locationManager = this.f17558h) == null) {
                return;
            }
            try {
                locationManager.unregisterGnssMeasurementsCallback(aVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f17517X = null;
            this.f17552ax = false;
            return;
        }
        this.f17554az = false;
        this.f17553ay = false;
        if (this.f17553ay) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16246a(Location location, int i10) {
        if (location == null) {
            this.f17559i = null;
            return;
        }
        if (f17488a == 0) {
            try {
                location.getExtras().getInt("satellites");
            } catch (Exception unused) {
            }
        }
        if (this.f17566r && C3746h.m16473a(location.getSpeed(), LlmConfig.TEMPERATURE_MIN) && !C3746h.m16472a(this.f17509M, 0.0d) && System.currentTimeMillis() - this.f17510N < 2000.0d) {
            location.setSpeed((float) this.f17509M);
        }
        Location location2 = new Location(location);
        this.f17506J = System.currentTimeMillis();
        this.f17559i = location;
        int i11 = f17488a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f17559i.setTime(jCurrentTimeMillis);
        float speed = (float) (((double) this.f17559i.getSpeed()) * 3.6d);
        if (!this.f17559i.hasSpeed()) {
            speed = -1.0f;
        }
        if (i11 == 0) {
            try {
                i11 = this.f17559i.getExtras().getInt("satellites");
            } catch (Exception unused2) {
            }
        }
        this.f17504H = String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d", Double.valueOf(this.f17559i.getLongitude()), Double.valueOf(this.f17559i.getLatitude()), Float.valueOf(speed), Float.valueOf(this.f17559i.getBearing()), Integer.valueOf(i11), Long.valueOf(jCurrentTimeMillis));
        if (this.f17559i != null) {
            BDLocation bDLocation = new BDLocation(m16306f());
            C3652e.m15824a().m15833a(bDLocation, "gcj02", this.f17559i);
            Bundle extras = location.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt("sat_num", i11);
            if (Math.abs(System.currentTimeMillis() - this.f17523aD) >= 3000) {
                extras.putBoolean("is_support_beidou", false);
            } else {
                extras.putBoolean("is_support_beidou", true);
            }
            bDLocation.setExtrainfo(extras);
            Location location3 = this.f17559i;
            if (location3 != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(location3.getProvider())) {
                bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            m16300a(bDLocation);
            if (f17488a > 2 && C3673z.m16101a(this.f17559i, true) && "gps".equals(this.f17559i.getProvider())) {
                boolean zM16360j = C3718f.m16318a().m16360j();
                C3674a c3674aM16356f = C3718f.m16318a().m16356f();
                if (c3674aM16356f != null) {
                    C3669v.m16073a(new C3674a(c3674aM16356f));
                }
                C3669v.m16071a(System.currentTimeMillis());
                C3669v.m16072a(new Location(this.f17559i));
                C3669v.m16074a(C3649b.m15771a().m15785c());
                C3669v.m16076b(C3652e.m15824a().m15835c());
                if (!zM16360j) {
                    C3647aa.m15758a().m15761b();
                }
            }
        }
        if ("gps".equals(location2.getProvider())) {
            C3647aa.m15758a().m15760a(location2, f17488a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16300a(BDLocation bDLocation) {
        if (C3746h.f17887l || m16282f(this.f17559i) <= 0) {
            C3649b.m15771a().m15790d(bDLocation);
        } else {
            C3649b.m15771a().m15786c(bDLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16253a(String str) {
        if (TextUtils.isEmpty(str) || !m16265b(str)) {
            return;
        }
        if (str.startsWith("$GPGGA,")) {
            m16254a(str, 2, 4, 6);
        } else if (str.startsWith("$GPRMC,")) {
            m16254a(str, 3, 5, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX INFO: renamed from: a */
    private void m16254a(String str, int i10, int i11, int i12) {
        if (TextUtils.isEmpty(str) || !m16265b(str)) {
            return;
        }
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
        if (str.startsWith("$GPGGA,")) {
            if (strArrSplit.length < 7) {
                return;
            }
        } else if (str.startsWith("$GPRMC,") && strArrSplit.length < 6) {
            return;
        }
        if (TextUtils.isEmpty(strArrSplit[i10].trim()) || strArrSplit[i10].trim().length() <= 2) {
            this.f17546ar = null;
        } else {
            try {
                double dDoubleValue = Double.valueOf(strArrSplit[i10].substring(0, 2)).doubleValue() + (Double.valueOf(strArrSplit[i10].substring(2)).doubleValue() / 60.0d);
                if (this.f17546ar == null) {
                    this.f17546ar = new BDLocation();
                }
                this.f17546ar.setLatitude(dDoubleValue);
            } catch (NumberFormatException unused) {
                this.f17548at = true;
            }
        }
        if (this.f17546ar == null || TextUtils.isEmpty(strArrSplit[i11].trim()) || strArrSplit[i11].trim().length() <= 3) {
            this.f17546ar = null;
        } else {
            try {
                this.f17546ar.setLongitude(Double.valueOf(strArrSplit[i11].substring(0, 3)).doubleValue() + (Double.valueOf(strArrSplit[i11].substring(3)).doubleValue() / 60.0d));
            } catch (NumberFormatException unused2) {
                this.f17548at = true;
            }
        }
        if (!TextUtils.isEmpty(strArrSplit[i12].trim())) {
            if (i12 == 2) {
                if (TextUtils.equals(strArrSplit[i12], "V")) {
                    this.f17547as = false;
                } else if (TextUtils.equals(strArrSplit[i12], "A")) {
                    this.f17547as = true;
                }
            } else if (i12 == 6) {
                if (TextUtils.equals(strArrSplit[i12], "0")) {
                    this.f17547as = false;
                } else {
                    this.f17547as = true;
                }
            }
        }
        if (this.f17546ar != null) {
            this.f17548at = false;
        }
        this.f17545aq = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16255a(String str, Location location) {
        if (location == null) {
            return;
        }
        String str2 = str + C3649b.m15771a().m15785c();
        boolean zM16360j = C3718f.m16318a().m16360j();
        C3674a c3674aM16356f = C3718f.m16318a().m16356f();
        if (c3674aM16356f != null) {
            C3669v.m16073a(new C3674a(c3674aM16356f));
        }
        C3669v.m16071a(System.currentTimeMillis());
        C3669v.m16072a(new Location(location));
        C3669v.m16074a(str2);
        C3669v.m16076b(C3652e.m15824a().m15835c());
        if (zM16360j) {
            return;
        }
        C3673z.m16096a(C3669v.m16077c(), (C3723k) null, C3669v.m16078d(), str2, C3669v.m16079e());
    }

    /* JADX INFO: renamed from: a */
    public void m16301a(boolean z10) {
        if (z10) {
            m16303c();
        } else {
            m16304d();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16256a(Location location, Location location2, boolean z10) {
        if (location == location2) {
            return false;
        }
        if (location == null || location2 == null) {
            return true;
        }
        float speed = location2.getSpeed();
        if (z10 && ((C3746h.f17896u == 3 || !C3743e.m16451a().m16453a(location2.getLongitude(), location2.getLatitude())) && speed < 5.0f)) {
            return true;
        }
        float fDistanceTo = location2.distanceTo(location);
        if (speed > C3746h.f17804K) {
            return fDistanceTo > C3746h.f17806M;
        }
        if (speed > C3746h.f17803J) {
            return fDistanceTo > C3746h.f17805L;
        }
        return fDistanceTo > 5.0f;
    }
}
