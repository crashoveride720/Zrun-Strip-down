package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4917w;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot.C6904b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot.C6905c;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot.InterfaceC6903a;
import com.baidu.navisdk.p159ui.routeguide.model.C6926a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6868e extends AbstractC6874h {

    /* JADX INFO: renamed from: c */
    private View f32789c;

    /* JADX INFO: renamed from: d */
    private TextView f32790d;

    /* JADX INFO: renamed from: e */
    private View f32791e;

    /* JADX INFO: renamed from: f */
    private TextView f32792f;

    /* JADX INFO: renamed from: g */
    private ImageView f32793g;

    /* JADX INFO: renamed from: h */
    private RecyclerView f32794h;

    /* JADX INFO: renamed from: i */
    private C6904b f32795i;

    /* JADX INFO: renamed from: j */
    private InterfaceC6903a f32796j;

    /* JADX INFO: renamed from: k */
    private View f32797k;

    /* JADX INFO: renamed from: l */
    private TextView f32798l;

    /* JADX INFO: renamed from: m */
    private View f32799m;

    /* JADX INFO: renamed from: n */
    private TextView f32800n;

    /* JADX INFO: renamed from: o */
    private View f32801o;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.e$a */
    public class a implements View.OnTouchListener {
        public a(C6868e c6868e) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            C6807h.m34492i().m34505h();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.e$b */
    public class b implements View.OnClickListener {
        public b(C6868e c6868e) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39089b("3.y.2.6");
            C6784b.m34169g0().m34237n().m21320b(RGICarFragmentAdapterComponent.f27328u.m27547d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.e$c */
    public class c implements View.OnClickListener {
        public c(C6868e c6868e) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6807h.m34492i().m34501d();
            C7411b.m39083r().m39089b("3.y.2.3");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.e$d */
    public class d implements View.OnClickListener {
        public d(C6868e c6868e) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39089b("3.y.2.5");
            C6784b.m34169g0().m34237n().m21318a(RGICarFragmentAdapterComponent.f27328u.m27547d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.e$e */
    public class e implements InterfaceC6903a {
        public e() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot.InterfaceC6903a
        /* JADX INFO: renamed from: a */
        public void mo35617a(View view, int i10) {
            if (view.getId() == C4662R.id.parking_item) {
                C6926a.m36387c().m36389a(i10);
                C6868e.this.m35616n();
                BNMapController.getInstance().focusItem(4, i10, true);
            } else if (view.getId() == C4662R.id.parking_goto) {
                C6926a.m36387c().m36389a(i10);
                C6807h.m34492i().m34504g();
                C7411b.m39083r().m39087a("3.y.2.2", "" + (C6926a.m36387c().f33511b + 1), null, null);
            }
        }
    }

    public C6868e() {
        this.f32821a = 1000;
        m35615m();
        m35614l();
        mo35431a(C7080b.m37800b());
    }

    /* JADX INFO: renamed from: l */
    private void m35614l() {
        this.f32801o.setOnTouchListener(new a(this));
        this.f32791e.setOnClickListener(new b(this));
        this.f32797k.setOnClickListener(new c(this));
        this.f32799m.setOnClickListener(new d(this));
        this.f32796j = new e();
    }

    /* JADX INFO: renamed from: m */
    private void m35615m() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        View viewM37781a = C7080b.m37781a(contextM20959a, C4662R.layout.nsdk_layout_rg_mapmode_arrive_dest_park_card);
        this.f32789c = viewM37781a;
        this.f32790d = (TextView) viewM37781a.findViewById(C4662R.id.bnav_rg_arrive_dest_park_main_title);
        this.f32791e = this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_more);
        this.f32792f = (TextView) this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_more_tv);
        this.f32793g = (ImageView) this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_more_iv);
        this.f32794h = (RecyclerView) this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(contextM20959a);
        linearLayoutManager.setOrientation(1);
        this.f32794h.setLayoutManager(linearLayoutManager);
        this.f32797k = this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_cancel_btn_layout);
        this.f32798l = (TextView) this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_cancel_btn);
        this.f32799m = this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_record_btn_layout);
        this.f32800n = (TextView) this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_record_btn);
        this.f32801o = this.f32789c.findViewById(C4662R.id.bnav_rg_arrive_dest_park_mask);
        C7080b.m37791a(this.f32790d, C4662R.color.nsdk_cl_text_b_mm_title);
        C7080b.m37791a(this.f32792f, C4662R.color.nsdk_cl_text_b);
        C7080b.m37789a(this.f32793g, C4662R.drawable.bnav_rg_arrive_dest_park_more_arrow);
        C7080b.m37787a(this.f32797k, C4662R.drawable.nsdk_drawable_rg_operable_notification_cancel_btn);
        C7080b.m37791a(this.f32798l, C4662R.color.nsdk_cl_text_b_mm);
        C7080b.m37787a(this.f32799m, C4662R.drawable.nsdk_drawable_rg_operable_notification_confirm_btn);
        C7080b.m37791a(this.f32800n, C4662R.color.nsdk_rg_operable_notification_low_priority_confirm_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m35616n() {
        ArrayList<C4917w> arrayList = C6926a.m36387c().f33510a;
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("RGMMArriveDestParkView", "refreshParkingLotView", "mDestParkPoiList", arrayList);
        }
        int i10 = C6926a.m36387c().f33511b;
        C6904b c6904b = this.f32795i;
        if (c6904b != null) {
            c6904b.m36087a(arrayList, i10);
            return;
        }
        C6904b c6904b2 = new C6904b(C4665a.m20958c().m20959a(), this.f32796j, arrayList, i10);
        this.f32795i = c6904b2;
        this.f32794h.setAdapter(c6904b2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
        if (!C5044f.m23195c().f24119c.f24255C) {
            LogUtil.m37974e("RGMMArriveDestParkView", "day night open");
        } else if (this.f32789c == null) {
            LogUtil.m37974e("RGMMArriveDestParkView", "rootview is null");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (!C6828x.m34987a().m35163G0()) {
            layoutParams.width = C6807h.m34492i().m34498b();
        }
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_toolbox_margin_left);
        layoutParams.setMargins(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f32789c;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        m35616n();
        ViewGroup.LayoutParams layoutParams = this.f32794h.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        layoutParams.height = C6905c.m36093b(C6926a.m36387c().f33510a, C6828x.m34987a().m35163G0());
        this.f32794h.setLayoutParams(layoutParams);
    }
}
