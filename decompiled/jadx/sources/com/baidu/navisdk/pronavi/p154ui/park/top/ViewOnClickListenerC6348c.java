package com.baidu.navisdk.pronavi.p154ui.park.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4886b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressView;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.c */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6348c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private final C5978b f29272a;

    /* JADX INFO: renamed from: b */
    private final String f29273b;

    /* JADX INFO: renamed from: c */
    private ViewGroup f29274c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f29275d;

    /* JADX INFO: renamed from: e */
    private ViewGroup f29276e;

    /* JADX INFO: renamed from: f */
    private TextView f29277f;

    /* JADX INFO: renamed from: g */
    private BNCommonProgressView f29278g;

    /* JADX INFO: renamed from: h */
    private ImageView f29279h;

    /* JADX INFO: renamed from: i */
    private TextView f29280i;

    /* JADX INFO: renamed from: j */
    private TextView f29281j;

    /* JADX INFO: renamed from: k */
    private boolean f29282k;

    /* JADX INFO: renamed from: l */
    private boolean f29283l;

    /* JADX INFO: renamed from: m */
    private C4886b f29284m;

    /* JADX INFO: renamed from: n */
    private View f29285n;

    /* JADX INFO: renamed from: o */
    private boolean f29286o;

    /* JADX INFO: renamed from: p */
    private boolean f29287p;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.c$b */
    public static final class b extends AbstractRunnableC7425b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C4886b c4886b;
            ViewGroup viewGroup = ViewOnClickListenerC6348c.this.f29276e;
            int measuredWidth = viewGroup != null ? viewGroup.getMeasuredWidth() : 0;
            if (measuredWidth <= 0) {
                measuredWidth = ViewOnClickListenerC6348c.this.f29272a.m26176A().mo26171b(ViewOnClickListenerC6348c.this.f29273b, 99);
            }
            TextView textView = ViewOnClickListenerC6348c.this.f29281j;
            int measuredWidth2 = textView != null ? textView.getMeasuredWidth() : 0;
            if (measuredWidth2 <= 0) {
                measuredWidth2 = ViewOnClickListenerC6348c.this.f29272a.m26176A().mo26171b(ViewOnClickListenerC6348c.this.f29273b, 31);
            }
            TextView textView2 = ViewOnClickListenerC6348c.this.f29277f;
            int measuredWidth3 = textView2 != null ? textView2.getMeasuredWidth() : 0;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("viewWidth = ");
                sb2.append(measuredWidth);
                sb2.append(", labelWidth = ");
                sb2.append(measuredWidth2);
                sb2.append(", parkingTextWith = ");
                sb2.append(measuredWidth3);
                sb2.append(", isRecPark = ");
                sb2.append(ViewOnClickListenerC6348c.this.f29282k);
                sb2.append(", isTesla = ");
                C4886b c4886b2 = ViewOnClickListenerC6348c.this.f29284m;
                sb2.append(c4886b2 != null ? Boolean.valueOf(c4886b2.m22260h()) : null);
                enumC7268i.m38122e("BNWorkerCenter:", sb2.toString());
            }
            if (measuredWidth - measuredWidth3 <= measuredWidth2 || !ViewOnClickListenerC6348c.this.f29282k || ((c4886b = ViewOnClickListenerC6348c.this.f29284m) != null && c4886b.m22260h())) {
                TextView textView3 = ViewOnClickListenerC6348c.this.f29281j;
                if (textView3 == null) {
                    return;
                }
                textView3.setVisibility(8);
                return;
            }
            TextView textView4 = ViewOnClickListenerC6348c.this.f29281j;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            ViewOnClickListenerC6348c.this.f29272a.m26176A().mo26164a((View) ViewOnClickListenerC6348c.this.f29281j, C4662R.drawable.nsdk_rg_parking_tip_label_bg);
            ViewOnClickListenerC6348c.this.f29272a.m26176A().mo26167a(ViewOnClickListenerC6348c.this.f29281j, C4662R.color.bnav_park_tip_label_bg);
        }
    }

    static {
        new a(null);
    }

    public ViewOnClickListenerC6348c(C5978b c5978b) {
        c5978b.getClass();
        this.f29272a = c5978b;
        this.f29273b = "parking";
        this.f29286o = true;
    }

    /* JADX INFO: renamed from: b */
    private final int m30893b() {
        boolean z10 = this.f29286o;
        boolean z11 = this.f29283l;
        if (z10) {
            boolean z12 = this.f29287p;
            if (z11) {
                return z12 ? C4662R.drawable.bnav_rg_parking_tip_top_tesla_ori : C4662R.drawable.bnav_rg_parking_tip_top_ori;
            }
            return z12 ? C4662R.drawable.bnav_rg_parking_tip_top_black : C4662R.drawable.bnav_rg_parking_tip_top_blue;
        }
        boolean z13 = this.f29287p;
        if (z11) {
            return z13 ? C4662R.drawable.bnav_rg_parking_tip_top_tesla_ori_land : C4662R.drawable.bnav_rg_parking_tip_top_ori_land;
        }
        return z13 ? C4662R.drawable.bnav_rg_parking_tip_top_tesla_blue_land : C4662R.drawable.bnav_rg_parking_tip_top_blue_land;
    }

    /* JADX INFO: renamed from: c */
    private final void m30896c() {
        C4886b c4886b;
        C4886b c4886b2 = this.f29284m;
        if (c4886b2 != null && c4886b2.m22257f() == 1 && ((c4886b = this.f29284m) == null || !c4886b.m22260h())) {
            C7424a.m39134a((AbstractRunnableC7425b) new b("BNWorkerCenter:updateParkingLabel"), 500L);
            return;
        }
        TextView textView = this.f29281j;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX INFO: renamed from: d */
    private final void m30898d() {
        int iM37796b;
        int iM37796b2;
        BNCommonProgressView bNCommonProgressView = this.f29278g;
        if (bNCommonProgressView != null) {
            if (this.f29283l) {
                iM37796b = C7080b.m37796b(C4662R.color.bnav_park_tip_total_bg_progress_color);
            } else {
                iM37796b = this.f29287p ? C7080b.m37796b(C4662R.color.bnav_park_tip_left_bg_tesla_color) : C7080b.m37796b(C4662R.color.bnav_park_tip_left_bg_color);
            }
            bNCommonProgressView.setBackGroundPaintColor(iM37796b);
            if (this.f29283l) {
                iM37796b2 = Color.parseColor("#00000000");
            } else {
                iM37796b2 = this.f29287p ? C7080b.m37796b(C4662R.color.bnav_park_tip_left_bg_progress_tesla_color) : C7080b.m37796b(C4662R.color.bnav_park_tip_left_bg_progress_color);
            }
            bNCommonProgressView.setContentPaintColor(iM37796b2);
            bNCommonProgressView.invalidate();
        }
    }

    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: a */
    public final void m30903a(C4886b c4886b) {
        TextView textView;
        this.f29284m = c4886b;
        if (c4886b != null) {
            this.f29283l = c4886b.m22253d() == 3;
            boolean zM22260h = c4886b.m22260h();
            this.f29287p = zM22260h;
            if (this.f29283l) {
                TextView textView2 = this.f29277f;
                if (textView2 != null) {
                    textView2.setText(zM22260h ? "已满" : "已停满");
                }
                TextView textView3 = this.f29277f;
                if (textView3 != null) {
                    textView3.setTextColor(Color.parseColor("#FF4D4D"));
                }
                BNCommonProgressView bNCommonProgressView = this.f29278g;
                if (bNCommonProgressView != null) {
                    bNCommonProgressView.setCurProgress(1.0f);
                }
            } else {
                this.f29272a.m26176A().mo26167a(this.f29277f, C4662R.color.bnav_park_tip_total_common_text_color);
                String str = "空" + c4886b.m22250c();
                SpannableString spannableString = new SpannableString(str + '/' + c4886b.m22255e());
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(this.f29287p ? "#0ABF92" : "#3377FF")), 0, str.length(), 0);
                boolean zEquals = TextUtils.equals(c4886b.m22246b(), "当前终点");
                TextView textView4 = this.f29280i;
                if (zEquals) {
                    if (textView4 != null) {
                        textView4.setText("终点停车场");
                    }
                    TextView textView5 = this.f29277f;
                    if (textView5 != null) {
                        textView5.setText(spannableString);
                    }
                    this.f29282k = false;
                } else {
                    if (textView4 != null) {
                        textView4.setText("推荐停车场");
                    }
                    TextView textView6 = this.f29277f;
                    if (textView6 != null) {
                        textView6.setText(spannableString);
                    }
                    this.f29282k = true;
                }
                BNCommonProgressView bNCommonProgressView2 = this.f29278g;
                if (bNCommonProgressView2 != null) {
                    bNCommonProgressView2.setCurProgress(c4886b.m22250c() / c4886b.m22255e());
                }
            }
            if (this.f29287p && (textView = this.f29280i) != null) {
                textView.setText("特斯拉超充站");
            }
        }
        ImageView imageView = this.f29279h;
        if (imageView != null) {
            imageView.setVisibility(this.f29283l ? 8 : 0);
        }
        if (this.f29279h != null) {
            if (this.f29286o) {
                this.f29272a.m26176A().mo26166a(this.f29279h, C4662R.drawable.nsdk_dest_remain_stall_arrow_white);
            } else if (this.f29283l) {
                this.f29272a.m26176A().mo26166a(this.f29279h, C4662R.drawable.nsdk_dest_remain_stall_arrow_red);
            } else {
                boolean z10 = this.f29287p;
                C5978b c5978b = this.f29272a;
                if (z10) {
                    c5978b.m26176A().mo26166a(this.f29279h, C4662R.drawable.nsdk_dest_remain_stall_arrow_green);
                } else {
                    c5978b.m26176A().mo26166a(this.f29279h, C4662R.drawable.nsdk_dest_remain_stall_arrow_blue);
                }
            }
        }
        m30904a(C7080b.m37800b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C4886b c4886b;
        C5476q c5476q;
        C1014a0<Boolean> c1014a0M26580f;
        view.getClass();
        if (view.getId() != C4662R.id.bnav_rg_parking_inner_panel || (c4886b = this.f29284m) == null) {
            return;
        }
        int iM22257f = c4886b.m22257f();
        if (iM22257f != 1) {
            if (iM22257f != 2 || (c5476q = (C5476q) C6784b.m34169g0().m34245v().m25968b(C5476q.class)) == null || (c1014a0M26580f = c5476q.m26580f()) == null) {
                return;
            }
            c1014a0M26580f.postValue(Boolean.TRUE);
            return;
        }
        if (this.f29283l) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("uid", c4886b.m22259g());
        bundle.putInt("key_type_show_views", 9);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m30902a(Context context, ViewGroup viewGroup, int i10, boolean z10) {
        context.getClass();
        viewGroup.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingTipView", "onCreateView: " + context + ", " + i10 + ", " + z10);
        }
        this.f29286o = z10;
        View viewMo26159a = this.f29272a.m26176A().mo26159a(context, C4662R.layout.nsdk_layout_rg_mapmode_parking_tip, viewGroup, false, this.f29273b);
        viewMo26159a.getClass();
        m30892a(viewMo26159a, i10);
        this.f29285n = viewMo26159a;
        if (viewMo26159a != null) {
            viewMo26159a.setOnClickListener(this);
        }
        ViewGroup viewGroup2 = this.f29274c;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
        }
        return viewMo26159a;
    }

    /* JADX INFO: renamed from: a */
    private final void m30892a(View view, int i10) {
        this.f29274c = (ViewGroup) view.findViewById(C4662R.id.bnav_rg_parking_inner_panel);
        this.f29275d = (ViewGroup) view.findViewById(C4662R.id.bnav_rg_parking_inner_top_ll);
        this.f29276e = (ViewGroup) view.findViewById(C4662R.id.bnav_rg_parking_inner_bottom_ll);
        this.f29277f = (TextView) view.findViewById(C4662R.id.bnav_rg_parking_tip_text_left);
        this.f29278g = (BNCommonProgressView) view.findViewById(C4662R.id.bnav_rg_parking_tip_progress_view);
        this.f29280i = (TextView) view.findViewById(C4662R.id.bnav_rg_parking_tip_rec);
        this.f29279h = (ImageView) view.findViewById(C4662R.id.park_arrow);
        this.f29281j = (TextView) view.findViewById(C4662R.id.bnav_rg_parking_tip_label);
    }

    /* JADX INFO: renamed from: a */
    public final void m30904a(boolean z10) {
        this.f29272a.m26176A().mo26164a(this.f29275d, m30890a());
        this.f29272a.m26176A().mo26164a(this.f29274c, m30893b());
        if (this.f29283l) {
            TextView textView = this.f29277f;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#FF4D4D"));
            }
        } else {
            this.f29272a.m26176A().mo26167a(this.f29277f, C4662R.color.bnav_park_tip_total_common_text_color);
        }
        m30896c();
        m30898d();
    }

    /* JADX INFO: renamed from: a */
    private final int m30890a() {
        if (this.f29286o) {
            return 0;
        }
        if (this.f29283l) {
            return C4662R.drawable.bnav_bg_rg_parking_tip_land_left_red_item;
        }
        if (this.f29287p) {
            return C4662R.drawable.bnav_bg_rg_parking_tip_land_left_black_item;
        }
        return C4662R.drawable.bnav_bg_rg_parking_tip_land_left_blue_item;
    }
}
