package com.baidu.navisdk.debug;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.io.File;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.navisdk.debug.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4654c {
    /* JADX INFO: renamed from: a */
    public static String[] m20884a(String[] strArr, long j10, long j11) {
        if (strArr == null) {
            return null;
        }
        Arrays.sort(strArr);
        EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("getSubInTime arrays " + Arrays.toString(strArr));
            enumC7268i.m38121e("getSubInTime start-end " + j10 + "-" + j11);
        }
        if (j10 < 0) {
            j10 = 0;
        }
        if (j11 <= 0) {
            j11 = System.currentTimeMillis();
        }
        Date date = new Date(j10);
        Date date2 = new Date(j11);
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < strArr.length; i12++) {
            try {
                Date dateM20882a = m20882a(strArr[i12]);
                if (i10 < 0 && dateM20882a.compareTo(date) >= 0) {
                    i10 = i12;
                }
                if (dateM20882a.compareTo(date2) < 0) {
                    i11 = i12 + 1;
                }
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38115c("getSubInTime error " + th2.toString());
                }
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.EYE_SPY;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38121e("getSubInTime index " + i10 + "-" + i11);
        }
        if (i10 < 0 || i11 < 0) {
            return null;
        }
        return (String[]) Arrays.copyOfRange(strArr, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public static Date m20882a(String str) throws ParseException {
        if (str.startsWith("nav_core")) {
            return C4652a.f22174b.parse(str.substring(9));
        }
        if (str.startsWith("nav_all")) {
            return C4652a.f22174b.parse(str.substring(8));
        }
        throw new ParseException("start is error".concat(str), -1);
    }

    /* JADX INFO: renamed from: a */
    public static String[] m20883a(String[] strArr, long j10) {
        int length = strArr.length;
        int length2 = 0;
        for (int i10 = length - 1; i10 >= 0; i10--) {
            length2 = (int) (((long) length2) + new File(strArr[i10]).length());
            if (length2 > j10) {
                return (String[]) Arrays.copyOfRange(strArr, i10 + 1, length);
            }
        }
        return strArr;
    }
}
