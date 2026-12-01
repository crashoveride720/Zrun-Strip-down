package com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.views;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4684d0;
import com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.interfaces.InterfaceC5353a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.views.a */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC5356a implements InterfaceC4684d0, View.OnClickListener, PerimeterPageTabs.InterfaceC5355b {

    /* JADX INFO: renamed from: a */
    private InterfaceC5353a f26176a;

    /* JADX INFO: renamed from: b */
    private Activity f26177b;

    /* JADX INFO: renamed from: B */
    private boolean m25681B() {
        return C7086h.m37840a(300L);
    }

    @Override // com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.views.PerimeterPageTabs.InterfaceC5355b
    /* JADX INFO: renamed from: a */
    public void mo25680a(int i10, int i11, boolean z10) {
        InterfaceC5353a interfaceC5353a = this.f26176a;
        if (interfaceC5353a != null) {
            interfaceC5353a.m25676a(i10, i11, z10);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5353a interfaceC5353a;
        int id2 = view.getId();
        if (m25681B()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("TruckPerimeterPage", "onMapClickedBackground,FastDoubleClick");
                return;
            }
            return;
        }
        if (id2 == C4662R.id.back_arrow) {
            InterfaceC5353a interfaceC5353a2 = this.f26176a;
            if (interfaceC5353a2 != null) {
                interfaceC5353a2.m25678a((Bundle) null);
                return;
            }
            return;
        }
        if (id2 == C4662R.id.location_btn) {
            InterfaceC5353a interfaceC5353a3 = this.f26176a;
            if (interfaceC5353a3 != null) {
                interfaceC5353a3.m25675a();
                return;
            }
            return;
        }
        if (id2 != C4662R.id.truck_ugc_report_btn || (interfaceC5353a = this.f26176a) == null) {
            return;
        }
        interfaceC5353a.m25677a(this.f26177b);
    }
}
