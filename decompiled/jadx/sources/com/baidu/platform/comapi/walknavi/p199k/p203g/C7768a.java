package com.baidu.platform.comapi.walknavi.p199k.p203g;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.g.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7768a {

    /* JADX INFO: renamed from: a */
    static Toast f37780a;

    /* JADX INFO: renamed from: a */
    public static void m41751a(Context context, String str) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        if (context == null) {
            return;
        }
        try {
            runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
        } catch (SecurityException unused) {
            Log.e("TipTool", "catch SecurityException");
            runningTasks = null;
        }
        if (runningTasks == null || runningTasks.get(0) == null || !context.getPackageName().equals(runningTasks.get(0).baseActivity.getPackageName())) {
            return;
        }
        Toast toast = f37780a;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(context, str, str.length() <= 15 ? 0 : 1);
        f37780a = toastMakeText;
        toastMakeText.show();
    }
}
