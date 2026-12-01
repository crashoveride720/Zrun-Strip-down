package com.baidu.navisdk.p159ui.routeguide.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6896j0;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7056a extends AbstractC7059d implements InterfaceC6152a {

    /* JADX INFO: renamed from: i */
    public HashMap<View, Object> f34368i;

    public AbstractC7056a(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f34368i = new HashMap<>();
    }

    /* JADX INFO: renamed from: R */
    public abstract View mo24425R();

    /* JADX INFO: renamed from: S */
    public abstract int mo24426S();

    /* JADX INFO: renamed from: T */
    public abstract void mo24427T();

    /* JADX INFO: renamed from: U */
    public abstract void mo24428U();

    /* JADX INFO: renamed from: V */
    public abstract void mo24429V();

    /* JADX INFO: renamed from: a */
    public boolean mo24417a(C6940k c6940k, boolean z10) {
        if (c6940k == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("guide_info", "disposeNextTurnVisible followGuideModel is null");
            }
            return false;
        }
        if (C6813d.m34556K().m34634m()) {
            m37690d(false);
            return false;
        }
        if (C6929b0.m36405D().m36456y()) {
            LogUtil.m37974e("guide_info", "随后-disposeNextTurnVisible, isYawing return!");
            return false;
        }
        if (C6828x.m34987a().m35366y0()) {
            return false;
        }
        if (C6828x.m34987a().m35184N0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("VdrModeGuide", "isVdrFuzzyMode");
            }
            return false;
        }
        if (C6938i.m36542u().m36569m()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("guide_info", "随后-disposeNextTurnVisible, 辅助直行 return!");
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
        Drawable drawableM36591d = c6940k.m36591d();
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("guide_info", "随后-disposeNextTurnVisible - iconId : ");
        }
        if (drawableM36591d != null) {
            C6828x.m34987a().m35231a(drawableM36591d, c6940k);
            m37690d(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo24432b(String str);

    /* JADX INFO: renamed from: d */
    public void m37690d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("guide_info", "setNextTurnVisibility: " + z10);
        }
        C6929b0.m36405D().m36434f(z10);
        C6828x.m34987a().m35311k(z10 ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    public void m37687a(View view, int i10) {
        this.f34368i.put(view, Integer.valueOf(i10));
        view.setVisibility(i10);
        if (view.getId() == C4662R.id.bnav_rg_sg_location_info && i10 == 0 && C4678c.m21147p().m21161k() != null) {
            int i11 = C6929b0.f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
            String string = C6929b0.f33539z.getString("road_name");
            String string2 = C6929b0.f33539z.getString("icon_name");
            if (C6929b0.m36405D().m36455x()) {
                string2 = "turn_along.png";
            }
            C4678c.m21147p().m21161k().mo19977a(string, i11, string2);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m37689a(View view) {
        return this.f34368i.containsKey(view) && ((Integer) this.f34368i.get(view)).intValue() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m37688a(TextView textView, SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length();
        if (textView != null && !TextUtils.isEmpty(textView.getText())) {
            spannableStringBuilder.append(textView.getText());
            Typeface typeface = Typeface.DEFAULT;
            if (Build.VERSION.SDK_INT >= 28) {
                spannableStringBuilder.setSpan(C6896j0.m35930a(typeface), length, spannableStringBuilder.length(), 34);
                return;
            } else {
                spannableStringBuilder.setSpan(new TypefaceSpan("sans-serif"), length, spannableStringBuilder.length(), 34);
                return;
            }
        }
        LogUtil.out("setTextSpan", "setTextSpan fail");
    }
}
