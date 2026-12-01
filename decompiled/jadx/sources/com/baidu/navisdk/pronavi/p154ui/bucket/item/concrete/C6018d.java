package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6907q;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6018d extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6907q f28330i;

    /* JADX INFO: renamed from: j */
    private int f28331j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC1017b0<Integer> f28332k;

    static {
        new a(null);
    }

    public C6018d(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        this.f28331j = 1;
        this.f28332k = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.v
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6018d.m29345a(this.f28462a, (Integer) obj);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    private final void m29346d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LaneLineItem", "updateGuidePanelMode: " + i10);
        }
        if (this.f28331j != i10) {
            this.f28331j = i10;
            if (i10 != 1) {
                refreshVisible();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final boolean m29347y() {
        C4323a c4323aM20786j;
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C5978b c5978b = this.f28270a;
        C4330h c4330hM19126a = (c5978b == null || (c4323aM20786j = c5978b.m20786j()) == null || (c4323aM19141e = c4323aM20786j.m19141e("RGNormalLaneLineComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(10001)) == null) ? null : c4323aM19123a.m19126a();
        if (c4330hM19126a != null) {
            return c4330hM19126a.m19165b("resultA");
        }
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        C6907q c6907q = new C6907q(this.f28270a.mo20774a(), null, this.f28270a.m26210z(), 102);
        this.f28330i = c6907q;
        if (c6907q.m36139Y().getParent() != null) {
            C6907q c6907q2 = this.f28330i;
            c6907q2.getClass();
            Object parent = c6907q2.m36139Y().getParent();
            if (parent == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.View");
                return null;
            }
            ((View) parent).setVisibility(8);
            C6907q c6907q3 = this.f28330i;
            c6907q3.getClass();
            ViewParent parent2 = c6907q3.m36139Y().getParent();
            if (parent2 == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
                return null;
            }
            C6907q c6907q4 = this.f28330i;
            c6907q4.getClass();
            ((ViewGroup) parent2).removeView(c6907q4.m36139Y());
        }
        C6907q c6907q5 = this.f28330i;
        c6907q5.getClass();
        c6907q5.mo23955g();
        C6907q c6907q6 = this.f28330i;
        c6907q6.getClass();
        c6907q6.m36133S();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14, -1);
        relativeLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        C6907q c6907q7 = this.f28330i;
        c6907q7.getClass();
        relativeLayout.addView(c6907q7.m36139Y(), layoutParams);
        return relativeLayout;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C6907q c6907q = this.f28330i;
        if (c6907q != null && c6907q.m36138X() != null) {
            C6907q c6907q2 = this.f28330i;
            c6907q2.getClass();
            View viewM36138X = c6907q2.m36138X();
            viewM36138X.getClass();
            viewM36138X.setVisibility(8);
        }
        return (this.f28331j == 1 && m29347y()) ? 0 : 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: m */
    public boolean mo29270m() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        C6907q c6907q = this.f28330i;
        if (c6907q != null) {
            c6907q.mo23860b();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        C5588d c5588d;
        AbstractC1063x<Integer> abstractC1063xM27261e;
        super.mo28711r();
        if (this.f28271b == null || (c5588d = (C5588d) this.f28270a.mo25969c(C5588d.class)) == null || (abstractC1063xM27261e = c5588d.m27261e()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.f28271b;
        lifecycleOwner.getClass();
        abstractC1063xM27261e.observe(lifecycleOwner, this.f28332k);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: u */
    public void mo28712u() {
        AbstractC1063x<Integer> abstractC1063xM27261e;
        super.mo28712u();
        C5588d c5588d = (C5588d) this.f28270a.mo25969c(C5588d.class);
        if (c5588d == null || (abstractC1063xM27261e = c5588d.m27261e()) == null) {
            return;
        }
        abstractC1063xM27261e.removeObserver(this.f28332k);
    }

    /* JADX INFO: renamed from: x */
    public final C6907q m29348x() {
        return this.f28330i;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29345a(C6018d c6018d, Integer num) {
        c6018d.getClass();
        num.getClass();
        c6018d.m29346d(num.intValue());
    }
}
