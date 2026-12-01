package com.baidu.mshield.p088b.p089a;

import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.mshield.b.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4127b {
    /* JADX INFO: renamed from: a */
    public static String[] m17940a(String str) {
        String[] strArr = {"", "", "", ""};
        try {
            File file = new File(str);
            if (file.exists()) {
                String[] strArrSplit = C4131f.m17951a("stat " + file.getAbsolutePath(), false).f20660b.split("\\|");
                int length = strArrSplit.length;
                for (int i10 = 0; i10 < length; i10++) {
                    String str2 = strArrSplit[i10];
                    if (str2.contains("Device")) {
                        String[] strArrSplit2 = str2.split("Inode:");
                        if (strArrSplit2.length > 1) {
                            String[] strArrSplit3 = strArrSplit2[1].split("Links");
                            if (strArrSplit3.length > 0) {
                                strArr[0] = strArrSplit3[0].trim();
                            }
                        }
                    }
                    if (str2.contains("Access") && !str2.contains(JNISearchConst.KEY_UID)) {
                        C4134a.m17967b("access " + str2);
                        String[] strArrSplit4 = str2.split("Access:");
                        if (strArrSplit4.length > 1) {
                            strArr[1] = strArrSplit4[1].trim();
                        }
                    }
                    if (str2.contains("Modify")) {
                        C4134a.m17967b("Modify " + str2);
                        String[] strArrSplit5 = str2.split("Modify:");
                        if (strArrSplit5.length > 1) {
                            strArr[2] = strArrSplit5[1].trim();
                        }
                    }
                    if (str2.contains("Change")) {
                        C4134a.m17967b("Change " + str2);
                        String[] strArrSplit6 = str2.split("Change:");
                        if (strArrSplit6.length > 1) {
                            strArr[3] = strArrSplit6[1].trim();
                        }
                    }
                }
            }
            return strArr;
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return strArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17939a(long j10, String str) {
        if (j10 >= 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return new SimpleDateFormat(str).format(new Date(j10));
                }
            } catch (Throwable th2) {
                C4134a.m17966a(th2);
            }
        }
        return "";
    }
}
