package p350g9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: g9.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13925b {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentMap<String, InterfaceC15924f> f77235a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static PackageInfo m73700a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m73701b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15924f m73702c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, InterfaceC15924f> concurrentMap = f77235a;
        InterfaceC15924f interfaceC15924f = concurrentMap.get(packageName);
        if (interfaceC15924f != null) {
            return interfaceC15924f;
        }
        InterfaceC15924f interfaceC15924fM73703d = m73703d(context);
        InterfaceC15924f interfaceC15924fPutIfAbsent = concurrentMap.putIfAbsent(packageName, interfaceC15924fM73703d);
        return interfaceC15924fPutIfAbsent == null ? interfaceC15924fM73703d : interfaceC15924fPutIfAbsent;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC15924f m73703d(Context context) {
        return new C13927d(m73701b(m73700a(context)));
    }
}
