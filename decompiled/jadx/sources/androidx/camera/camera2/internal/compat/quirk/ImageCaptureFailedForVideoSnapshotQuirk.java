package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFailedForVideoSnapshotQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f2816a = new HashSet(Arrays.asList("itel l6006", "itel w6004", "moto g(20)", "moto e13", "moto e20", "rmx3231", "rmx3511", "sm-a032f", "sm-a035m", "tecno mobile bf6"));

    /* JADX INFO: renamed from: c */
    public static boolean m2923c() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "FIG-LX1".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2924d() {
        Set<String> set = f2816a;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        if (set.contains(str.toLowerCase(locale))) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 31 && "Spreadtrum".equalsIgnoreCase(Build.SOC_MANUFACTURER)) {
            return true;
        }
        String str2 = Build.HARDWARE;
        if (str2.toLowerCase(locale).startsWith("ums")) {
            return true;
        }
        return "itel".equalsIgnoreCase(Build.BRAND) && str2.toLowerCase(locale).startsWith(DimenAttr.DIMEN_TYPE_SP);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2925e() {
        return m2924d() || m2923c();
    }
}
