package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6093c;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6017c extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6093c f28329i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6017c(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        lifecycleOwner.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        C5978b c5978b = this.f28270a;
        c5978b.getClass();
        C6093c c6093c = new C6093c(c5978b, null);
        this.f28329i = c6093c;
        View viewM29795a = c6093c.m29795a(context, viewGroup, i10);
        C6093c c6093c2 = this.f28329i;
        if (c6093c2 != null) {
            c6093c2.m29796a(C6784b.m34169g0().m34231h());
        }
        return viewM29795a;
    }

    /* JADX INFO: renamed from: b */
    public final void m29341b(boolean z10) {
        C6092b c6092b = (C6092b) this.f28270a.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29730a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C1014a0<Boolean> c1014a0M27854e;
        if (C6929b0.m36405D().m36456y() || !C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "is yawing: " + C6929b0.m36405D().m36456y() + ", " + C6784b.m34169g0().m34171A() + ' ');
            }
            return 8;
        }
        if (this.f28270a.m29115f0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(mo28708d(), "getVisibility: isShowXDVoicePanel");
            }
            return 8;
        }
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if (!((c5701c == null || (c1014a0M27854e = c5701c.m27854e()) == null) ? false : C15526s.m79938b(c1014a0M27854e.getValue(), Boolean.TRUE))) {
            return 0;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(mo28708d(), "getVisibility: isShowJPanelView");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: d */
    public String mo28708d() {
        return "FixedBtnCollectItem";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: m */
    public boolean mo29270m() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: n */
    public boolean mo29271n() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        C6093c c6093c = this.f28329i;
        if (c6093c != null) {
            c6093c.m29794S();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        C6093c c6093c = this.f28329i;
        if (c6093c != null) {
            c6093c.m29799e(i10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    /* JADX INFO: renamed from: x */
    public final void m29342x() {
        C6092b c6092b = (C6092b) this.f28270a.mo25969c(C6092b.class);
        C4749c<Integer> c4749cM29740i = c6092b != null ? c6092b.m29740i() : null;
        if (c4749cM29740i == null) {
            return;
        }
        c4749cM29740i.setValue(8);
    }

    /* JADX INFO: renamed from: y */
    public final void m29343y() {
        C6092b c6092b = (C6092b) this.f28270a.mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29745n();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29254a(String str, String str2) {
        super.mo29254a(str, str2);
        C6093c c6093c = this.f28329i;
        if (c6093c != null) {
            c6093c.m29797a(str, str2);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo29251a() {
        C6093c c6093c = this.f28329i;
        if (c6093c != null) {
            return c6093c.m29793R();
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
        super.mo29255a(z10);
        C6093c c6093c = this.f28329i;
        if (c6093c != null) {
            c6093c.mo23857a(z10);
        }
    }
}
