package com.baidu.navisdk.jni.control;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7275l0;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EnvironmentUtil {
    public static String getAppVersion() {
        return C7261e0.m38065k();
    }

    public static String getCachePath() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null) {
            return "";
        }
        return contextM20959a.getFilesDir().getAbsolutePath() + WatchConstant.FAT_FS_ROOT;
    }

    public static int getCityId() {
        return C4666b.m21085p();
    }

    public static String getCuid() {
        return C7261e0.m38054e();
    }

    public static String getImei() {
        return "000000000000000";
    }

    public static int getNetStatus(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context != null && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null) {
            int type = activeNetworkInfo.getType();
            if (activeNetworkInfo.isConnected()) {
                if (type == 0) {
                    return 3;
                }
                if (type == 1) {
                    return 2;
                }
            }
        }
        return 1;
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getSdcardPath() {
        return C7275l0.m38167a();
    }

    public static String getZid() {
        return C4666b.m20974L();
    }

    public static int getsensortype() {
        int i10;
        int i11;
        int i12;
        int i13;
        List<Sensor> sensorList = ((SensorManager) C4665a.m20958c().m20959a().getSystemService(C11807bt.f67045ac)).getSensorList(-1);
        int size = sensorList.size();
        int i14 = 0;
        if (size > 0) {
            int i15 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            while (i14 < size) {
                int type = sensorList.get(i14).getType();
                if (type == 9) {
                    i13 = 16;
                } else if (type == 1) {
                    i15 = 1;
                } else if (type == 2) {
                    i11 = 4;
                } else if (type == 3) {
                    i12 = 8;
                } else if (type == 4) {
                    i10 = 2;
                }
                i14++;
            }
            i14 = i15;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
        }
        return i14 | i10 | i11 | i12 | i13;
    }

    public static String phonetype() {
        String str = Build.MODEL;
        return (str == null || TextUtils.isEmpty(str)) ? "unKnown" : str;
    }

    public static void startSensor() {
    }

    public static void stopSensor() {
    }

    public static int getNetStatus() {
        return getNetStatus(C4665a.m20958c().m20959a());
    }
}
