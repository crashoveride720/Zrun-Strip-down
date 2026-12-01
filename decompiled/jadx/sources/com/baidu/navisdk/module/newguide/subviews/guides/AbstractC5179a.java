package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5179a extends AbstractC7056a {
    public AbstractC5179a(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: a */
    public boolean mo24417a(C6940k c6940k, boolean z10) {
        if (c6940k == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNDefaultGuideBaseView", "disposeNextTurnVisible: followGuideModel == null");
            }
            return false;
        }
        if (C6813d.m34556K().m34634m()) {
            m37690d(false);
            return false;
        }
        if (C6929b0.m36405D().m36456y()) {
            LogUtil.m37974e("BNDefaultGuideBaseView", "随后-disposeNextTurnVisible, isYawing return!");
            return false;
        }
        if (C6828x.m34987a().m35366y0()) {
            return false;
        }
        if (C6828x.m34987a().m35184N0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDefaultGuideBaseView", "isVdrFuzzyMode");
            }
            return false;
        }
        if (C6938i.m36542u().m36569m()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNDefaultGuideBaseView", "随后-disposeNextTurnVisible, 辅助直行 return!");
            }
            m37690d(false);
            return false;
        }
        if (C6828x.m34987a().m35193Q0() || C6828x.m34987a().m35190P0()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38121e("isShowFollowInfo: is vdr");
            }
            m37690d(false);
            return false;
        }
        if (!z10 || C6929b0.m36405D().m36449r()) {
            m37690d(false);
            return false;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("BNDefaultGuideBaseView", "随后-disposeNextTurnVisible - iconId : ");
        }
        Drawable drawableM36591d = c6940k.m36591d();
        if (drawableM36591d != null) {
            C6828x.m34987a().m35231a(drawableM36591d, c6940k);
            m37690d(true);
        }
        return true;
    }
}
