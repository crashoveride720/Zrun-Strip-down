package com.baidu.navisdk.util.common;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.s */
/* JADX INFO: loaded from: classes3.dex */
public class C7288s {

    /* JADX INFO: renamed from: a */
    public static String[] f34831a = {"周日", "周一", "周二", "周三", "周四", "周五", "周六"};

    /* JADX INFO: renamed from: b */
    public static final SimpleDateFormat f34832b = new SimpleDateFormat("HH:mm:ss");

    /* JADX INFO: renamed from: c */
    private static final SimpleDateFormat f34833c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");

    /* JADX INFO: renamed from: d */
    private static final SimpleDateFormat f34834d = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss_SSS");

    /* JADX INFO: renamed from: a */
    public static String m38271a(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i10 = calendar.get(7);
        if (i10 < 1 || i10 > 7) {
            return null;
        }
        return f34831a[i10 - 1];
    }

    /* JADX INFO: renamed from: b */
    public static String m38272b() {
        return new SimpleDateFormat("yyyyMMdd").format(new Date());
    }

    /* JADX INFO: renamed from: c */
    public static String m38273c() {
        return f34834d.format(new Date());
    }

    /* JADX INFO: renamed from: a */
    public static String m38269a() {
        return f34833c.format(new Date());
    }

    /* JADX INFO: renamed from: a */
    public static String m38270a(SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat.format(new Date(System.currentTimeMillis()));
    }
}
