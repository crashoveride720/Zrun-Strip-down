package com.baidu.navisdk.p159ui.util;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7083e {

    /* JADX INFO: renamed from: a */
    public static final String f34552a = "com.baidu.navisdk.ui.util.e";

    /* JADX INFO: renamed from: b */
    private static DialogC7081c f34553b;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.e$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f34554a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f34555b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f34556c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Context context, String str3, int i10) {
            super(str, str2);
            this.f34554a = context;
            this.f34555b = str3;
            this.f34556c = i10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            try {
                C7083e.m37823b(this.f34554a, this.f34555b, this.f34556c == 2);
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37821a(Context context) {
        if (context == null) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i10), packageName)).intValue() == 0;
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
            return true;
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return true;
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
            return true;
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
            return true;
        } catch (NullPointerException e14) {
            e14.printStackTrace();
            return true;
        } catch (InvocationTargetException e15) {
            e15.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m37823b(Context context, String str, boolean z10) {
        int iM37818a;
        if (z10) {
            iM37818a = 5000;
        } else {
            int i10 = str.length() > 15 ? 1 : 0;
            LogUtil.m37974e(f34552a, "showToastMessage1 " + str + ", dialog= " + f34553b);
            iM37818a = m37818a(i10);
        }
        DialogC7081c dialogC7081c = f34553b;
        if (dialogC7081c == null) {
            m37819a(context, str, iM37818a);
            return;
        }
        dialogC7081c.m37815a();
        try {
            f34553b.dismiss();
        } catch (Exception unused) {
        }
        f34553b = null;
        m37819a(context, str, iM37818a);
    }

    /* JADX INFO: renamed from: b */
    public static void m37822b(Context context, String str, int i10) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new a("", null, context, str, i10), new C7420e(99, 0));
    }

    /* JADX INFO: renamed from: a */
    private static void m37819a(Context context, String str, int i10) {
        if (context instanceof Activity) {
            if (i10 == 5000) {
                f34553b = new DialogC7081c(context, C4662R.style.TiptoolDialog, str, 2);
            } else {
                f34553b = new DialogC7081c(context, C4662R.style.TiptoolDialog, str, 1);
            }
            f34553b.setCanceledOnTouchOutside(false);
            f34553b.getWindow().setFlags(8, 8);
            f34553b.m37816a(str, i10);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34552a, "createDialog context is null or not activity");
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m37818a(int i10) {
        return 1 == i10 ? 3500 : 2000;
    }
}
