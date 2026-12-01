package com.baidu.navisdk.lightnavi.utils;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7288s;
import com.baidu.navisdk.util.common.LogUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.utils.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4850a {
    /* JADX INFO: renamed from: a */
    public static String m21917a(int i10) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date = new Date(jCurrentTimeMillis);
        Date date2 = new Date(jCurrentTimeMillis + ((long) (i10 * 1000)));
        String str2 = new SimpleDateFormat("HH:mm").format(date2);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTime(date2);
        if (gregorianCalendar.get(5) == gregorianCalendar2.get(5)) {
            str = String.format(C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time), str2);
        } else {
            int iM21916a = m21916a(date, date2);
            if (iM21916a == 1) {
                str = String.format(C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time_at_tomorrow), str2);
            } else if (iM21916a == 2) {
                str = String.format(C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time_at_after_tomorrow), str2);
            } else if (iM21916a > 2) {
                str = String.format(C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time_at_week_day), C7288s.m38271a(date2), str2);
            } else {
                str = String.format(C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time), str2);
            }
        }
        return C7080b.m37807g(C4662R.string.nsdk_string_rg_arrive_time_prefix) + str;
    }

    /* JADX INFO: renamed from: a */
    private static int m21916a(Date date, Date date2) {
        long time = date2.getTime() - date.getTime();
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            time = simpleDateFormat.parse(simpleDateFormat.format(date2)).getTime() - simpleDateFormat.parse(simpleDateFormat.format(date)).getTime();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
        return (int) (time / 86400000);
    }
}
