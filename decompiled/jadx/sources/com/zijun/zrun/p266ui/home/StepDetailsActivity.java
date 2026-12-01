package com.zijun.zrun.p266ui.home;

import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1861q3;
import com.google.android.material.tabs.C10483b;
import com.google.android.material.tabs.TabLayout;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.StepDetailsActivity;
import p764ym.C20722h1;

/* JADX INFO: loaded from: classes5.dex */
public final class StepDetailsActivity extends AbstractActivityC12349a<AbstractC1861q3> {
    /* JADX INFO: renamed from: K */
    public static void m68748K(StepDetailsActivity stepDetailsActivity, TabLayout.C10478g c10478g, int i10) {
        c10478g.getClass();
        if (i10 == 0) {
            c10478g.m61141r(stepDetailsActivity.getString(R.string.common_day));
        } else if (i10 == 1) {
            c10478g.m61141r(stepDetailsActivity.getString(R.string.common_week));
        } else {
            if (i10 != 2) {
                return;
            }
            c10478g.m61141r(stepDetailsActivity.getString(R.string.common_month));
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_step_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.step_detail_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8621C.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8619A.setAdapter(new C20722h1(this));
        new C10483b(getMBind().f8620B, getMBind().f8619A, new C10483b.b() { // from class: ym.e1
            @Override // com.google.android.material.tabs.C10483b.b
            /* JADX INFO: renamed from: a */
            public final void mo61173a(TabLayout.C10478g c10478g, int i10) {
                StepDetailsActivity.m68748K(this.f101720a, c10478g, i10);
            }
        }).m61171a();
    }
}
