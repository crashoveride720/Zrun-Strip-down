package p642ti;

import android.view.Window;
import androidx.appcompat.app.ActivityC0509d;

/* JADX INFO: renamed from: ti.a */
/* JADX INFO: loaded from: classes2.dex */
public class C18889a {
    /* JADX INFO: renamed from: a */
    public static void m91831a(ActivityC0509d activityC0509d, int i10, int i11, boolean z10) {
        m91832b(activityC0509d, false, false, i10, i11, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m91832b(ActivityC0509d activityC0509d, boolean z10, boolean z11, int i10, int i11, boolean z12) {
        try {
            Window window = activityC0509d.getWindow();
            boolean z13 = true;
            if (z10 && z11) {
                window.clearFlags(201326592);
                C18890b.m91836d(activityC0509d, true, true, i10 == 0, z12);
                window.addFlags(Integer.MIN_VALUE);
            } else if (!z10 && !z11) {
                window.requestFeature(1);
                window.clearFlags(201326592);
                if (i10 != 0) {
                    z13 = false;
                }
                C18890b.m91836d(activityC0509d, false, false, z13, z12);
                window.addFlags(Integer.MIN_VALUE);
            } else {
                if (z10) {
                    return;
                }
                window.requestFeature(1);
                window.clearFlags(201326592);
                C18890b.m91836d(activityC0509d, false, true, i10 == 0, z12);
                window.addFlags(Integer.MIN_VALUE);
            }
            window.setStatusBarColor(i10);
            window.setNavigationBarColor(i11);
        } catch (Exception unused) {
        }
    }
}
