package com.baidu.navisdk.module.vehiclemanager;

import android.os.Bundle;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5368a {
    /* JADX INFO: renamed from: a */
    public static void m25764a(Bundle bundle, int i10) {
        if (LogUtil.LOGGABLE) {
            int i11 = (bundle == null || !bundle.containsKey("vehicleType")) ? -200 : bundle.getInt("vehicleType");
            LogUtil.m37974e("Vehicle", "checkCalcRouteVehicleType 引擎返回: " + i11 + "(" + m25765b(i11) + "), 上层的：" + i10 + "(" + m25765b(i10) + ")");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m25765b(int i10) {
        if (i10 == 1) {
            return "小轿车";
        }
        if (i10 != 2) {
            return i10 != 3 ? "未知车辆" : "货车";
        }
        return "摩托车";
    }

    /* JADX INFO: renamed from: a */
    public static String m25763a(int i10) {
        String str;
        switch (i10) {
            case 1:
                str = "crash后恢复";
                break;
            case 2:
                str = "open api";
                break;
            case 3:
                str = "2框页";
                break;
            case 4:
                str = "前置算路";
                break;
            case 5:
                str = "路线结果页";
                break;
            case 6:
                str = "开启专业导航";
                break;
            case 7:
                str = "算路接口";
                break;
            case 8:
                str = "路况预测算路";
                break;
            case 9:
            default:
                str = "未知入口";
                break;
            case 10:
                str = "通勤";
                break;
            case 11:
                str = "极速导航";
                break;
        }
        return str.concat("设置tripmode");
    }
}
