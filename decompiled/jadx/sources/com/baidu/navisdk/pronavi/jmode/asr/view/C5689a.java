package com.baidu.navisdk.pronavi.jmode.asr.view;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.p123i.InterfaceC4345c;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.module.asr.EnumC4974d;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6756c;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6757d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5689a extends RelativeLayout {

    /* JADX INFO: renamed from: o */
    private static final String f27448o;

    /* JADX INFO: renamed from: p */
    private static final String f27449p;

    /* JADX INFO: renamed from: a */
    private final LifecycleOwner f27450a;

    /* JADX INFO: renamed from: b */
    private final C5978b f27451b;

    /* JADX INFO: renamed from: c */
    private boolean f27452c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f27453d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f27454e;

    /* JADX INFO: renamed from: f */
    private ViewGroup f27455f;

    /* JADX INFO: renamed from: g */
    private View f27456g;

    /* JADX INFO: renamed from: h */
    private TextView f27457h;

    /* JADX INFO: renamed from: i */
    private ImageView f27458i;

    /* JADX INFO: renamed from: j */
    private TextView f27459j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f27460k;

    /* JADX INFO: renamed from: l */
    private ImageView f27461l;

    /* JADX INFO: renamed from: m */
    private TextView f27462m;

    /* JADX INFO: renamed from: n */
    private C6756c f27463n;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.a$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27464a;

        static {
            int[] iArr = new int[C6757d.b.values().length];
            iArr[C6757d.b.TWO_LINE_RECOMMEND.ordinal()] = 1;
            iArr[C6757d.b.NORMAL_TEXT.ordinal()] = 2;
            iArr[C6757d.b.MINI_TEXT.ordinal()] = 3;
            iArr[C6757d.b.EMPTY.ordinal()] = 4;
            iArr[C6757d.b.PLAY_WITH_VIEW.ordinal()] = 5;
            f27464a = iArr;
        }
    }

    static {
        new a(null);
        f27448o = "https://lbsnavi.cdn.bcebos.com/base/online/20221230155402/listen.gif";
        f27449p = "https://lbsnavi.cdn.bcebos.com/base/online/20221230155411/reject.gif";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5689a(LifecycleOwner lifecycleOwner, Context context, C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        lifecycleOwner.getClass();
        context.getClass();
        this.f27450a = lifecycleOwner;
        this.f27451b = c5978b;
        if (this.f27452c) {
            return;
        }
        this.f27452c = true;
        m27737c();
        m27747a();
    }

    /* JADX INFO: renamed from: a */
    private final void m27732a(C6757d c6757d) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJVoiceView", "newStatus, model = " + c6757d + ", isMini = " + m27745e());
        }
        if (c6757d != null) {
            int i10 = b.f27464a[c6757d.m34033e().ordinal()];
            if (i10 == 1) {
                m27733b();
                m27744e(c6757d);
            } else if (i10 == 2) {
                m27733b();
                m27739c(c6757d);
            } else if (i10 == 3) {
                m27733b();
                m27736b(c6757d);
            } else if (i10 == 4) {
                m27733b();
            } else if (i10 == 5) {
                m27733b();
                m27741d(c6757d);
            }
            setLeftIcon(c6757d);
            m27746f();
            setTextPosition(c6757d);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m27736b(C6757d c6757d) {
        LinearLayout linearLayout = this.f27460k;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView = this.f27462m;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f27462m;
        if (textView2 != null) {
            textView2.setText(c6757d.m34030c());
        }
        TextView textView3 = this.f27462m;
        if (textView3 != null) {
            textView3.setTextColor(c6757d.m34032d());
        }
        LinearLayout linearLayout2 = this.f27460k;
        ViewGroup.LayoutParams layoutParams = linearLayout2 != null ? linearLayout2.getLayoutParams() : null;
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (C6823s.m34780f0().m34885c().size() > 0) {
            layoutParams2.addRule(15);
            layoutParams2.topMargin = 0;
        } else {
            layoutParams2.removeRule(15);
            layoutParams2.topMargin = getContext().getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp);
        }
        LinearLayout linearLayout3 = this.f27460k;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: c */
    private final void m27737c() {
        JarUtils.inflate(C4665a.m20958c().m20959a(), C4662R.layout.nsdk_virtual_main_voice_view, this);
        View viewFindViewById = findViewById(C4662R.id.fl_voice_content);
        if (viewFindViewById == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout");
            return;
        }
        this.f27453d = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.tv_voice_text);
        if (viewFindViewById2 == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.TextView");
            return;
        }
        this.f27457h = (TextView) viewFindViewById2;
        this.f27458i = (ImageView) findViewById(C4662R.id.voice_text_left_icon);
        View viewFindViewById3 = findViewById(C4662R.id.tv_voice_hint);
        if (viewFindViewById3 == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.TextView");
            return;
        }
        this.f27459j = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.fl_voice_card);
        if (viewFindViewById4 == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.FrameLayout");
            return;
        }
        this.f27455f = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(C4662R.id.ll_voice_text);
        if (viewFindViewById5 == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.LinearLayout");
            return;
        }
        this.f27454e = (LinearLayout) viewFindViewById5;
        this.f27456g = findViewById(C4662R.id.ll_voice_close);
        View viewFindViewById6 = findViewById(C4662R.id.ll_duplex_feedback_title_content);
        if (viewFindViewById6 == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.LinearLayout");
            return;
        }
        this.f27460k = (LinearLayout) viewFindViewById6;
        this.f27461l = (ImageView) findViewById(C4662R.id.duplex_text_left_icon);
        View viewFindViewById7 = findViewById(C4662R.id.tv_duplex_feedback_text);
        if (viewFindViewById7 == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.TextView");
            return;
        }
        this.f27462m = (TextView) viewFindViewById7;
        View view = this.f27456g;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.asr.view.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C5689a.m27729a(view2);
                }
            });
        }
        ViewGroup viewGroup = this.f27453d;
        viewGroup.getClass();
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.asr.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C5689a.m27734b(view2);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private final boolean m27742d() {
        C6756c c6756c = this.f27463n;
        if (c6756c == null) {
            C15526s.m79949m("mVM");
            c6756c = null;
        }
        Integer value = c6756c.m34020f().getValue();
        return value != null && value.intValue() == 2;
    }

    /* JADX INFO: renamed from: e */
    private final void m27744e(C6757d c6757d) {
        String str;
        LinearLayout linearLayout = this.f27454e;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView = this.f27459j;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f27457h;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.f27457h;
        if (textView3 != null) {
            if (c6757d.m34030c() == null) {
                str = null;
            } else {
                str = "“" + c6757d.m34030c() + (char) 8221;
            }
            textView3.setText(str);
        }
        TextView textView4 = this.f27459j;
        if (textView4 != null) {
            textView4.setText(c6757d.m34021a());
        }
        TextView textView5 = this.f27457h;
        if (textView5 != null) {
            textView5.setTextColor(c6757d.m34032d());
        }
        TextView textView6 = this.f27457h;
        if (textView6 != null) {
            textView6.setTypeface(Typeface.defaultFromStyle(1));
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m27746f() {
        int iM37804d;
        ViewGroup viewGroup = this.f27453d;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (m27745e()) {
            C5978b c5978b = this.f27451b;
            iM37804d = (c5978b == null || !c5978b.m26182G()) ? C7080b.m37804d(C4662R.dimen.navi_dimens_46dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_65dp);
        } else if (m27742d()) {
            C5978b c5978b2 = this.f27451b;
            iM37804d = (c5978b2 == null || !c5978b2.m26182G()) ? C7080b.m37804d(C4662R.dimen.navi_dimens_115dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_165dp);
        } else {
            iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_130dp);
        }
        layoutParams2.height = iM37804d;
        ViewGroup viewGroup2 = this.f27453d;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setLayoutParams(layoutParams2);
    }

    private final void setLeftIcon(C6757d c6757d) {
        boolean zM34036h = c6757d.m34036h();
        ImageView imageView = this.f27458i;
        if (!zM34036h) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.f27461l;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(8);
            return;
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView3 = this.f27461l;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        String str = c6757d.m34027b() == C6757d.a.NORMAL ? f27448o : f27449p;
        ImageLoader.with(getContext()).load(str).into(this.f27461l);
        ImageLoader.with(getContext()).load(str).into(this.f27458i);
    }

    private final void setTextPosition(C6757d c6757d) {
        LinearLayout linearLayout;
        int i10 = b.f27464a[c6757d.m34033e().ordinal()];
        if (i10 == 1) {
            m27728a(0, 0, 17);
            return;
        }
        if (i10 == 2) {
            m27728a(c6757d.m34035g() ? C7080b.m37804d(C4662R.dimen.navi_dimens_23dp) : 0, 0, c6757d.m34035g() ? 19 : 17);
        } else if (i10 == 3 && (linearLayout = this.f27460k) != null) {
            linearLayout.setGravity(3);
        }
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.f27450a;
    }

    public final C5978b getUiContext() {
        return this.f27451b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C5689a(LifecycleOwner lifecycleOwner, Context context, C5978b c5978b, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(lifecycleOwner, context, (i11 & 4) != 0 ? null : c5978b, (i11 & 8) != 0 ? null : attributeSet, (i11 & 16) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: d */
    private final void m27741d(C6757d c6757d) {
        ViewGroup viewGroup = this.f27455f;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.f27455f;
        viewGroup2.getClass();
        viewGroup2.removeAllViews();
        ViewGroup viewGroup3 = this.f27455f;
        viewGroup3.getClass();
        viewGroup3.addView(c6757d.m34034f());
    }

    /* JADX INFO: renamed from: e */
    private final boolean m27745e() {
        C6756c c6756c = this.f27463n;
        if (c6756c == null) {
            C15526s.m79949m("mVM");
            c6756c = null;
        }
        return C15526s.m79938b(c6756c.m34019e().getValue(), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27730a(C5689a c5689a, C6757d c6757d) {
        c5689a.getClass();
        c5689a.m27732a(c6757d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27734b(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27731a(C5689a c5689a, Integer num) {
        c5689a.getClass();
        c5689a.m27746f();
    }

    /* JADX INFO: renamed from: b */
    private final void m27733b() {
        LinearLayout linearLayout = this.f27454e;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ViewGroup viewGroup = this.f27455f;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        TextView textView = this.f27457h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f27459j;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.f27460k;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        TextView textView3 = this.f27462m;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        ImageView imageView = this.f27461l;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public final void m27747a() {
        C5978b c5978b = this.f27451b;
        C6756c c6756c = null;
        C6756c c6756c2 = c5978b != null ? (C6756c) c5978b.mo25969c(C6756c.class) : null;
        c6756c2.getClass();
        this.f27463n = c6756c2;
        if (c6756c2 == null) {
            C15526s.m79949m("mVM");
            c6756c2 = null;
        }
        c6756c2.m34018d().observe(this.f27450a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.asr.view.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5689a.m27730a(this.f27504a, (C6757d) obj);
            }
        });
        C6756c c6756c3 = this.f27463n;
        if (c6756c3 == null) {
            C15526s.m79949m("mVM");
        } else {
            c6756c = c6756c3;
        }
        c6756c.m34020f().observe(this.f27450a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.asr.view.e
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5689a.m27731a(this.f27505a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final void m27728a(int i10, int i11, int i12) {
        LinearLayout linearLayout = this.f27454e;
        ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i11;
            layoutParams2.leftMargin = i10;
            LinearLayout linearLayout2 = this.f27454e;
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setGravity(i12);
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27729a(View view) {
        EnumC7268i.ASR.m38122e("BNJVoiceView", "closeBtn clicked");
        C7411b.m39083r().m39087a("3.c.z.5", null, null, "0");
        EnumC4974d.INSTANCE.m22777a("voiceRobotClick.close", new Bundle());
        InterfaceC4345c.b bVarM19252m = C4338e.m19198E().m19252m();
        if (C4338e.m19198E().m19255p()) {
            if (bVarM19252m != null) {
                bVarM19252m.m19277a();
            }
        } else if (bVarM19252m != null) {
            bVarM19252m.m19279b();
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m27739c(C6757d c6757d) {
        LinearLayout linearLayout = this.f27454e;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView = this.f27457h;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f27457h;
        if (textView2 != null) {
            textView2.setText(c6757d.m34030c());
        }
        TextView textView3 = this.f27457h;
        if (textView3 != null) {
            textView3.setTextColor(c6757d.m34032d());
        }
        TextView textView4 = this.f27457h;
        if (textView4 != null) {
            textView4.setTypeface(Typeface.defaultFromStyle(c6757d.m34037i() ? 1 : 0));
        }
    }
}
