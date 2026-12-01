package com.baidu.navisdk.pronavi.jmode.p144ui.guidepanel;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5507g;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5740b;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5742d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.p155v2.AbstractC5980a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.guidepanel.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5730a extends AbstractC5980a<C5742d> {

    /* JADX INFO: renamed from: d */
    private Space f27601d;

    /* JADX INFO: renamed from: e */
    private Space f27602e;

    /* JADX INFO: renamed from: f */
    private View f27603f;

    /* JADX INFO: renamed from: g */
    private ImageView f27604g;

    /* JADX INFO: renamed from: h */
    private TextView f27605h;

    /* JADX INFO: renamed from: i */
    private TextView f27606i;

    /* JADX INFO: renamed from: j */
    private TextView f27607j;

    /* JADX INFO: renamed from: k */
    private Animation f27608k;

    /* JADX INFO: renamed from: l */
    private TextView f27609l;

    /* JADX INFO: renamed from: m */
    private TextView f27610m;

    /* JADX INFO: renamed from: n */
    private FrameLayout f27611n;

    /* JADX INFO: renamed from: o */
    private int f27612o;

    /* JADX INFO: renamed from: p */
    private final int f27613p;

    /* JADX INFO: renamed from: q */
    private ImageFilterView f27614q;

    /* JADX INFO: renamed from: r */
    private final float f27615r;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5730a(LifecycleOwner lifecycleOwner, C5978b c5978b, int i10, InterfaceC7030a interfaceC7030a) {
        super(lifecycleOwner, c5978b, i10, interfaceC7030a);
        lifecycleOwner.getClass();
        c5978b.getClass();
        this.f27613p = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bnav_j_speed_view_size) / 2;
        this.f27615r = JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_8dp);
    }

    /* JADX INFO: renamed from: b */
    private final int m27941b(C5742d.b bVar) {
        TextView textView = this.f27605h;
        if (textView != null) {
            String strM28027c = bVar.m28027c();
            if (strM28027c != null && strM28027c.length() != 0) {
                textView.setText(bVar.m28027c());
                Integer numM28032d = bVar.m28032d();
                numM28032d.getClass();
                textView.setTextSize(0, numM28032d.intValue());
                if (bVar.m28048o()) {
                    textView.setTypeface(null, 1);
                } else {
                    textView.setTypeface(null, 0);
                }
                textView.setVisibility(0);
                String strM28027c2 = bVar.m28027c();
                strM28027c2.getClass();
                return m27933a(textView, strM28027c2);
            }
            textView.setVisibility(8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    private final int m27943c(C5742d.b bVar) {
        TextView textView = this.f27606i;
        if (textView != null) {
            String strM28036e = bVar.m28036e();
            if (strM28036e != null && strM28036e.length() != 0) {
                textView.setVisibility(0);
                textView.setText(bVar.m28036e());
                Integer numM28039f = bVar.m28039f();
                numM28039f.getClass();
                textView.setTextSize(0, numM28039f.intValue());
                String strM28036e2 = bVar.m28036e();
                strM28036e2.getClass();
                return m27933a(textView, strM28036e2);
            }
            textView.setVisibility(8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    private final void m27946d(C5742d.b bVar) {
        int iM28040g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJGuidePanelView", "updateEnlargeProgress: " + bVar);
        }
        ImageFilterView imageFilterView = this.f27614q;
        if (imageFilterView != null) {
            boolean zM28050q = bVar.m28050q();
            float f10 = LlmConfig.TEMPERATURE_MIN;
            if (zM28050q) {
                imageFilterView.setVisibility(0);
                iM28040g = bVar.m28040g() != 100 ? (this.f27612o * (100 - bVar.m28040g())) / 100 : 0;
                if (bVar.m28040g() > 95) {
                    f10 = this.f27615r;
                }
                if (f10 != imageFilterView.getRound()) {
                    imageFilterView.setRound(f10);
                }
            } else {
                imageFilterView.setRound(LlmConfig.TEMPERATURE_MIN);
                iM28040g = this.f27612o;
                imageFilterView.setVisibility(8);
            }
            ViewGroup.LayoutParams layoutParams = imageFilterView.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGJGuidePanelView", "updateEnlargeProgress marginEnd: " + iM28040g + ", " + bVar);
            }
            if (marginLayoutParams.rightMargin != iM28040g) {
                marginLayoutParams.rightMargin = iM28040g;
                imageFilterView.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final int m27947e(C5742d.b bVar) {
        TextView textView = this.f27609l;
        if (textView != null) {
            String strM28041h = bVar.m28041h();
            if (strM28041h != null && strM28041h.length() != 0) {
                textView.setVisibility(0);
                textView.setText(bVar.m28041h());
                Integer numM28042i = bVar.m28042i();
                numM28042i.getClass();
                textView.setTextSize(0, numM28042i.intValue());
                String strM28041h2 = bVar.m28041h();
                strM28041h2.getClass();
                return m27933a(textView, strM28041h2);
            }
            textView.setVisibility(8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private final int m27949f(C5742d.b bVar) {
        int iM28047n = bVar.m28047n();
        ImageView imageView = this.f27604g;
        if (imageView == null) {
            return iM28047n;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams.width != iM28047n || layoutParams.height != iM28047n) {
            layoutParams.width = iM28047n;
            layoutParams.height = iM28047n;
            imageView.requestLayout();
        }
        if (bVar.m28049p()) {
            ImageView imageView2 = this.f27604g;
            imageView2.getClass();
            m27936a(imageView2, bVar);
            return iM28047n;
        }
        imageView.clearAnimation();
        if (bVar.m28046m() == null) {
            imageView.setVisibility(8);
            return 0;
        }
        imageView.setVisibility(0);
        imageView.setImageDrawable(bVar.m28046m());
        return iM28047n;
    }

    /* JADX INFO: renamed from: g */
    private final int m27951g(C5742d.b bVar) {
        TextView textView = this.f27607j;
        if (textView != null) {
            String strM28043j = bVar.m28043j();
            if (strM28043j != null && strM28043j.length() != 0) {
                textView.setVisibility(0);
                textView.setText(bVar.m28043j());
                Integer numM28045l = bVar.m28045l();
                numM28045l.getClass();
                textView.setTextSize(0, numM28045l.intValue());
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams == null) {
                    C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return 0;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.leftMargin != bVar.m28044k()) {
                    marginLayoutParams.leftMargin = bVar.m28044k();
                    textView.requestLayout();
                }
                String strM28043j2 = bVar.m28043j();
                strM28043j2.getClass();
                return m27933a(textView, strM28043j2);
            }
            textView.setVisibility(8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    private final void m27953h(C5742d.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJGuidePanelView", "updatePanelData: " + bVar);
        }
        boolean zM28051r = bVar.m28051r();
        View view = this.f27603f;
        if (zM28051r) {
            if (view != null) {
                view.setVisibility(0);
            }
            m27935a(m27949f(bVar) + m27947e(bVar) + m27941b(bVar) + m27943c(bVar) + m27951g(bVar) + m27934a(bVar));
        } else {
            if (view == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.p155v2.AbstractC5981b
    /* JADX INFO: renamed from: a */
    public View mo27954a(ViewGroup viewGroup, int i10) {
        super.mo27954a(viewGroup, i10);
        C5978b c5978bM29122b = m29122b();
        View viewInflate = JarUtils.inflate(c5978bM29122b != null ? c5978bM29122b.mo20774a() : null, C4662R.layout.bnav_j_layout_rg_guide_panel, viewGroup, false);
        this.f27603f = viewInflate;
        if (viewInflate != null) {
            this.f27604g = (ImageView) viewInflate.findViewById(C4662R.id.bnav_j_guide_turn_ic);
            this.f27605h = (TextView) viewInflate.findViewById(C4662R.id.bnav_j_guide_dist_text);
            this.f27606i = (TextView) viewInflate.findViewById(C4662R.id.bnav_j_guide_dist_unit_text);
            this.f27607j = (TextView) viewInflate.findViewById(C4662R.id.bnav_j_guide_next_road_text);
            this.f27601d = (Space) viewInflate.findViewById(C4662R.id.bnav_j_guide_space);
            this.f27602e = (Space) viewInflate.findViewById(C4662R.id.bnav_j_guide_right_space);
            this.f27609l = (TextView) viewInflate.findViewById(C4662R.id.bnav_j_guide_goto_text);
            this.f27610m = (TextView) viewInflate.findViewById(C4662R.id.bnav_j_guide_direction_text);
            this.f27614q = (ImageFilterView) viewInflate.findViewById(C4662R.id.bnav_j_guide_enlarge_progress);
            this.f27611n = (FrameLayout) viewInflate.findViewById(C4662R.id.bnav_j_guide_device_state_container);
            View viewFindViewById = viewInflate.findViewById(C4662R.id.bnav_j_guide_ly);
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.navisdk.pronavi.jmode.ui.guidepanel.d
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return C5730a.m27940a(view, motionEvent);
                    }
                });
            }
            m27944d();
        }
        return this.f27603f;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.guidepanel.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C5730a(LifecycleOwner lifecycleOwner, C5978b c5978b, int i10, InterfaceC7030a interfaceC7030a, int i11, C15509j c15509j) {
        this(lifecycleOwner, c5978b, (i11 & 4) != 0 ? 1 : i10, (i11 & 8) != 0 ? null : interfaceC7030a);
    }

    /* JADX INFO: renamed from: b */
    private final void m27942b(int i10) {
        Space space = this.f27602e;
        if (space != null) {
            ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.rightMargin != i10) {
                    marginLayoutParams.rightMargin = i10;
                    space.requestLayout();
                    return;
                }
                return;
            }
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m27940a(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: renamed from: d */
    private final void m27944d() {
        if (this.f27612o == 0) {
            View view = this.f27603f;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            this.f27612o = (((ScreenUtil.getInstance().getWidthPixels() - (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0)) - (marginLayoutParams != null ? marginLayoutParams.rightMargin : 0)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bnav_j_speed_view_size)) / 2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m27957a(C5742d c5742d) {
        AbstractC1063x<C5742d.b> abstractC1063xM28015d;
        if (c5742d == null || (abstractC1063xM28015d = c5742d.m28015d()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerM29121c = m29121c();
        lifecycleOwnerM29121c.getClass();
        abstractC1063xM28015d.observe(lifecycleOwnerM29121c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.ui.guidepanel.e
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5730a.m27939a(this.f27618a, (C5742d.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27939a(C5730a c5730a, C5742d.b bVar) {
        c5730a.getClass();
        bVar.getClass();
        c5730a.m27953h(bVar);
        c5730a.m27946d(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m27956a(C5740b c5740b) {
        C4749c<C5507g> c4749cM27987e;
        if (c5740b == null || (c4749cM27987e = c5740b.m27987e()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerM29121c = m29121c();
        lifecycleOwnerM29121c.getClass();
        c4749cM27987e.observe(lifecycleOwnerM29121c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.ui.guidepanel.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5730a.m27938a(this.f27616a, (C5507g) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27938a(final C5730a c5730a, C5507g c5507g) {
        c5730a.getClass();
        if (c5507g == null || c5507g.m26863e()) {
            return;
        }
        FrameLayout frameLayout = c5730a.f27611n;
        frameLayout.getClass();
        frameLayout.post(new Runnable() { // from class: com.baidu.navisdk.pronavi.jmode.ui.guidepanel.c
            @Override // java.lang.Runnable
            public final void run() {
                C5730a.m27937a(this.f27617a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27937a(C5730a c5730a) {
        c5730a.getClass();
        FrameLayout frameLayout = c5730a.f27611n;
        frameLayout.getClass();
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout frameLayout2 = c5730a.f27611n;
            frameLayout2.getClass();
            c5730a.m27942b(frameLayout2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bnav_j_guide_device_padding));
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* JADX INFO: renamed from: a */
    private final void m27935a(int i10) {
        int i11 = this.f27612o - (i10 / 2);
        int i12 = this.f27613p;
        if (i11 < i12) {
            i11 = i12;
        }
        Space space = this.f27601d;
        if (space != null) {
            ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.leftMargin != i11) {
                    marginLayoutParams.leftMargin = i11;
                    space.requestLayout();
                    return;
                }
                return;
            }
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    /* JADX INFO: renamed from: a */
    private final int m27934a(C5742d.b bVar) {
        TextView textView = this.f27610m;
        if (textView != null) {
            String strM28016a = bVar.m28016a();
            if (strM28016a != null && strM28016a.length() != 0) {
                textView.setVisibility(0);
                textView.setText(bVar.m28016a());
                Integer numM28022b = bVar.m28022b();
                numM28022b.getClass();
                textView.setTextSize(0, numM28022b.intValue());
                String strM28016a2 = bVar.m28016a();
                strM28016a2.getClass();
                return m27933a(textView, strM28016a2);
            }
            textView.setVisibility(8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private final void m27936a(ImageView imageView, C5742d.b bVar) {
        if (imageView.getAnimation() == null || !imageView.getAnimation().hasStarted() || imageView.getAnimation().hasEnded()) {
            imageView.setImageDrawable(bVar.m28046m());
            if (this.f27608k == null) {
                C5978b c5978bM29122b = m29122b();
                Animation animationM37798b = C7080b.m37798b(c5978bM29122b != null ? c5978bM29122b.mo20774a() : null, C4662R.anim.nsdk_anim_satellite_progress_wait);
                this.f27608k = animationM37798b;
                if (animationM37798b != null) {
                    animationM37798b.setInterpolator(new LinearInterpolator());
                }
            }
            if (this.f27608k != null) {
                imageView.setVisibility(0);
                imageView.clearAnimation();
                imageView.startAnimation(this.f27608k);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final int m27933a(TextView textView, String str) {
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return C7089k.m37843a(textView, str) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + textView.getPaddingRight() + textView.getPaddingLeft();
        }
        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.p155v2.AbstractC5981b
    /* JADX INFO: renamed from: a */
    public void mo27955a() {
        super.mo27955a();
        ImageView imageView = this.f27604g;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }
}
