package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.model.C5246b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.pronavi.model.C5250f;
import com.baidu.navisdk.p159ui.routeguide.adapter.C6731c;
import com.baidu.navisdk.p159ui.routeguide.control.C6806g;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.utils.C7431a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.a0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6855a0 extends AbstractC6872g {

    /* JADX INFO: renamed from: e */
    private View f32627e;

    /* JADX INFO: renamed from: f */
    private TextView f32628f;

    /* JADX INFO: renamed from: g */
    private TextView f32629g;

    /* JADX INFO: renamed from: h */
    private TextView f32630h;

    /* JADX INFO: renamed from: i */
    private View f32631i;

    /* JADX INFO: renamed from: j */
    private RecyclerView f32632j;

    /* JADX INFO: renamed from: k */
    private ImageView f32633k;

    /* JADX INFO: renamed from: l */
    private ImageView f32634l;

    /* JADX INFO: renamed from: m */
    private ImageView f32635m;

    /* JADX INFO: renamed from: n */
    private ImageView f32636n;

    /* JADX INFO: renamed from: o */
    private ImageView f32637o;

    /* JADX INFO: renamed from: p */
    private ImageView f32638p;

    /* JADX INFO: renamed from: q */
    private ImageView f32639q;

    /* JADX INFO: renamed from: r */
    private ImageView f32640r;

    /* JADX INFO: renamed from: s */
    private ArrayList<ImageView> f32641s;

    /* JADX INFO: renamed from: t */
    private final ArrayList<C5250f> f32642t = new ArrayList<>();

    /* JADX INFO: renamed from: u */
    private RecyclerView.AbstractC1133o f32643u;

    /* JADX INFO: renamed from: v */
    private C6731c f32644v;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.a0$a */
    public class a implements C6731c.c {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.adapter.C6731c.c
        /* JADX INFO: renamed from: a */
        public void mo33881a(int i10, C5250f c5250f) {
            if (c5250f != null && !TextUtils.isEmpty(c5250f.m24897a())) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveApproachParkController", "ServiceAreaZoneInfo-> selected zone type = " + c5250f);
                }
                C6806g.f32247a.m34477a(c5250f.m24897a());
                String str = "好的，将为您导航到" + c5250f.m24901b() + "附近的停车位置";
                if (C4355a.m19359a(C4665a.m20958c().m20959a()).m19367e("service_partition")) {
                    C4338e.m19198E().m19236b(C4980b.m22799b(str));
                } else {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGMMServiceAreaZoneParkView", "itemClick BNAsrQueryFreq.query() false");
                    }
                    TTSPlayerControl.playTTS(str, 1);
                }
            }
            C6855a0.this.m35437p();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.a0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6855a0.this.m35437p();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.a0$c */
    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMServiceAreaZoneParkView", "onAnimationEnd: ");
            }
            if (C6855a0.this.f32627e != null) {
                C6855a0.this.f32627e.clearAnimation();
            }
            C6815k.m34664g().m34669b(1011);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.a0$e */
    public class e extends RecyclerView.AbstractC1133o {

        /* JADX INFO: renamed from: a */
        private final int f32650a;

        public e(C6855a0 c6855a0, int i10) {
            this.f32650a = i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
            rect.set(0, 0, this.f32650a, 0);
        }
    }

    public C6855a0() {
        this.f32821a = 1011;
        m35428s();
        m35426q();
        mo35431a(C7080b.m37800b());
    }

    /* JADX INFO: renamed from: q */
    private void m35426q() {
        this.f32634l.setOnClickListener(new b());
    }

    /* JADX INFO: renamed from: r */
    private void m35427r() {
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        int iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_5dp);
        int iM37804d2 = C7080b.m37804d(C4662R.dimen.navi_dimens_10dp);
        RecyclerView.AbstractC1133o abstractC1133o = this.f32643u;
        if (abstractC1133o != null) {
            this.f32632j.removeItemDecoration(abstractC1133o);
        }
        if (zM35163G0) {
            this.f32632j.setLayoutManager(new GridLayoutManager(this.f32822b, 3));
            this.f32643u = new d(this, iM37804d, iM37804d2);
            this.f32632j.setPadding(0, 0, 0, 0);
        } else {
            this.f32643u = new e(this, iM37804d2);
            this.f32632j.setLayoutManager(new LinearLayoutManager(this.f32822b, 0, false));
            this.f32632j.setPadding(iM37804d, 0, iM37804d, 0);
        }
        this.f32632j.addItemDecoration(this.f32643u);
        C6731c c6731c = this.f32644v;
        ArrayList<C5250f> arrayList = this.f32642t;
        if (c6731c == null) {
            C6731c c6731c2 = new C6731c(arrayList);
            this.f32644v = c6731c2;
            this.f32632j.setAdapter(c6731c2);
        } else {
            c6731c.m33880a(arrayList);
        }
        this.f32644v.m33879a(new a());
    }

    /* JADX INFO: renamed from: s */
    private void m35428s() {
        View viewM37781a = C7080b.m37781a(C4665a.m20958c().m20959a(), C4662R.layout.nsdk_layout_rg_mapmode_service_area_zone_park_card);
        this.f32627e = viewM37781a;
        this.f32634l = (ImageView) viewM37781a.findViewById(C4662R.id.bnav_rg_close_iv);
        this.f32633k = (ImageView) this.f32627e.findViewById(C4662R.id.bnav_rg_icon);
        this.f32628f = (TextView) this.f32627e.findViewById(C4662R.id.bnav_rg_title);
        this.f32629g = (TextView) this.f32627e.findViewById(C4662R.id.bnav_rg_subtitle);
        this.f32630h = (TextView) this.f32627e.findViewById(C4662R.id.bnav_rg_empty_parking_place);
        this.f32631i = this.f32627e.findViewById(C4662R.id.bnav_rg_service_icon_layout);
        this.f32632j = (RecyclerView) this.f32627e.findViewById(C4662R.id.bnav_rg_recycler_view);
        this.f32635m = (ImageView) this.f32627e.findViewById(C4662R.id.hw_item_icon_park);
        this.f32636n = (ImageView) this.f32627e.findViewById(C4662R.id.hw_item_icon_petrol_station);
        this.f32637o = (ImageView) this.f32627e.findViewById(C4662R.id.hw_item_icon_diningroom);
        this.f32638p = (ImageView) this.f32627e.findViewById(C4662R.id.hw_item_icon_wc);
        this.f32639q = (ImageView) this.f32627e.findViewById(C4662R.id.hw_item_icon_garage);
        this.f32640r = (ImageView) this.f32627e.findViewById(C4662R.id.hw_item_icon_shop);
        ArrayList<ImageView> arrayList = new ArrayList<>();
        this.f32641s = arrayList;
        arrayList.add(this.f32635m);
        this.f32641s.add(this.f32636n);
        this.f32641s.add(this.f32637o);
        this.f32641s.add(this.f32638p);
        this.f32641s.add(this.f32639q);
        this.f32641s.add(this.f32640r);
        this.f32633k.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_notification_service_area));
        m35427r();
    }

    /* JADX INFO: renamed from: a */
    public void m35429a(C5249e c5249e) {
        C5246b c5246b;
        if (c5249e == null || c5249e.m24889s() != 4) {
            this.f32631i.setVisibility(8);
            this.f32630h.setVisibility(8);
            return;
        }
        this.f32631i.setVisibility(0);
        this.f32630h.setVisibility(c5249e.m24892v() ? 0 : 8);
        if (!c5249e.m24892v() || (c5246b = (C5246b) c5249e.m24848a("parking_lot_info")) == null || c5246b.m24831a() <= 0) {
            this.f32630h.setVisibility(8);
        } else {
            this.f32630h.setVisibility(0);
            this.f32630h.setText("空车位: " + c5246b.m24831a());
        }
        C6885j.m35716a(new ArrayList(c5249e.m24887q()), this.f32641s, C6885j.f32889a);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (C6828x.m34987a().m35163G0()) {
            layoutParams.setMargins(0, 0, 0, 0);
        } else {
            layoutParams.setMargins(C6828x.m34987a().m35362x(), 0, 0, 0);
        }
        layoutParams.addRule(12);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f32627e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        super.mo35436k();
        m35427r();
        if (this.f32627e != null) {
            this.f32627e.startAnimation(C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 600L));
        }
    }

    /* JADX INFO: renamed from: p */
    public void m35437p() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMServiceAreaZoneParkView", "hideOnAnimation: ");
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 500L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new c());
        View view = this.f32627e;
        if (view != null) {
            view.startAnimation(animationM39143a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.a0$d */
    public class d extends RecyclerView.AbstractC1133o {

        /* JADX INFO: renamed from: a */
        private final int f32648a;

        /* JADX INFO: renamed from: b */
        private final int f32649b;

        public d(C6855a0 c6855a0, int i10, int i11) {
            this.f32648a = i10;
            this.f32649b = i11;
        }

        /* JADX INFO: renamed from: a */
        private int m35438a(RecyclerView recyclerView) {
            RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                return ((GridLayoutManager) layoutManager).m5837o();
            }
            return -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
            boolean zM35439a = m35439a(recyclerView.getChildAdapterPosition(view), m35438a(recyclerView), recyclerView.getAdapter().getItemCount());
            int i10 = this.f32648a;
            if (zM35439a) {
                rect.set(i10, 0, i10, 0);
            } else {
                rect.set(i10, 0, i10, this.f32649b);
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m35439a(int i10, int i11, int i12) {
            return i10 >= i12 - (i12 % i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35430a(C5249e c5249e, List<C5250f> list) {
        if (c5249e != null) {
            this.f32628f.setText(c5249e.m24880j());
        }
        m35429a(c5249e);
        this.f32642t.clear();
        if (list != null) {
            this.f32642t.addAll(list);
        }
        C6731c c6731c = this.f32644v;
        if (c6731c != null) {
            c6731c.m33880a(this.f32642t);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
        C7080b.m37791a(this.f32628f, C4662R.color.nsdk_service_area_zone_type_item_text);
        C7080b.m37791a(this.f32629g, C4662R.color.nsdk_service_area_zone_card_subtitle);
        if (!C5044f.m23195c().f24119c.f24255C) {
            LogUtil.m37974e("RGMMServiceAreaZoneParkView", "day night open");
        } else if (this.f32627e == null) {
            LogUtil.m37974e("RGMMServiceAreaZoneParkView", "rootview is null");
        }
    }
}
