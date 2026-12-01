package com.zijun.zrun.p266ui.sport;

import android.widget.CompoundButton;
import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1809m3;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.sport.SportSettingActivity;
import kn.C15438b1;
import p789zl.C21275b0;
import p789zl.C21295i;

/* JADX INFO: loaded from: classes5.dex */
public final class SportSettingActivity extends AbstractActivityC12349a<AbstractC1809m3> {
    /* JADX INFO: renamed from: K */
    public static void m69313K(CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        C21275b0.f103086a.m99175p("sport_voice", Boolean.valueOf(z10));
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_sport_setting;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        if (!C21295i.f103124a.m99216b()) {
            finish();
            return;
        }
        String string = getString(R.string.sport_setting_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8396A.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        C15438b1 c15438b1 = C15438b1.f83249a;
        c15438b1.m79830b(this);
        getMBind().f8397B.setChecked(c15438b1.m79831c());
        getMBind().f8397B.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: kn.n0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SportSettingActivity.m69313K(compoundButton, z10);
            }
        });
    }
}
