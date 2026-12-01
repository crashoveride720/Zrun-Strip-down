package com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener;
import com.baidu.navisdk.pronavi.p154ui.base.C5977a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.AbstractC5951d;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6086c extends C5977a implements IExpandItemOnClickListener {

    /* JADX INFO: renamed from: j */
    private BNExpandConstraintLayout f28514j;

    /* JADX INFO: renamed from: k */
    private C6084a f28515k;

    /* JADX INFO: renamed from: l */
    private int f28516l;

    /* JADX INFO: renamed from: m */
    private InterfaceC5953a f28517m;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.c$b */
    public static final class b extends AbstractC5950c {
        public b(Integer[] numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "DynamicBtnCollectView";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            C6086c.this.m29663X();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: e */
        public boolean mo29000e() {
            return false;
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: f */
        public boolean mo29001f(String str, HashMap<String, ? super AbstractC5951d> map) {
            AbstractC5951d.d dVarM28988b;
            map.getClass();
            int iM28966a = AbstractC5950c.m28966a(this, "RGDynamicBtnTitleColor", map, 0, 4, null);
            BNExpandConstraintLayout bNExpandConstraintLayout = C6086c.this.f28514j;
            if (bNExpandConstraintLayout != null && (dVarM28988b = m28988b("RGDynamicBg", map)) != null) {
                bNExpandConstraintLayout.setDynamicLayoutBg(dVarM28988b.m29011a());
            }
            int iM28996d = m28996d("dynamic_bridge_on", map);
            int iM28996d2 = m28996d("dynamic_bridge_under", map);
            int iM28996d3 = m28996d("dynamic_main_road", map);
            int iM28996d4 = m28996d("dynamic_road_auxiliary", map);
            int iM28966a2 = AbstractC5950c.m28966a(this, "RGDynamicBtnUgcIc", map, 0, 4, null);
            int iM28996d5 = m28996d("RGDynamicBtnParkIc", map);
            int iM28996d6 = m28996d("RGDynamicBtnSaveParkIc", map);
            C6085b c6085b = (C6085b) ((C5977a) C6086c.this).f28207i.mo25969c(C6085b.class);
            if (c6085b == null) {
                return true;
            }
            c6085b.m29637a(iM28966a, JarUtils.getResources().getColor(iM28966a2));
            c6085b.m29641a("parkBtn", iM28966a, iM28996d5);
            c6085b.m29641a("saveParkBtn", iM28966a, iM28996d6);
            c6085b.m29638a(iM28966a, iM28996d, iM28996d2);
            c6085b.m29645b(iM28966a, iM28996d3, iM28996d4);
            c6085b.m29660l();
            return true;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6086c(C5978b c5978b, ViewGroup viewGroup) {
        super(c5978b, viewGroup);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: W */
    private final void m29662W() {
        if (this.f28517m == null) {
            b bVar = new b(new Integer[0]);
            this.f28517m = bVar;
            C5952e.f28160a.m29024a("DynamicBtnCollectView", bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final void m29663X() {
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28514j;
        if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.setDynamicLayoutBg(C4662R.drawable.bnav_rg_btn_new_transparency_bg);
        }
        C6085b c6085b = (C6085b) this.f28207i.mo25969c(C6085b.class);
        if (c6085b != null) {
            c6085b.m29658j();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m29669f(int i10) {
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28514j;
        bNExpandConstraintLayout.getClass();
        ViewGroup.LayoutParams layoutParams = bNExpandConstraintLayout.getLayoutParams();
        if (i10 == 2) {
            layoutParams.width = -2;
            layoutParams.height = this.f28207i.m26182G() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_btn_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_dynamic_btn_land_height);
        } else {
            layoutParams.width = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_btn_port_width);
            layoutParams.height = -2;
        }
    }

    /* JADX INFO: renamed from: R */
    public final View m29671R() {
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28514j;
        if (bNExpandConstraintLayout != null) {
            return bNExpandConstraintLayout.getItemView("mapSwitch");
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m29672S() {
        C6084a c6084a = this.f28515k;
        return c6084a != null && c6084a.m29615a();
    }

    /* JADX INFO: renamed from: T */
    public final boolean m29673T() {
        C6084a c6084a = this.f28515k;
        return c6084a != null && c6084a.m29616b();
    }

    /* JADX INFO: renamed from: U */
    public final void m29674U() {
        C6084a c6084a = this.f28515k;
        if (c6084a != null) {
            c6084a.m29618d();
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m29675V() {
        C6084a c6084a = this.f28515k;
        if (c6084a != null) {
            c6084a.m29619e();
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m29676a(Context context, ViewGroup viewGroup, int i10) {
        context.getClass();
        viewGroup.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectView", "onCreateView: " + this.f28516l + "->" + i10);
        }
        this.f28516l = i10;
        C5978b c5978b = this.f28207i;
        c5978b.getClass();
        this.f28515k = new C6084a(c5978b);
        BNExpandConstraintLayout bNExpandConstraintLayout = (BNExpandConstraintLayout) LayoutInflater.from(context).inflate(C4662R.layout.bnav_layout_rg_dynamic_btn_collect, viewGroup, false);
        this.f28514j = bNExpandConstraintLayout;
        if (bNExpandConstraintLayout != null) {
            bNExpandConstraintLayout.setDynamicReverse(true);
        }
        m29669f(i10);
        BNExpandConstraintLayout bNExpandConstraintLayout2 = this.f28514j;
        if (bNExpandConstraintLayout2 != null) {
            bNExpandConstraintLayout2.setMType(i10 != 1 ? 1 : 0);
            bNExpandConstraintLayout2.initView(i10);
            bNExpandConstraintLayout2.setOnClickItemListener(this);
            bNExpandConstraintLayout2.attachAdapter(this.f28515k, i10);
        }
        m29662W();
        return this.f28514j;
    }

    /* JADX INFO: renamed from: e */
    public final void m29678e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectView", "onOrientationChange: " + this.f28516l + "->" + i10);
        }
        this.f28516l = i10;
        BNExpandConstraintLayout bNExpandConstraintLayout = this.f28514j;
        if (bNExpandConstraintLayout != null) {
            m29669f(i10);
            bNExpandConstraintLayout.onOrientationChange(i10);
            bNExpandConstraintLayout.requestLayout();
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener
    public void onClickBottomFixedItem(String str, View view) {
        view.getClass();
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener
    public void onClickDynamicItem(String str, View view) {
        view.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectView", "onClickDynamicItem: " + str);
        }
        if (C15526s.m79938b(str, "scenicBroadcast")) {
            C6084a c6084a = this.f28515k;
            if (c6084a != null) {
                c6084a.m29617c();
                return;
            }
            return;
        }
        C6085b c6085b = (C6085b) this.f28207i.mo25969c(C6085b.class);
        if (c6085b != null) {
            c6085b.m29642a(str, view);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.expandlayout.IExpandItemOnClickListener
    public boolean onClickTopFixedItem(View view) {
        return IExpandItemOnClickListener.DefaultImpls.onClickTopFixedItem(this, view);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29677a(LifecycleOwner lifecycleOwner) {
        C5978b c5978b = this.f28207i;
        C6085b c6085b = c5978b != null ? (C6085b) c5978b.mo25969c(C6085b.class) : null;
        if (c6085b != null) {
            C6085b c6085b2 = lifecycleOwner != null ? c6085b : null;
            if (c6085b2 != null) {
                AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29649d = c6085b2.m29649d();
                lifecycleOwner.getClass();
                abstractC1063xM29649d.observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.g
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6086c.m29665a(this.f28522a, (ArrayList) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29665a(C6086c c6086c, ArrayList arrayList) {
        c6086c.getClass();
        arrayList.getClass();
        c6086c.m29666a((ArrayList<C6083a>) arrayList);
    }

    /* JADX INFO: renamed from: a */
    private final void m29666a(ArrayList<C6083a> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnAdapter", "handleDynamicBtnList: " + arrayList);
        }
        C6084a c6084a = this.f28515k;
        if (c6084a != null) {
            c6084a.m29614a(arrayList);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        C6085b c6085b;
        super.mo23857a(z10);
        C5978b c5978b = this.f28207i;
        if (c5978b == null || (c6085b = (C6085b) c5978b.mo25969c(C6085b.class)) == null) {
            return;
        }
        c6085b.m29660l();
    }
}
