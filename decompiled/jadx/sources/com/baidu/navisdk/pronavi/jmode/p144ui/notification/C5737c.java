package com.baidu.navisdk.pronavi.jmode.p144ui.notification;

import android.content.Context;
import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.notification.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5737c extends C6920u {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5737c(Context context, ViewGroup viewGroup, int i10) {
        super(context, viewGroup, i10);
        context.getClass();
        viewGroup.getClass();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u
    /* JADX INFO: renamed from: X */
    public void mo27966X() {
        C5978b c5978bM34245v;
        if (this.f33353G0 && (c5978bM34245v = C6784b.m34169g0().m34245v()) != null) {
            c5978bM34245v.m29104a(false);
        }
        C6823s.m34780f0().m34856a(false);
        C6823s.m34780f0().m34934p();
        C6823s.m34780f0().m34885c().clear();
    }
}
