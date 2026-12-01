package p387i6;

import android.content.Context;
import android.os.PowerManager;
import java.util.HashMap;
import java.util.WeakHashMap;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: i6.n */
/* JADX INFO: loaded from: classes.dex */
public class C14505n {

    /* JADX INFO: renamed from: a */
    public static final String f79667a = AbstractC20542j.m96938f("WakeLocks");

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap<PowerManager.WakeLock, String> f79668b = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    public static void m75848a() {
        HashMap map = new HashMap();
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = f79668b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                AbstractC20542j.m96936c().mo96943h(f79667a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static PowerManager.WakeLock m75849b(Context context, String str) {
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getApplicationContext().getSystemService("power")).newWakeLock(1, str2);
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = f79668b;
        synchronized (weakHashMap) {
            weakHashMap.put(wakeLockNewWakeLock, str2);
        }
        return wakeLockNewWakeLock;
    }
}
