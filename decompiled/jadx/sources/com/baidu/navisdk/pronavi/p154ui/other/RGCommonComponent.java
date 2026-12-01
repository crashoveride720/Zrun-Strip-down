package com.baidu.navisdk.pronavi.p154ui.other;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4770r;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.BluetoothListenerReceiver;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.data.p138vm.C5494c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6066b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import com.baidu.navisdk.yellowtipdata.model.data.C7498g;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGCommonComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private BluetoothListenerReceiver f29216s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.other.RGCommonComponent$a */
    public static final class C6315a extends C6920u.l {
        public C6315a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7050b.m37581a(((C5978b) ((Func) RGCommonComponent.this).f22320i).mo20774a());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.other.RGCommonComponent$b */
    public static final class C6316b extends C6920u.l {
        public C6316b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            RGCommonComponent.this.m30794c("auto_hide");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            RGCommonComponent.this.m30794c("cancel");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGCommonComponent.this.m30794c("confirm");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.other.RGCommonComponent$c */
    public static final class C6317c extends AbstractRunnableC7425b {
        public C6317c(String str) {
            super(str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6066b c6066b = new C6066b();
            C cM21129l = RGCommonComponent.this.m21129l();
            cM21129l.getClass();
            c6066b.m29550d((C5978b) cM21129l);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.other.RGCommonComponent$d */
    public static final class C6318d extends AbstractRunnableC7425b {
        public C6318d(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C4751a.m21395a().m21403a(new C4770r(6));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.other.RGCommonComponent$e */
    public static final class C6319e extends AbstractRunnableC7425b {
        public C6319e(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C4751a.m21395a().m21403a(new C4770r(4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGCommonComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30774K() {
        m30783P();
        C6823s.m34780f0().m34916f(129);
    }

    /* JADX INFO: renamed from: L */
    private final void m30776L() {
        C7424a.m39137c(new C6318d("BNWorkerCenter-hideLocalLimitInfo"));
    }

    /* JADX INFO: renamed from: M */
    private final void m30777M() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideLocalLimitNotification: panel_show = " + C6828x.m34987a().f32544B);
        }
        if (C6828x.m34987a().f32544B) {
            C6828x.m34987a().f32544B = false;
            C6823s.m34780f0().m34916f(145);
            m30776L();
            m30795e(false);
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m30779N() {
        if (this.f29216s == null) {
            this.f29216s = new BluetoothListenerReceiver(new BluetoothListenerReceiver.InterfaceC6809a() { // from class: com.baidu.navisdk.pronavi.ui.other.d
                @Override // com.baidu.navisdk.p159ui.routeguide.control.indoorpark.BluetoothListenerReceiver.InterfaceC6809a
                /* JADX INFO: renamed from: a */
                public final void mo30801a(boolean z10) {
                    RGCommonComponent.m30790a(this.f29224a, z10);
                }
            });
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            int i10 = Build.VERSION.SDK_INT;
            C c10 = this.f22320i;
            if (i10 >= 33) {
                Context contextMo20774a = ((C5978b) c10).mo20774a();
                if (contextMo20774a != null) {
                    contextMo20774a.registerReceiver(this.f29216s, intentFilter, 4);
                    return;
                }
                return;
            }
            Context contextMo20774a2 = ((C5978b) c10).mo20774a();
            if (contextMo20774a2 != null) {
                contextMo20774a2.registerReceiver(this.f29216s, intentFilter);
            }
        }
    }

    /* JADX INFO: renamed from: O */
    private final void m30781O() {
        C7424a.m39134a((AbstractRunnableC7425b) new C6319e("BNWorkerCenter-showLocalLimitInfo"), 300L);
    }

    /* JADX INFO: renamed from: P */
    private final void m30783P() {
        if (this.f29216s != null) {
            ((C5978b) this.f22320i).mo20774a().unregisterReceiver(this.f29216s);
            this.f29216s = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m30792a(C7498g c7498g) {
        int i10 = C5044f.m23195c().f24119c.f24318t0 * 1000;
        String strM39754q = c7498g.m39754q();
        String strM39756r = (strM39754q == null || strM39754q.length() <= 0) ? c7498g.m39756r() : c7498g.m39754q();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleLocalLimitTip: autoHideTime= " + i10 + ", showPanel:" + c7498g.m39749n() + ", title:" + c7498g.m39756r() + ", tipsBroadcast=" + c7498g.m39754q() + ", text=" + strM39756r);
        }
        if (!c7498g.m39749n() || strM39756r == null || strM39756r.length() <= 0 || !C6823s.m34780f0().m34878b(145)) {
            return;
        }
        boolean zMo23955g = C6828x.m34987a().m35285f(145).m36277a(strM39756r).m36311o(300).m36300i(true).m36298h(true).m36290e(i10).m36287c("知道了").m36302j(false).m36294f(true).m36276a(new C6316b()).m36272a(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.other.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RGCommonComponent.m30786a(this.f29225a, view);
            }
        }).m36274a(new AbstractC6919t.d() { // from class: com.baidu.navisdk.pronavi.ui.other.f
            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
            public final void onDismiss() {
                RGCommonComponent.m30793b(this.f29226a);
            }
        }).mo23955g();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleLocalLimitTip: result = " + zMo23955g);
        }
        if (zMo23955g) {
            C7411b.m39083r().m39089b("11.0.19.1701");
            m30781O();
            m30795e(true);
            C6066b c6066b = new C6066b();
            C cM21129l = m21129l();
            cM21129l.getClass();
            c6066b.m29549c((C5978b) cM21129l);
            C6828x.m34987a().f32544B = true;
        }
        C5494c c5494c = (C5494c) ((C5978b) this.f22320i).mo25969c(C5494c.class);
        if (c5494c != null) {
            c5494c.m26744i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30793b(RGCommonComponent rGCommonComponent) {
        rGCommonComponent.getClass();
        rGCommonComponent.m30794c("dismiss");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m30794c(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleLocalNotificationHide: reason = " + str);
        }
        if (C6828x.m34987a().f32544B) {
            C6828x.m34987a().f32544B = false;
            C6823s.m34780f0().m34916f(145);
            m30776L();
            m30795e(false);
            C7424a.m39137c(new C6317c("BNWorkerCenter-handleLocalNotificationHide"));
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30795e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setRouteBubbleShow --> isShow is " + z10);
        }
        BNMapController.getInstance().setMapElementShow(6, z10);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGCommonComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        AbstractC1063x<C7495d> abstractC1063xM26741f;
        AbstractC1063x<C5494c.a> abstractC1063xM26739d;
        super.mo27552r();
        C5494c c5494c = (C5494c) ((C5978b) this.f22320i).mo25969c(C5494c.class);
        if (c5494c != null && (abstractC1063xM26739d = c5494c.m26739d()) != null) {
            abstractC1063xM26739d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.other.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGCommonComponent.m30787a(this.f29222a, (C5494c.a) obj);
                }
            });
        }
        C5494c c5494c2 = (C5494c) ((C5978b) this.f22320i).mo25969c(C5494c.class);
        if (c5494c2 == null || (abstractC1063xM26741f = c5494c2.m26741f()) == null) {
            return;
        }
        abstractC1063xM26741f.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.other.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGCommonComponent.m30788a(this.f29223a, (C7495d) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m30774K();
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (C15526s.m79938b(str2, RGFSMTable.FsmState.North2D) ? true : C15526s.m79938b(str2, RGFSMTable.FsmState.Car3D)) {
            m30777M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30787a(RGCommonComponent rGCommonComponent, C5494c.a aVar) {
        rGCommonComponent.getClass();
        rGCommonComponent.m30785a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30788a(RGCommonComponent rGCommonComponent, C7495d c7495d) {
        rGCommonComponent.getClass();
        rGCommonComponent.m30791a(c7495d);
    }

    /* JADX INFO: renamed from: a */
    private final void m30791a(C7495d c7495d) {
        C7498g c7498gM39663c;
        String strM39756r;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleYellowTip: " + c7495d);
        }
        if (c7495d == null || (c7498gM39663c = c7495d.m39663c()) == null) {
            return;
        }
        if (c7498gM39663c.m39733i() == 4) {
            m30792a(c7498gM39663c);
            return;
        }
        int i10 = C5044f.m23195c().f24119c.f24318t0 * 1000;
        String strM39754q = c7498gM39663c.m39754q();
        if (strM39754q != null && strM39754q.length() > 0) {
            strM39756r = c7498gM39663c.m39754q();
        } else {
            strM39756r = c7498gM39663c.m39756r();
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleYellowTip: autoHideTime= " + i10 + ", showPanel:" + c7498gM39663c.m39749n() + ", title:" + c7498gM39663c.m39756r() + ", tipsBroadcast=" + c7498gM39663c.m39754q() + ", text=" + strM39756r);
        }
        if (!c7498gM39663c.m39749n() || strM39756r == null || strM39756r.length() <= 0 || !C6823s.m34780f0().m34878b(145)) {
            return;
        }
        C6828x.m34987a().m35285f(145).m36277a(strM39756r).m36311o(300).m36287c("知道了").m36290e(i10).m36302j(true).m36294f(true).mo23955g();
        C5494c c5494c = (C5494c) ((C5978b) this.f22320i).mo25969c(C5494c.class);
        if (c5494c != null) {
            c5494c.m26744i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30786a(RGCommonComponent rGCommonComponent, View view) {
        rGCommonComponent.getClass();
        rGCommonComponent.m30794c("close_btn");
    }

    /* JADX INFO: renamed from: a */
    private final void m30785a(C5494c.a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleBlueToothTip: " + aVar);
        }
        if (aVar != null && !aVar.m26750c()) {
            m30774K();
            return;
        }
        if (C6823s.m34780f0().m34932n(129)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showOpenBluetoothNotification: is showed");
            }
        } else if (!C6823s.m34780f0().m34878b(129)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showOpenBluetoothNotification allowOperableNotificationShow return false!");
            }
        } else {
            m30779N();
            C6828x.m34987a().m35285f(129).m36311o(100).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_indoor_park_bluetooth_icon)).m36277a(aVar != null ? aVar.m26745a() : null).m36303k(2).m36290e(20000).m36298h(false).m36314p(false).m36287c("去设置").m36283b("知道了").m36276a(new C6315a()).mo23955g();
            BNSettingManager.putBluetoothDialogShowTime(System.currentTimeMillis() / ((long) 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30790a(RGCommonComponent rGCommonComponent, boolean z10) {
        rGCommonComponent.getClass();
        if (z10) {
            rGCommonComponent.m30774K();
        }
    }
}
