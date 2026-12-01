package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4917w;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.parkinglot.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6905c {
    /* JADX INFO: renamed from: a */
    public static Drawable m36089a(int i10, boolean z10) {
        if (i10 == 1) {
            return z10 ? JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_arrive_dest_park_two_blue) : JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_arrive_dest_park_two_red);
        }
        if (i10 != 2) {
            return z10 ? JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_arrive_dest_park_one_blue) : JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_arrive_dest_park_one_red);
        }
        return z10 ? JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_arrive_dest_park_three_blue) : JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_arrive_dest_park_three_red);
    }

    /* JADX INFO: renamed from: b */
    public static int m36093b(ArrayList<C4917w> arrayList, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("ParkingLotUtil", "getParkRecycleViewHeight", "destParkPoiList", arrayList);
            LogUtil.m37974e("ParkingLotUtil", "getParkRecycleViewHeight() --> isOrientationPortrait = " + z10);
        }
        int iM37804d = 0;
        int size = arrayList == null ? 0 : arrayList.size();
        int iM31099d = (((((z10 ? C6378a.f29433a.m31099d() : C7049a.f34325a.m37568a()) - ScreenUtil.getInstance().getStatusBarHeight(C4665a.m20958c().m20961b())) - C7080b.m37804d(C4662R.dimen.navi_dimens_48dp)) - C7080b.m37804d(C4662R.dimen.navi_dimens_54dp)) - 2) - C7080b.m37804d(C4662R.dimen.navi_dimens_4dp);
        if (arrayList != null) {
            for (C4917w c4917w : arrayList) {
                iM37804d += ((m36092a(c4917w) || m36094b(c4917w)) ? C7080b.m37804d(C4662R.dimen.navi_dimens_70dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_92dp)) + size;
            }
        }
        return Math.min(iM31099d, iM37804d);
    }

    /* JADX INFO: renamed from: a */
    public static String m36091a(boolean z10) {
        if (z10) {
            return "预约";
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36092a(C4917w c4917w) {
        return c4917w.f23464e < 0 && c4917w.f23466g <= 0 && TextUtils.isEmpty(c4917w.f23473n);
    }

    /* JADX INFO: renamed from: a */
    public static String m36090a(int i10) {
        switch (i10) {
            case 10:
                return "地上";
            case 11:
                return "路边";
            case 12:
                return "室内";
            case 13:
                return "综合";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m36088a(ArrayList<C4917w> arrayList, boolean z10) {
        return m36093b(arrayList, z10) + C7080b.m37804d(C4662R.dimen.navi_dimens_48dp) + C7080b.m37804d(C4662R.dimen.navi_dimens_50dp) + 2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m36094b(C4917w c4917w) {
        return TextUtils.isEmpty(c4917w.f23476q) && TextUtils.isEmpty(m36090a(c4917w.f23475p)) && TextUtils.isEmpty(m36091a(c4917w.f23477r));
    }
}
