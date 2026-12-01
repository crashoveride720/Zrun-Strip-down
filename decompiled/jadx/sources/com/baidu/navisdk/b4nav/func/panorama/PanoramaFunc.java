package com.baidu.navisdk.b4nav.func.panorama;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.InterfaceC3592i;
import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.data.panorama.C4368a;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.C7505c;

/* JADX INFO: loaded from: classes2.dex */
public class PanoramaFunc extends CoreFunc<C4423a> {

    /* JADX INFO: renamed from: m */
    private final C1014a0<Boolean> f21483m;

    /* JADX INFO: renamed from: n */
    private volatile boolean f21484n;

    /* JADX INFO: renamed from: o */
    private boolean f21485o;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.panorama.PanoramaFunc$b */
    public static final class C4420b extends AbstractC4456c {
        public C4420b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            String str = ((Func) PanoramaFunc.this).f22318g;
            str.getClass();
            return str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.panorama.PanoramaFunc$c */
    public static final class C4421c extends AbstractC4454a {
        public C4421c() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            String str = ((Func) PanoramaFunc.this).f22318g;
            str.getClass();
            return str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.panorama.PanoramaFunc$d */
    public static final class C4422d extends AbstractC4454a {
        public C4422d() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            String str = ((Func) PanoramaFunc.this).f22318g;
            str.getClass();
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m19646a(Boolean bool, C3587d c3587d) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "judgeDestBubble --> showPanoramaBubble = " + bool + ", overlayItem = " + c3587d);
        }
        if (bool == null || !bool.booleanValue() || c3587d == null) {
            C3588e.m15545k().m15563e();
            BNMapController.getInstance().setEndNodeIconVisible(true);
            this.f21483m.setValue(Boolean.FALSE);
            return;
        }
        C3588e.m15545k().m15552a(c3587d, new C4419a(c3587d));
        BNMapController.getInstance().setEndNodeIconVisible(false);
        this.f21483m.setValue(Boolean.TRUE);
        if (this.f21485o) {
            return;
        }
        this.f21485o = true;
        C7411b.m39083r().m39086a("2.16.10", "0", String.valueOf(((C4366c) this.f22320i).m19478o() - 1));
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        ((C4423a) this.f21397k).m19654c().setValue(Boolean.FALSE);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19652v();
        ((C4423a) this.f21397k).m19654c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.b4nav.func.panorama.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                PanoramaFunc.m19645a(this.f21496a, (Boolean) obj);
            }
        });
        ((C4423a) this.f21397k).m19653b().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.b4nav.func.panorama.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                PanoramaFunc.m19644a(this.f21497a, (C3587d) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C3588e.m15545k().m15563e();
        ((C4423a) this.f21397k).m19655d();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "PanoramaFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: p */
    public void mo19544p() {
        super.mo19544p();
        ((C4423a) this.f21397k).m19654c().postValue(Boolean.TRUE);
        this.f21398l.m19453m();
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public final void m19652v() {
        m19482a(1000, new C4420b());
        m19480a(4001, new C4421c());
        m19480a(Constant.RESULT_CODE_4007, new C4422d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m19645a(PanoramaFunc panoramaFunc, Boolean bool) {
        panoramaFunc.getClass();
        panoramaFunc.m19646a(bool, ((C4423a) panoramaFunc.f21397k).m19653b().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m19644a(PanoramaFunc panoramaFunc, C3587d c3587d) {
        panoramaFunc.getClass();
        panoramaFunc.m19646a(((C4423a) panoramaFunc.f21397k).m19654c().getValue(), c3587d);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.panorama.PanoramaFunc$a */
    public static final class C4419a implements InterfaceC3592i {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C3587d f21487b;

        public C4419a(C3587d c3587d) {
            this.f21487b = c3587d;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15575a(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.B4NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) PanoramaFunc.this).f22318g, "tapDestBubble --> bubbleClickable = " + PanoramaFunc.this.f21484n);
            }
            if (!PanoramaFunc.this.f21484n) {
                return false;
            }
            Object objM15534a = this.f21487b.m15534a("panorama_info");
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) PanoramaFunc.this).f22318g, "tapDestBubble --> panoramaInfo = " + objM15534a);
            }
            if (objM15534a instanceof C4368a) {
                C4368a c4368a = (C4368a) objM15534a;
                if (!TextUtils.isEmpty(c4368a.m19464a())) {
                    C7411b.m39083r().m39086a("2.16.10", "1", String.valueOf(((C4366c) ((Func) PanoramaFunc.this).f22320i).m19478o() - 1));
                    Bundle bundle = new Bundle();
                    bundle.putString("openapi", c4368a.m19464a());
                    C4666b.m20999a(32, (Object) bundle);
                }
            }
            return true;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15577a(C7505c c7505c) {
            return false;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15576a(int i10, int i11, C7505c c7505c) {
            return false;
        }
    }
}
