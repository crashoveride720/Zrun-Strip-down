package com.baidu.navisdk.p159ui.util;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class TipTool {
    private static final int MAX_TOAST_TEXT_LENGTH = 30;
    private static String mLastMessagePrefix = null;
    private static long mLastTime = 0;
    private static Toast mToast = null;
    private static Context sApplicationContext = null;
    private static boolean sIsForBaiduMap = false;
    private static boolean sIsForeground = true;
    public static boolean sShowDebugToast = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.TipTool$a */
    public class C7077a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f34537a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f34538b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7077a(String str, String str2, Context context, String str3) {
            super(str, str2);
            this.f34537a = context;
            this.f34538b = str3;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            TipTool.showToastInner(this.f34537a, this.f34538b, true);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.TipTool$b */
    public class C7078b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f34539a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f34540b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f34541c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7078b(String str, String str2, Context context, String str3, boolean z10) {
            super(str, str2);
            this.f34539a = context;
            this.f34540b = str3;
            this.f34541c = z10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            TipTool.showToastInner(this.f34539a, this.f34540b, false, this.f34541c);
            return null;
        }
    }

    private static boolean isCanShowToast(Context context) {
        if (!sIsForBaiduMap || C4627a.m20760i().m20768c()) {
            return true;
        }
        return sIsForeground;
    }

    public static void onCreateDebugToast(Context context, String str) {
        String str2;
        if (sShowDebugToast && str != null && str.length() >= 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = str.split(" ")[0];
            if (jCurrentTimeMillis - mLastTime < 5000 && (str2 = mLastMessagePrefix) != null && str2.equals(str3)) {
                mLastTime = System.currentTimeMillis();
                return;
            }
            mLastMessagePrefix = str3;
            mLastTime = System.currentTimeMillis();
            onCreateJNIToast(context, str);
        }
    }

    public static void onCreateJNIToast(Context context, String str) {
        if (sShowDebugToast && context != null && str != null && str.length() <= 30) {
            Context applicationContext = context.getApplicationContext();
            if (isCanShowToast(applicationContext)) {
                C7418c.m39119a().mo18732a((AbstractC7421f) new C7077a("TipTool-debug", null, applicationContext, str), new C7420e(99, 0));
            }
        }
    }

    public static void onCreateNormalToastDialog(Context context, String str, boolean z10) {
        if (context == null || str == null || str.length() > 50) {
            return;
        }
        if (!C7083e.m37821a(context)) {
            C7083e.m37822b(context, str, 1);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (isCanShowToast(applicationContext)) {
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                showToastInner(applicationContext, str, false, z10);
            } else {
                C7418c.m39119a().mo18732a((AbstractC7421f) new C7078b("TipTool", null, applicationContext, str, z10), new C7420e(99, 0));
            }
        }
    }

    public static void onCreateStrongToastDialog(Activity activity, String str) {
        if (activity == null || str == null || str.length() > 30) {
            return;
        }
        C7083e.m37822b(activity, str, 2);
    }

    public static void onCreateToastDialog(Context context, int i10) {
        try {
            String string = context.getString(i10);
            if (string == null || string.length() > 30) {
                return;
            }
            onCreateToastDialog(context, string);
        } catch (Exception unused) {
        }
    }

    public static void onCreateToastDialog2(Context context, String str) {
        onCreateNormalToastDialog(context, str, false);
    }

    public static void replaceDefaultContext(View view, Context context) {
        try {
            Field declaredField = View.class.getDeclaredField("mContext");
            declaredField.setAccessible(true);
            declaredField.set(view, context);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void setContext(Context context) {
        sApplicationContext = context;
    }

    public static void setIsForBaiduMap(boolean z10) {
        sIsForBaiduMap = z10;
    }

    public static void setIsForeground(boolean z10) {
        sIsForeground = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showToastInner(Context context, String str, boolean z10, boolean z11) {
        try {
            try {
                Toast toast = mToast;
                if (toast != null) {
                    toast.cancel();
                }
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("TipTool", "showToastInner Exception 0:" + e10.getCause());
                }
            }
            int i10 = (str.length() > 15 || z11) ? 1 : 0;
            if (C4627a.m20760i().m20768c()) {
                C4627a.m20760i().m20765b(context, str, i10);
                return;
            }
            mToast = Toast.makeText(context, str, i10);
            if (z10 || C7088j.m37842a()) {
                replaceDefaultContext(mToast.getView(), new C7088j(context));
            }
            mToast.show();
        } catch (Exception e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("TipTool", "showToastInner Exception 1:" + e11.getCause());
            }
        }
    }

    public static void toast(String str) {
        Context context = sApplicationContext;
        if (context != null) {
            onCreateToastDialog2(context, str);
        }
    }

    public static void onCreateToastDialog(Context context, String str) {
        onCreateToastDialog(context, str, false);
    }

    public static void onCreateToastDialog(Context context, String str, boolean z10) {
        if (context == null || str == null || str.length() > 30) {
            return;
        }
        onCreateNormalToastDialog(context, str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showToastInner(Context context, String str, boolean z10) {
        showToastInner(context, str, z10, false);
    }
}
