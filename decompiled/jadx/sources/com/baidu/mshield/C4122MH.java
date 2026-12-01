package com.baidu.mshield;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.core.C4148a;
import com.baidu.mshield.key.C4150a;
import com.baidu.mshield.p088b.p089a.C4126a;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p095rp.Receiver;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4163b;
import com.baidu.mshield.utility.C4168g;
import com.baidu.sec.privacy.InterfaceC7961a;
import com.baidu.sec.privacy.p228b.C7963b;
import com.baidu.xclient.gdid.C8158a;
import com.umeng.ccg.C11902a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.mshield.MH */
/* JADX INFO: loaded from: classes2.dex */
public class C4122MH {
    private static boolean isLoad = false;
    private static Receiver sdkRceiver;

    /* JADX INFO: renamed from: com.baidu.mshield.MH$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f20653a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ HashMap f20654b;

        /* JADX INFO: renamed from: com.baidu.mshield.MH$a$a, reason: collision with other inner class name */
        public class C21509a implements InterfaceC7961a {
            public C21509a(a aVar) {
            }

            @Override // com.baidu.sec.privacy.InterfaceC7961a
            /* JADX INFO: renamed from: a */
            public boolean mo17919a() {
                C4134a.m17967b("MethodImpl.isAgreePolicy()=" + C4148a.m18029a());
                return C4148a.m18029a();
            }
        }

        public a(Context context, HashMap map) {
            this.f20653a = context;
            this.f20654b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4134a.m17967b("===pre isUserAuthPrv===");
            C8158a.m43108f(this.f20653a);
            C7963b.m42683a(this.f20653a, "mshield", new C21509a(this));
            C4126a.f20658a = "985050001";
            if (C4122MH.initAppkey(this.f20653a)) {
                C4163b.m18196a(this.f20653a).m18202b();
                String[] strArrM18195i = C4162a.m18195i(this.f20653a);
                if (strArrM18195i.length == 2) {
                    C4122MH.registerSDKReceiver(this.f20653a);
                    String str = strArrM18195i[0];
                    C4126a.f20658a = str;
                    C4148a.m18026a(this.f20653a, str, strArrM18195i[1], this.f20654b, 0);
                }
            }
        }
    }

    private C4122MH() {
    }

    public static String getVersion(Context context) {
        return "4.2.6";
    }

    /* JADX INFO: renamed from: gz */
    public static String m17917gz(Context context) {
        return C4148a.m18031b(context);
    }

    public static String gzfi(Context context, String str, int i10, String str2, HashMap<String, String> map) {
        try {
            if (C4162a.m18194h(context) == 1) {
                if (!isLoad) {
                    init(context, map);
                }
                return C4148a.m18024a(context, str, i10, str2);
            }
            Bundle bundle = new Bundle();
            bundle.putString("accountId", str);
            bundle.putInt(C11902a.f67825j, i10);
            bundle.putString("para", str2);
            bundle.putBundle("property", obtainBundleFromProperties(map));
            return C4168g.m18232a(context, "gzfi", bundle).getString("result", "");
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return "";
        }
    }

    public static String init(Context context, HashMap<String, String> map) {
        try {
            if (C4162a.m18194h(context) != 1) {
                return C4168g.m18232a(context, "init", obtainBundleFromProperties(map)).getString("result", "");
            }
            if (!isLoad) {
                initPlugin(context, map);
                isLoad = true;
            }
            return m17917gz(context);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean initAppkey(Context context) {
        String[] strArrM18189c = C4162a.m18189c(context);
        return !(strArrM18189c == null || strArrM18189c.length != 2 || TextUtils.isEmpty(strArrM18189c[0]) || TextUtils.isEmpty(strArrM18189c[1])) || C4150a.m18036a(context);
    }

    private static void initPlugin(Context context, HashMap<String, String> map) {
        new Thread(new a(context, map)).start();
    }

    private static Bundle obtainBundleFromProperties(HashMap<String, String> map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    bundle.putString(str, map.get(str));
                }
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerSDKReceiver(Context context) {
        try {
            sdkRceiver = new Receiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.b.r.p");
            if (Build.VERSION.SDK_INT < 33) {
                context.registerReceiver(sdkRceiver, intentFilter);
                return;
            }
            try {
                context.registerReceiver(sdkRceiver, intentFilter, 4);
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        } catch (Throwable th3) {
            C4162a.m18186a(th3);
        }
    }

    public static void setAgreePolicy(Context context, boolean z10) {
        try {
            if (C4162a.m18194h(context) == 1) {
                C4148a.m18028a(z10);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("_agree_policy", z10);
            C4168g.m18232a(context, "setAgreePolicy", bundle);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    public static void setAppStatus(Context context, boolean z10) {
        try {
            if (C4162a.m18194h(context) == 1) {
                if (isLoad) {
                    C4148a.m18032b(z10);
                }
            } else {
                Bundle bundle = new Bundle();
                bundle.putBoolean("_app_status", z10);
                C4168g.m18232a(context, "setAppStatus", bundle);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: ud */
    public static void m17918ud(Context context, HashMap<String, String> map) {
        try {
            if (C4162a.m18194h(context) != 1) {
                C4168g.m18232a(context, "ud", obtainBundleFromProperties(map));
            } else if (isLoad) {
                C4148a.m18027a(context, map);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    public static void unInitPlugin(Context context) {
        try {
            unregisterSDKReceiver(context);
            EngineImpl.getInstance(context).unload();
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    private static void unregisterSDKReceiver(Context context) {
        try {
            Receiver receiver = sdkRceiver;
            if (receiver != null) {
                context.unregisterReceiver(receiver);
                sdkRceiver = null;
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    public static String gzfi(Context context, String str, int i10, HashMap<String, String> map) {
        return gzfi(context, str, i10, null, map);
    }
}
