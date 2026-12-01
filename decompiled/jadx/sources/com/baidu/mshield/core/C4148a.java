package com.baidu.mshield.core;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.C4123a;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p088b.p089a.C4132g;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4164c;
import com.baidu.sec.privacy.p228b.C7963b;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.baidu.mshield.core.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4148a {

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, String> f20685a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public static volatile boolean f20686b;

    /* JADX INFO: renamed from: com.baidu.mshield.core.a$a */
    public static class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4123a f20687a;

        public a(C4123a c4123a) {
            this.f20687a = c4123a;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f20687a.m17923a("4.2.6", this.f20687a.m17922a("4.2.6") - 1);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003a */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m18027a(Context context, HashMap<String, String> map) {
        if (map != null) {
            if (map.size() == 0) {
                return;
            }
            synchronized (f20685a) {
                try {
                    for (String str : map.keySet()) {
                        f20685a.put(str, map.get(str));
                    }
                    C4132g.m17959b(map);
                    EngineImpl.getInstance(context).m18237ud(map);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18031b(Context context) {
        try {
            C4159a c4159aM18089a = C4159a.m18089a(context);
            String strM18125e = c4159aM18089a.m18125e();
            if (!TextUtils.isEmpty(strM18125e)) {
                return strM18125e;
            }
            String strM18164v = c4159aM18089a.m18164v();
            if (!TextUtils.isEmpty(strM18164v)) {
                return strM18164v;
            }
            String strM18212b = C4164c.m18212b(context);
            if (TextUtils.isEmpty(strM18212b)) {
                return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
            }
            String[] strArrSplit = strM18212b.split("\\|");
            if (strArrSplit != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                byte[] bArrMo17933re = C4124F.getInstance().mo17933re(strArrSplit[1].getBytes(), strArrSplit[0].getBytes());
                if (bArrMo17933re == null) {
                    return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
                }
                String str = strArrSplit[0] + C4162a.m18176a(bArrMo17933re);
                c4159aM18089a.m18151m(str);
                return str;
            }
            return strM18212b;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18033c(Context context) {
        try {
            C4134a.m17967b("canRunPlugin=" + m18030a(context));
            if (m18030a(context)) {
                m18034d(context);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18034d(Context context) {
        C4123a c4123a = new C4123a(context);
        c4123a.m17923a("4.2.6", c4123a.m17922a("4.2.6") + 1);
        EngineImpl.getInstance(context).init(0, true);
        new Timer().schedule(new a(c4123a), 30000L);
    }

    /* JADX INFO: renamed from: a */
    public static void m18028a(boolean z10) {
        f20686b = z10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18029a() {
        return f20686b;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18030a(Context context) {
        try {
            C4123a c4123a = new C4123a(context);
            if (c4123a.m17924a()) {
                if (c4123a.m17922a("4.2.6") < c4123a.m17925b()) {
                    return true;
                }
                EngineImpl.getInstance(context).sendWMCrashLog(5);
            }
            return false;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18024a(Context context, String str, int i10, String str2) {
        if (i10 != 0) {
            try {
                if (m18030a(context)) {
                    if (TextUtils.isEmpty(str2)) {
                        EngineImpl.getInstance(context).ice(str, i10);
                    } else {
                        EngineImpl.getInstance(context).ice(str, i10, str2);
                    }
                }
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        }
        return m18031b(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m18026a(Context context, String str, String str2, HashMap<String, String> map, int... iArr) {
        try {
            m18031b(context);
            C4164c.m18212b(context);
            C4132g.m17956a(map);
            EngineImpl.getInstance(context).setSecurityVerifyInfo(str, str2, map);
            EngineImpl.getInstance(context).gpol();
            m18033c(context);
            if (map != null) {
                HashMap<String, String> map2 = f20685a;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18025a(String str) {
        try {
            HashMap<String, String> map = f20685a;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C4162a.m18186a(th3);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18032b(boolean z10) {
        try {
            C7963b.m42685a(z10);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }
}
