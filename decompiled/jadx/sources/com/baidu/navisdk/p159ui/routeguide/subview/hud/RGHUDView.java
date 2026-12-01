package com.baidu.navisdk.p159ui.routeguide.subview.hud;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.p159ui.routeguide.subview.widget.CircleProgressImageView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RGHUDView extends LinearLayout {

    /* JADX INFO: renamed from: A */
    private RelativeLayout f34200A;

    /* JADX INFO: renamed from: B */
    private View f34201B;

    /* JADX INFO: renamed from: C */
    private View f34202C;

    /* JADX INFO: renamed from: D */
    private int f34203D;

    /* JADX INFO: renamed from: a */
    private boolean f34204a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f34205b;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f34206c;

    /* JADX INFO: renamed from: d */
    private ImageView f34207d;

    /* JADX INFO: renamed from: e */
    private TextView f34208e;

    /* JADX INFO: renamed from: f */
    private TextView f34209f;

    /* JADX INFO: renamed from: g */
    private TextView f34210g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f34211h;

    /* JADX INFO: renamed from: i */
    private TextView f34212i;

    /* JADX INFO: renamed from: j */
    private TextView f34213j;

    /* JADX INFO: renamed from: k */
    private RelativeLayout f34214k;

    /* JADX INFO: renamed from: l */
    private ImageView f34215l;

    /* JADX INFO: renamed from: m */
    private TextView f34216m;

    /* JADX INFO: renamed from: n */
    private TextView f34217n;

    /* JADX INFO: renamed from: o */
    private TextView f34218o;

    /* JADX INFO: renamed from: p */
    private TextView f34219p;

    /* JADX INFO: renamed from: q */
    private TextView f34220q;

    /* JADX INFO: renamed from: r */
    private CircleProgressImageView f34221r;

    /* JADX INFO: renamed from: s */
    private CircleProgressImageView f34222s;

    /* JADX INFO: renamed from: t */
    private TextView f34223t;

    /* JADX INFO: renamed from: u */
    private TextView f34224u;

    /* JADX INFO: renamed from: v */
    private TextView f34225v;

    /* JADX INFO: renamed from: w */
    private TextView f34226w;

    /* JADX INFO: renamed from: x */
    private RelativeLayout f34227x;

    /* JADX INFO: renamed from: y */
    private RelativeLayout f34228y;

    /* JADX INFO: renamed from: z */
    private RelativeLayout f34229z;

    public RGHUDView(Context context) {
        super(context);
        this.f34203D = -1;
        m37438d();
    }

    /* JADX INFO: renamed from: d */
    private void m37438d() {
        ViewGroup viewGroup = this.f34205b;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        if (1 == C6828x.m34987a().m35144A()) {
            this.f34205b = (ViewGroup) JarUtils.inflate(getContext(), C4662R.layout.nsdk_layout_rg_hud_view, null);
        } else {
            this.f34205b = (ViewGroup) JarUtils.inflate(getContext(), C4662R.layout.nsdk_layout_rg_hud_view_land, null);
        }
        ViewGroup viewGroup2 = this.f34205b;
        if (viewGroup2 == null) {
            return;
        }
        addView(viewGroup2, new LinearLayout.LayoutParams(-1, -1));
        m37439a();
    }

    private int getCurrentOrientation() {
        return C6828x.m34987a().m35144A();
    }

    /* JADX INFO: renamed from: a */
    public void m37439a() {
        this.f34227x = (RelativeLayout) this.f34205b.findViewById(C4662R.id.nav_hud_ui);
        this.f34206c = (RelativeLayout) this.f34205b.findViewById(C4662R.id.rl_bnav_simle_not_along);
        this.f34207d = (ImageView) this.f34205b.findViewById(C4662R.id.bnav_rg_sg_turn_icon);
        this.f34208e = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_sg_after_meters_info);
        this.f34210g = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_sg_after_label_info);
        this.f34209f = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_sg_go_where_info);
        this.f34211h = (RelativeLayout) this.f34205b.findViewById(C4662R.id.bnav_rg_sg_along_road);
        this.f34212i = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_sg_cur_road_remain_dist_tv);
        this.f34213j = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_sg_cur_road_name_tv);
        this.f34214k = (RelativeLayout) this.f34205b.findViewById(C4662R.id.ll_bnav_hw);
        this.f34215l = (ImageView) this.f34205b.findViewById(C4662R.id.bnav_rg_hw_turn_icon);
        this.f34216m = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_hw_after_meters_info);
        this.f34217n = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_hw_ic_code);
        this.f34218o = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_hw_go_to_word);
        this.f34219p = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_hw_enter_word);
        this.f34220q = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_hw_go_where_multi_tv);
        this.f34226w = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_hw_after_meters_lable);
        this.f34221r = (CircleProgressImageView) this.f34205b.findViewById(C4662R.id.bnav_rg_cur_car_speed_progress);
        this.f34222s = (CircleProgressImageView) this.f34205b.findViewById(C4662R.id.bnav_rg_left_distance_progress);
        this.f34223t = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_current_speed);
        this.f34224u = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_left_distance);
        this.f34225v = (TextView) this.f34205b.findViewById(C4662R.id.bnav_rg_about_reach_time);
        if (getCurrentOrientation() == 2) {
            this.f34228y = (RelativeLayout) this.f34205b.findViewById(C4662R.id.rl_bnav_rg_hud_speed);
            this.f34229z = (RelativeLayout) this.f34205b.findViewById(C4662R.id.rl_nsdk_rg_hud_left_distance);
        }
        this.f34200A = (RelativeLayout) this.f34205b.findViewById(C4662R.id.rl_bnav_rg_hud_yaw);
        this.f34201B = this.f34205b.findViewById(C4662R.id.nav_hud_gps_status);
        this.f34202C = this.f34205b.findViewById(C4662R.id.nav_hud_ui);
    }

    /* JADX INFO: renamed from: b */
    public void m37443b(boolean z10) {
        this.f34215l.setVisibility(0);
        this.f34216m.setVisibility(0);
        this.f34220q.setVisibility(0);
        TextView textView = this.f34218o;
        if (z10) {
            textView.setVisibility(8);
            this.f34217n.setVisibility(0);
            this.f34219p.setVisibility(0);
        } else {
            textView.setVisibility(0);
            this.f34217n.setVisibility(8);
            this.f34219p.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37444c() {
        if (this.f34225v != null) {
            this.f34225v.setText(String.format(C7080b.m37807g(C4662R.string.nsdk_string_hud_arrive_time), C6929b0.m36405D().m36419b()));
        }
        if (this.f34224u != null) {
            int iM36439i = C6929b0.m36405D().m36439i();
            int i10 = iM36439i / 1000;
            TextView textView = this.f34224u;
            if (i10 >= 1000) {
                textView.setTextSize(1, 34.0f);
            } else {
                textView.setTextSize(1, 42.0f);
            }
            int iM36593a = C6941l.m36593a(iM36439i, C6941l.f33675e);
            CircleProgressImageView circleProgressImageView = this.f34222s;
            if (iM36439i < 50) {
                circleProgressImageView.setMainProgress(0);
            } else {
                circleProgressImageView.setMainProgress(iM36593a);
            }
            this.f34222s.setSubProgress(100);
            this.f34224u.setText(C6941l.m36594a(iM36439i));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f34204a) {
            canvas.translate(LlmConfig.TEMPERATURE_MIN, getMeasuredHeight());
            canvas.scale(1.0f, -1.0f);
        }
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public void m37447e(boolean z10) {
        LogUtil.m37974e(RGFSMTable.FsmState.HUD, "updateHudYaw-> isYaw= " + z10);
        if (z10) {
            m37446d(z10);
            this.f34200A.setVisibility(0);
        } else {
            m37446d(z10);
            this.f34200A.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m37448f(boolean z10) {
        this.f34206c.setVisibility(z10 ? 0 : 8);
    }

    public void setDirectCurrentRoad(String str) {
        if (str.equals(this.f34213j.getText().toString())) {
            return;
        }
        this.f34213j.setText(str);
    }

    public void setDirectDistance(String str) {
        if (str.equals(this.f34212i.getText().toString())) {
            return;
        }
        this.f34212i.setText(str);
    }

    public void setDirection(String str) {
    }

    public void setHighWayExitCode(String str) {
        if (str.equals(this.f34217n.getText().toString())) {
            return;
        }
        this.f34217n.setText(str);
    }

    public void setHighWayExitRoad(String str) {
        if (str.equals(this.f34220q.getText().toString())) {
            return;
        }
        this.f34220q.setText(str);
    }

    public void setHighWayRemainDistance(String str) {
        if (str.equals(this.f34216m)) {
            return;
        }
        boolean zEquals = "0米".equals(str);
        TextView textView = this.f34216m;
        if (zEquals) {
            textView.setText("现在");
            this.f34226w.setText("");
        } else {
            textView.setText(str);
            this.f34226w.setText("后");
        }
    }

    public void setHighWayTurnIcon(int i10) {
        if (i10 != this.f34203D) {
            this.f34203D = i10;
            this.f34215l.setImageDrawable(C6942m.m36610w().m36612a(i10, true));
        }
    }

    public void setMirror(boolean z10) {
        this.f34204a = z10;
    }

    public void setNormalCurrentRoad(String str) {
        if (str.equals(this.f34209f.getText().toString())) {
            return;
        }
        this.f34209f.setText(str);
    }

    public void setNormalGoMeters(String str) {
        boolean zEquals = "0米".equals(str);
        TextView textView = this.f34208e;
        if (zEquals) {
            textView.setText("现在");
            this.f34210g.setText("");
        } else {
            textView.setText(str);
            this.f34210g.setText("后");
        }
    }

    public void setNormalTurnIcon(int i10) {
        boolean zM37503a = C7035b.m37503a();
        ImageView imageView = this.f34207d;
        if (zM37503a) {
            imageView.setImageDrawable(JarUtils.getResources().getDrawable(i10));
        } else {
            imageView.setImageDrawable(C7035b.m37501a(i10));
        }
    }

    public RGHUDView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34203D = -1;
        m37438d();
    }

    /* JADX INFO: renamed from: b */
    public void m37442b() {
        ViewGroup viewGroup = this.f34205b;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        if (getCurrentOrientation() == 1) {
            JarUtils.inflate(getContext(), C4662R.layout.nsdk_layout_rg_hud_view, this.f34205b);
            m37439a();
        } else {
            JarUtils.inflate(getContext(), C4662R.layout.nsdk_layout_rg_hud_view_land, this.f34205b);
            m37439a();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m37446d(boolean z10) {
        int i10 = !z10 ? 0 : 8;
        if (getCurrentOrientation() == 2) {
            this.f34228y.setVisibility(i10);
            this.f34229z.setVisibility(i10);
        }
        this.f34227x.setVisibility(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m37445c(boolean z10) {
        this.f34214k.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    public void m37441a(boolean z10) {
        this.f34211h.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    public void m37440a(C5618y.b bVar) {
        if (this.f34223t == null || bVar == null) {
            return;
        }
        this.f34221r.setMainProgress(C6941l.m36593a(bVar.m27392c(), 240));
        this.f34221r.setSubProgress(240);
        this.f34223t.setText(bVar.m27394d());
    }
}
