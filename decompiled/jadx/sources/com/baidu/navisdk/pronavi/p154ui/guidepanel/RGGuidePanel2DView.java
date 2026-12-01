package com.baidu.navisdk.pronavi.p154ui.guidepanel;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressView;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5587c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public class RGGuidePanel2DView extends BNRelativeLayout implements InterfaceC6153b {

    /* JADX INFO: renamed from: a */
    private BNCommonProgressView f28663a;

    /* JADX INFO: renamed from: b */
    private final String f28664b;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f28665c;

    /* JADX INFO: renamed from: d */
    private View f28666d;

    /* JADX INFO: renamed from: e */
    private View f28667e;

    /* JADX INFO: renamed from: f */
    private TextView f28668f;

    /* JADX INFO: renamed from: g */
    private View f28669g;

    /* JADX INFO: renamed from: h */
    private ImageView f28670h;

    /* JADX INFO: renamed from: i */
    private TextView f28671i;

    /* JADX INFO: renamed from: j */
    private TextView f28672j;

    /* JADX INFO: renamed from: k */
    private TextView f28673k;

    /* JADX INFO: renamed from: l */
    private TextView f28674l;

    /* JADX INFO: renamed from: m */
    private TextView f28675m;

    /* JADX INFO: renamed from: n */
    private TextView f28676n;

    /* JADX INFO: renamed from: o */
    private boolean f28677o;

    /* JADX INFO: renamed from: p */
    private boolean f28678p;

    public RGGuidePanel2DView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b) {
        super(context, attributeSet, i10);
        this.f28664b = getClass().getSimpleName();
        mo30005a(context, c5978b);
        mo30007a(c5978b);
    }

    /* JADX INFO: renamed from: d */
    private final void m29998d(C5587c c5587c) {
        View view = this.f28667e;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f28669g;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ImageView imageView = this.f28670h;
        if (imageView != null) {
            imageView.setImageResource(c5587c.m27242n());
        }
        ImageView imageView2 = this.f28670h;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView = this.f28671i;
        if (textView != null) {
            textView.setText(c5587c.m27220c());
        }
        TextView textView2 = this.f28672j;
        if (textView2 != null) {
            textView2.setText(c5587c.m27224d());
        }
        TextView textView3 = this.f28674l;
        if (textView3 != null) {
            String strM27241m = c5587c.m27241m();
            if (strM27241m == null) {
                strM27241m = c5587c.m27227e();
            }
            textView3.setText(strM27241m);
        }
        TextView textView4 = this.f28674l;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        mo30016f();
        BNCommonProgressView bNCommonProgressView = this.f28663a;
        if (bNCommonProgressView == null) {
            return;
        }
        bNCommonProgressView.setVisibility(8);
    }

    /* JADX INFO: renamed from: e */
    private final void m29999e(C5587c c5587c) {
        if (this.f28678p) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(c5587c.m27229f());
        TextView textView = this.f28673k;
        if (zIsEmpty) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.f28673k;
            if (textView2 == null) {
                return;
            }
            textView2.setText(c5587c.m27229f());
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30000f(C5587c c5587c) {
        View view = this.f28667e;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f28669g;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ImageView imageView = this.f28670h;
        if (imageView != null) {
            imageView.setImageResource(c5587c.m27242n());
        }
        ImageView imageView2 = this.f28670h;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView = this.f28671i;
        if (textView != null) {
            textView.setText(c5587c.m27220c());
        }
        TextView textView2 = this.f28672j;
        if (textView2 != null) {
            textView2.setText(c5587c.m27224d());
        }
        TextView textView3 = this.f28674l;
        if (textView3 != null) {
            String strM27241m = c5587c.m27241m();
            if (strM27241m == null) {
                strM27241m = c5587c.m27227e();
            }
            textView3.setText(strM27241m);
        }
        TextView textView4 = this.f28674l;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        mo30016f();
        BNCommonProgressView bNCommonProgressView = this.f28663a;
        if (bNCommonProgressView == null) {
            return;
        }
        bNCommonProgressView.setVisibility(0);
    }

    /* JADX INFO: renamed from: g */
    private final void m30001g() {
        TextView textView = this.f28673k;
        if (textView == null || textView.getVisibility() != 0) {
            TextView textView2 = this.f28675m;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.f28676n;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
            return;
        }
        TextView textView4 = this.f28675m;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.f28676n;
        if (textView5 == null) {
            return;
        }
        textView5.setVisibility(0);
    }

    /* JADX INFO: renamed from: a */
    public void mo30007a(C5978b c5978b) {
        this.f28665c = (RelativeLayout) findViewById(C4662R.id.bn_rg_main_guide_bottom_container);
        this.f28666d = findViewById(C4662R.id.bnav_rg_default_guide_panel_corner_container);
        this.f28667e = findViewById(C4662R.id.guide_2d_border_container);
        this.f28668f = (TextView) findViewById(C4662R.id.guide_2d_border_tv);
        this.f28669g = findViewById(C4662R.id.guide_2d_default_container);
        this.f28670h = (ImageView) findViewById(C4662R.id.turn_icon);
        this.f28671i = (TextView) findViewById(C4662R.id.guide_2d_default_mile);
        this.f28672j = (TextView) findViewById(C4662R.id.guide_2d_default_unit);
        this.f28673k = (TextView) findViewById(C4662R.id.guide_2d_default_label);
        this.f28674l = (TextView) findViewById(C4662R.id.bn_rg_main_guide_road_tv);
        this.f28663a = (BNCommonProgressView) findViewById(C4662R.id.bn_rg_main_guide_progress_view);
        this.f28675m = (TextView) findViewById(C4662R.id.guide_2d_default_top_link);
        this.f28676n = (TextView) findViewById(C4662R.id.guide_2d_default_bottom_link);
    }

    /* JADX INFO: renamed from: b */
    public void mo30011b(C5587c c5587c) {
        c5587c.getClass();
        this.f28678p = true;
        View view = this.f28667e;
        if (view != null) {
            view.setVisibility(0);
        }
        TextView textView = this.f28668f;
        if (textView != null) {
            String strM27241m = c5587c.m27241m();
            if (strM27241m == null) {
                strM27241m = c5587c.m27240l();
            }
            textView.setText(strM27241m);
        }
        ImageView imageView = this.f28670h;
        if (imageView != null) {
            imageView.setImageResource(c5587c.m27242n());
        }
        int iM27242n = c5587c.m27242n();
        ImageView imageView2 = this.f28670h;
        if (iM27242n != 0) {
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        View view2 = this.f28669g;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        TextView textView2 = this.f28674l;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.f28676n;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        mo30012c();
        BNCommonProgressView bNCommonProgressView = this.f28663a;
        if (bNCommonProgressView == null) {
            return;
        }
        bNCommonProgressView.setVisibility(8);
    }

    /* JADX INFO: renamed from: c */
    public void mo30013c(C5587c c5587c) {
        c5587c.getClass();
        if (this.f28678p) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(c5587c.m27235i());
        TextView textView = this.f28675m;
        if (zIsEmpty) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f28676n;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        if (textView != null) {
            textView.setText(c5587c.m27235i());
        }
        TextView textView3 = this.f28676n;
        if (textView3 != null) {
            textView3.setText(c5587c.m27235i());
        }
        m30001g();
    }

    public final TextView getBorderText() {
        return this.f28668f;
    }

    public final TextView getBottomRoadName() {
        return this.f28674l;
    }

    public final TextView getDefaultLabel() {
        return this.f28673k;
    }

    public final TextView getDefaultMile() {
        return this.f28671i;
    }

    public final ImageView getDefaultTurnIcon() {
        return this.f28670h;
    }

    public final TextView getDefaultUnit() {
        return this.f28672j;
    }

    public final RelativeLayout getGuideBottomContainer() {
        return this.f28665c;
    }

    public final View getMainGuideView() {
        return this.f28666d;
    }

    public final String getTAG() {
        return this.f28664b;
    }

    public int layoutId() {
        return C4662R.layout.nsdk_layout_rg_mapmode_guide_panel_carlife;
    }

    public final void setBorderText(TextView textView) {
        this.f28668f = textView;
    }

    public final void setBottomRoadName(TextView textView) {
        this.f28674l = textView;
    }

    public final void setCarPointShow(boolean z10) {
        this.f28677o = z10;
    }

    public final void setDefaultLabel(TextView textView) {
        this.f28673k = textView;
    }

    public final void setDefaultMile(TextView textView) {
        this.f28671i = textView;
    }

    public final void setDefaultTurnIcon(ImageView imageView) {
        this.f28670h = imageView;
    }

    public final void setDefaultUnit(TextView textView) {
        this.f28672j = textView;
    }

    public final void setGuideBottomContainer(RelativeLayout relativeLayout) {
        this.f28665c = relativeLayout;
    }

    public final void setMainGuideView(View view) {
        this.f28666d = view;
    }

    public final void setShowBorder(boolean z10) {
        this.f28678p = z10;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    public void setSupportAnimator(boolean z10) {
        InterfaceC6153b.a.m30034a(this, z10);
    }

    public RGGuidePanel2DView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 8, null);
    }

    public /* synthetic */ RGGuidePanel2DView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b, int i11, C15509j c15509j) {
        this(context, attributeSet, i10, (i11 & 8) != 0 ? null : c5978b);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m30015e() {
        return this.f28678p;
    }

    /* JADX INFO: renamed from: c */
    public void mo30012c() {
        RelativeLayout relativeLayout = this.f28665c;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    /* JADX INFO: renamed from: d */
    public boolean m30014d() {
        return this.f28677o;
    }

    /* JADX INFO: renamed from: f */
    public void mo30016f() {
        boolean zM30014d = m30014d();
        RelativeLayout relativeLayout = this.f28665c;
        if (zM30014d) {
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(0);
        } else {
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30002a() {
        InterfaceC6153b.a.m30029a(this);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30009a(Integer num) {
        InterfaceC6153b.a.m30033a(this, num);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30004a(int i10, boolean z10) {
        InterfaceC6153b.a.m30030a(this, i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public void mo30005a(Context context, C5978b c5978b) {
        C7080b.m37783a(context, layoutId(), this, true);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30008a(InterfaceC6175a interfaceC6175a) {
        InterfaceC6153b.a.m30032a(this, interfaceC6175a);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30006a(C5587c c5587c) {
        c5587c.getClass();
        InterfaceC6153b.a.m30031a(this, c5587c);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28664b, "updateData: " + c5587c);
        }
        this.f28678p = false;
        int iM27256u = c5587c.m27256u();
        if (iM27256u == 0) {
            m29998d(c5587c);
        } else if (iM27256u == 1) {
            m30000f(c5587c);
        } else if (iM27256u == 2) {
            mo30011b(c5587c);
        }
        m29999e(c5587c);
        mo30013c(c5587c);
        mo30003a(c5587c.m27255t());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30010a(boolean z10) {
        InterfaceC6153b.a.m30035b(this, z10);
        this.f28677o = z10;
        RelativeLayout relativeLayout = this.f28665c;
        if (z10) {
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(0);
        } else {
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30003a(float f10) {
        BNCommonProgressView bNCommonProgressView = this.f28663a;
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            if (bNCommonProgressView == null) {
                return;
            }
            bNCommonProgressView.setVisibility(8);
            return;
        }
        if (bNCommonProgressView != null) {
            bNCommonProgressView.setVisibility(0);
        }
        BNCommonProgressView bNCommonProgressView2 = this.f28663a;
        if (bNCommonProgressView2 != null) {
            bNCommonProgressView2.setCurProgress(f10);
            bNCommonProgressView2.setBackGroundPaintColor(new int[]{Color.parseColor("#33FFFFFF"), Color.parseColor("#00FFFFFF")});
            bNCommonProgressView2.setContentPaintColor(new int[]{Color.parseColor("#0000D483"), Color.parseColor("#FF00D483"), Color.parseColor("#FF00D483")});
            bNCommonProgressView2.invalidate();
        }
    }
}
