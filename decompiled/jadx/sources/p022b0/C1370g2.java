package p022b0;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import p483n.InterfaceC16370a;
import p742y.C20303h1;

/* JADX INFO: renamed from: b0.g2 */
/* JADX INFO: loaded from: classes.dex */
public class C1370g2 implements InterfaceC16370a<Context, C1361e2> {

    /* JADX INFO: renamed from: b0.g2$a */
    public static class a extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1361e2 m7307b(Context context, Bundle bundle) {
        boolean z10 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrM7308c = m7308c(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrM7308c2 = m7308c(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        C20303h1.m95784a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        C20303h1.m95784a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z10);
        C20303h1.m95784a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrM7308c));
        C20303h1.m95784a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrM7308c2));
        return new C1361e2.b().m7272d(z10).m7271c(m7310e(strArrM7308c)).m7270b(m7310e(strArrM7308c2)).m7269a();
    }

    /* JADX INFO: renamed from: c */
    public static String[] m7308c(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            C20303h1.m95795l("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e10) {
            C20303h1.m95796m("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e10);
            return new String[0];
        }
    }

    /* JADX INFO: renamed from: d */
    public static Class<? extends InterfaceC1356d2> m7309d(String str) {
        try {
            Class cls = Class.forName(str);
            if (InterfaceC1356d2.class.isAssignableFrom(cls)) {
                return cls;
            }
            C20303h1.m95795l("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e10) {
            C20303h1.m95796m("QuirkSettingsLoader", "Class not found: " + str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Set<Class<? extends InterfaceC1356d2>> m7310e(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class<? extends InterfaceC1356d2> clsM7309d = m7309d(str);
            if (clsM7309d != null) {
                hashSet.add(clsM7309d);
            }
        }
        return hashSet;
    }

    @Override // p483n.InterfaceC16370a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1361e2 apply(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) a.class), ScreenUtil.SCREEN_SIZE_Y_LARGE).metaData;
            if (bundle != null) {
                return m7307b(context, bundle);
            }
            C20303h1.m95795l("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            C20303h1.m95784a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}
