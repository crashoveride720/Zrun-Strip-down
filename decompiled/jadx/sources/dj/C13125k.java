package dj;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import com.baidu.p055ar.constants.HttpConstants;

/* JADX INFO: renamed from: dj.k */
/* JADX INFO: loaded from: classes2.dex */
public class C13125k {
    /* JADX INFO: renamed from: a */
    public static int m70562a(Context context, float f10) {
        return (int) ((f10 * context.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: b */
    public static int m70563b(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels - m70565d(context);
    }

    /* JADX INFO: renamed from: c */
    public static int m70564c(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* JADX INFO: renamed from: d */
    public static int m70565d(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        return dimensionPixelSize == 0 ? m70562a(context, 25.0f) : dimensionPixelSize;
    }
}
