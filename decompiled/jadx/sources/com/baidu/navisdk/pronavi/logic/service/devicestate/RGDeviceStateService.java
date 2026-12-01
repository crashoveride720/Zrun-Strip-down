package com.baidu.navisdk.pronavi.logic.service.devicestate;

import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.data.model.C5462e;
import com.baidu.navisdk.pronavi.data.model.C5469l;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.logic.C7369k;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGDeviceStateService extends RGBaseLogicService {

    /* JADX INFO: renamed from: q */
    private final C5462e f27837q;

    static {
        new C5810a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGDeviceStateService(C5758a c5758a) {
        super(c5758a);
        c5758a.getClass();
        this.f27837q = (C5462e) ((C5758a) this.f22320i).m25951b(C5462e.class);
    }

    /* JADX INFO: renamed from: a */
    private final void m28345a(C6726d c6726d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onUpdateACEState:" + c6726d + ", " + this.f27837q.m26435b().getValue() + ' ');
        }
        if (c6726d == null || c6726d.m33837a()) {
            Integer value = this.f27837q.m26435b().getValue();
            if (value != null && value.intValue() == 1) {
                this.f27837q.m26435b().setValue(0);
                return;
            }
            return;
        }
        if (c6726d.m33841c() || c6726d.m33839b()) {
            Integer value2 = this.f27837q.m26435b().getValue();
            if (value2 != null && value2.intValue() == 1) {
                return;
            }
            this.f27837q.m26435b().setValue(1);
            return;
        }
        Integer value3 = this.f27837q.m26435b().getValue();
        if (value3 != null && value3.intValue() == 1) {
            this.f27837q.m26435b().setValue(0);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28346b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RGSatelliteSignal", "updateSatellite:" + i10 + ", " + i11 + ' ');
        }
        this.f27837q.m26439f().setValue(Integer.valueOf(i10));
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 > 15) {
            i11 = 15;
        }
        Integer value = this.f27837q.m26438e().getValue();
        if (value != null && value.intValue() == i11) {
            return;
        }
        this.f27837q.m26438e().setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: e */
    private final void m28348e(boolean z10) {
        if (this.f27837q.m26436c() != z10) {
            this.f27837q.m26434a(z10);
            this.f27837q.m26437d().setValue(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m28349f(boolean z10) {
        this.f27837q.m26441h().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: g */
    private final void m28350g(boolean z10) {
        this.f27837q.m26442i().setValue(Boolean.valueOf(z10));
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4116) {
            if (message.arg1 == 1) {
                Integer value = this.f27837q.m26439f().getValue();
                if ((value != null ? value : 0).intValue() > 0 && C6784b.m34169g0().m34230g() != null) {
                    C6784b.m34169g0().m34230g().removeMessages(10931);
                }
            }
            int i11 = message.arg1;
            if (i11 == 0 || i11 == 1) {
                m28347d(i11 == 1);
                return;
            }
            return;
        }
        if (i10 == 4171) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("RGSatelliteSignal", "MSG_NAVI_Star_State, " + message.arg1 + ", " + message.arg2);
            }
            m28346b(message.arg1, message.arg2);
            return;
        }
        if (i10 == 4473) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38111a()) {
                enumC7268i2.m38105a("RGSatelliteSignal", "Message_Type_TunnelVdrMode, " + message.arg1);
            }
            m28349f(message.arg1 == 1);
            return;
        }
        if (i10 == 4152) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38111a()) {
                enumC7268i3.m38105a("RGSatelliteSignal", "MSG_NAVI_Satellite_Fixing_Update, " + message.arg1 + ", " + message.arg2);
            }
            m28347d(false);
            m28346b(0, 0);
            return;
        }
        if (i10 == 4153) {
            Integer value2 = this.f27837q.m26439f().getValue();
            if ((value2 != null ? value2 : 0).intValue() > 0 && C6784b.m34169g0().m34230g() != null) {
                C6784b.m34169g0().m34230g().removeMessages(10931);
            }
            m28347d(true);
            return;
        }
        if (i10 == 4540) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38111a()) {
                enumC7268i4.m38105a("RGSatelliteSignal", "MESSAGE_TYPE_BASEMENT_STATUS, " + message.arg1);
            }
            m28350g(message.arg1 == 1);
            return;
        }
        if (i10 != 4541) {
            return;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38111a()) {
            enumC7268i5.m38105a("RGSatelliteSignal", "MESSAGE_TYPE_HIGH_PRECISION_LANE_STATUS, " + message.arg1);
        }
        m28348e(message.arg1 == 1);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGDeviceStateService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4116, 4152, 4153, 4171, 4473, 4540, 4541};
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.devicestate.RGDeviceStateService$a */
    public static final class C5810a {
        public /* synthetic */ C5810a(C15509j c15509j) {
            this();
        }

        private C5810a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28343a(RGDeviceStateService rGDeviceStateService, C6726d c6726d) {
        rGDeviceStateService.getClass();
        rGDeviceStateService.m28345a(c6726d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28344a(RGDeviceStateService rGDeviceStateService, Boolean bool) {
        rGDeviceStateService.getClass();
        rGDeviceStateService.f27837q.m26440g().setValue(bool);
        bool.getClass();
        if (bool.booleanValue()) {
            JNIGuidanceControl.getInstance().setBeiDouStatus(true);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28341a(C5469l.a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onUpdateIHighSpeedState:" + aVar + ", " + this.f27837q.m26435b().getValue() + ' ');
        }
        C5469l.a aVar2 = C5469l.a.ENTER;
        C5462e c5462e = this.f27837q;
        if (aVar == aVar2) {
            Integer value = c5462e.m26435b().getValue();
            if (value != null && value.intValue() == 2) {
                return;
            }
            this.f27837q.m26435b().setValue(2);
            return;
        }
        Integer value2 = c5462e.m26435b().getValue();
        if (value2 != null && value2.intValue() == 2) {
            this.f27837q.m26435b().setValue(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28342a(RGDeviceStateService rGDeviceStateService, C5469l.a aVar) {
        rGDeviceStateService.getClass();
        rGDeviceStateService.m28341a(aVar);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        Bundle bundle;
        super.mo19426d();
        ((C5469l) ((C5758a) this.f22320i).m25951b(C5469l.class)).m26510b().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.devicestate.a
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGDeviceStateService.m28342a(this.f27838a, (C5469l.a) obj);
            }
        });
        ((C5458a) ((C5758a) this.f22320i).m25951b(C5458a.class)).m26399f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.devicestate.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGDeviceStateService.m28343a(this.f27839a, (C6726d) obj);
            }
        });
        C4906l c4906lM38669a = C7361c.m38661l().m38669a(3, 2000);
        if (c4906lM38669a != null) {
            this.f27837q.m26438e().setValue(Integer.valueOf(c4906lM38669a.f23364g));
            if (c4906lM38669a.f23364g > 5) {
                this.f27837q.m26439f().setValue(2);
            }
        }
        if (C5032a.m23099b().m23105a("open_bei_dou_tag", true)) {
            if (c4906lM38669a != null && (bundle = c4906lM38669a.f23375r) != null && bundle.getBoolean("is_support_beidou", false)) {
                C7369k.m38753r().m38771o();
            }
            C7369k.m38753r().m38767k().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.devicestate.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGDeviceStateService.m28344a(this.f27840a, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m28347d(boolean z10) {
        if (C15526s.m79938b(this.f27837q.m26443j().getValue(), Boolean.valueOf(z10))) {
            return;
        }
        this.f27837q.m26443j().setValue(Boolean.valueOf(z10));
    }
}
