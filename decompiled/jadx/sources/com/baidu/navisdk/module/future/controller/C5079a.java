package com.baidu.navisdk.module.future.controller;

import com.baidu.navisdk.module.future.C5078a;
import com.baidu.platform.comapi.UIMsg;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.navisdk.module.future.controller.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5079a {
    /* JADX INFO: renamed from: a */
    public static int m23369a(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        int i10 = calendar2.get(1);
        int i11 = calendar2.get(6);
        int i12 = calendar.get(1);
        int i13 = calendar.get(6);
        int i14 = i10 - i12;
        if (i14 < 1) {
            return i11 - i13;
        }
        int i15 = (i12 % UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE != 0 && (i12 % 4 != 0 || i12 % 100 == 0)) ? 365 : 366;
        int i16 = (i14 - 1) * 365;
        int i17 = 0;
        for (int i18 = i12 + 1; i18 < i10; i18++) {
            if ((i18 % 4 == 0 && i18 % 100 != 0) || i18 % UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE == 0) {
                i17++;
            }
        }
        return (i15 - i13) + i11 + i16 + i17;
    }

    /* JADX INFO: renamed from: b */
    public static int m23371b(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(12);
    }

    /* JADX INFO: renamed from: a */
    public static String m23370a(Date date) {
        if (date == null) {
            return "empty";
        }
        if (C5078a.f24530b) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
            } catch (Exception e10) {
                return "error:" + e10;
            }
        }
        return String.valueOf(date.getTime());
    }
}
