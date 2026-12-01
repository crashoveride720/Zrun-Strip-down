package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.u1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10139u1 {
    /* JADX INFO: renamed from: a */
    public static C10099s1 m59367a(Context context, String str) {
        String strConcat;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(WatchConstant.FAT_FS_ROOT, -1);
        int length = strArrSplit.length;
        if (length == 1) {
            String strValueOf = String.valueOf(context.getPackageName());
            str2 = strArrSplit[0];
            strConcat = strValueOf.concat("_preferences");
        } else {
            if (length != 2) {
                return null;
            }
            strConcat = strArrSplit[0];
            str2 = strArrSplit[1];
        }
        if (TextUtils.isEmpty(strConcat) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new C10099s1(strConcat, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m59368b(Context context, Set set) {
        C10119t1 c10119t1 = new C10119t1(context);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C10099s1 c10099s1M59367a = m59367a(context, str);
            if (c10099s1M59367a == null) {
                Log.d("UserMessagingPlatform", "clearKeys: unable to process key: ".concat(String.valueOf(str)));
            } else {
                c10119t1.m59354f(c10099s1M59367a.f62052a).remove(c10099s1M59367a.f62053b);
            }
        }
        c10119t1.m59351c();
    }
}
