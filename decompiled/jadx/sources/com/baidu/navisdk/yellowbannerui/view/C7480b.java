package com.baidu.navisdk.yellowbannerui.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.yellowbannerui.config.EnumC7469b;
import com.baidu.navisdk.yellowbannerui.view.params.C7486a;
import com.baidu.navisdk.yellowtipdata.model.data.C7492a;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import com.baidu.navisdk.yellowtipdata.model.data.C7498g;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.view.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7480b extends AbstractC7479a {

    /* JADX INFO: renamed from: A */
    private View f35834A;

    /* JADX INFO: renamed from: B */
    private Drawable f35835B;

    /* JADX INFO: renamed from: C */
    private ImageView f35836C;

    /* JADX INFO: renamed from: D */
    private C7498g f35837D;

    /* JADX INFO: renamed from: E */
    private int f35838E;

    /* JADX INFO: renamed from: F */
    private boolean f35839F;

    /* JADX INFO: renamed from: G */
    private boolean f35840G;

    /* JADX INFO: renamed from: t */
    private View f35841t;

    /* JADX INFO: renamed from: u */
    private TextView f35842u;

    /* JADX INFO: renamed from: v */
    private TextView f35843v;

    /* JADX INFO: renamed from: w */
    private View f35844w;

    /* JADX INFO: renamed from: x */
    private TextView f35845x;

    /* JADX INFO: renamed from: y */
    private TextView f35846y;

    /* JADX INFO: renamed from: z */
    private Button f35847z;

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.view.b$b */
    public static final class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            if (((AbstractC6648a) C7480b.this).f31411d != null) {
                C7480b.this.m33428b(false);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            animation.getClass();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            animation.getClass();
        }
    }

    static {
        new a(null);
    }

    public C7480b(Context context, C7486a c7486a) {
        super(context, c7486a);
        this.f35840G = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m39474b(C7480b c7480b, View view) {
        c7480b.getClass();
        c7480b.f31421n.mo33394a(c7480b, 2, c7480b.f35829p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m39475c(C7480b c7480b, View view) {
        c7480b.getClass();
        c7480b.f31421n.mo33394a(c7480b, 2, c7480b.f35829p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m39476d(C7480b c7480b, View view) {
        c7480b.getClass();
        c7480b.f31421n.mo33394a(c7480b, 6, c7480b.f35829p);
    }

    /* JADX INFO: renamed from: h */
    private final void m39477h(int i10) {
        if (this.f35847z == null || this.f35835B == null) {
            return;
        }
        String strM39480q = m39480q();
        if (TextUtils.isEmpty(strM39480q) || this.f35830q.f35795a == EnumC7469b.UnClickable) {
            return;
        }
        View view = this.f35834A;
        if (view != null) {
            view.setVisibility(0);
        }
        Button button = this.f35847z;
        button.getClass();
        button.setVisibility(0);
        Button button2 = this.f35847z;
        button2.getClass();
        button2.setText(strM39480q);
        Button button3 = this.f35847z;
        button3.getClass();
        button3.setTextColor(Color.parseColor("#FFFFFF"));
        Drawable drawable = this.f35835B;
        drawable.getClass();
        drawable.setColorFilter(m39463d(i10), PorterDuff.Mode.SRC_IN);
        Button button4 = this.f35847z;
        button4.getClass();
        button4.setBackgroundDrawable(this.f35835B);
    }

    /* JADX INFO: renamed from: i */
    private final void m39478i(int i10) {
        if (this.f35841t == null) {
            return;
        }
        C7498g c7498g = this.f35837D;
        c7498g.getClass();
        String strM39756r = c7498g.m39756r();
        TextView textView = this.f35842u;
        textView.getClass();
        textView.getPaint().setFakeBoldText(true);
        TextView textView2 = this.f35842u;
        textView2.getClass();
        textView2.setTextColor(Color.parseColor("#FFFFFF"));
        if (strM39756r != null) {
            TextView textView3 = this.f35842u;
            textView3.getClass();
            textView3.setText(Html.fromHtml(strM39756r));
        }
        C7498g c7498g2 = this.f35837D;
        c7498g2.getClass();
        String strM39750o = c7498g2.m39750o();
        if (TextUtils.isEmpty(strM39750o)) {
            TextView textView4 = this.f35842u;
            textView4.getClass();
            textView4.setSingleLine(false);
            TextView textView5 = this.f35842u;
            textView5.getClass();
            textView5.setMaxLines(2);
            this.f35840G = true;
            return;
        }
        TextView textView6 = this.f35843v;
        textView6.getClass();
        textView6.setVisibility(0);
        TextView textView7 = this.f35843v;
        textView7.getClass();
        textView7.setText(Html.fromHtml(strM39750o));
        TextView textView8 = this.f35842u;
        textView8.getClass();
        textView8.setSingleLine(true);
        TextView textView9 = this.f35842u;
        textView9.getClass();
        textView9.setMaxLines(1);
        this.f35840G = false;
    }

    /* JADX INFO: renamed from: j */
    private final void m39479j(int i10) {
        String strM39752p;
        C7498g c7498g = this.f35837D;
        if (c7498g != null && (strM39752p = c7498g.m39752p()) != null) {
            if (strM39752p.length() > 3) {
                StringBuilder sb2 = new StringBuilder(strM39752p);
                sb2.insert(2, "\n");
                TextView textView = this.f35845x;
                textView.getClass();
                textView.setText(sb2.toString());
                TextView textView2 = this.f35845x;
                textView2.getClass();
                textView2.setCompoundDrawables(null, null, null, null);
                TextView textView3 = this.f35845x;
                textView3.getClass();
                textView3.setSingleLine(false);
                TextView textView4 = this.f35845x;
                textView4.getClass();
                textView4.setMaxLines(2);
            } else if (strM39752p.length() > 0) {
                TextView textView5 = this.f35845x;
                textView5.getClass();
                textView5.setText(strM39752p);
            }
        }
        TextView textView6 = this.f35845x;
        textView6.getClass();
        textView6.setBackgroundResource(m39464e(i10));
        m39487u();
    }

    /* JADX INFO: renamed from: q */
    private final String m39480q() {
        C7492a c7492aM39710c;
        C7498g c7498gM39663c = this.f35829p.m39663c();
        if (c7498gM39663c == null || (c7492aM39710c = c7498gM39663c.m39710c()) == null) {
            return null;
        }
        return c7492aM39710c.m39618b();
    }

    /* JADX INFO: renamed from: r */
    private final void m39481r() {
        this.f35837D = this.f35829p.m39663c();
        this.f35838E = ((C7486a) this.f31409b).m39496i();
        this.f35839F = ((C7486a) this.f31409b).m39500m();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NewStyleView initData ", String.valueOf(this.f35837D));
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m39483s() {
        Resources resources;
        C7495d c7495d = this.f35829p;
        if (c7495d == null || c7495d.m39663c() == null) {
            return;
        }
        this.f35844w = m33426b(C4662R.id.yellow_tips_head);
        this.f35845x = (TextView) m33426b(C4662R.id.yellow_tips_notice);
        this.f35846y = (TextView) m33426b(C4662R.id.yellow_tips_notice_label);
        this.f35841t = m33426b(C4662R.id.yellow_banner_content);
        this.f35842u = (TextView) m33426b(C4662R.id.yellow_tips_title);
        this.f35843v = (TextView) m33426b(C4662R.id.yellow_tips_sub_title);
        this.f35847z = (Button) m33426b(C4662R.id.yellow_tips_btn);
        this.f35834A = m33426b(C4662R.id.yellow_tips_close_divider);
        this.f35836C = (ImageView) m33426b(C4662R.id.yellow_tips_close_iv);
        Context context = this.f31408a;
        this.f35835B = (context == null || (resources = context.getResources()) == null) ? null : resources.getDrawable(C4662R.drawable.nsdk_route_result_yellow_bar_btn_bg);
        ImageView imageView = this.f35836C;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f35836C;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.yellowbannerui.view.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C7480b.m39473a(this.f35849a, view);
                }
            });
        }
        View view = this.f35844w;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.yellowbannerui.view.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C7480b.m39474b(this.f35850a, view2);
                }
            });
        }
        View view2 = this.f35841t;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.yellowbannerui.view.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    C7480b.m39475c(this.f35851a, view3);
                }
            });
        }
        Button button = this.f35847z;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.yellowbannerui.view.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    C7480b.m39476d(this.f35852a, view3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m39485t() {
        if (this.f31413f == null || this.f35841t == null || this.f35847z == null || this.f35836C == null) {
            return;
        }
        C7498g c7498g = this.f35837D;
        c7498g.getClass();
        m39466g(c7498g.m39703b());
        C7498g c7498g2 = this.f35837D;
        c7498g2.getClass();
        m39479j(c7498g2.m39703b());
        C7498g c7498g3 = this.f35837D;
        c7498g3.getClass();
        m39478i(c7498g3.m39703b());
        C7498g c7498g4 = this.f35837D;
        c7498g4.getClass();
        m39477h(c7498g4.m39703b());
        C7411b.m39083r().m39087a("2.h.1", this.f35829p.m39654a() + "", null, "0");
    }

    /* JADX INFO: renamed from: u */
    private final void m39487u() {
        if (!this.f35839F || this.f35838E <= 1) {
            TextView textView = this.f35846y;
            textView.getClass();
            textView.setVisibility(8);
        } else {
            TextView textView2 = this.f35846y;
            textView2.getClass();
            textView2.setText(String.valueOf(this.f35838E));
            TextView textView3 = this.f35846y;
            textView3.getClass();
            textView3.setVisibility(0);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.view.AbstractC7479a
    /* JADX INFO: renamed from: a */
    public void mo39462a(C7486a c7486a) {
        super.mo39462a(c7486a);
        this.f35838E = c7486a != null ? c7486a.m39496i() : 0;
        this.f35839F = c7486a != null ? c7486a.m39500m() : false;
        m39487u();
    }

    @Override // com.baidu.navisdk.yellowbannerui.view.AbstractC7479a
    /* JADX INFO: renamed from: m */
    public int mo39468m() {
        int i10 = !this.f35840G ? 65 : 60;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteCarYBannerButtonView", "getYBannerViewHeight --> heightDp = " + i10);
        }
        return i10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.view.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: a */
    public void mo24721a(Bundle bundle) {
        super.mo24721a(bundle);
        m33429c(C4662R.layout.nsdk_layout_route_banner_yellow_new_style_tips);
        m39481r();
        m39483s();
        m39485t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m39473a(C7480b c7480b, View view) {
        c7480b.getClass();
        c7480b.f31421n.mo33394a(c7480b, 1, c7480b.f35829p);
    }

    @Override // com.baidu.navisdk.yellowbannerui.view.AbstractC7479a
    /* JADX INFO: renamed from: a */
    public void mo39461a(int i10, boolean z10) {
        this.f35831r = z10;
        View view = this.f31413f;
        if (view == null) {
            return;
        }
        view.setBackgroundResource(m39465f(i10));
    }

    @Override // com.baidu.navisdk.yellowbannerui.view.AbstractC7479a, com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: j */
    public void mo24761j() {
        super.mo24761j();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, LlmConfig.TEMPERATURE_MIN);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setAnimationListener(new b());
        ViewGroup viewGroup = this.f31411d;
        if (viewGroup != null) {
            viewGroup.startAnimation(alphaAnimation);
        }
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: i */
    public void mo33435i() {
        ImageView imageView = this.f35836C;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        View view = this.f35841t;
        if (view != null) {
            view.setOnClickListener(null);
        }
        super.mo33435i();
    }
}
