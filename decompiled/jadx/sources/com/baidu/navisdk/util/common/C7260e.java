package com.baidu.navisdk.util.common;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.util.Calendar;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7260e {
    /* JADX INFO: renamed from: a */
    public static String m38037a(Calendar calendar) {
        calendar.setFirstDayOfWeek(2);
        int i10 = calendar.get(6);
        return calendar.get(1) + JNISearchConst.LAYER_ID_DIVIDER + i10;
    }

    /* JADX INFO: renamed from: b */
    public static String m38039b(Calendar calendar) {
        calendar.setFirstDayOfWeek(2);
        int i10 = calendar.get(3);
        return calendar.get(1) + JNISearchConst.LAYER_ID_DIVIDER + i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m38036a() {
        return m38037a(Calendar.getInstance());
    }

    /* JADX INFO: renamed from: b */
    public static String m38038b() {
        return m38039b(Calendar.getInstance());
    }
}
