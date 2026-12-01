package com.baidu.navisdk.pronavi.p154ui.intervalspeed;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6902p;
import com.baidu.navisdk.p159ui.speed.interval.RGMMIntervalSpeedBgView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5540l;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6057b;
import com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.intervalspeed.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6197b {

    /* JADX INFO: renamed from: a */
    private C5978b f28872a;

    /* JADX INFO: renamed from: b */
    private View f28873b;

    /* JADX INFO: renamed from: d */
    private TextView f28875d;

    /* JADX INFO: renamed from: e */
    private TextView f28876e;

    /* JADX INFO: renamed from: f */
    private TextView f28877f;

    /* JADX INFO: renamed from: g */
    private TextView f28878g;

    /* JADX INFO: renamed from: h */
    private C6902p f28879h;

    /* JADX INFO: renamed from: i */
    private View f28880i;

    /* JADX INFO: renamed from: j */
    private View f28881j;

    /* JADX INFO: renamed from: k */
    private TextView f28882k;

    /* JADX INFO: renamed from: l */
    private TextView f28883l;

    /* JADX INFO: renamed from: m */
    private View f28884m;

    /* JADX INFO: renamed from: n */
    private RGMMIntervalSpeedBgView f28885n;

    /* JADX INFO: renamed from: o */
    private View f28886o;

    /* JADX INFO: renamed from: p */
    private C6358a f28887p;

    /* JADX INFO: renamed from: q */
    private ViewGroup f28888q;

    /* JADX INFO: renamed from: s */
    private boolean f28890s;

    /* JADX INFO: renamed from: t */
    private C6057b.a f28891t;

    /* JADX INFO: renamed from: c */
    private int f28874c = 1;

    /* JADX INFO: renamed from: r */
    private boolean f28889r = true;

    static {
        new a(null);
    }

    public C6197b(C5978b c5978b) {
        this.f28872a = c5978b;
        m30276l();
    }

    /* JADX INFO: renamed from: l */
    private final void m30276l() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("IntervalSpeedHolder", "initViewById,mRootView:" + this.f28873b);
        }
        View view = this.f28873b;
        if (view != null) {
            RGMMIntervalSpeedBgView rGMMIntervalSpeedBgView = (RGMMIntervalSpeedBgView) view.findViewById(C4662R.id.container_bg);
            this.f28885n = rGMMIntervalSpeedBgView;
            if (rGMMIntervalSpeedBgView != null) {
                rGMMIntervalSpeedBgView.m37770b(mo28860a(), mo28860a());
            }
            RGMMIntervalSpeedBgView rGMMIntervalSpeedBgView2 = this.f28885n;
            if (rGMMIntervalSpeedBgView2 != null) {
                rGMMIntervalSpeedBgView2.setIsSupportNightMode(true);
            }
            this.f28880i = view.findViewById(C4662R.id.bnav_remain_dis_container);
            this.f28881j = view.findViewById(C4662R.id.bnav_speed_average_container);
            this.f28875d = (TextView) view.findViewById(C4662R.id.bnav_remain_dis_tv);
            this.f28876e = (TextView) view.findViewById(C4662R.id.bnav_remain_dis_desc);
            this.f28877f = (TextView) view.findViewById(C4662R.id.bnav_interval_average_speed_tv);
            this.f28878g = (TextView) view.findViewById(C4662R.id.bnav_interval_average_speed_desc);
            this.f28882k = (TextView) view.findViewById(C4662R.id.bnav_interval_limit_speed_tv);
            this.f28883l = (TextView) view.findViewById(C4662R.id.bnav_interval_limit_speed_desc);
            this.f28884m = view.findViewById(C4662R.id.bnav_speed_limit_container);
            this.f28886o = view.findViewById(C4662R.id.bnav_interval_divider);
            this.f28888q = (ViewGroup) view.findViewById(C4662R.id.bnva_interval_speed_parent_view);
            C6902p c6902p = new C6902p();
            this.f28879h = c6902p;
            C5978b c5978b = this.f28872a;
            c6902p.m36078a(c5978b != null ? c5978b.mo20774a() : null, this.f28885n, this.f28884m, this.f28881j, this.f28880i, this.f28873b, this.f28886o);
            C6902p c6902p2 = this.f28879h;
            if (c6902p2 != null) {
                c6902p2.m36081b(mo28863b());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30279a(C5540l.b bVar) {
        bVar.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedHolder", "updateIntervalSpeed:" + bVar + ' ');
        }
        TextView textView = this.f28877f;
        if (textView != null) {
            textView.setText(String.valueOf(bVar.m26974b()));
            m30278a(textView, bVar.m26977c());
        }
        TextView textView2 = this.f28878g;
        if (textView2 != null) {
            textView2.setText(bVar.m26980d());
            m30278a(textView2, bVar.m26982e());
        }
        TextView textView3 = this.f28882k;
        if (textView3 != null) {
            textView3.setText(String.valueOf(bVar.m26984f()));
            m30278a(textView3, C4662R.color.nsdk_interval_avge_speed_color);
        }
        TextView textView4 = this.f28883l;
        if (textView4 != null) {
            textView4.setText(bVar.m26986g().toString());
            m30278a(textView4, C4662R.color.nsdk_interval_avge_speed_second_color);
        }
        TextView textView5 = this.f28875d;
        if (textView5 != null) {
            textView5.setText(bVar.m26987h());
            m30278a(textView5, bVar.m26988i());
        }
        TextView textView6 = this.f28876e;
        if (textView6 != null) {
            textView6.setText(bVar.m26989j());
            m30278a(textView6, bVar.m26990k());
        }
    }

    /* JADX INFO: renamed from: b */
    public int mo28863b() {
        boolean z10 = this.f28890s;
        C5978b c5978b = this.f28872a;
        if (z10) {
            c5978b.getClass();
            return c5978b.mo20774a().getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_interval_speed_bg_height);
        }
        c5978b.getClass();
        return c5978b.mo20774a().getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_new_interval_speed_bg_height);
    }

    /* JADX INFO: renamed from: c */
    public final void m30284c(boolean z10) {
        C6902p c6902p;
        this.f28889r = z10;
        C6358a c6358a = this.f28887p;
        if (c6358a != null) {
            c6358a.setSupportAnimator(z10);
        }
        if (z10) {
            return;
        }
        C6902p c6902p2 = this.f28879h;
        if (c6902p2 != null) {
            c6902p2.m36079a((C6902p.i) null);
        }
        C6902p c6902p3 = this.f28879h;
        if (c6902p3 != null) {
            c6902p3.m36080b();
        }
        View view = this.f28873b;
        if (view == null || view.getVisibility() != 0 || (c6902p = this.f28879h) == null) {
            return;
        }
        c6902p.m36076a(1);
    }

    /* JADX INFO: renamed from: d */
    public C6358a mo28865d() {
        C5978b c5978b = this.f28872a;
        c5978b.getClass();
        return new C6198c(c5978b, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: e */
    public int mo28866e() {
        return this.f28890s ? C4662R.layout.bnav_rg_icar_interval_speed_layout : C4662R.layout.bnav_rg_interval_speed_layout;
    }

    /* JADX INFO: renamed from: f */
    public final C5978b m30285f() {
        return this.f28872a;
    }

    /* JADX INFO: renamed from: g */
    public final C6358a m30286g() {
        return this.f28887p;
    }

    /* JADX INFO: renamed from: h */
    public final void m30287h() {
        C6902p c6902p = this.f28879h;
        if (c6902p != null) {
            c6902p.m36080b();
        }
        View view = this.f28873b;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    /* JADX INFO: renamed from: i */
    public final void m30288i() {
        C6902p c6902p = this.f28879h;
        if (c6902p != null) {
            c6902p.m36075a();
            this.f28879h = null;
        }
        this.f28872a = null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m30289j() {
        if (LogUtil.LOGGABLE) {
            if (this.f28873b == null) {
                LogUtil.m37974e("IntervalSpeedHolder", "show->mRootView = null");
            } else {
                StringBuilder sb2 = new StringBuilder("show->mRootView.getVisibility:");
                View view = this.f28873b;
                view.getClass();
                sb2.append(view.getVisibility());
                sb2.append(", mRootView.isShown:");
                View view2 = this.f28873b;
                view2.getClass();
                sb2.append(view2.isShown());
                LogUtil.m37974e("IntervalSpeedHolder", sb2.toString());
            }
        }
        View view3 = this.f28873b;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        boolean z10 = this.f28889r;
        C6902p c6902p = this.f28879h;
        if (!z10) {
            if (c6902p != null) {
                c6902p.m36079a((C6902p.i) null);
            }
            C6902p c6902p2 = this.f28879h;
            if (c6902p2 != null) {
                c6902p2.m36080b();
            }
            C6902p c6902p3 = this.f28879h;
            if (c6902p3 != null) {
                c6902p3.m36076a(this.f28874c);
            }
            return true;
        }
        if (c6902p != null) {
            c6902p.m36079a((C6902p.i) null);
            C6902p c6902p4 = this.f28879h;
            c6902p4.getClass();
            c6902p4.m36080b();
            C6902p c6902p5 = this.f28879h;
            c6902p5.getClass();
            c6902p5.m36082c(this.f28874c);
        }
        C6902p c6902p6 = this.f28879h;
        if (c6902p6 != null) {
            c6902p6.m36079a((C6902p.i) null);
            c6902p6.m36080b();
            c6902p6.m36082c(this.f28874c);
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final void m30290k() {
        C6358a c6358a = this.f28887p;
        if (c6358a != null) {
            c6358a.m30959a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.intervalspeed.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30283b(boolean z10) {
        this.f28890s = z10;
    }

    /* JADX INFO: renamed from: c */
    public C6358a mo28864c() {
        C5978b c5978b = this.f28872a;
        c5978b.getClass();
        return new C6199d(c5978b, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: a */
    public View mo28861a(C5978b c5978b, ViewGroup viewGroup) {
        c5978b.getClass();
        viewGroup.getClass();
        return C7080b.m37783a(c5978b.mo20774a(), mo28866e(), viewGroup, false);
    }

    /* JADX INFO: renamed from: a */
    public int mo28860a() {
        if (this.f28890s) {
            return C4662R.drawable.bnav_interval_icar_bg;
        }
        return C4662R.drawable.bnav_interval_2d_bg;
    }

    /* JADX INFO: renamed from: a */
    public final void m30280a(C6057b.a aVar) {
        C6358a c6358aMo28865d;
        aVar.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedHolder", "updateSpeedView: " + this.f28891t + " -> " + aVar);
        }
        C6057b.a aVar2 = this.f28891t;
        if (aVar2 == null || aVar2 != aVar) {
            this.f28891t = aVar;
            if (aVar == C6057b.a.I_HIGH_SPEED) {
                c6358aMo28865d = mo28864c();
            } else {
                c6358aMo28865d = mo28865d();
            }
            c6358aMo28865d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            if (!C15526s.m79938b(c6358aMo28865d, this.f28887p)) {
                this.f28887p = c6358aMo28865d;
            }
            ViewGroup viewGroup = this.f28888q;
            if (viewGroup != null) {
                if (this.f28887p == null) {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                    viewGroup.addView(this.f28887p);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo28862a(C5618y.b bVar) {
        C6358a c6358a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedHolder", "updateCurSpeed: " + bVar + ' ');
        }
        if (bVar == null || (c6358a = this.f28887p) == null) {
            return;
        }
        c6358a.m30960a(bVar.m27394d(), bVar.m27397g(), bVar.m27395e(), bVar.m27396f());
    }

    /* JADX INFO: renamed from: a */
    public View m30277a(C5978b c5978b, ViewGroup viewGroup, int i10, C6057b.a aVar) {
        c5978b.getClass();
        viewGroup.getClass();
        aVar.getClass();
        this.f28872a = c5978b;
        this.f28874c = i10;
        this.f28873b = mo28861a(c5978b, viewGroup);
        m30276l();
        m30280a(aVar);
        View view = this.f28873b;
        view.getClass();
        return view;
    }

    /* JADX INFO: renamed from: a */
    public final void m30281a(C6902p.i iVar) {
        C6902p c6902p = this.f28879h;
        if (c6902p != null) {
            c6902p.m36079a(iVar);
            c6902p.m36080b();
            c6902p.m36083d(this.f28874c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30282a(boolean z10) {
        RGMMIntervalSpeedBgView rGMMIntervalSpeedBgView = this.f28885n;
        if (rGMMIntervalSpeedBgView != null) {
            rGMMIntervalSpeedBgView.m37769a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m30278a(TextView textView, int i10) {
        textView.getClass();
        C7080b.m37791a(textView, i10);
    }
}
