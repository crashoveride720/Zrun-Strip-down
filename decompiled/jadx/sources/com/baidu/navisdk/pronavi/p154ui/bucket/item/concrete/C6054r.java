package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.r */
/* JADX INFO: loaded from: classes2.dex */
public class C6054r extends C6007c {

    /* JADX INFO: renamed from: n */
    private boolean f28434n;

    /* JADX INFO: renamed from: o */
    private boolean f28435o;

    public C6054r(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_common_ic_weather, "天气", lifecycleOwner);
        this.f28434n = false;
        this.f28435o = false;
    }

    /* JADX INFO: renamed from: A */
    public void m29499A() {
        boolean zM36804j = C6949t.m36781t().m36804j();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("WeatherBtn", "updateWeatherState need: " + zM36804j + ", last:" + this.f28435o);
        }
        if (this.f28435o == zM36804j) {
            return;
        }
        this.f28435o = zM36804j;
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x != null) {
            rGImageTextBtnM29291x.setIcon(zM36804j ? C4662R.drawable.nsdk_drawable_common_ic_weather_selected : C4662R.drawable.nsdk_drawable_common_ic_weather);
            rGImageTextBtnM29291x.setTextColor(zM36804j ? C4662R.color.nsdk_cl_text_g : C4662R.color.nsdk_cl_text_h);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) throws Throwable {
        super.mo29286a(view);
        if (C6949t.m36781t().m36804j()) {
            C6949t.m36781t().m36800f();
        } else {
            C6949t.m36781t().m36791a(this.f28270a.mo20774a());
        }
        m29499A();
        C7411b.m39083r().m39087a("3.u.e.2", null, null, null);
    }

    /* JADX INFO: renamed from: b */
    public void m29500b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("WeatherBtn", "updateByDataChangehasWeatherData: " + z10 + ", " + this.f28434n);
        }
        if (this.f28434n == z10) {
            return;
        }
        this.f28434n = z10;
        refreshVisible();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (!EnumC4802b.FUNC_WEATHER.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("WeatherBtn", "visibility: not enable");
            }
            return 8;
        }
        if (!C6949t.m36781t().m36806l()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("WeatherBtn", "visibility: not open");
            }
            return 8;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("WeatherBtn", "visibility: " + this.f28434n);
        }
        if (!this.f28434n) {
            return 8;
        }
        if (C6828x.m34987a().m35187O0()) {
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("WeatherBtn", "visibility: isVdrGuide");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("WeatherBtn", "visibility: isYawing");
            }
            return 8;
        }
        if (!m29260b(RGFSMTable.FsmState.SimpleGuide) || !m29257a(RGFSMTable.FsmState.Fullview)) {
            return 8;
        }
        if (!enumC7268i3.m38120d()) {
            return 0;
        }
        enumC7268i3.m38122e("WeatherBtn", "visibility visible:" + this.f28270a.m26198n());
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        m29499A();
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            m29499A();
        }
    }
}
