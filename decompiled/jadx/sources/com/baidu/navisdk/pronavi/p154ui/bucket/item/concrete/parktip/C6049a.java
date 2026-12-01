package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.parktip;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.UIMsg;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.pronavi.data.p138vm.C5609v;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.park.top.ViewOnClickListenerC6348c;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.parktip.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6049a extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private ViewOnClickListenerC6348c f28407i;

    /* JADX INFO: renamed from: j */
    private boolean f28408j;

    /* JADX INFO: renamed from: k */
    private C5609v f28409k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC1017b0<Boolean> f28410l;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6049a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        C1065y<Boolean> c1065yM27345g;
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28410l = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.parktip.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6049a.m29463a(this.f28419a, (Boolean) obj);
            }
        };
        C5609v c5609v = (C5609v) c5978b.mo25969c(C5609v.class);
        this.f28409k = c5609v;
        Boolean value = (c5609v == null || (c1065yM27345g = c5609v.m27345g()) == null) ? null : c1065yM27345g.getValue();
        this.f28408j = value == null ? false : value.booleanValue();
    }

    /* JADX INFO: renamed from: x */
    private final void m29464x() {
        this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(UIMsg.m_AppUI.V_WM_PERMCHECK).m19126a();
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
        if (this.f28407i == null) {
            C5978b c5978b = this.f28270a;
            c5978b.getClass();
            this.f28407i = new ViewOnClickListenerC6348c(c5978b);
        }
        ViewOnClickListenerC6348c viewOnClickListenerC6348c = this.f28407i;
        viewOnClickListenerC6348c.getClass();
        View viewM30902a = viewOnClickListenerC6348c.m30902a(context, viewGroup, i10, z10);
        viewM30902a.setLayoutParams(m29462a(i10, z10));
        return viewM30902a;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C1014a0<Boolean> c1014a0M27854e;
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if (!((c5701c == null || (c1014a0M27854e = c5701c.m27854e()) == null) ? false : C15526s.m79938b(c1014a0M27854e.getValue(), Boolean.TRUE))) {
            return this.f28408j ? 0 : 8;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "getVisibility: isShowJPanelView");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            ViewOnClickListenerC6348c viewOnClickListenerC6348c = this.f28407i;
            if (viewOnClickListenerC6348c != null) {
                C5609v c5609v = this.f28409k;
                viewOnClickListenerC6348c.m30903a(c5609v != null ? c5609v.m27342d() : null);
            }
            m29464x();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        C5609v c5609v;
        C1065y<Boolean> c1065yM27345g;
        LifecycleOwner lifecycleOwner = this.f28271b;
        if (lifecycleOwner == null || (c5609v = this.f28409k) == null || (c1065yM27345g = c5609v.m27345g()) == null) {
            return;
        }
        c1065yM27345g.observe(lifecycleOwner, this.f28410l);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: u */
    public void mo28712u() {
        C1065y<Boolean> c1065yM27345g;
        C5609v c5609v = this.f28409k;
        if (c5609v == null || (c1065yM27345g = c5609v.m27345g()) == null) {
            return;
        }
        c1065yM27345g.removeObserver(this.f28410l);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.parktip.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29463a(C6049a c6049a, Boolean bool) {
        c6049a.getClass();
        c6049a.f28408j = bool != null && bool.booleanValue();
        c6049a.refreshVisible();
        if (c6049a.f28408j) {
            ViewOnClickListenerC6348c viewOnClickListenerC6348c = c6049a.f28407i;
            if (viewOnClickListenerC6348c != null) {
                C5609v c5609v = c6049a.f28409k;
                viewOnClickListenerC6348c.m30903a(c5609v != null ? c5609v.m27342d() : null);
            }
            c6049a.m29464x();
        }
    }

    /* JADX INFO: renamed from: a */
    private final ViewGroup.MarginLayoutParams m29462a(int i10, boolean z10) {
        return new ViewGroup.MarginLayoutParams(this.f28270a.m26176A().mo26157a("parking", C4662R.dimen.navi_dimens_120dp), this.f28270a.m26176A().mo26157a("parking", C4662R.dimen.navi_dimens_80dp));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
        super.mo29255a(z10);
        ViewOnClickListenerC6348c viewOnClickListenerC6348c = this.f28407i;
        if (viewOnClickListenerC6348c != null) {
            viewOnClickListenerC6348c.m30904a(z10);
        }
    }
}
