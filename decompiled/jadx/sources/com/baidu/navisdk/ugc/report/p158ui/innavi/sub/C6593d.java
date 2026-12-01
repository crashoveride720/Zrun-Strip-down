package com.baidu.navisdk.ugc.report.p158ui.innavi.sub;

import android.content.Context;
import android.graphics.Color;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a;
import com.baidu.navisdk.ugc.report.p158ui.widget.UgcCustomLinearScrollView;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6593d extends AbstractC6591b {

    /* JADX INFO: renamed from: A */
    private long f31123A;

    /* JADX INFO: renamed from: B */
    private boolean f31124B;

    /* JADX INFO: renamed from: C */
    private View.OnClickListener f31125C;

    /* JADX INFO: renamed from: D */
    private View.OnTouchListener f31126D;

    /* JADX INFO: renamed from: o */
    private View f31127o;

    /* JADX INFO: renamed from: p */
    private View f31128p;

    /* JADX INFO: renamed from: q */
    private View f31129q;

    /* JADX INFO: renamed from: r */
    private AbstractC6590a f31130r;

    /* JADX INFO: renamed from: s */
    private Button f31131s;

    /* JADX INFO: renamed from: t */
    private Button f31132t;

    /* JADX INFO: renamed from: u */
    private UgcCustomLinearScrollView f31133u;

    /* JADX INFO: renamed from: v */
    private int f31134v;

    /* JADX INFO: renamed from: w */
    private TextView f31135w;

    /* JADX INFO: renamed from: x */
    private boolean f31136x;

    /* JADX INFO: renamed from: y */
    private int f31137y;

    /* JADX INFO: renamed from: z */
    private long f31138z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.d$a */
    public class a implements UgcCustomLinearScrollView.InterfaceC6596a {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.widget.UgcCustomLinearScrollView.InterfaceC6596a
        public void onEventCatch(MotionEvent motionEvent) {
            if (C6593d.this.f31130r != null) {
                C6593d.this.f31130r.mo33042a(motionEvent);
            }
            C6593d.this.m33086b(0, true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.d$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6593d.this.f31130r == null) {
                return;
            }
            int id2 = view.getId();
            if (id2 != C4662R.id.ugc_navi_sub_upload_btn) {
                if (id2 == C4662R.id.ugc_navi_sub_upload_cancle_btn) {
                    C6593d.this.f31130r.mo33041E();
                    C7411b.m39083r().m39087a("8.8.1.1529", C6615f.f31298a.m33266a(), C6593d.this.m33088j() + "_取消", C6553f.m32663s().m32681h() + "");
                    return;
                }
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModuleUgcReportNaviSubDetailV", "onClick 立即上报");
            }
            C6593d.this.f31130r.mo33043c(false);
            C7411b.m39083r().m39087a("8.8.1.1529", C6615f.f31298a.m33266a(), C6593d.this.m33088j() + "_立即补充", C6553f.m32663s().m32681h() + "");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.d$c */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (view.getId() != C4662R.id.ugc_navi_sub_upload_cancle_btn) {
                return false;
            }
            C6593d.this.m33083a("3385ff", view, motionEvent);
            return false;
        }
    }

    public C6593d(Context context, int i10, int i11, boolean z10) {
        super(context, i10, i11 == 4);
        this.f31127o = null;
        this.f31128p = null;
        this.f31129q = null;
        this.f31130r = null;
        this.f31131s = null;
        this.f31132t = null;
        this.f31133u = null;
        this.f31136x = false;
        this.f31138z = 0L;
        this.f31123A = 0L;
        this.f31124B = false;
        this.f31125C = new b();
        this.f31126D = new c();
        this.f31134v = i10;
        this.f31137y = i11;
        this.f31124B = z10;
        m33087e(i10);
        m33089k();
        this.f31138z = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33083a(String str, View view, MotionEvent motionEvent) {
        if (view == null) {
            return;
        }
        RectF rectFM33079a = m33079a(view);
        if (motionEvent.getAction() == 0) {
            this.f31136x = false;
            ((Button) view).setTextColor(Color.parseColor("#66" + str));
            return;
        }
        if (motionEvent.getAction() != 2) {
            ((Button) view).setTextColor(Color.parseColor("#" + str));
        } else if (m33084a(rectFM33079a, motionEvent) && !this.f31136x) {
            ((Button) view).setTextColor(Color.parseColor("#66" + str));
        } else {
            this.f31136x = true;
            ((Button) view).setTextColor(Color.parseColor("#" + str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m33086b(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModuleUgcReportNaviSubDetailV", "updateCountDownView: " + i10 + ", isStopTimer:" + z10);
        }
        int i11 = this.f31137y;
        if (i11 == 4 || i11 == 1) {
            Button button = this.f31131s;
            if (button != null) {
                if (z10) {
                    button.setText("立即上报");
                    return;
                }
                button.setText("立即上报 (" + i10 + "s)");
                return;
            }
            return;
        }
        Button button2 = this.f31132t;
        if (button2 != null) {
            if (z10) {
                button2.setText("取消");
                return;
            }
            button2.setText("取消 (" + i10 + "s)");
        }
    }

    /* JADX INFO: renamed from: e */
    private void m33087e(int i10) {
        View view;
        View view2 = this.f30985a;
        if (view2 == null) {
            return;
        }
        this.f31127o = view2.findViewById(C4662R.id.ugc_navi_sub_upload_spacing);
        this.f31128p = this.f30985a.findViewById(C4662R.id.ugc_navi_sub_upload_layout);
        this.f31129q = this.f30985a.findViewById(C4662R.id.ugc_navi_sub_fade_layer);
        this.f31135w = (TextView) this.f30985a.findViewById(C4662R.id.ugc_sub_title_position_info_tv);
        if (this.f31127o != null && (view = this.f31128p) != null && this.f31129q != null) {
            view.setVisibility(0);
            this.f31129q.setVisibility(0);
            this.f31127o.setVisibility(8);
        }
        this.f31131s = (Button) this.f30985a.findViewById(C4662R.id.ugc_navi_sub_upload_btn);
        this.f31132t = (Button) this.f30985a.findViewById(C4662R.id.ugc_navi_sub_upload_cancle_btn);
        this.f31133u = (UgcCustomLinearScrollView) this.f30985a.findViewById(C4662R.id.ugc_sub_main_content_layout);
        int i11 = this.f31137y;
        if (i11 == 3 || i11 == 2) {
            this.f31131s.setText("立即补充");
        } else {
            this.f31131s.setText("立即上报");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public String m33088j() {
        return this.f31124B ? "设置页上报" : "上报按钮";
    }

    /* JADX INFO: renamed from: k */
    private void m33089k() {
        Button button = this.f31131s;
        if (button != null) {
            button.setOnClickListener(this.f31125C);
        }
        Button button2 = this.f31132t;
        if (button2 != null) {
            button2.setOnClickListener(this.f31125C);
            this.f31132t.setOnTouchListener(this.f31126D);
        }
        UgcCustomLinearScrollView ugcCustomLinearScrollView = this.f31133u;
        if (ugcCustomLinearScrollView != null) {
            ugcCustomLinearScrollView.setOnEventCatchListener(new a());
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.sub.AbstractC6591b
    /* JADX INFO: renamed from: c */
    public int mo33044c() {
        return this.f31134v;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.sub.AbstractC6591b
    /* JADX INFO: renamed from: d */
    public void mo33045d(int i10) {
        if (i10 <= 0) {
            C7411b.m39083r().m39087a("8.8.1.1529", C6615f.f31298a.m33266a(), m33088j() + "_无操作", C6553f.m32663s().m32681h() + "");
        }
        m33086b(i10, false);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d, com.baidu.navisdk.ugc.report.InterfaceC6557b
    /* JADX INFO: renamed from: g */
    public void mo32712g() {
        super.mo32712g();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d, com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    public void onDestroy() {
        super.onDestroy();
        this.f31123A = System.currentTimeMillis();
        C7411b.m39083r().m39087a("8.8.8.6", C6615f.f31298a.m33266a(), m33088j() + JNISearchConst.LAYER_ID_DIVIDER + ((this.f31123A - this.f31138z) / 1000), C6553f.m32663s().m32681h() + "");
    }

    @Override // com.baidu.navisdk.ugc.report.InterfaceC6557b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo32711a(InterfaceC6572a interfaceC6572a) {
        super.mo32711a(interfaceC6572a);
        this.f31130r = (AbstractC6590a) interfaceC6572a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m33084a(RectF rectF, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        return rectF.contains(motionEvent.getRawX(), motionEvent.getRawY());
    }

    /* JADX INFO: renamed from: a */
    private RectF m33079a(View view) {
        int[] iArr = new int[2];
        if (view == null) {
            return new RectF();
        }
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        return new RectF(i10, iArr[1], i10 + view.getWidth(), iArr[1] + view.getHeight());
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d, com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    /* JADX INFO: renamed from: a */
    public void mo32870a(String str, String str2) {
        TextView textView = this.f31135w;
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                str = "地图上的点";
            }
            textView.setText(str);
        }
    }
}
