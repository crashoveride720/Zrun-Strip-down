package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4719g;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.routepreference.C5271i;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7013c implements InterfaceC4719g {
    /* JADX INFO: renamed from: b */
    private void m37267b() {
        if (mo34120a()) {
            C4978h.m22787b(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_route_plan_fail));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m37268c() {
        if (mo34120a()) {
            String strM25087b = C5271i.m25081i().m25087b();
            if (TextUtils.isEmpty(strM25087b)) {
                return;
            }
            C4978h.m22787b(JarUtils.getResources().getString(C4662R.string.asr_rg_prefer_calc_route_success, strM25087b));
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4719g
    /* JADX INFO: renamed from: a */
    public void mo21256a(int i10, int i11) {
        if (mo34120a()) {
            C6741d.m33915k().m33933i();
        }
        if (i10 == 0) {
            m37268c();
            return;
        }
        if (i10 == -1) {
            m37267b();
            return;
        }
        if (i10 == 2) {
            String string = JarUtils.getResources().getString(C4662R.string.asr_rg_pref_offline_not_use_voice_text);
            C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_offline_not_use_text), false);
            if (mo34120a()) {
                C4978h.m22789c(string);
                return;
            }
            return;
        }
        if (i10 == 1) {
            String string2 = JarUtils.getResources().getString(C4662R.string.asr_rg_pref_change_same, C5271i.m25081i().m25087b());
            C6823s.m34780f0().m34854a(string2, false);
            if (mo34120a()) {
                C4978h.m22789c(string2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo34120a();
}
