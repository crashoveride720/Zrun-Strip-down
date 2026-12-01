package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C6078l extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    private boolean f28480b;

    /* JADX INFO: renamed from: c */
    private boolean f28481c;

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (!EnumC4802b.FUNC_WEATHER.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGWeatherBtnWrap", "visibility: not enable");
            }
            return false;
        }
        if (c5978b != null && c5978b.m26184I()) {
            return false;
        }
        if (!this.f28481c) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGWeatherBtnWrap", "not isHasWeatherData");
            }
            return false;
        }
        if (!C6949t.m36781t().m36806l()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGWeatherBtnWrap", "visibility: not open");
            }
            return false;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGWeatherBtnWrap", "visibility: " + this.f28481c);
        }
        if (C6828x.m34987a().m35187O0()) {
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGWeatherBtnWrap", "visibility: isVdrGuide");
            }
            return false;
        }
        if (C6929b0.m36405D().m36456y()) {
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGWeatherBtnWrap", "visibility: isYawing");
            }
            return false;
        }
        if ((c5978b != null && c5978b.m26180E()) || c5978b == null || !c5978b.m26196d(RGFSMTable.FsmState.Fullview)) {
            return false;
        }
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGWeatherBtnWrap", "visibility visible:" + c5978b.m26198n());
        }
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: e */
    public boolean mo29538e() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: f */
    public void mo29539f() {
        boolean zM36804j = C6949t.m36781t().m36804j();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGWeatherBtnWrap", "updateWeatherState need: " + zM36804j + ",last:" + this.f28480b);
        }
        if (this.f28480b == zM36804j) {
            return;
        }
        this.f28480b = zM36804j;
        C6083a c6083aM29532a = m29532a();
        if (c6083aM29532a != null) {
            c6083aM29532a.m29592b(zM36804j ? C4662R.drawable.nsdk_drawable_common_ic_weather_selected : C4662R.drawable.nsdk_drawable_common_ic_weather);
        }
        C6083a c6083aM29532a2 = m29532a();
        if (c6083aM29532a2 == null) {
            return;
        }
        c6083aM29532a2.m29601e(zM36804j ? C4662R.color.nsdk_cl_text_g : C4662R.color.nsdk_cl_text_h);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.l$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) throws Throwable {
        c5978b.getClass();
        view.getClass();
        if (C6949t.m36781t().m36804j()) {
            C6949t.m36781t().m36800f();
        } else {
            C6949t.m36781t().m36791a(c5978b.mo20774a());
        }
        C7411b.m39083r().m39087a("3.u.e.2", null, null, null);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29573a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGWeatherBtnWrap", "updateByDataChangehasWeatherData: " + z10 + ", " + this.f28481c);
        }
        if (this.f28481c == z10) {
            return false;
        }
        this.f28481c = z10;
        return true;
    }
}
