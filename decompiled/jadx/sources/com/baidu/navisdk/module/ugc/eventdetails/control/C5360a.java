package com.baidu.navisdk.module.ugc.eventdetails.control;

/* JADX INFO: renamed from: com.baidu.navisdk.module.ugc.eventdetails.control.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5360a {
    /* JADX INFO: renamed from: a */
    public static String m25693a(int i10) {
        switch (i10) {
            case 1:
                return "导航中";
            case 2:
                return "雷达页";
            case 3:
                return "路线结果页";
            case 4:
                return "首页";
            case 5:
                return "未来出行页";
            case 6:
                return "通勤路线结果页";
            case 7:
                return "通勤导航中";
            case 8:
                return "货车查看周边";
            case 9:
                return "红绿灯巡航页";
            default:
                return "诡异的页面";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m25694b(int i10) {
        if (i10 == 1) {
            return "ugc事件面板";
        }
        if (i10 == 2) {
            return "虚拟事件面板";
        }
        if (i10 == 3) {
            return "拥堵详情面板";
        }
        if (i10 != 4) {
            return i10 != 5 ? "诡异的面板" : "货车 ugc 面板";
        }
        return "红绿灯详情面板";
    }
}
