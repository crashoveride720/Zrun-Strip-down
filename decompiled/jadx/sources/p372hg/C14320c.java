package p372hg;

import android.app.Activity;

/* JADX INFO: renamed from: hg.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C14320c {
    /* JADX INFO: renamed from: a */
    public static int m75092a(Activity activity, int i10) {
        return (int) ((i10 * activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: b */
    public static int m75093b(Activity activity) {
        return m75092a(activity, activity.getResources().getConfiguration().screenHeightDp);
    }

    /* JADX INFO: renamed from: c */
    public static int m75094c(Activity activity) {
        return m75092a(activity, activity.getResources().getConfiguration().screenWidthDp);
    }
}
