package fk;

import android.view.Window;
import androidx.appcompat.app.ActivityC0509d;

/* JADX INFO: renamed from: fk.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13732a {
    /* JADX INFO: renamed from: a */
    public static void m73126a(ActivityC0509d activityC0509d, int i10, int i11, boolean z10) {
        m73127b(activityC0509d, false, false, i10, i11, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m73127b(ActivityC0509d activityC0509d, boolean z10, boolean z11, int i10, int i11, boolean z12) {
        try {
            Window window = activityC0509d.getWindow();
            boolean z13 = true;
            if (z10 && z11) {
                window.clearFlags(201326592);
                C13733b.m73131d(activityC0509d, true, true, i10 == 0, z12);
                window.addFlags(Integer.MIN_VALUE);
            } else if (!z10 && !z11) {
                window.clearFlags(201326592);
                if (i10 != 0) {
                    z13 = false;
                }
                C13733b.m73131d(activityC0509d, false, false, z13, z12);
                window.addFlags(Integer.MIN_VALUE);
            } else {
                if (z10) {
                    return;
                }
                window.clearFlags(201326592);
                C13733b.m73131d(activityC0509d, false, true, i10 == 0, z12);
                window.addFlags(Integer.MIN_VALUE);
            }
            window.setStatusBarColor(i10);
            window.setNavigationBarColor(i11);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
