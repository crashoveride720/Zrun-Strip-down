package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.p159ui.roadcondition.p162i.InterfaceC6716a;
import com.baidu.navisdk.p159ui.roadcondition.view.BNSmartRoadConditionLayout;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.h0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6875h0 extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    private BNSmartRoadConditionLayout f32823i;

    /* JADX INFO: renamed from: j */
    private InterfaceC6716a f32824j;

    /* JADX INFO: renamed from: k */
    private int f32825k;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.h0$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f32827a;

        public b(List list) {
            this.f32827a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6875h0.this.f32823i != null) {
                C6875h0.this.f32823i.m33829b(this.f32827a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.h0$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f32829a;

        public c(List list) {
            this.f32829a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6875h0.this.f32823i != null) {
                C6875h0.this.f32823i.m33827a(this.f32829a);
            }
        }
    }

    public C6875h0(C5978b c5978b, Context context, BNSmartRoadConditionLayout bNSmartRoadConditionLayout) {
        super(context, null);
        this.f32825k = 0;
        this.f32823i = bNSmartRoadConditionLayout;
        m35654T();
    }

    /* JADX INFO: renamed from: T */
    private void m35654T() {
        if (this.f32824j == null) {
            this.f32824j = new a();
        }
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            bNSmartRoadConditionLayout.setClickListener(this.f32824j);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m35655U() {
        this.f32823i = (BNSmartRoadConditionLayout) this.f34375b.findViewById(C4662R.id.bnav_rg_cp_roadconditionbar_layout);
        m35654T();
    }

    /* JADX INFO: renamed from: R */
    public View m35661R() {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            return bNSmartRoadConditionLayout.getRoadConditionView();
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public void m35662S() {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            bNSmartRoadConditionLayout.m33828b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35665a(List<C5248d> list) {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            if (bNSmartRoadConditionLayout.getRoadConditionHeight() > 0) {
                this.f32823i.m33827a(list);
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionView", "updateJamLabel run: getRoadConditionHeight <= 0 ");
            }
            this.f32823i.post(new c(list));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35666b(List<C4912r> list) {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            if (bNSmartRoadConditionLayout.getRoadConditionHeight() > 0) {
                this.f32823i.m33829b(list);
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionView", "updateRoadCondition run: getRoadConditionHeight <= 0 ");
            }
            this.f32823i.post(new b(list));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            bNSmartRoadConditionLayout.m33821a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        mo23860b();
        m35655U();
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            bNSmartRoadConditionLayout.m33823a(this.f32825k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m35660b(C5248d c5248d) {
        if (C6784b.m34169g0().m34236m() != null) {
            return C6784b.m34169g0().m34236m().m37255k().mo21325a(c5248d);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m35663a(double d10) {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            bNSmartRoadConditionLayout.m33822a(d10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35664a(C5248d c5248d) {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            bNSmartRoadConditionLayout.m33826a(c5248d);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout = this.f32823i;
        if (bNSmartRoadConditionLayout != null) {
            bNSmartRoadConditionLayout.m33830c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.h0$a */
    public class a implements InterfaceC6716a {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.roadcondition.p162i.InterfaceC6716a
        /* JADX INFO: renamed from: a */
        public void mo33766a(int i10, int i11) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionView", "onClickSwitchType: " + i10 + ",currentType: " + i11);
            }
            C6875h0.this.f32825k = i11;
            C7411b.m39083r().m39086a("3.16.1", String.valueOf(C6875h0.this.f32825k), String.valueOf(i10));
        }

        @Override // com.baidu.navisdk.p159ui.roadcondition.p162i.InterfaceC6716a
        /* JADX INFO: renamed from: a */
        public boolean mo33767a(C5248d c5248d) {
            return C6875h0.this.m35660b(c5248d);
        }
    }
}
