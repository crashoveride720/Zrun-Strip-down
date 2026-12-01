package com.baidu.location.p075e;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p071c.C3674a;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p071c.C3723k;
import com.baidu.p057b.p065d.C3573d;
import com.hjq.permissions.Permission;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.e.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3746h {

    /* JADX INFO: renamed from: A */
    public static float f17794A = 2.3f;

    /* JADX INFO: renamed from: B */
    public static float f17795B = 3.8f;

    /* JADX INFO: renamed from: C */
    public static int f17796C = 3;

    /* JADX INFO: renamed from: D */
    public static int f17797D = 10;

    /* JADX INFO: renamed from: E */
    public static int f17798E = 2;

    /* JADX INFO: renamed from: F */
    public static int f17799F = 7;

    /* JADX INFO: renamed from: G */
    public static int f17800G = 20;

    /* JADX INFO: renamed from: H */
    public static int f17801H = 70;

    /* JADX INFO: renamed from: I */
    public static int f17802I = 120;

    /* JADX INFO: renamed from: J */
    public static float f17803J = 2.0f;

    /* JADX INFO: renamed from: K */
    public static float f17804K = 10.0f;

    /* JADX INFO: renamed from: L */
    public static float f17805L = 50.0f;

    /* JADX INFO: renamed from: M */
    public static float f17806M = 200.0f;

    /* JADX INFO: renamed from: N */
    public static int f17807N = 16;

    /* JADX INFO: renamed from: O */
    public static int f17808O = 32;

    /* JADX INFO: renamed from: P */
    public static float f17809P = 0.9f;

    /* JADX INFO: renamed from: Q */
    public static int f17810Q = 10000;

    /* JADX INFO: renamed from: R */
    public static float f17811R = 0.5f;

    /* JADX INFO: renamed from: S */
    public static float f17812S = 0.0f;

    /* JADX INFO: renamed from: T */
    public static float f17813T = 0.1f;

    /* JADX INFO: renamed from: U */
    public static int f17814U = 30;

    /* JADX INFO: renamed from: V */
    public static int f17815V = 100;

    /* JADX INFO: renamed from: W */
    public static int f17816W = 0;

    /* JADX INFO: renamed from: X */
    public static int f17817X = 0;

    /* JADX INFO: renamed from: Y */
    public static int f17818Y = 0;

    /* JADX INFO: renamed from: Z */
    public static int f17819Z = 420000;

    /* JADX INFO: renamed from: a */
    public static boolean f17820a = false;

    /* JADX INFO: renamed from: aA */
    public static float f17821aA = 0.75f;

    /* JADX INFO: renamed from: aB */
    public static double f17822aB = -0.10000000149011612d;

    /* JADX INFO: renamed from: aC */
    public static int f17823aC = 0;

    /* JADX INFO: renamed from: aD */
    public static int f17824aD = 0;

    /* JADX INFO: renamed from: aE */
    public static int f17825aE = 1;

    /* JADX INFO: renamed from: aF */
    public static int f17826aF = 1;

    /* JADX INFO: renamed from: aG */
    public static int f17827aG = 0;

    /* JADX INFO: renamed from: aH */
    public static float f17828aH = 0.8f;

    /* JADX INFO: renamed from: aI */
    public static float f17829aI = 0.2f;

    /* JADX INFO: renamed from: aJ */
    public static int f17830aJ = 0;

    /* JADX INFO: renamed from: aK */
    public static int[] f17831aK = null;

    /* JADX INFO: renamed from: aL */
    public static boolean f17832aL = false;

    /* JADX INFO: renamed from: aM */
    public static int f17833aM = 8;

    /* JADX INFO: renamed from: aN */
    public static int f17834aN = 4000;

    /* JADX INFO: renamed from: aO */
    public static int f17835aO = 1;

    /* JADX INFO: renamed from: aP */
    public static boolean f17836aP = false;

    /* JADX INFO: renamed from: aQ */
    public static int f17837aQ = -1;

    /* JADX INFO: renamed from: aR */
    public static int f17838aR = 10;

    /* JADX INFO: renamed from: aS */
    public static int f17839aS = 3;

    /* JADX INFO: renamed from: aT */
    public static int f17840aT = 40;

    /* JADX INFO: renamed from: aU */
    public static double[] f17841aU = null;

    /* JADX INFO: renamed from: aV */
    public static int f17842aV = 1;

    /* JADX INFO: renamed from: aW */
    public static int f17843aW = 1;

    /* JADX INFO: renamed from: aX */
    public static int f17844aX = 1;

    /* JADX INFO: renamed from: aa */
    public static boolean f17847aa = true;

    /* JADX INFO: renamed from: ab */
    public static boolean f17848ab = true;

    /* JADX INFO: renamed from: ac */
    public static int f17849ac = 20;

    /* JADX INFO: renamed from: ad */
    public static int f17850ad = 300;

    /* JADX INFO: renamed from: ae */
    public static int f17851ae = 1000;

    /* JADX INFO: renamed from: af */
    public static int f17852af = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ag */
    public static long f17853ag = 900000;

    /* JADX INFO: renamed from: ah */
    public static long f17854ah = 420000;

    /* JADX INFO: renamed from: ai */
    public static long f17855ai = 180000;

    /* JADX INFO: renamed from: aj */
    public static long f17856aj = 0;

    /* JADX INFO: renamed from: ak */
    public static long f17857ak = 15;

    /* JADX INFO: renamed from: al */
    public static long f17858al = 300000;

    /* JADX INFO: renamed from: am */
    public static int f17859am = 1000;

    /* JADX INFO: renamed from: an */
    public static int f17860an = 0;

    /* JADX INFO: renamed from: ao */
    public static int f17861ao = 30000;

    /* JADX INFO: renamed from: ap */
    public static int f17862ap = 30000;

    /* JADX INFO: renamed from: aq */
    public static float f17863aq = 10.0f;

    /* JADX INFO: renamed from: ar */
    public static float f17864ar = 6.0f;

    /* JADX INFO: renamed from: as */
    public static float f17865as = 10.0f;

    /* JADX INFO: renamed from: at */
    public static int f17866at = 60;

    /* JADX INFO: renamed from: au */
    public static int f17867au = 70;

    /* JADX INFO: renamed from: av */
    public static int f17868av = 6;

    /* JADX INFO: renamed from: aw */
    public static String f17869aw = null;

    /* JADX INFO: renamed from: ax */
    public static boolean f17870ax = false;

    /* JADX INFO: renamed from: ay */
    public static int f17871ay = 16;

    /* JADX INFO: renamed from: az */
    public static int f17872az = 15;

    /* JADX INFO: renamed from: b */
    public static boolean f17873b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f17878c = false;

    /* JADX INFO: renamed from: d */
    public static int f17879d = 0;

    /* JADX INFO: renamed from: e */
    public static String f17880e = "no";

    /* JADX INFO: renamed from: f */
    public static int f17881f = 4;

    /* JADX INFO: renamed from: g */
    public static boolean f17882g = false;

    /* JADX INFO: renamed from: h */
    public static boolean f17883h = false;

    /* JADX INFO: renamed from: i */
    public static boolean f17884i = false;

    /* JADX INFO: renamed from: j */
    public static boolean f17885j = false;

    /* JADX INFO: renamed from: k */
    public static boolean f17886k = false;

    /* JADX INFO: renamed from: l */
    public static boolean f17887l = false;

    /* JADX INFO: renamed from: m */
    public static String f17888m = "gcj02";

    /* JADX INFO: renamed from: n */
    public static String f17889n = "";

    /* JADX INFO: renamed from: o */
    public static boolean f17890o = true;

    /* JADX INFO: renamed from: p */
    public static int f17891p = 3;

    /* JADX INFO: renamed from: q */
    public static double f17892q = 0.0d;

    /* JADX INFO: renamed from: r */
    public static double f17893r = 0.0d;

    /* JADX INFO: renamed from: s */
    public static double f17894s = 0.0d;

    /* JADX INFO: renamed from: t */
    public static double f17895t = 0.0d;

    /* JADX INFO: renamed from: u */
    public static int f17896u = 0;

    /* JADX INFO: renamed from: v */
    public static byte[] f17897v = null;

    /* JADX INFO: renamed from: w */
    public static boolean f17898w = false;

    /* JADX INFO: renamed from: x */
    public static int f17899x = 0;

    /* JADX INFO: renamed from: y */
    public static float f17900y = 1.1f;

    /* JADX INFO: renamed from: z */
    public static float f17901z = 2.2f;

    /* JADX INFO: renamed from: bd */
    private static String f17877bd = Build.MANUFACTURER;

    /* JADX INFO: renamed from: aY */
    public static boolean f17845aY = false;

    /* JADX INFO: renamed from: aZ */
    public static String f17846aZ = null;

    /* JADX INFO: renamed from: ba */
    public static int f17874ba = -1;

    /* JADX INFO: renamed from: bb */
    public static String f17875bb = null;

    /* JADX INFO: renamed from: bc */
    public static String f17876bc = null;

    /* JADX INFO: renamed from: a */
    public static String m16468a(C3674a c3674a, C3723k c3723k, Location location, String str, int i10, boolean z10) {
        String strM16348b;
        StringBuffer stringBuffer = new StringBuffer(2048);
        if (c3674a != null && (strM16348b = C3718f.m16318a().m16348b(c3674a)) != null) {
            stringBuffer.append(strM16348b);
        }
        if (c3723k != null) {
            String strM16338a = C3718f.m16318a().m16338a(i10 == 0 ? f17807N : f17872az, true, c3723k, f17871ay);
            if (strM16338a != null) {
                stringBuffer.append(strM16338a);
            }
        }
        if (location != null) {
            String strM16259b = (f17879d == 0 || i10 == 0) ? C3716d.m16259b(location) : C3716d.m16269c(location);
            if (strM16259b != null) {
                stringBuffer.append(strM16259b);
            }
        }
        String strM16432a = C3738b.m16430a().m16432a(i10 == 0);
        if (strM16432a != null) {
            stringBuffer.append(strM16432a);
        }
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(C3716d.m16239a().m16312m());
        String strM16340a = C3718f.m16318a().m16340a(c3674a);
        if (strM16340a != null && strM16340a.length() + stringBuffer.length() < 2000) {
            stringBuffer.append(strM16340a);
        }
        String string = stringBuffer.toString();
        if (location != null && c3723k != null) {
            try {
                float speed = location.getSpeed();
                int i11 = f17879d;
                int iM16333a = C3718f.m16318a().m16333a(c3723k);
                int iM16399a = c3723k.m16399a();
                boolean z11 = c3723k.f17648d;
                if (speed < f17864ar && ((i11 == 1 || i11 == 0) && (iM16333a < f17866at || z11))) {
                    f17891p = 1;
                    return string;
                }
                if (speed < f17865as && ((i11 == 1 || i11 == 0 || i11 == 3) && (iM16333a < f17867au || iM16399a > f17868av))) {
                    f17891p = 2;
                    return string;
                }
            } catch (Exception unused) {
                f17891p = 3;
                return string;
            }
        }
        f17891p = 3;
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static byte[] m16482b(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th2;
        IOException e10;
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                try {
                    byte[] bArr2 = new byte[2048];
                    while (true) {
                        int i10 = gZIPInputStream.read(bArr2);
                        if (i10 < 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i10);
                    }
                } catch (IOException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (gZIPInputStream != null) {
                    try {
                        gZIPInputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (IOException e14) {
            gZIPInputStream = null;
            e10 = e14;
        } catch (Throwable th4) {
            gZIPInputStream = null;
            th2 = th4;
            if (gZIPInputStream != null) {
                gZIPInputStream.close();
            }
            throw th2;
        }
        gZIPInputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: c */
    public static String m16484c() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet6Address) && inetAddressNextElement.getHostAddress() != null && !inetAddressNextElement.getHostAddress().startsWith("fe80:")) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m16487d(Context context) {
        int iM16463a = m16463a(context, Permission.ACCESS_COARSE_LOCATION);
        int iM16463a2 = m16463a(context, Permission.ACCESS_FINE_LOCATION);
        int iM16463a3 = m16463a(context, Permission.READ_PHONE_STATE);
        if (Build.VERSION.SDK_INT < 29) {
            return "&per=" + iM16463a + "|" + iM16463a2 + "|" + iM16463a3;
        }
        return "&per=" + iM16463a + "|" + iM16463a2 + "|" + iM16463a3 + "|" + m16463a(context, Permission.ACCESS_BACKGROUND_LOCATION);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX INFO: renamed from: e */
    public static String m16489e() {
        String path;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    path = Environment.getExternalStorageDirectory().getPath();
                } else {
                    path = null;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            path = null;
        }
        if (path == null && Build.VERSION.SDK_INT > 28 && ServiceC3747f.getServiceContext() != null) {
            try {
                path = ServiceC3747f.getServiceContext().getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
            } catch (Exception unused) {
                path = null;
            }
        }
        if (path != null) {
            try {
                File file = new File(path.concat("/baidu/tempdata"));
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return path;
    }

    /* JADX INFO: renamed from: f */
    public static String m16492f(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m16494g() {
        try {
            File file = new File(ServiceC3747f.getServiceContext().getFilesDir() + File.separator + "lldt");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m16495h() {
        try {
            File file = new File(ServiceC3747f.getServiceContext().getFilesDir() + File.separator + "/baidu/tempdata");
            if (!file.exists()) {
                file.mkdirs();
            }
            return ServiceC3747f.getServiceContext().getFilesDir().getPath();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m16497i() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ServiceC3747f.getServiceContext().getFilesDir());
            String str = File.separator;
            sb2.append(str);
            sb2.append("/baidu/tempdata");
            File file = new File(sb2.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            return ServiceC3747f.getServiceContext().getFilesDir().getPath() + str + "/baidu/tempdata";
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m16499j() {
        return m16479b("ro.mediatek.platform");
    }

    /* JADX INFO: renamed from: k */
    public static SSLSocketFactory m16500k() throws Exception {
        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.baidu.location.e.h.1
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                for (X509Certificate x509Certificate : x509CertificateArr) {
                    x509Certificate.checkValidity();
                }
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        return sSLContext.getSocketFactory();
    }

    /* JADX INFO: renamed from: f */
    public static String m16491f() {
        String strM16489e = m16489e();
        if (strM16489e == null) {
            return null;
        }
        return strM16489e.concat("/baidu/tempdata");
    }

    /* JADX INFO: renamed from: g */
    public static int m16493g(Context context) {
        int iM16463a = m16463a(context, Permission.ACCESS_FINE_LOCATION) | m16463a(context, Permission.ACCESS_COARSE_LOCATION);
        if (m16478b(context) != 0 && iM16463a == 1) {
            return 1;
        }
        if (m16478b(context) == 0 || iM16463a == 1) {
            return (m16478b(context) >= 1 || iM16463a != 1) ? 0 : -1;
        }
        return -2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m16496h(Context context) {
        if (context == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 31 && m16463a(context, Permission.ACCESS_FINE_LOCATION) == 0 && m16463a(context, Permission.ACCESS_COARSE_LOCATION) == 1;
    }

    /* JADX INFO: renamed from: c */
    public static long m16483c(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime() / 1000;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16485c(Context context) {
        int iM16463a;
        if (context != null) {
            try {
                iM16463a = m16463a(context, Permission.ACCESS_COARSE_LOCATION);
            } catch (Exception e10) {
                e10.printStackTrace();
                iM16463a = 1;
            }
            boolean z10 = iM16463a == 1;
            if (!z10) {
                return z10;
            }
            try {
                return Settings.Secure.getInt(context.getContentResolver(), "location_mode", 1) != 0 ? z10 : false;
            } catch (Exception unused) {
                return z10;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m16498i(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (Build.VERSION.SDK_INT >= 29) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                return activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m16479b(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                if (TextUtils.isEmpty(line)) {
                    return null;
                }
                return line;
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m16480b() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m16481b(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m16478b(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", -1);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m16486d() {
        return C3742d.f17739k;
    }

    /* JADX INFO: renamed from: d */
    public static String m16488d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("enc3")) {
                return new String(m16482b(Base64.decode(jSONObject.optString("enc3").getBytes(), 0)), "UTF-8");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public static String m16490e(Context context) {
        int type = -1;
        if (context != null) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                    type = activeNetworkInfo.getType();
                }
            } catch (Throwable unused) {
            }
        }
        return "&netc=" + type;
    }

    /* JADX INFO: renamed from: a */
    public static int m16462a(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Exception unused) {
            return 2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m16463a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0 ? 1 : 0;
        } catch (Exception unused) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m16464a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    /* JADX INFO: renamed from: a */
    public static int m16465a(String str, String str2, String str3) {
        int iIndexOf;
        int length;
        int iIndexOf2;
        if (str == null || str.equals("") || (iIndexOf = str.indexOf(str2)) == -1 || (iIndexOf2 = str.indexOf(str3, (length = iIndexOf + str2.length()))) == -1) {
            return Integer.MIN_VALUE;
        }
        String strSubstring = str.substring(length, iIndexOf2);
        if (strSubstring.equals("")) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(strSubstring);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m16466a() {
        Calendar calendar = Calendar.getInstance();
        int i10 = calendar.get(5);
        return String.format(Locale.CHINA, "%d-%02d-%02d %02d:%02d:%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(i10), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)));
    }

    /* JADX INFO: renamed from: a */
    public static String m16467a(C3674a c3674a, C3723k c3723k, Location location, String str, int i10) {
        return m16468a(c3674a, c3723k, location, str, i10, false);
    }

    /* JADX INFO: renamed from: a */
    public static double m16461a(double d10, double d11, double d12, double d13) {
        float[] fArr = new float[1];
        Location.distanceBetween(d10, d11, d12, d13, fArr);
        return fArr[0];
    }

    /* JADX INFO: renamed from: a */
    public static String m16469a(String str) {
        return Jni.en1(f17889n + ";" + str);
    }

    /* JADX INFO: renamed from: a */
    public static String m16470a(byte[] bArr, String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (z10) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m16471a(byte[] bArr, boolean z10) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return m16470a(messageDigest.digest(), "", z10);
        } catch (NoSuchAlgorithmException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16472a(double d10, double d11) {
        return Math.abs(d10 - d11) <= 1.192092896E-7d;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16473a(float f10, float f11) {
        return Math.abs(f10 - f11) <= 1.1920929E-7f;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16474a(Location location) {
        String str;
        if (location != null && (str = f17877bd) != null && "huawei".equalsIgnoreCase(str)) {
            try {
                Bundle extras = location.getExtras();
                if (extras != null && (extras.getInt("SourceType") & 128) == 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16475a(BDLocation bDLocation) {
        int locType = bDLocation.getLocType();
        return (locType > 100 && locType < 200) || locType == 62;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16476a(int[] iArr) {
        if (iArr != null && iArr.length >= 18) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m16477a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
