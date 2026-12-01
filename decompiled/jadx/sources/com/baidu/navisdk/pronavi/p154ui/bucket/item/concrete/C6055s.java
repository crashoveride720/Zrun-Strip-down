package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.s */
/* JADX INFO: loaded from: classes2.dex */
public class C6055s extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private View f28436i;

    /* JADX INFO: renamed from: j */
    private TextView f28437j;

    /* JADX INFO: renamed from: k */
    private TextView f28438k;

    /* JADX INFO: renamed from: l */
    private TextView f28439l;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.s$a */
    public class a implements View.OnClickListener {
        public a(C6055s c6055s) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (EnumC4802b.FUNC_SERVICE_AREA_LIST_PANEL.m21675b()) {
                if (C6784b.m34169g0().m34245v() != null) {
                    C6784b.m34169g0().m34245v().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(1).m19124a((Object) null).m19126a();
                }
                C7411b.m39083r().m39087a("3.u.e.1", null, null, null);
            } else {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("WeatherPanel", "onClicked: SERVICE_AREA FUNC_SERVICE_AREA_LIST_PANEL false");
                }
            }
        }
    }

    public C6055s(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
    }

    /* JADX INFO: renamed from: y */
    private void m29501y() {
        C4907m.c cVar;
        C4907m c4907mM36797c = C6949t.m36781t().m36797c();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("WeatherPanel", "updatePanelData: " + c4907mM36797c);
        }
        if (c4907mM36797c == null || !c4907mM36797c.m22390f()) {
            return;
        }
        if (this.f28437j != null && (cVar = c4907mM36797c.f23380e) != null && (!TextUtils.isEmpty(cVar.f23396d) || !TextUtils.isEmpty(c4907mM36797c.f23380e.f23397e))) {
            boolean zIsEmpty = TextUtils.isEmpty(c4907mM36797c.f23380e.f23396d);
            TextView textView = this.f28437j;
            if (zIsEmpty) {
                textView.setText(c4907mM36797c.f23380e.f23397e);
            } else {
                textView.setText(c4907mM36797c.f23380e.f23396d);
            }
        }
        TextView textView2 = this.f28438k;
        if (textView2 != null) {
            textView2.setText(c4907mM36797c.m22387c());
        }
        TextView textView3 = this.f28439l;
        if (textView3 != null) {
            textView3.setText(c4907mM36797c.m22388d());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        View viewM37783a = C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_route_weather_panel, viewGroup, false);
        this.f28436i = viewM37783a;
        this.f28437j = (TextView) viewM37783a.findViewById(C4662R.id.bnav_rg_weather_panel_traffic);
        this.f28438k = (TextView) this.f28436i.findViewById(C4662R.id.bnav_rg_weather_panel_dis);
        this.f28439l = (TextView) this.f28436i.findViewById(C4662R.id.bnav_rg_weather_panel_dis_unit);
        return this.f28436i;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (m29267j() || !C6949t.m36781t().m36805k()) {
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("WeatherPanel", "getVisibility: isYawing");
            }
            return 8;
        }
        if (!this.f28270a.m29115f0()) {
            C4907m c4907mM36797c = C6949t.m36781t().m36797c();
            return (c4907mM36797c == null || !c4907mM36797c.m22392h()) ? 8 : 0;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("WeatherPanel", "getVisibility: isRoused");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public View.OnClickListener getOnClickListener() {
        return new a(this);
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("WeatherPanel", "onVisibleChange: " + i10);
        }
        if (i10 == 0) {
            C7411b.m39083r().m39087a("3.u.e.5", null, null, null);
            m29501y();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    /* JADX INFO: renamed from: x */
    public void m29502x() {
        refreshVisible();
        if (isVisible()) {
            m29501y();
        }
    }
}
