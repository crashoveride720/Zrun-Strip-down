package com.baidu.navisdk.module.newguide.settings;

import android.text.TextUtils;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.ScreenUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5147j {

    /* JADX INFO: renamed from: a */
    private static final String[] f24866a = {"沿途搜索", "组队出行", "行程分享", "问题上报", "自定义导航", "个性语音包", "个性车标", "车辆管理"};

    /* JADX INFO: renamed from: b */
    private static final String[] f24867b = {"yantu_search", "zudui", "share", "problem_upload", "diy_navi", "diy_voice", "diy_carIcon", "vehicle_manage"};

    /* JADX INFO: renamed from: a */
    public static void m24022a(String str, ImageView imageView) {
        if (imageView == null) {
            return;
        }
        JSONObject jSONObject = C5044f.m23195c().f24119c.f24284c0;
        int iM24021a = (TextUtils.isEmpty(str) || jSONObject == null) ? 0 : m24021a(str, jSONObject);
        if (iM24021a == 0) {
            imageView.setVisibility(8);
            return;
        }
        if (iM24021a == 1) {
            imageView.setVisibility(0);
            imageView.setImageResource(C4662R.drawable.bn_bg_bubble_new);
            imageView.getLayoutParams().width = ScreenUtil.getInstance().dip2px(41);
        } else {
            if (iM24021a != 2) {
                return;
            }
            imageView.setVisibility(0);
            imageView.setImageResource(C4662R.drawable.bn_bg_bubble_update);
            imageView.getLayoutParams().width = ScreenUtil.getInstance().dip2px(32);
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m24021a(String str, JSONObject jSONObject) {
        int i10 = 0;
        while (true) {
            String[] strArr = f24866a;
            if (i10 >= strArr.length) {
                return 0;
            }
            if (str.equals(strArr[i10])) {
                return jSONObject.optInt(f24867b[i10], 0);
            }
            i10++;
        }
    }
}
