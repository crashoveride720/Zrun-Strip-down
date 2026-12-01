package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.os.Bundle;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.module.plate.view.C5220a;
import com.baidu.navisdk.module.plate.view.C5222c;
import com.baidu.navisdk.module.plate.view.C5224e;
import com.baidu.navisdk.module.routepreference.C5269g;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.s */
/* JADX INFO: loaded from: classes3.dex */
public class C6909s extends AbstractC6921v {
    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6921v
    /* JADX INFO: renamed from: a */
    public C5220a mo35947a(Context context, C5222c c5222c) {
        return new C5224e(context, c5222c);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6921v
    /* JADX INFO: renamed from: c */
    public void mo35948c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("plate", str);
        bundle.putString("source", "CarLimitManagePG_NewEnergy");
        bundle.putString("is_new_energy", String.valueOf(1));
        C4814h.m21691b(1, bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6921v
    /* JADX INFO: renamed from: p */
    public C5269g mo35949p() {
        return C5276a.m25105b().m25114a(1);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6921v
    /* JADX INFO: renamed from: q */
    public void mo35950q() {
        Bundle bundle = new Bundle();
        bundle.putString("source", "CarLimitManagePG_NewEnergy");
        bundle.putString("is_new_energy", String.valueOf(1));
        C4814h.m21685a(1, bundle);
    }
}
