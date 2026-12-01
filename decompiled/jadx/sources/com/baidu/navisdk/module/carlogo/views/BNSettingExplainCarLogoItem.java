package com.baidu.navisdk.module.carlogo.views;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainImageItem;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSettingExplainCarLogoItem extends BNSettingExplainImageItem {
    public BNSettingExplainCarLogoItem(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorSettingLayoutExplainImage", "onFinishInflate: " + C5044f.m23195c().f24150s.f24252d);
        }
        if (C5044f.m23195c().f24150s.f24252d) {
            setTipImage(C4662R.drawable.nsdk_icon_3d_car_logo_tip);
        }
    }

    public BNSettingExplainCarLogoItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BNSettingExplainCarLogoItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
