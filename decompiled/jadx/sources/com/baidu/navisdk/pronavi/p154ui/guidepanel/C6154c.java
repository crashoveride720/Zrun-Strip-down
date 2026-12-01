package com.baidu.navisdk.pronavi.p154ui.guidepanel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5587c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6154c extends RGGuidePanel2DView {

    /* JADX INFO: renamed from: q */
    private C5978b f28697q;

    /* JADX INFO: renamed from: r */
    private ImageView f28698r;

    /* JADX INFO: renamed from: s */
    private TextView f28699s;

    /* JADX INFO: renamed from: t */
    private View f28700t;

    /* JADX INFO: renamed from: u */
    private View f28701u;

    /* JADX INFO: renamed from: v */
    private View f28702v;

    /* JADX INFO: renamed from: w */
    private Animation f28703w;

    static {
        new a(null);
    }

    public /* synthetic */ C6154c(C5978b c5978b, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(c5978b, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    /* JADX INFO: renamed from: a */
    public void mo30007a(C5978b c5978b) {
        InterfaceC6638b interfaceC6638bM26176A;
        super.mo30007a(c5978b);
        this.f28700t = findViewById(C4662R.id.bn_rg_main_guide_view);
        this.f28701u = findViewById(C4662R.id.bn_rg_main_guide_progress_ll);
        this.f28702v = findViewById(C4662R.id.bnav_rg_ss_guide_panel_lottie_anim_view);
        this.f28698r = (ImageView) findViewById(C4662R.id.guide_2d_border_icon);
        this.f28699s = (TextView) findViewById(C4662R.id.guide_2d_default_link);
        if (c5978b == null || (interfaceC6638bM26176A = c5978b.m26176A()) == null) {
            return;
        }
        interfaceC6638bM26176A.mo26168a("guide", this.f28700t, C4662R.dimen.nsdk_rg_guide_panel_ss_corner_radius);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    /* JADX INFO: renamed from: b */
    public void mo30011b(C5587c c5587c) {
        Animation animation;
        ImageView imageView;
        Animation animation2;
        c5587c.getClass();
        super.mo30011b(c5587c);
        ImageView imageView2 = this.f28698r;
        if (imageView2 != null) {
            imageView2.setImageResource(c5587c.m27242n());
        }
        int iM27242n = c5587c.m27242n();
        ImageView imageView3 = this.f28698r;
        if (iM27242n == 0) {
            if (imageView3 != null) {
                imageView3.clearAnimation();
            }
            ImageView imageView4 = this.f28698r;
            if (imageView4 == null) {
                return;
            }
            imageView4.setVisibility(8);
            return;
        }
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        boolean zM27257v = c5587c.m27257v();
        ImageView imageView5 = this.f28698r;
        if (!zM27257v) {
            if (imageView5 != null) {
                imageView5.clearAnimation();
                return;
            }
            return;
        }
        if (imageView5 == null || (animation = imageView5.getAnimation()) == null || !animation.hasStarted() || (imageView = this.f28698r) == null || (animation2 = imageView.getAnimation()) == null || animation2.hasEnded()) {
            Animation animationM37798b = this.f28703w;
            if (animationM37798b == null) {
                animationM37798b = C7080b.m37798b(this.f28697q.mo20774a(), C4662R.anim.nsdk_anim_satellite_progress_wait);
            }
            this.f28703w = animationM37798b;
            if (animationM37798b != null) {
                animationM37798b.setInterpolator(new LinearInterpolator());
            }
            ImageView imageView6 = this.f28698r;
            if (imageView6 != null) {
                imageView6.clearAnimation();
            }
            ImageView imageView7 = this.f28698r;
            if (imageView7 != null) {
                imageView7.startAnimation(this.f28703w);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    /* JADX INFO: renamed from: c */
    public void mo30013c(C5587c c5587c) {
        c5587c.getClass();
        if (m30015e()) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(c5587c.m27235i());
        TextView textView = this.f28699s;
        if (zIsEmpty) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(c5587c.m27235i());
            }
            TextView textView2 = this.f28699s;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
        }
    }

    public final C5978b getMContext() {
        return this.f28697q;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_rg_mapmode_guide_panel_small_screen;
    }

    public final void setMContext(C5978b c5978b) {
        c5978b.getClass();
        this.f28697q = c5978b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6154c(C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(c5978b.mo20774a(), attributeSet, i10, c5978b);
        c5978b.getClass();
        this.f28697q = c5978b;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    /* JADX INFO: renamed from: a */
    public void mo30005a(Context context, C5978b c5978b) {
        if (c5978b == null) {
            super.mo30005a(context, c5978b);
        } else {
            c5978b.m26176A().mo26158a(context, layoutId(), this, "guide");
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView, com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30009a(Integer num) {
        this.f28697q.m26176A().mo26168a("guide", this.f28700t, C4662R.dimen.nsdk_rg_guide_panel_ss_corner_radius);
    }
}
