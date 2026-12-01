package com.baidu.platform.comapi.wnplatform.p223p;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7857h {

    /* JADX INFO: renamed from: a */
    private static float f38257a = 0.0f;

    /* JADX INFO: renamed from: b */
    private static int f38258b = 0;

    /* JADX INFO: renamed from: c */
    public static int f38259c = 124;

    /* JADX INFO: renamed from: d */
    public static int f38260d = 133;

    /* JADX INFO: renamed from: a */
    public static float m42332a(Context context) {
        if (f38257a == LlmConfig.TEMPERATURE_MIN) {
            f38257a = context.getResources().getDisplayMetrics().density;
        }
        return f38257a;
    }

    /* JADX INFO: renamed from: b */
    public static int m42334b(Context context) {
        if (context != null) {
            return context.getResources().getDisplayMetrics().heightPixels;
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m42335c(Context context) {
        if (context != null) {
            return context.getResources().getDisplayMetrics().widthPixels;
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static int m42336d(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    /* JADX INFO: renamed from: e */
    public static int m42337e(Context context) {
        View viewFindViewById;
        if (context == null) {
            return 0;
        }
        int i10 = f38258b;
        if (i10 > 0) {
            return i10;
        }
        if ((context instanceof Activity) && (viewFindViewById = ((Activity) context).getWindow().getDecorView().findViewById(R.id.content)) != null && viewFindViewById.getHeight() > 0) {
            return viewFindViewById.getHeight();
        }
        int iM42334b = m42334b(context);
        int iM42336d = m42336d(context);
        return iM42334b - iM42336d;
    }

    /* JADX INFO: renamed from: a */
    public static int m42333a(Context context, int i10) {
        return (int) ((m42332a(context) * i10) + 0.5f);
    }
}
