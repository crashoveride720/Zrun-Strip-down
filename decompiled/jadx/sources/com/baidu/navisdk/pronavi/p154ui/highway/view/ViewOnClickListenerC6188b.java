package com.baidu.navisdk.pronavi.p154ui.highway.view;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.adapter.C6729a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.logic.service.highway.servicearea.C5830b;
import com.baidu.navisdk.pronavi.p154ui.base.C5977a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.utils.C7431a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.b */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6188b extends C5977a implements C6729a.f, View.OnClickListener {

    /* JADX INFO: renamed from: j */
    private final int f28828j;

    /* JADX INFO: renamed from: k */
    private final int f28829k;

    /* JADX INFO: renamed from: l */
    private ViewGroup f28830l;

    /* JADX INFO: renamed from: m */
    private View f28831m;

    /* JADX INFO: renamed from: n */
    private TextView f28832n;

    /* JADX INFO: renamed from: o */
    private ImageView f28833o;

    /* JADX INFO: renamed from: p */
    private RecyclerView f28834p;

    /* JADX INFO: renamed from: q */
    private C6729a f28835q;

    /* JADX INFO: renamed from: r */
    private boolean f28836r;

    /* JADX INFO: renamed from: s */
    boolean f28837s;

    /* JADX INFO: renamed from: t */
    private final C6729a.d f28838t;

    /* JADX INFO: renamed from: u */
    private boolean f28839u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC1017b0 f28840v;

    /* JADX INFO: renamed from: w */
    private final AbstractC7421f<String, String> f28841w;

    /* JADX INFO: renamed from: x */
    private final RecyclerView.AbstractC1139u f28842x;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.b$a */
    public class a implements InterfaceC1017b0 {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        public void onChanged(Object obj) {
            ViewOnClickListenerC6188b.this.m30243R();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.b$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "mAutoHideTask-> auto hide!");
            }
            if (ViewOnClickListenerC6188b.this.mo23778f()) {
                ViewOnClickListenerC6188b.this.mo23851a();
            }
            ViewOnClickListenerC6188b.this.f28836r = false;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.b$c */
    public class c extends RecyclerView.AbstractC1139u {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGMMHighwaySubscribeView", "mAutoHideTask-> newState = SCROLL_STATE_IDLE startAutoHideTimer!");
                }
                ViewOnClickListenerC6188b.this.m30237b0();
            } else if ((i10 == 1 || i10 == 2) && ViewOnClickListenerC6188b.this.f28836r) {
                if (LogUtil.LOGGABLE) {
                    StringBuilder sb2 = new StringBuilder("mAutoHideTask-> newState = ");
                    sb2.append(i10 == 1 ? "SCROLL_STATE_DRAGGING" : "SCROLL_STATE_SETTLING");
                    sb2.append("cancelAutoHideTimer!");
                    LogUtil.m37974e("RGMMHighwaySubscribeView", sb2.toString());
                }
                ViewOnClickListenerC6188b.this.m30223T();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.b$d */
    public class d implements C5830b.b {
        public d() {
        }

        @Override // com.baidu.navisdk.pronavi.logic.service.highway.servicearea.C5830b.b
        /* JADX INFO: renamed from: a */
        public void mo28412a() {
            if (ViewOnClickListenerC6188b.this.m30225V() != null && !ViewOnClickListenerC6188b.this.m30225V().m26498r() && C6949t.m36781t().m36803i()) {
                ViewOnClickListenerC6188b.this.m30243R();
            }
            if (ViewOnClickListenerC6188b.this.f28834p != null) {
                ViewOnClickListenerC6188b.this.f28834p.scrollToPosition(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.highway.view.b$e */
    public class e implements Animation.AnimationListener {
        public e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ViewOnClickListenerC6188b.this.m30227X();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public ViewOnClickListenerC6188b(C5978b c5978b, ViewGroup viewGroup, C6729a.d dVar, boolean z10) {
        super(c5978b, viewGroup);
        this.f28828j = C4814h.m21694c();
        this.f28829k = C7080b.m37796b(C4662R.color.nsdk_rg_transparent);
        this.f28836r = false;
        this.f28837s = false;
        this.f28839u = false;
        this.f28840v = new a();
        this.f28841w = new b("RGMMHighwaySubscribeView-mAutoHideTask", null);
        this.f28842x = new c();
        this.f28838t = dVar;
        this.f28839u = z10;
    }

    /* JADX INFO: renamed from: S */
    private void m30222S() {
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (lifecycleOwnerM34231h == null) {
            return;
        }
        ((C5466i) this.f28207i.m25968b(C5466i.class)).m26473b().observe(lifecycleOwnerM34231h, this.f28840v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m30223T() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f28841w, true);
        this.f28836r = false;
    }

    /* JADX INFO: renamed from: U */
    private LinearLayout.LayoutParams m30224U() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(!m37700N() ? C7050b.m37599g() : -1, -1);
        if (this.f34379f == 1) {
            layoutParams.topMargin = C7050b.m37605m();
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = 0;
            return layoutParams;
        }
        layoutParams.leftMargin = C7050b.m37578a(false, this.f28839u);
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = C7050b.m37578a(false, this.f28839u);
        if (C6854a.m35415c().m35423b()) {
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            layoutParams.leftMargin += statusBarHeight;
            layoutParams.rightMargin += statusBarHeight;
        }
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public C5466i m30225V() {
        return C6784b.m34169g0().m34235l().m37233a();
    }

    /* JADX INFO: renamed from: W */
    private void m30226W() {
        View view = this.f28831m;
        if (view == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        C4723c c4723cM37699L = m37699L();
        Pair<Integer, Integer> pairM30230a = m30230a(c4723cM37699L.f22389c, c4723cM37699L.f22389c == 2 ? C7050b.m37577a(false, c4723cM37699L) : 0);
        if (marginLayoutParams.leftMargin == ((Integer) pairM30230a.first).intValue() && marginLayoutParams.rightMargin == ((Integer) pairM30230a.second).intValue()) {
            return;
        }
        marginLayoutParams.leftMargin = ((Integer) pairM30230a.first).intValue();
        marginLayoutParams.rightMargin = ((Integer) pairM30230a.second).intValue();
        this.f28831m.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m30227X() {
        View view = this.f28831m;
        if (view == null || this.f28830l == null) {
            return;
        }
        view.clearAnimation();
        this.f28830l.setVisibility(8);
        this.f28831m.setVisibility(8);
        m30223T();
    }

    /* JADX INFO: renamed from: Y */
    private void m30228Y() {
        C6784b.m34169g0().m34233j().m20786j().m19141e("RGHighwayPanelService").m19123a(800001).m19124a(Boolean.TRUE).m19131b(new d()).m19126a();
    }

    /* JADX INFO: renamed from: Z */
    private void m30229Z() {
        ViewGroup viewGroup = this.f28830l;
        if (viewGroup != null) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewGroup, "backgroundColor", this.f28829k, this.f28828j);
            objectAnimatorOfInt.setDuration(200L);
            objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt.start();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m30231a(C6729a.d dVar) {
        ViewGroup viewGroup = (ViewGroup) this.f34375b.findViewById(C4662R.id.navi_rg_highway_subscript_layout);
        this.f28830l = viewGroup;
        viewGroup.setBackgroundColor(C4814h.m21694c());
        this.f28830l.setOnClickListener(this);
        if (this.f28831m == null) {
            View viewM37781a = C7080b.m37781a(this.f34374a, C4662R.layout.nsdk_layout_hw_subscript_view);
            this.f28831m = viewM37781a;
            viewM37781a.setOnClickListener(this);
            this.f28832n = (TextView) this.f28831m.findViewById(C4662R.id.hw_subscript_title);
            RecyclerView recyclerView = (RecyclerView) this.f28831m.findViewById(C4662R.id.hw_subscript_list_view);
            this.f28834p = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f34374a));
            C6729a c6729a = new C6729a(this.f34374a, this.f28831m, dVar);
            this.f28835q = c6729a;
            c6729a.m33849a(this);
            this.f28834p.setAdapter(this.f28835q);
            this.f28834p.addOnScrollListener(this.f28842x);
            ImageView imageView = (ImageView) this.f28831m.findViewById(C4662R.id.hw_subscript_close);
            this.f28833o = imageView;
            imageView.setOnClickListener(this);
        }
        if (this.f28831m.getParent() != null) {
            ((ViewGroup) this.f28831m.getParent()).removeView(this.f28831m);
        }
        this.f28830l.addView(this.f28831m, m30224U());
    }

    /* JADX INFO: renamed from: a0 */
    private void m30234a0() {
        ViewGroup viewGroup = this.f28830l;
        if (viewGroup != null) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(viewGroup, "backgroundColor", this.f28828j, this.f28829k);
            objectAnimatorOfInt.setDuration(200L);
            objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt.start();
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.baidu.navisdk.context.business.a] */
    /* JADX INFO: renamed from: b */
    private void m30235b(int i10, int i11, C5249e c5249e) {
        m30237b0();
        this.f28207i.m25973l().m21129l().m20786j().m19141e("RGHighwayPanelService").m19123a(800004).m19124a(Integer.valueOf(i10)).m19126a();
        C6729a c6729a = this.f28835q;
        if (c6729a != null) {
            c6729a.notifyItemChanged(i11 + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public void m30237b0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMHighwaySubscribeView", "startAutoHideTimer()-> mAutoHideTiming= " + this.f28836r);
        }
        m30223T();
        C7418c.m39119a().mo39124a(this.f28841w, new C7420e(2, 0), 10000L);
        this.f28836r = true;
    }

    /* JADX INFO: renamed from: d0 */
    private void m30240d0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null) {
            return;
        }
        ((C5466i) c5978bM34245v.m25968b(C5466i.class)).m26473b().removeObserver(this.f28840v);
    }

    /* JADX INFO: renamed from: R */
    public void m30243R() {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("updateData-> isVisibility= ");
            sb2.append(mo23778f());
            sb2.append(", isServicePanelCanShow= ");
            sb2.append(m30225V() == null ? "null" : Boolean.valueOf(m30225V().m26498r()));
            LogUtil.m37974e("RGMMHighwaySubscribeView", sb2.toString());
        }
        if (m30225V() == null || !mo23778f() || this.f28835q == null || m30225V() == null) {
            return;
        }
        ArrayList<C5249e> arrayListM26468a = m30225V().m26468a(true);
        ArrayList<C4907m> arrayListM36795b = C6949t.m36781t().m36795b();
        this.f28835q.m33850a(C6949t.m36781t().m36799e(), C6949t.m36781t().m36798d());
        this.f28835q.m33851a(arrayListM26468a, arrayListM36795b);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f28837s) {
            return false;
        }
        super.mo23955g();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMHighwaySubscribeView", "show()->");
        }
        if (this.f28830l == null) {
            m30231a(this.f28838t);
        }
        m30222S();
        if (this.f28830l != null && this.f28831m != null) {
            C4338e.m19198E().m19219a(1);
            m30228Y();
            this.f28831m.clearAnimation();
            this.f28830l.setVisibility(0);
            this.f28831m.setVisibility(0);
            if (!m37700N() && C7050b.m37613u()) {
                m30226W();
            }
            this.f28831m.startAnimation(C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 300L));
            m30229Z();
            if (!this.f28836r) {
                m30237b0();
            }
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C4662R.id.navi_rg_highway_subscript_layout || view.getId() == C4662R.id.hw_subscript_close) {
            mo23851a();
        } else if (view.getId() == C4662R.id.hw_subscript_content_view) {
            m30237b0();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        LogUtil.m37974e("RGMMHighwaySubscribeView", "hide->");
        super.mo23851a();
        m30240d0();
        if (this.f28830l == null || this.f28831m == null) {
            return;
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 300L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new e());
        this.f28831m.clearAnimation();
        this.f28831m.startAnimation(animationM39143a);
        m30234a0();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        this.f28830l = null;
        if (mo23778f()) {
            mo23955g();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.adapter.C6729a.f
    /* JADX INFO: renamed from: a */
    public void mo30244a(int i10, int i11, C5249e c5249e) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMHighwaySubscribeView", "onClickSubscribeItem --> beanIndex = " + i10 + ", itemPosition = " + i11 + ", bean = " + c5249e);
        }
        if (m30225V() == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMMHighwaySubscribeView", "itemClick --> getServiceModelNew() == null,return !");
                return;
            }
            return;
        }
        if (c5249e.m24889s() == 6 || c5249e.m24889s() == 7) {
            if (c5249e.m24893w()) {
                C7411b.m39083r().mo21702a("3.17.1.3", "1");
            } else {
                C7411b.m39083r().mo21702a("3.17.1.3", "0");
            }
        }
        if (i10 >= 0) {
            m30235b(i10, i11, c5249e);
        }
    }

    /* JADX INFO: renamed from: a */
    private Pair<Integer, Integer> m30230a(int i10, int i11) {
        int iM37578a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMHighwaySubscribeView", "getLandContentViewLeftRight: " + i10 + SystemInfoUtil.COMMA + i11);
        }
        if (i10 == 2) {
            iM37578a = C7050b.m37607o();
        } else if (i10 == 3) {
            i11 = C7050b.m37598f();
            iM37578a = C7050b.m37607o() + i11;
        } else {
            i11 = C7050b.m37578a(false, this.f28839u);
            iM37578a = C7050b.m37578a(false, this.f28839u);
        }
        if (C6854a.m35415c().m35423b()) {
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            iM37578a += statusBarHeight;
            if (i10 != 2) {
                i11 += statusBarHeight;
            }
        }
        return new Pair<>(Integer.valueOf(iM37578a), Integer.valueOf(i11));
    }
}
