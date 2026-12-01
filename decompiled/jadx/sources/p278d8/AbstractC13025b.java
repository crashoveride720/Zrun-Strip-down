package p278d8;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.artillery.ctc.uitls.StringUtils;

/* JADX INFO: renamed from: d8.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13025b {
    /* JADX INFO: renamed from: a */
    public static int m70175a(String str) {
        if (StringUtils.isSpace(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = AbstractC13032i.m70189a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m70176b() {
        return AbstractC13032i.m70189a().getPackageName();
    }

    /* JADX INFO: renamed from: c */
    public static int m70177c() {
        return m70175a(AbstractC13032i.m70189a().getPackageName());
    }

    /* JADX INFO: renamed from: d */
    public static String m70178d(String str) {
        if (StringUtils.isSpace(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = AbstractC13032i.m70189a().getPackageManager().getPackageInfo(str, 0);
            return packageInfo == null ? "" : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m70179e() {
        return m70178d(AbstractC13032i.m70189a().getPackageName());
    }
}
