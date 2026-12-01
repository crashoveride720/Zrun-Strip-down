package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.parktip;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.UIMsg;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.destrec.C4886b;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.model.datastruct.destrec.C4888d;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.model.datastruct.destrec.C4890f;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.pronavi.data.C5443e;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.data.p138vm.C5606u;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.park.top.C6346a;
import com.baidu.navisdk.pronavi.p154ui.park.top.C6347b;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.parktip.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6050b extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6347b f28411i;

    /* JADX INFO: renamed from: j */
    private boolean f28412j;

    /* JADX INFO: renamed from: k */
    private boolean f28413k;

    /* JADX INFO: renamed from: l */
    private boolean f28414l;

    /* JADX INFO: renamed from: m */
    private C5606u f28415m;

    /* JADX INFO: renamed from: n */
    private C5476q f28416n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC1017b0<Boolean> f28417o;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6050b(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28417o = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.parktip.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6050b.m29471a(this.f28420a, (Boolean) obj);
            }
        };
        this.f28415m = (C5606u) c5978b.mo25969c(C5606u.class);
        this.f28416n = (C5476q) c5978b.m25968b(C5476q.class);
    }

    /* JADX INFO: renamed from: A */
    private final void m29465A() {
        C5443e c5443eM27316d;
        C5606u c5606u = this.f28415m;
        if (c5606u == null || (c5443eM27316d = c5606u.m27316d()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        C4886b c4886bM26279c = c5443eM27316d.m26279c();
        bundle.putString("uid", c4886bM26279c != null ? c4886bM26279c.m22259g() : null);
        bundle.putInt("key_type_show_views", 9);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
    }

    /* JADX INFO: renamed from: B */
    private final void m29466B() {
        String strM29091M;
        C5443e c5443eM27316d;
        C6347b c6347b = this.f28411i;
        if (c6347b != null) {
            C5606u c5606u = this.f28415m;
            List<C4887c> listM26271a = (c5606u == null || (c5443eM27316d = c5606u.m27316d()) == null) ? null : c5443eM27316d.m26271a();
            if (listM26271a == null) {
                listM26271a = C20803r.m97725l();
            }
            c6347b.m30889a(listM26271a);
        }
        if (this.f28412j) {
            return;
        }
        this.f28412j = true;
        C7411b c7411bM39083r = C7411b.m39083r();
        C5978b c5978b = this.f28270a;
        if (c5978b == null || (strM29091M = c5978b.m29091M()) == null) {
            strM29091M = "";
        }
        c7411bM39083r.m39087a("38.0.22.1629", strM29091M, m29474y(), "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m29468a(C4890f c4890f, String str) {
        String strM22289a;
        String strM29091M;
        String strM29091M2;
        String strM29091M3;
        String strM29091M4;
        if (c4890f == null || (strM22289a = c4890f.m22289a()) == null || strM22289a.length() == 0) {
            return;
        }
        int iM22290b = c4890f.m22290b();
        String str2 = "";
        if (iM22290b == 1) {
            Bundle bundle = new Bundle();
            bundle.putString("url", c4890f.m22289a());
            C4666b.m20999a(15, (Object) RGICarFragmentAdapterComponent.f27328u.m27544a(bundle));
            C7411b c7411bM39083r = C7411b.m39083r();
            C5978b c5978b = this.f28270a;
            if (c5978b != null && (strM29091M = c5978b.m29091M()) != null) {
                str2 = strM29091M;
            }
            c7411bM39083r.m39087a("38.0.22.1629", str2, m29474y(), "1");
            return;
        }
        if (iM22290b == 2) {
            C4666b.m20990a(c4890f.m22289a());
            C7411b c7411bM39083r2 = C7411b.m39083r();
            C5978b c5978b2 = this.f28270a;
            if (c5978b2 != null && (strM29091M2 = c5978b2.m29091M()) != null) {
                str2 = strM29091M2;
            }
            c7411bM39083r2.m39087a("38.0.22.1629", str2, m29474y(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            return;
        }
        if (iM22290b != 3) {
            return;
        }
        String strM22289a2 = c4890f.m22289a();
        if (C15526s.m79938b(strM22289a2, "change_dest")) {
            m29472a(str);
            C7411b c7411bM39083r3 = C7411b.m39083r();
            C5978b c5978b3 = this.f28270a;
            if (c5978b3 != null && (strM29091M4 = c5978b3.m29091M()) != null) {
                str2 = strM29091M4;
            }
            c7411bM39083r3.m39087a("38.0.22.1629", str2, m29474y(), "4");
            return;
        }
        if (C15526s.m79938b(strM22289a2, "jump_dest_rec_list")) {
            m29465A();
            C7411b c7411bM39083r4 = C7411b.m39083r();
            C5978b c5978b4 = this.f28270a;
            if (c5978b4 != null && (strM29091M3 = c5978b4.m29091M()) != null) {
                str2 = strM29091M3;
            }
            c7411bM39083r4.m39087a("38.0.22.1629", str2, m29474y(), "3");
        }
    }

    /* JADX INFO: renamed from: x */
    private final ViewGroup.MarginLayoutParams m29473x() {
        return new ViewGroup.MarginLayoutParams(this.f28270a.m26176A().mo26157a("parking", C6379b.f29442a.m31118d()), -2);
    }

    /* JADX INFO: renamed from: y */
    private final String m29474y() {
        C5443e c5443eM27316d;
        C5606u c5606u = this.f28415m;
        int iM22270e = 0;
        if (c5606u != null && (c5443eM27316d = c5606u.m27316d()) != null && !c5443eM27316d.m26271a().isEmpty()) {
            iM22270e = c5443eM27316d.m26271a().get(0).m22270e();
        }
        return String.valueOf(iM22270e);
    }

    /* JADX INFO: renamed from: z */
    private final void m29475z() {
        this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(UIMsg.m_AppUI.V_WM_PERMCHECK).m19126a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C1014a0<Boolean> c1014a0M27854e;
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if ((c5701c == null || (c1014a0M27854e = c5701c.m27854e()) == null) ? false : C15526s.m79938b(c1014a0M27854e.getValue(), Boolean.TRUE)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "getVisibility: isShowJPanelView");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(mo28708d(), "visibility: isYawing");
            }
            return 8;
        }
        if (C6784b.m34169g0().m34171A()) {
            return this.f28413k ? 0 : 8;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(mo28708d(), "visibility: not hasCalcRouteOk");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            m29466B();
            m29475z();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        C5606u c5606u;
        C1065y<Boolean> c1065yM27317e;
        LifecycleOwner lifecycleOwner = this.f28271b;
        if (lifecycleOwner == null || (c5606u = this.f28415m) == null || (c1065yM27317e = c5606u.m27317e()) == null) {
            return;
        }
        c1065yM27317e.observe(lifecycleOwner, this.f28417o);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: u */
    public void mo28712u() {
        C1065y<Boolean> c1065yM27317e;
        C5606u c5606u = this.f28415m;
        if (c5606u == null || (c1065yM27317e = c5606u.m27317e()) == null) {
            return;
        }
        c1065yM27317e.removeObserver(this.f28417o);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.parktip.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.parktip.b$b */
    public static final class b implements C6346a.b {
        public b() {
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.top.C6346a.b
        /* JADX INFO: renamed from: a */
        public void mo28713a(C4887c c4887c) {
            C6050b.this.m29468a(c4887c != null ? c4887c.m22266b() : null, c4887c != null ? c4887c.m22269d() : null);
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.top.C6346a.b
        /* JADX INFO: renamed from: a */
        public void mo28714a(C4889e c4889e, C4887c c4887c) {
            C6050b.this.m29468a(c4889e != null ? c4889e.f23247d : null, c4887c != null ? c4887c.m22269d() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29471a(C6050b c6050b, Boolean bool) {
        c6050b.getClass();
        c6050b.f28413k = bool != null && bool.booleanValue();
        c6050b.refreshVisible();
        if (c6050b.f28413k) {
            c6050b.m29466B();
            c6050b.m29475z();
            C5606u c5606u = c6050b.f28415m;
            c6050b.m29469a(c5606u != null ? c5606u.m27316d() : null);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNEChargePanelItem", "onCreateView: " + i10 + ", " + z10);
        }
        if (this.f28411i == null) {
            C6347b c6347b = new C6347b("parking");
            c6347b.m30888a(new b());
            this.f28411i = c6347b;
        }
        C6347b c6347b2 = this.f28411i;
        c6347b2.getClass();
        C5978b c5978b = this.f28270a;
        c5978b.getClass();
        View viewM30887a = c6347b2.m30887a(c5978b);
        viewM30887a.setLayoutParams(m29473x());
        return viewM30887a;
    }

    /* JADX INFO: renamed from: a */
    private final void m29472a(String str) {
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        if (str == null || str.length() == 0) {
            return;
        }
        C5476q c5476q = this.f28416n;
        ArrayList<C4893i> arrayListM22278b = (c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null || (value = c1014a0M26581g.getValue()) == null || (c4888dM28557a = value.m28557a()) == null) ? null : c4888dM28557a.m22278b();
        if (arrayListM22278b != null) {
            for (C4893i c4893i : arrayListM22278b) {
                if (C15526s.m79938b(c4893i.m22329o(), str)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("key_type_show_views", 10);
                    bundle.putBoolean("key_type_need_auto_exit", true);
                    bundle.putInt("key_auto_exit_time", 10000);
                    bundle.putString("dest_rec_park_uid", c4893i.m22329o());
                    if (C6938i.m36542u().m36568l()) {
                        C6784b.m34169g0().m34249z();
                        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
                    }
                    if (C15526s.m79938b(RGFSMTable.FsmState.BrowseMap, RouteGuideFSM.getInstance().getTopState())) {
                        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
                    }
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29469a(C5443e c5443e) {
        if (this.f28414l) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNNormalParkingTipPanel", "play: hasPlayTTS");
                return;
            }
            return;
        }
        if (c5443e != null) {
            this.f28414l = true;
            String strM26276b = c5443e.m26276b();
            if (strM26276b == null || strM26276b.length() <= 0) {
                return;
            }
            TTSPlayerControl.playTTS(new C4621c.a(strM26276b).m20727a(false).m20728a());
        }
    }
}
