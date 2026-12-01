package com.baidu.navisdk.pronavi.p154ui.intervalspeed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6902p;
import com.baidu.navisdk.p159ui.speed.interval.RGMMIntervalSpeedBgView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5540l;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.intervalspeed.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6196a {

    /* JADX INFO: renamed from: a */
    private Context f28856a;

    /* JADX INFO: renamed from: b */
    private View f28857b;

    /* JADX INFO: renamed from: d */
    private TextView f28859d;

    /* JADX INFO: renamed from: e */
    private TextView f28860e;

    /* JADX INFO: renamed from: f */
    private TextView f28861f;

    /* JADX INFO: renamed from: g */
    private TextView f28862g;

    /* JADX INFO: renamed from: h */
    private C6902p f28863h;

    /* JADX INFO: renamed from: i */
    private View f28864i;

    /* JADX INFO: renamed from: j */
    private View f28865j;

    /* JADX INFO: renamed from: k */
    private TextView f28866k;

    /* JADX INFO: renamed from: l */
    private TextView f28867l;

    /* JADX INFO: renamed from: m */
    private View f28868m;

    /* JADX INFO: renamed from: n */
    private RGMMIntervalSpeedBgView f28869n;

    /* JADX INFO: renamed from: o */
    private View f28870o;

    /* JADX INFO: renamed from: c */
    private int f28858c = 1;

    /* JADX INFO: renamed from: p */
    private boolean f28871p = true;

    static {
        new a(null);
    }

    public C6196a() {
        m30267d();
    }

    /* JADX INFO: renamed from: d */
    private final void m30267d() {
        View view = this.f28857b;
        if (view != null) {
            RGMMIntervalSpeedBgView rGMMIntervalSpeedBgView = (RGMMIntervalSpeedBgView) view.findViewById(C4662R.id.container_bg);
            this.f28869n = rGMMIntervalSpeedBgView;
            if (rGMMIntervalSpeedBgView != null) {
                rGMMIntervalSpeedBgView.m37770b(C4662R.drawable.bnav_interval_3d_bg, C4662R.drawable.bnav_interval_3d_bg_land);
            }
            RGMMIntervalSpeedBgView rGMMIntervalSpeedBgView2 = this.f28869n;
            if (rGMMIntervalSpeedBgView2 != null) {
                rGMMIntervalSpeedBgView2.setIsSupportNightMode(true);
            }
            this.f28864i = view.findViewById(C4662R.id.bnav_remain_dis_container);
            this.f28865j = view.findViewById(C4662R.id.bnav_speed_average_container);
            this.f28859d = (TextView) view.findViewById(C4662R.id.bnav_remain_dis_tv);
            this.f28860e = (TextView) view.findViewById(C4662R.id.bnav_remain_dis_desc);
            this.f28861f = (TextView) view.findViewById(C4662R.id.bnav_interval_average_speed_tv);
            this.f28862g = (TextView) view.findViewById(C4662R.id.bnav_interval_average_speed_desc);
            this.f28866k = (TextView) view.findViewById(C4662R.id.bnav_interval_limit_speed_tv);
            this.f28867l = (TextView) view.findViewById(C4662R.id.bnav_interval_limit_speed_desc);
            this.f28868m = view.findViewById(C4662R.id.bnav_speed_limit_container);
            this.f28870o = view.findViewById(C4662R.id.bnav_interval_divider);
            C6902p c6902p = new C6902p();
            this.f28863h = c6902p;
            c6902p.m36078a(this.f28856a, this.f28869n, this.f28868m, this.f28865j, this.f28864i, this.f28857b, this.f28870o);
            C6902p c6902p2 = this.f28863h;
            if (c6902p2 != null) {
                Context context = this.f28856a;
                context.getClass();
                c6902p2.m36081b(context.getResources().getDimensionPixelOffset(m30266b(this.f28858c)));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30270a(C5540l.b bVar) {
        bVar.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeed3DHolder", "updateIntervalSpeed:" + bVar + ' ');
        }
        TextView textView = this.f28861f;
        if (textView != null) {
            textView.setText(String.valueOf(bVar.m26974b()));
            C7080b.m37791a(textView, bVar.m26977c());
        }
        TextView textView2 = this.f28862g;
        if (textView2 != null) {
            textView2.setText(bVar.m26980d());
            C7080b.m37791a(textView2, bVar.m26982e());
        }
        TextView textView3 = this.f28866k;
        if (textView3 != null) {
            textView3.setText(String.valueOf(bVar.m26984f()));
            C7080b.m37791a(textView3, C4662R.color.nsdk_interval_avge_speed_color);
        }
        TextView textView4 = this.f28867l;
        if (textView4 != null) {
            textView4.setText(bVar.m26986g().toString());
            C7080b.m37791a(textView4, C4662R.color.nsdk_interval_avge_speed_second_color);
        }
        TextView textView5 = this.f28859d;
        if (textView5 != null) {
            textView5.setText(bVar.m26987h());
            C7080b.m37791a(textView5, bVar.m26988i());
        }
        TextView textView6 = this.f28860e;
        if (textView6 != null) {
            textView6.setText(bVar.m26989j());
            C7080b.m37791a(textView6, bVar.m26990k());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30274b(boolean z10) {
        C6902p c6902p;
        this.f28871p = z10;
        if (z10) {
            return;
        }
        C6902p c6902p2 = this.f28863h;
        if (c6902p2 != null) {
            c6902p2.m36079a((C6902p.i) null);
        }
        C6902p c6902p3 = this.f28863h;
        if (c6902p3 != null) {
            c6902p3.m36080b();
        }
        View view = this.f28857b;
        if (view == null || view.getVisibility() != 0 || (c6902p = this.f28863h) == null) {
            return;
        }
        c6902p.m36076a(1);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30275c() {
        View view = this.f28857b;
        if (view != null) {
            view.setVisibility(0);
        }
        boolean z10 = this.f28871p;
        C6902p c6902p = this.f28863h;
        if (!z10) {
            if (c6902p != null) {
                c6902p.m36079a((C6902p.i) null);
            }
            C6902p c6902p2 = this.f28863h;
            if (c6902p2 != null) {
                c6902p2.m36080b();
            }
            C6902p c6902p3 = this.f28863h;
            if (c6902p3 != null) {
                c6902p3.m36076a(1);
            }
            return true;
        }
        if (c6902p != null) {
            c6902p.m36079a((C6902p.i) null);
            C6902p c6902p4 = this.f28863h;
            c6902p4.getClass();
            c6902p4.m36080b();
            C6902p c6902p5 = this.f28863h;
            c6902p5.getClass();
            c6902p5.m36082c(1);
        }
        C6902p c6902p6 = this.f28863h;
        if (c6902p6 != null) {
            c6902p6.m36079a((C6902p.i) null);
            c6902p6.m36080b();
            c6902p6.m36082c(1);
        }
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.intervalspeed.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30273b() {
        C6902p c6902p = this.f28863h;
        if (c6902p != null) {
            c6902p.m36075a();
            this.f28863h = null;
        }
        this.f28856a = null;
    }

    /* JADX INFO: renamed from: b */
    private final int m30266b(int i10) {
        if (i10 == 2) {
            return C4662R.dimen.nsdk_rg_new_interval_speed_3d_bg_height_land;
        }
        return C4662R.dimen.nsdk_rg_new_interval_speed_3d_bg_height;
    }

    /* JADX INFO: renamed from: a */
    private final int m30265a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeed3DHolder", "get layoutId when orientation = " + i10);
        }
        if (i10 == 2) {
            return C4662R.layout.bnav_rg_interval_speed_3d_land_layout;
        }
        return C4662R.layout.bnav_rg_interval_speed_3d_layout;
    }

    /* JADX INFO: renamed from: a */
    public final View m30268a(Context context, ViewGroup viewGroup, int i10) {
        context.getClass();
        viewGroup.getClass();
        this.f28856a = context;
        this.f28858c = i10;
        this.f28857b = C7080b.m37783a(context, m30265a(i10), viewGroup, false);
        m30267d();
        View view = this.f28857b;
        view.getClass();
        return view;
    }

    /* JADX INFO: renamed from: a */
    public final void m30271a(C6902p.i iVar) {
        C6902p c6902p = this.f28863h;
        if (c6902p != null) {
            c6902p.m36079a(iVar);
            c6902p.m36080b();
            c6902p.m36083d(this.f28858c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30272a(boolean z10) {
        RGMMIntervalSpeedBgView rGMMIntervalSpeedBgView = this.f28869n;
        if (rGMMIntervalSpeedBgView != null) {
            rGMMIntervalSpeedBgView.m37769a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30269a() {
        C6902p c6902p = this.f28863h;
        if (c6902p != null) {
            c6902p.m36080b();
        }
        View view = this.f28857b;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}
