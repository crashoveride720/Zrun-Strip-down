package com.zijun.zrun.p266ui.home;

import android.annotation.SuppressLint;
import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1642a3;
import com.google.android.material.tabs.C10483b;
import com.google.android.material.tabs.TabLayout;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.SleepDetailsActivity;
import p764ym.C20739n0;

/* JADX INFO: loaded from: classes5.dex */
public final class SleepDetailsActivity extends AbstractActivityC12349a<AbstractC1642a3> {
    /* JADX INFO: renamed from: K */
    public static void m68723K(SleepDetailsActivity sleepDetailsActivity, TabLayout.C10478g c10478g, int i10) {
        c10478g.getClass();
        if (i10 == 0) {
            c10478g.m61141r(sleepDetailsActivity.getString(R.string.common_day));
        } else if (i10 == 1) {
            c10478g.m61141r(sleepDetailsActivity.getString(R.string.common_week));
        } else {
            if (i10 != 2) {
                return;
            }
            c10478g.m61141r(sleepDetailsActivity.getString(R.string.common_month));
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_sleep_detail;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    @SuppressLint({"ClickableViewAccessibility"})
    public void init() {
        String string = getString(R.string.home_sleep);
        string.getClass();
        Toolbar toolbar = getMBind().f7412C.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f7410A.setAdapter(new C20739n0(this));
        new C10483b(getMBind().f7411B, getMBind().f7410A, new C10483b.b() { // from class: ym.k0
            @Override // com.google.android.material.tabs.C10483b.b
            /* JADX INFO: renamed from: a */
            public final void mo61173a(TabLayout.C10478g c10478g, int i10) {
                SleepDetailsActivity.m68723K(this.f101865a, c10478g, i10);
            }
        }).m61171a();
    }
}
