package com.baidu.tts;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.speechsynthesizer.utility.SpeechDecoder;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.tools.Utility;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.tts.c4 */
/* JADX INFO: loaded from: classes3.dex */
public class C7998c4 {

    /* JADX INFO: renamed from: c */
    public static volatile C7998c4 f38568c;

    /* JADX INFO: renamed from: a */
    public String f38569a = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;

    /* JADX INFO: renamed from: b */
    public HashMap<String, a> f38570b = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.tts.c4$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public long f38571a = 0;

        /* JADX INFO: renamed from: b */
        public String f38572b = "";

        /* JADX INFO: renamed from: c */
        public String f38573c = "";

        public a(C7998c4 c7998c4) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        if (r9.f38570b.get(r10).f38571a < java.lang.System.currentTimeMillis()) goto L34;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m42865a(String str, String str2) {
        try {
            if (!this.f38569a.equals(SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
                return false;
            }
            if (str.equals(str2)) {
                return false;
            }
            try {
                int netType = Utility.getNetType(Utility.getContext());
                String strConcat = BNWebViewClient.URL_HTTP_PREFIX.concat(str.substring(str.indexOf("://") + 3));
                String strConcat2 = BNWebViewClient.URL_HTTP_PREFIX.concat(str2.substring(str2.indexOf("://") + 3));
                LoggerProxy.m42870d("test", "replaced url ".concat(strConcat));
                LoggerProxy.m42870d("test", "replaced url ".concat(strConcat2));
                String str3 = new URL(strConcat).getHost() + JNISearchConst.LAYER_ID_DIVIDER + netType;
                if (this.f38570b.containsKey(str3) && (!this.f38570b.containsKey(str3) || this.f38570b.get(str3) != null)) {
                    if (this.f38570b.containsKey(str3)) {
                        if (this.f38570b.get(str3) != null) {
                        }
                    }
                    return false;
                }
                String host = new URL(strConcat2).getHost();
                a aVar = new a(this);
                String strM42866b = m42866b();
                LoggerProxy.m42870d("HttpDNS", "updateIP: " + host + " localAddress: " + strM42866b);
                long jCurrentTimeMillis = System.currentTimeMillis();
                aVar.f38572b = host;
                aVar.f38573c = strM42866b;
                aVar.f38571a = jCurrentTimeMillis + 300000;
                this.f38570b.put(str3, aVar);
                return true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m42866b() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException e10) {
            LoggerProxy.m42871e("HttpDNS", e10.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m42867c() {
        try {
            return SpeechDecoder.isIpv4Reachable();
        } catch (Throwable th2) {
            th2.toString();
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m42868d() {
        try {
            return SpeechDecoder.isIpv6Reachable();
        } catch (Throwable th2) {
            th2.toString();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m42864a(String str, boolean z10) {
        if (str.isEmpty()) {
            return "";
        }
        System.currentTimeMillis();
        try {
            int netType = Utility.getNetType(Utility.getContext());
            String host = new URL(str).getHost();
            String strM42863a = m42863a(host, netType);
            if (z10 && strM42863a.isEmpty()) {
                strM42863a = m42862a(host);
            }
            if (strM42863a.isEmpty()) {
                try {
                    strM42863a = InetAddress.getByName(host).getHostAddress();
                    if (Utility.isIPv6Address(strM42863a)) {
                        strM42863a = "[" + strM42863a + "]";
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    strM42863a = "";
                }
            }
            return !strM42863a.isEmpty() ? str.replace(host, strM42863a) : "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7998c4 m42861a() {
        if (f38568c == null) {
            synchronized (C7998c4.class) {
                try {
                    if (f38568c == null) {
                        f38568c = new C7998c4();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38568c;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m42863a(String str, int i10) {
        if (!this.f38569a.equals(SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
            return "";
        }
        String str2 = str + JNISearchConst.LAYER_ID_DIVIDER + i10;
        if (this.f38570b.containsKey(str2)) {
            a aVar = this.f38570b.get(str2);
            if (aVar == null) {
                return "";
            }
            String strM42866b = m42866b();
            LoggerProxy.m42870d("HttpDNS", "currentLocalAdd: " + strM42866b + " cacheLocalAdd: " + aVar.f38573c);
            if (!strM42866b.equals(aVar.f38573c)) {
                this.f38570b.clear();
                return "";
            }
            if (aVar.f38571a > System.currentTimeMillis()) {
                return aVar.f38572b;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public String m42862a(String str) {
        String str2;
        String str3;
        if (!this.f38569a.equals(SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
            return "";
        }
        if (String.format("%s.", str).matches("^((\\d|[1-9]\\d|1\\d\\d|2([0-4]\\d|5[0-5]))\\.){4}$") || String.format("%s:", str).matches("^(([\\da-fA-F]{1,4}):){8}$")) {
            return str;
        }
        String[] strArr = {""};
        String strDecryptBASE64 = Utility.decryptBASE64("aHR0cHM6Ly8xODAuNzYuNzYuMTEyL3Y2Lw==");
        boolean zM42867c = m42867c();
        boolean zM42868d = m42868d();
        LoggerProxy.m42870d("HttpDNS", "isIpv4Reachable: " + zM42867c + " isIpv6Reachable:" + m42868d());
        if (zM42868d && zM42867c) {
            strDecryptBASE64 = Utility.decryptBASE64("aHR0cHM6Ly8xODAuNzYuNzYuMTEyL3Y2Lw==");
            str2 = "ipv4,ipv6";
            str3 = "&group=ipv6_11_23";
        } else if (zM42867c || !zM42868d) {
            str2 = "ipv4";
            str3 = "";
        } else {
            strDecryptBASE64 = Utility.decryptBASE64("aHR0cHM6Ly9bMjQwYzo0MDA2Ojo2NjY2XS92Ni8=");
            str2 = "ipv6";
            str3 = "&group=ipv6";
        }
        String str4 = String.format("%s%s/?dn=%s&type=%s%s", strDecryptBASE64, "0012", str, str2, str3);
        LoggerProxy.m42870d("HttpDNS", "HttpDNS url: ".concat(str4));
        C7984a4 c7984a4 = new C7984a4();
        HashMap map = new HashMap();
        map.put("Host", "httpsdns.baidu.com");
        map.put("Accept-Encoding", "identity");
        c7984a4.f38518f = map;
        c7984a4.f38514b = 3000;
        c7984a4.m42843a(str4, "", "GET", new C7991b4(this, str, strArr));
        return strArr[0];
    }
}
