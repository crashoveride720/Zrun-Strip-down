package com.baidu.navisdk.yellowbannerui;

import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.yellowtipdata.model.data.C7492a;
import com.baidu.navisdk.yellowtipdata.model.data.C7498g;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7466b {

    /* JADX INFO: renamed from: a */
    private static final String f35747a = "b";

    /* JADX INFO: renamed from: a */
    public static boolean m39336a(C7498g c7498g, boolean z10, boolean z11) {
        if (c7498g != null && c7498g.m39733i() == 4) {
            int iMo21370c = C5369b.m25766i().mo21370c();
            boolean z12 = iMo21370c == 3;
            boolean z13 = iMo21370c == 2;
            if (m39335a(c7498g, z11) && z10 && !z12 && !z13) {
                c7498g.m39755q(C7080b.m37807g(C4662R.string.nsdk_string_yaw_quick_close_main_tilte));
                c7498g.m39747m(C7080b.m37807g(C4662R.string.nsdk_string_yaw_quick_close_sub_tilte));
                c7498g.m39697a(new C7492a(5, "quickClose", "关闭"));
                c7498g.m39751o("异地车牌开启中");
                c7498g.m39735i("点击右侧关闭异地车牌,重新规划路线.");
                c7498g.m39696a(0);
                c7498g.m39719d((List<String>) null);
                c7498g.m39705b(new C7492a(5, "quickClose", "关闭"));
                c7498g.m39712c((C7492a) null);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m39338b(boolean z10) {
        boolean z11 = !z10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f35747a, "isStartEndInSameCity --> isStartEndInSameCity =" + z11);
        }
        return z11;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m39337a(boolean z10) {
        return !m39334a() && m39338b(z10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m39335a(C7498g c7498g, boolean z10) {
        boolean z11 = false;
        if (c7498g == null) {
            return false;
        }
        String str = f35747a;
        LogUtil.m37974e(str, "isQuickCloseCategory --> data.tipType=" + c7498g.m39733i());
        if (c7498g.m39733i() == 4 && m39337a(z10) && !BNRoutePlaner.getInstance().m20378y()) {
            z11 = true;
        }
        LogUtil.m37974e(str, "isQuickCloseCategory --> result=" + z11);
        return z11;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m39334a() {
        boolean z10 = !C4666b.m21046d0();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f35747a, "curCityIsHomeCity --> curCityIsHomeCity = " + z10);
        }
        return z10;
    }
}
