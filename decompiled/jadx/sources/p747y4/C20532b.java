package p747y4;

import android.os.Build;
import android.os.ext.SdkExtensions;
import com.p259uc.crashsdk.export.CrashStatKey;

/* JADX INFO: renamed from: y4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C20532b {

    /* JADX INFO: renamed from: a */
    public static final C20532b f101145a = new C20532b();

    /* JADX INFO: renamed from: y4.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f101146a = new a();

        /* JADX INFO: renamed from: a */
        public final int m96904a() {
            return SdkExtensions.getExtensionVersion(CrashStatKey.STATS_REPORT_FINISHED);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m96903a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return a.f101146a.m96904a();
        }
        return 0;
    }
}
