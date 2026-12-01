package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6086c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6016b extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6086c f28327i;

    /* JADX INFO: renamed from: j */
    private int f28328j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6016b(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        lifecycleOwner.getClass();
        this.f28328j = 8;
        c5978b.getClass();
        this.f28327i = new C6086c(c5978b, null);
    }

    /* JADX INFO: renamed from: A */
    public final void m29335A() {
        C6085b c6085b;
        C5978b c5978b = this.f28270a;
        if (c5978b == null || (c6085b = (C6085b) c5978b.mo25969c(C6085b.class)) == null) {
            return;
        }
        c6085b.m29657i();
    }

    /* JADX INFO: renamed from: B */
    public final void m29336B() {
        C6086c c6086c = this.f28327i;
        if (c6086c != null) {
            c6086c.m29675V();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29337a(LifecycleOwner lifecycleOwner) {
        C5978b c5978b = this.f28270a;
        C6085b c6085b = c5978b != null ? (C6085b) c5978b.mo25969c(C6085b.class) : null;
        if (c6085b != null) {
            C6085b c6085b2 = lifecycleOwner != null ? c6085b : null;
            if (c6085b2 != null) {
                AbstractC1063x<Integer> abstractC1063xM29652e = c6085b2.m29652e();
                lifecycleOwner.getClass();
                abstractC1063xM29652e.observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.u
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6016b.m29334a(this.f28461a, (Integer) obj);
                    }
                });
            }
        }
        C6086c c6086c = this.f28327i;
        if (c6086c != null) {
            c6086c.m29677a(lifecycleOwner);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        int iMo28705b = super.mo28705b(i10, i11);
        return (i10 == 2 && this.f28270a.m26182G()) ? iMo28705b + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp) : iMo28705b;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C1014a0<Boolean> c1014a0M27854e;
        if (C6929b0.m36405D().m36456y() || !C6784b.m34169g0().m34171A()) {
            return 8;
        }
        if (this.f28270a.m29115f0()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "getVisibility: isShowXDVoicePanel");
            }
            return 8;
        }
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if (!((c5701c == null || (c1014a0M27854e = c5701c.m27854e()) == null) ? false : C15526s.m79938b(c1014a0M27854e.getValue(), Boolean.TRUE))) {
            return this.f28328j;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(mo28708d(), "getVisibility: isShowJPanelView");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: l */
    public boolean mo29269l() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        C6086c c6086c = this.f28327i;
        if (c6086c != null) {
            c6086c.m29674U();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        C6086c c6086c = this.f28327i;
        if (c6086c != null) {
            c6086c.m29678e(i10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.ArriveDest, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.IndoorPark, RGFSMTable.FsmState.IndoorParkBrowse, RGFSMTable.FsmState.IndoorParkChoose, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer};
    }

    /* JADX INFO: renamed from: x */
    public final View m29338x() {
        C6086c c6086c = this.f28327i;
        if (c6086c != null) {
            return c6086c.m29671R();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m29339y() {
        C6086c c6086c = this.f28327i;
        return c6086c != null && c6086c.m29672S();
    }

    /* JADX INFO: renamed from: z */
    public final boolean m29340z() {
        C6086c c6086c = this.f28327i;
        return c6086c != null && c6086c.m29673T();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        C6086c c6086c = this.f28327i;
        if (c6086c != null) {
            return c6086c.m29676a(context, viewGroup, i10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29334a(C6016b c6016b, Integer num) {
        c6016b.getClass();
        num.getClass();
        c6016b.f28328j = num.intValue();
        c6016b.refreshVisible();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public int mo28703a(int i10, int i11) {
        if (i10 == 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_dynamic_btn_land_margin_bottom);
        }
        return super.mo28703a(i10, i11);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
        super.mo29255a(z10);
        C6086c c6086c = this.f28327i;
        if (c6086c != null) {
            c6086c.mo23857a(z10);
        }
    }
}
