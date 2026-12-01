package com.baidu.mshield.p088b.p089a;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4140b;
import com.baidu.mshield.p088b.p093e.C4141c;
import com.baidu.sec.privacy.p232f.C7975e;

/* JADX INFO: renamed from: com.baidu.mshield.b.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4129d {
    /* JADX INFO: renamed from: a */
    public static String m17945a(Context context) {
        try {
            return C4141c.m17999a(context, context.getPackageName(), 0).versionName;
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m17946b(Context context) {
        try {
            if (!C7975e.m42808a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return true;
            }
            NetworkInfo networkInfoM17998a = C4140b.m17998a(context);
            if (networkInfoM17998a == null) {
                return false;
            }
            return networkInfoM17998a.isConnected();
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m17947c(Context context) {
        NetworkInfo networkInfoM17998a;
        try {
            return C7975e.m42808a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"}) && (networkInfoM17998a = C4140b.m17998a(context)) != null && 1 == networkInfoM17998a.getType();
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
        }
        return false;
    }
}
