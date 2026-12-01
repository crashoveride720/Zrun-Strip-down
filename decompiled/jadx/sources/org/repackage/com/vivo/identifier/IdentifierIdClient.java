package org.repackage.com.vivo.identifier;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class IdentifierIdClient {

    /* JADX INFO: renamed from: A */
    private static int f88673A = 13;

    /* JADX INFO: renamed from: B */
    private static IdentifierIdObserver f88674B = null;

    /* JADX INFO: renamed from: C */
    private static IdentifierIdObserver f88675C = null;

    /* JADX INFO: renamed from: D */
    private static IdentifierIdObserver f88676D = null;

    /* JADX INFO: renamed from: E */
    private static IdentifierIdObserver f88677E = null;

    /* JADX INFO: renamed from: F */
    private static HandlerThread f88678F = null;

    /* JADX INFO: renamed from: G */
    private static Handler f88679G = null;

    /* JADX INFO: renamed from: H */
    private static String f88680H = null;

    /* JADX INFO: renamed from: I */
    private static String f88681I = null;

    /* JADX INFO: renamed from: J */
    private static String f88682J = null;

    /* JADX INFO: renamed from: K */
    private static String f88683K = null;

    /* JADX INFO: renamed from: L */
    private static String f88684L = null;

    /* JADX INFO: renamed from: M */
    private static String f88685M = null;

    /* JADX INFO: renamed from: N */
    private static String f88686N = null;

    /* JADX INFO: renamed from: O */
    private static volatile IdentifierIdClient f88687O = null;

    /* JADX INFO: renamed from: P */
    private static volatile DataBaseOperation f88688P = null;

    /* JADX INFO: renamed from: R */
    private static int f88689R = 0;

    /* JADX INFO: renamed from: S */
    private static int f88690S = 0;

    /* JADX INFO: renamed from: T */
    private static int f88691T = 0;

    /* JADX INFO: renamed from: U */
    private static int f88692U = 0;

    /* JADX INFO: renamed from: V */
    private static int f88693V = 0;

    /* JADX INFO: renamed from: W */
    private static int f88694W = 0;

    /* JADX INFO: renamed from: X */
    private static int f88695X = 0;

    /* JADX INFO: renamed from: Y */
    private static int f88696Y = 0;

    /* JADX INFO: renamed from: Z */
    private static int f88697Z = 0;

    /* JADX INFO: renamed from: a */
    public static final String f88698a = "persist.sys.identifierid";

    /* JADX INFO: renamed from: aa */
    private static int f88699aa = 0;

    /* JADX INFO: renamed from: ab */
    private static int f88700ab = 0;

    /* JADX INFO: renamed from: ac */
    private static int f88701ac = 0;

    /* JADX INFO: renamed from: b */
    private static final String f88702b = "VMS_SDK_Client";

    /* JADX INFO: renamed from: c */
    private static final String f88703c = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* JADX INFO: renamed from: d */
    private static final String f88704d = "persist.sys.identifierid.supported";

    /* JADX INFO: renamed from: e */
    private static final String f88705e = "com.vivo.vms";

    /* JADX INFO: renamed from: f */
    private static final String f88706f = "appid";

    /* JADX INFO: renamed from: g */
    private static final String f88707g = "type";

    /* JADX INFO: renamed from: h */
    private static final String f88708h = "OAID";

    /* JADX INFO: renamed from: i */
    private static final String f88709i = "VAID";

    /* JADX INFO: renamed from: j */
    private static final String f88710j = "OAIDSTATUS";

    /* JADX INFO: renamed from: k */
    private static Object f88711k = new Object();

    /* JADX INFO: renamed from: l */
    private static final int f88712l = 0;

    /* JADX INFO: renamed from: m */
    private static final int f88713m = 1;

    /* JADX INFO: renamed from: n */
    private static final int f88714n = 2;

    /* JADX INFO: renamed from: o */
    private static final int f88715o = 3;

    /* JADX INFO: renamed from: p */
    private static final int f88716p = 4;

    /* JADX INFO: renamed from: q */
    private static final int f88717q = 5;

    /* JADX INFO: renamed from: r */
    private static final int f88718r = 6;

    /* JADX INFO: renamed from: s */
    private static final int f88719s = 7;

    /* JADX INFO: renamed from: t */
    private static final int f88720t = 8;

    /* JADX INFO: renamed from: u */
    private static final int f88721u = 9;

    /* JADX INFO: renamed from: v */
    private static final int f88722v = 10;

    /* JADX INFO: renamed from: w */
    private static final int f88723w = 11;

    /* JADX INFO: renamed from: x */
    private static final int f88724x = 2000;

    /* JADX INFO: renamed from: y */
    private static Context f88725y = null;

    /* JADX INFO: renamed from: z */
    private static boolean f88726z = false;

    /* JADX INFO: renamed from: Q */
    private final int f88727Q;

    private IdentifierIdClient() {
        m84866D();
        f88688P = new DataBaseOperation(f88725y);
        this.f88727Q = m84881c(f88725y);
    }

    /* JADX INFO: renamed from: C */
    private void m84865C() {
        Executors.newScheduledThreadPool(1).scheduleWithFixedDelay(new Runnable() { // from class: org.repackage.com.vivo.identifier.IdentifierIdClient.1
            @Override // java.lang.Runnable
            public void run() {
                if (IdentifierIdClient.f88689R + IdentifierIdClient.f88690S + IdentifierIdClient.f88695X + IdentifierIdClient.f88699aa + IdentifierIdClient.f88691T + IdentifierIdClient.f88692U + IdentifierIdClient.f88697Z + IdentifierIdClient.f88699aa + IdentifierIdClient.f88693V + IdentifierIdClient.f88694W + IdentifierIdClient.f88700ab + IdentifierIdClient.f88701ac > 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("oaid", IdentifierIdClient.this.m84869a(IdentifierIdClient.f88689R, IdentifierIdClient.f88690S, IdentifierIdClient.f88695X, IdentifierIdClient.f88696Y));
                    contentValues.put("vaid", IdentifierIdClient.this.m84869a(IdentifierIdClient.f88691T, IdentifierIdClient.f88692U, IdentifierIdClient.f88697Z, IdentifierIdClient.f88699aa));
                    contentValues.put("aaid", IdentifierIdClient.this.m84869a(IdentifierIdClient.f88693V, IdentifierIdClient.f88694W, IdentifierIdClient.f88700ab, IdentifierIdClient.f88701ac));
                    IdentifierIdClient.f88688P.m84862a(7, "vivo", new ContentValues[]{contentValues});
                    int unused = IdentifierIdClient.f88689R = IdentifierIdClient.f88690S = IdentifierIdClient.f88691T = IdentifierIdClient.f88692U = IdentifierIdClient.f88693V = IdentifierIdClient.f88694W = 0;
                    int unused2 = IdentifierIdClient.f88695X = IdentifierIdClient.f88696Y = IdentifierIdClient.f88697Z = IdentifierIdClient.f88699aa = IdentifierIdClient.f88700ab = IdentifierIdClient.f88701ac = 0;
                }
            }
        }, 600L, 600L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: D */
    private static void m84866D() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f88678F = handlerThread;
        handlerThread.start();
        f88679G = new Handler(f88678F.getLooper()) { // from class: org.repackage.com.vivo.identifier.IdentifierIdClient.2
            @Override // android.os.Handler
            public void handleMessage(Message message) throws Throwable {
                if (message.what != 11) {
                    Log.e(IdentifierIdClient.f88702b, "message type valid");
                    return;
                }
                int i10 = message.getData().getInt("type");
                try {
                    String strM84860a = IdentifierIdClient.f88688P.m84860a(i10, message.getData().getString("appid"));
                    if (i10 == 0) {
                        String unused = IdentifierIdClient.f88680H = strM84860a;
                        IdentifierIdClient.m84883c(8, IdentifierIdClient.f88680H);
                    } else if (i10 == 1) {
                        if (strM84860a != null) {
                            String unused2 = IdentifierIdClient.f88681I = strM84860a;
                        } else {
                            Log.e(IdentifierIdClient.f88702b, "get vaid failed");
                        }
                        IdentifierIdClient.m84883c(9, IdentifierIdClient.f88681I);
                    } else if (i10 == 2) {
                        if (strM84860a != null) {
                            String unused3 = IdentifierIdClient.f88682J = strM84860a;
                        } else {
                            Log.e(IdentifierIdClient.f88702b, "get aaid failed");
                        }
                        IdentifierIdClient.m84883c(10, IdentifierIdClient.f88682J);
                    } else if (i10 != 3) {
                        if (i10 == 4) {
                            String unused4 = IdentifierIdClient.f88684L = strM84860a;
                        } else if (i10 == 5) {
                            if (strM84860a != null) {
                                String unused5 = IdentifierIdClient.f88685M = strM84860a;
                            } else {
                                Log.e(IdentifierIdClient.f88702b, "get guid failed");
                            }
                        }
                    } else if (strM84860a != null) {
                        String unused6 = IdentifierIdClient.f88683K = strM84860a;
                    } else {
                        Log.e(IdentifierIdClient.f88702b, "get udid failed");
                    }
                } catch (Exception e10) {
                    Log.e(IdentifierIdClient.f88702b, "readException:" + e10.toString());
                }
                synchronized (IdentifierIdClient.f88711k) {
                    IdentifierIdClient.f88711k.notify();
                }
            }
        };
    }

    /* JADX INFO: renamed from: E */
    private static void m84867E() {
        f88726z = "1".equals(m84871a(f88704d, "0")) || "1".equals(m84871a(f88698a, "0"));
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m84874a(Context context, int i10, String str) {
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        if (f88676D == null) {
                            f88676D = new IdentifierIdObserver(f88687O, 2, str);
                            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/" + context.getPackageName()), false, f88676D);
                        }
                    }
                } else if (f88675C == null) {
                    f88675C = new IdentifierIdObserver(f88687O, 1, str);
                    context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str), false, f88675C);
                }
            } else if (f88674B == null) {
                f88674B = new IdentifierIdObserver(f88687O, 0, null);
                context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, f88674B);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m84883c(int i10, String str) {
        if (i10 == 0) {
            if (str == null) {
                f88690S++;
                return;
            } else {
                f88689R++;
                return;
            }
        }
        if (i10 == 1) {
            if (str == null) {
                f88692U++;
                return;
            } else {
                f88691T++;
                return;
            }
        }
        if (i10 == 2) {
            if (str == null) {
                f88694W++;
                return;
            } else {
                f88693V++;
                return;
            }
        }
        switch (i10) {
            case 8:
                if (str != null) {
                    f88695X++;
                } else {
                    f88696Y++;
                }
                break;
            case 9:
                if (str != null) {
                    f88697Z++;
                } else {
                    f88699aa++;
                }
                break;
            case 10:
                if (str != null) {
                    f88700ab++;
                } else {
                    f88701ac++;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m84889e(int i10, String str) {
        synchronized (f88711k) {
            m84913a(i10, str);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                f88711k.wait(2000L);
            } catch (InterruptedException unused) {
                Log.e(f88702b, "queryId: lock error");
            }
            if (SystemClock.uptimeMillis() - jUptimeMillis >= 2000) {
                Log.d(f88702b, "query timeout");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public List m84916b(List<String> list) {
        if (this.f88727Q < f88673A) {
            return null;
        }
        if (list == null || list.size() == 0) {
            Log.e(f88702b, "List is null when delete OAIDBLACK");
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                String[] strArrSplit = list.get(i10).split(SystemInfoUtil.COLON);
                if (strArrSplit.length == 2) {
                    arrayList.add(Boolean.valueOf(f88688P.m84861a(6, "vivo", strArrSplit[0], strArrSplit[1])));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            Log.e(f88702b, "delete OAIDBLACK failure");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m84918d() {
        String str = f88680H;
        if (str != null) {
            m84883c(0, str);
            return f88680H;
        }
        m84886d(0, null);
        if (f88674B == null) {
            m84874a(f88725y, 0, null);
        }
        m84883c(0, f88680H);
        return f88680H;
    }

    /* JADX INFO: renamed from: f */
    public String m84920f() {
        String str = f88681I;
        if (str != null) {
            m84883c(1, str);
            return f88681I;
        }
        m84886d(1, "vivo");
        if (f88675C == null) {
            m84874a(f88725y, 1, "vivo");
        }
        m84883c(1, f88681I);
        return f88681I;
    }

    /* JADX INFO: renamed from: g */
    public String m84921g() {
        String str = f88682J;
        if (str != null) {
            m84883c(2, str);
            return f88682J;
        }
        m84889e(2, "vivo");
        if (f88676D == null) {
            m84874a(f88725y, 2, "vivo");
        }
        m84883c(2, f88682J);
        return f88682J;
    }

    /* JADX INFO: renamed from: h */
    public String m84922h() {
        String str = f88682J;
        if (str != null) {
            m84883c(2, str);
            return f88682J;
        }
        m84886d(2, "vivo");
        if (f88676D == null) {
            m84874a(f88725y, 2, "vivo");
        }
        m84883c(2, f88682J);
        return f88682J;
    }

    /* JADX INFO: renamed from: i */
    public String m84923i() {
        m84889e(4, null);
        return f88684L;
    }

    /* JADX INFO: renamed from: j */
    public String m84924j() {
        String str = f88685M;
        if (str != null) {
            return str;
        }
        m84889e(5, "vivo");
        return f88685M;
    }

    /* JADX INFO: renamed from: k */
    public String m84925k() {
        String str = f88685M;
        if (str != null) {
            return str;
        }
        m84886d(5, "vivo");
        return f88685M;
    }

    /* JADX INFO: renamed from: d */
    private void m84886d(int i10, String str) {
        m84913a(i10, str);
    }

    /* JADX INFO: renamed from: e */
    public String m84919e() {
        String str = f88681I;
        if (str != null) {
            m84883c(1, str);
            return f88681I;
        }
        m84889e(1, "vivo");
        if (f88675C == null) {
            m84874a(f88725y, 1, "vivo");
        }
        m84883c(1, f88681I);
        return f88681I;
    }

    /* JADX INFO: renamed from: b */
    public static IdentifierIdClient m84878b(Context context) {
        if (m84875a()) {
            return m84873a(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public String m84915b() {
        String str = f88683K;
        if (str != null) {
            return str;
        }
        m84889e(3, null);
        return f88683K;
    }

    /* JADX INFO: renamed from: c */
    private static int m84881c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f88705e, 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m84917c() {
        String str = f88680H;
        if (str != null) {
            m84883c(0, str);
            return f88680H;
        }
        m84889e(0, null);
        if (f88674B == null) {
            m84874a(f88725y, 0, null);
        }
        m84883c(0, f88680H);
        return f88680H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m84869a(int i10, int i11, int i12, int i13) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i10);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(i11);
        stringBuffer.append(";");
        stringBuffer.append(i12);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(i13);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static IdentifierIdClient m84873a(Context context) {
        if (f88725y == null) {
            if (context == null) {
                return null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            f88725y = context;
        }
        if (f88687O == null) {
            synchronized (IdentifierIdClient.class) {
                try {
                    if (f88687O == null) {
                        f88687O = new IdentifierIdClient();
                        f88687O.m84865C();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f88687O;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84875a() {
        if (!f88726z) {
            m84867E();
        }
        return f88726z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84914a(List<String> list) {
        if (this.f88727Q < f88673A) {
            return false;
        }
        if (list == null || list.size() == 0) {
            Log.e(f88702b, "List is null when insert OAIDBLACK");
            return false;
        }
        try {
            ContentValues[] contentValuesArr = new ContentValues[list.size()];
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
            for (int i10 = 0; i10 < list.size(); i10++) {
                ContentValues contentValues = new ContentValues();
                String[] strArrSplit = list.get(i10).split(SystemInfoUtil.COLON);
                if (strArrSplit.length != 2) {
                    return false;
                }
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                contentValues.put("packageName", str2);
                contentValues.put("uid", str3);
                contentValues.put("value", str);
                contentValuesArr[i10] = contentValues;
            }
            return f88688P.m84862a(6, "vivo", contentValuesArr);
        } catch (Exception unused) {
            Log.e(f88702b, "insert OAIDBLACK failure");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84913a(int i10, String str) {
        Message messageObtainMessage = f88679G.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i10);
        if (i10 == 1 || i10 == 2 || i10 == 6) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        f88679G.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: a */
    private static String m84871a(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "0");
            } catch (Exception e10) {
                Log.e(f88702b, "getProperty: invoke is error" + e10.getMessage());
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }
}
