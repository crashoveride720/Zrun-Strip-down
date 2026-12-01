package com.baidu.navisdk.p159ui.routeguide.model;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.r */
/* JADX INFO: loaded from: classes3.dex */
public class C6947r {

    /* JADX INFO: renamed from: b */
    private static final int[] f33769b = {C4662R.drawable.nsdk_ic_lane_turn_around_left_gray, C4662R.drawable.nsdk_ic_lane_turn_around_left, C4662R.drawable.nsdk_ic_lane_around_and_straight_gray, C4662R.drawable.nsdk_ic_lane_around_and_straight, C4662R.drawable.nsdk_ic_lane_straight_and_around, C4662R.drawable.nsdk_ic_lane_around_and_left_gray, C4662R.drawable.nsdk_ic_lane_around_and_left, C4662R.drawable.nsdk_ic_lane_around_left_straight_gray, C4662R.drawable.nsdk_ic_lane_around_left_straight, C4662R.drawable.nsdk_ic_lane_straight_left_around, C4662R.drawable.nsdk_ic_lane_left_and_around, C4662R.drawable.nsdk_ic_lane_left_around_straight, C4662R.drawable.nsdk_ic_lane_around_and_right_gray, C4662R.drawable.nsdk_ic_lane_around_and_right, C4662R.drawable.nsdk_ic_lane_around_right_straight_gray, C4662R.drawable.nsdk_ic_lane_around_right_straight, C4662R.drawable.nsdk_ic_lane_straight_right_around, C4662R.drawable.nsdk_ic_lane_around_left_right_gray, C4662R.drawable.nsdk_ic_lane_around_left_right, C4662R.drawable.nsdk_ic_lane_around_left_right_straight_gray, C4662R.drawable.nsdk_ic_lane_around_left_right_straight, C4662R.drawable.nsdk_ic_lane_straight_around_left_right, C4662R.drawable.nsdk_ic_lane_left_around_right, C4662R.drawable.nsdk_ic_lane_left_around_right_straight, C4662R.drawable.nsdk_ic_lane_right_and_around, C4662R.drawable.nsdk_ic_lane_right_around_straight, C4662R.drawable.nsdk_ic_lane_right_around_left, C4662R.drawable.nsdk_ic_lane_right_around_left_straight, C4662R.drawable.nsdk_3d_ic_lane_turn_around_left_gray, C4662R.drawable.nsdk_3d_ic_lane_turn_around_left, C4662R.drawable.nsdk_3d_ic_lane_around_and_straight_gray, C4662R.drawable.nsdk_3d_ic_lane_around_and_straight, C4662R.drawable.nsdk_3d_ic_lane_straight_and_around, C4662R.drawable.nsdk_3d_ic_lane_around_and_left_gray, C4662R.drawable.nsdk_3d_ic_lane_around_and_left, C4662R.drawable.nsdk_3d_ic_lane_around_left_straight_gray, C4662R.drawable.nsdk_3d_ic_lane_around_left_straight, C4662R.drawable.nsdk_3d_ic_lane_straight_left_around, C4662R.drawable.nsdk_3d_ic_lane_left_and_around, C4662R.drawable.nsdk_3d_ic_lane_left_around_straight, C4662R.drawable.nsdk_3d_ic_lane_around_and_right_gray, C4662R.drawable.nsdk_3d_ic_lane_around_and_right, C4662R.drawable.nsdk_3d_ic_lane_around_right_straight_gray, C4662R.drawable.nsdk_3d_ic_lane_around_right_straight, C4662R.drawable.nsdk_3d_ic_lane_straight_right_around, C4662R.drawable.nsdk_3d_ic_lane_around_left_right_gray, C4662R.drawable.nsdk_3d_ic_lane_around_left_right, C4662R.drawable.nsdk_3d_ic_lane_around_left_right_straight_gray, C4662R.drawable.nsdk_3d_ic_lane_around_left_right_straight, C4662R.drawable.nsdk_3d_ic_lane_straight_around_left_right, C4662R.drawable.nsdk_3d_ic_lane_left_around_right, C4662R.drawable.nsdk_3d_ic_lane_left_around_right_straight, C4662R.drawable.nsdk_3d_ic_lane_right_and_around, C4662R.drawable.nsdk_3d_ic_lane_right_around_straight, C4662R.drawable.nsdk_3d_ic_lane_right_around_left, C4662R.drawable.nsdk_3d_ic_lane_right_around_left_straight};

    /* JADX INFO: renamed from: a */
    private final Map<String, String> f33770a = new HashMap();

    /* JADX INFO: renamed from: a */
    private void m36761a() {
        if (this.f33770a.size() > 0) {
            return;
        }
        this.f33770a.put("00000010", "00000010");
        this.f33770a.put("00000011", "00000011");
        this.f33770a.put("00001010", "00001010");
        this.f33770a.put("00001011", "00001011");
        this.f33770a.put("00001110", "00001110");
        this.f33770a.put("00100010", "10000010");
        this.f33770a.put("00100011", "10000011");
        this.f33770a.put("00101010", "10001010");
        this.f33770a.put("00101011", "10001011");
        this.f33770a.put("00101110", "10001110");
        this.f33770a.put("00110010", "11000010");
        this.f33770a.put("00111010", "11001010");
        this.f33770a.put("10000010", "00100010");
        this.f33770a.put("10000011", "00100011");
        this.f33770a.put("10001010", "00101010");
        this.f33770a.put("10001011", "00101011");
        this.f33770a.put("10001110", "00101110");
        this.f33770a.put("10100010", "10100010");
        this.f33770a.put("10100011", "10100011");
        this.f33770a.put("10101010", "10101010");
        this.f33770a.put("10101011", "10101011");
        this.f33770a.put("10101110", "10101110");
        this.f33770a.put("10110010", "11100010");
        this.f33770a.put("10111010", "11101010");
        this.f33770a.put("11000010", "00110010");
        this.f33770a.put("11001010", "00111010");
        this.f33770a.put("11100010", "10110010");
        this.f33770a.put("11101010", "10111010");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36762a(int i10) {
        for (int i11 : f33769b) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public String m36763a(String str) {
        m36761a();
        return (TextUtils.isEmpty(str) || !this.f33770a.containsKey(str)) ? str : this.f33770a.get(str);
    }
}
