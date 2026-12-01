package com.baidu.p051a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.baidu.a.c */
/* JADX INFO: loaded from: classes.dex */
public class C2887c extends BroadcastReceiver {

    /* JADX INFO: renamed from: f */
    private static boolean f13618f = true;

    /* JADX INFO: renamed from: g */
    private static boolean f13619g = true;

    /* JADX INFO: renamed from: b */
    private boolean f13621b = false;

    /* JADX INFO: renamed from: c */
    private boolean f13622c = true;

    /* JADX INFO: renamed from: d */
    private boolean f13623d = true;

    /* JADX INFO: renamed from: e */
    private String f13624e = "";

    /* JADX INFO: renamed from: a */
    ExecutorService f13620a = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: com.baidu.a.c$a */
    public class a implements Callable<Object> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            DatagramSocket datagramSocket;
            DatagramSocket datagramSocket2;
            InetSocketAddress inetSocketAddress = new InetSocketAddress("2001:4860:4860::8888", 443);
            InetSocketAddress inetSocketAddress2 = new InetSocketAddress("180.76.76.76", 80);
            try {
                datagramSocket = new DatagramSocket();
                try {
                    datagramSocket.connect(inetSocketAddress2);
                    boolean unused = C2887c.f13619g = true;
                } catch (SocketException unused2) {
                    boolean unused3 = C2887c.f13619g = false;
                }
            } catch (SocketException unused4) {
                datagramSocket = null;
            }
            if (datagramSocket != null) {
                try {
                    datagramSocket.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            try {
                datagramSocket2 = new DatagramSocket();
                try {
                    datagramSocket2.connect(inetSocketAddress);
                    boolean unused5 = C2887c.f13618f = true;
                } catch (SocketException unused6) {
                    datagramSocket = datagramSocket2;
                    boolean unused7 = C2887c.f13618f = false;
                    datagramSocket2 = datagramSocket;
                }
            } catch (SocketException unused8) {
            }
            if (datagramSocket2 != null) {
                try {
                    datagramSocket2.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            C2894j.m12725a("isIPv4Reachable(%s), isIPv6Reachable(%s)", Boolean.valueOf(C2887c.f13619g), Boolean.valueOf(C2887c.f13618f));
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12634a(Context context) {
        C2894j.m12725a("Network change, clearCache(%b) httpDnsPrefetch(%b)", Boolean.valueOf(this.f13622c), Boolean.valueOf(this.f13623d));
        C2891g c2891gM12677a = C2891g.m12677a();
        c2891gM12677a.m12709b();
        C2884a c2884aM12606a = C2884a.m12606a(context);
        m12641a();
        ArrayList<String> arrayListM12664b = c2884aM12606a.m12611a().m12664b();
        if (this.f13622c) {
            c2884aM12606a.m12611a().m12661a();
            c2884aM12606a.m12617b().m12661a();
        }
        if (!this.f13623d || arrayListM12664b == null || arrayListM12664b.isEmpty()) {
            return;
        }
        c2891gM12677a.m12707a(arrayListM12664b, new C2893i(context));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12636c() {
        return f13618f;
    }

    /* JADX INFO: renamed from: b */
    public void m12643b(boolean z10) {
        this.f13623d = z10;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String string;
        String extraInfo;
        String str = "";
        if (!this.f13621b) {
            this.f13621b = true;
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                m12634a(context);
                return;
            }
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
            try {
                if (networkInfo == null || networkInfo.getState() != NetworkInfo.State.CONNECTED) {
                    if (networkInfo2 == null || networkInfo2.getState() != NetworkInfo.State.CONNECTED) {
                        string = "";
                    } else {
                        extraInfo = networkInfo2.getExtraInfo();
                    }
                    if (!this.f13624e.equals(string) && string != "") {
                        C2894j.m12725a("Current net type: %s.", string);
                        m12634a(context);
                    }
                    this.f13624e = string;
                }
                extraInfo = networkInfo.getExtraInfo();
                if (!this.f13624e.equals(string)) {
                    C2894j.m12725a("Current net type: %s.", string);
                    m12634a(context);
                }
            } catch (RuntimeException e10) {
                String str2 = string;
                e = e10;
                str = str2;
                e.printStackTrace();
                try {
                    m12634a(context);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                string = str;
            }
            string = extraInfo.toString();
            this.f13624e = string;
        } catch (RuntimeException e12) {
            e = e12;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12635b() {
        return f13619g;
    }

    /* JADX INFO: renamed from: a */
    public void m12641a() {
        this.f13620a.submit(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m12642a(boolean z10) {
        this.f13622c = z10;
    }
}
