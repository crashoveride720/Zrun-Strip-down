package com.baidu.navisdk.pronavi.p154ui.lightfeedback;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes2.dex */
public final class LightFeedbackView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f28917a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f28918b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f28919c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f28920d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f28921e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f28922f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f28923g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC20227i f28924h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f28925i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f28926j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20227i f28927k;

    /* JADX INFO: renamed from: l */
    private InterfaceC6206b f28928l;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$b */
    public interface InterfaceC6206b {
        /* JADX INFO: renamed from: a */
        void mo30345a(int i10, C6218a c6218a);

        /* JADX INFO: renamed from: b */
        void mo30346b();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$c */
    public static final class C6207c extends AbstractC15528u implements InterfaceC16556a<TextView> {
        public C6207c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final TextView invoke() {
            return (TextView) LightFeedbackView.this.findViewById(C4662R.id.button1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$d */
    public static final class C6208d extends AbstractC15528u implements InterfaceC16556a<TextView> {
        public C6208d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final TextView invoke() {
            return (TextView) LightFeedbackView.this.findViewById(C4662R.id.button2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$e */
    public static final class C6209e extends AbstractC15528u implements InterfaceC16556a<TextView> {
        public C6209e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final TextView invoke() {
            return (TextView) LightFeedbackView.this.findViewById(C4662R.id.button3);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$f */
    public static final class C6210f extends AbstractC15528u implements InterfaceC16556a<List<? extends TextView>> {
        public C6210f() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final List<? extends TextView> invoke() {
            return C20803r.m97728o(LightFeedbackView.this.getButton1(), LightFeedbackView.this.getButton2(), LightFeedbackView.this.getButton3());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$g */
    public static final class C6211g extends AbstractC15528u implements InterfaceC16556a<FrameLayout> {
        public C6211g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final FrameLayout invoke() {
            return (FrameLayout) LightFeedbackView.this.findViewById(C4662R.id.fl_button1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$h */
    public static final class C6212h extends AbstractC15528u implements InterfaceC16556a<FrameLayout> {
        public C6212h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final FrameLayout invoke() {
            return (FrameLayout) LightFeedbackView.this.findViewById(C4662R.id.fl_button2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$i */
    public static final class C6213i extends AbstractC15528u implements InterfaceC16556a<FrameLayout> {
        public C6213i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final FrameLayout invoke() {
            return (FrameLayout) LightFeedbackView.this.findViewById(C4662R.id.fl_button3);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$j */
    public static final class C6214j extends AbstractC15528u implements InterfaceC16556a<List<? extends FrameLayout>> {
        public C6214j() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final List<? extends FrameLayout> invoke() {
            return C20803r.m97728o(LightFeedbackView.this.getFlButton1(), LightFeedbackView.this.getFlButton2(), LightFeedbackView.this.getFlButton3());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$k */
    public static final class C6215k extends AbstractC15528u implements InterfaceC16556a<FrameLayout> {
        public C6215k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final FrameLayout invoke() {
            return (FrameLayout) LightFeedbackView.this.findViewById(C4662R.id.fl_close);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$l */
    public static final class C6216l extends AbstractC15528u implements InterfaceC16556a<ImageView> {
        public C6216l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final ImageView invoke() {
            return (ImageView) LightFeedbackView.this.findViewById(C4662R.id.iv_close);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$m */
    public static final class C6217m extends AbstractC15528u implements InterfaceC16556a<TextView> {
        public C6217m() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final TextView invoke() {
            return (TextView) LightFeedbackView.this.findViewById(C4662R.id.title);
        }
    }

    static {
        new C6205a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightFeedbackView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f28917a = C20228j.m95603a(new C6217m());
        this.f28918b = C20228j.m95603a(new C6207c());
        this.f28919c = C20228j.m95603a(new C6208d());
        this.f28920d = C20228j.m95603a(new C6209e());
        this.f28921e = C20228j.m95603a(new C6211g());
        this.f28922f = C20228j.m95603a(new C6212h());
        this.f28923g = C20228j.m95603a(new C6213i());
        this.f28924h = C20228j.m95603a(new C6215k());
        this.f28925i = C20228j.m95603a(new C6216l());
        this.f28926j = C20228j.m95603a(new C6210f());
        this.f28927k = C20228j.m95603a(new C6214j());
        C7080b.m37783a(context, C4662R.layout.nsdk_layout_light_feedback_view, this, true);
        C7080b.m37787a(this, C4662R.drawable.nsdk_nav_notification_gradient_blue_bg);
    }

    /* JADX INFO: renamed from: b */
    private final void m30335b() {
        m30329a(C7080b.m37804d(C4662R.dimen.navi_dimens_60dp));
        m30328a(C7080b.m37805e(C4662R.dimen.navi_dimens_14dp));
        m30336b(C7080b.m37804d(C4662R.dimen.navi_dimens_4dp));
        getTitle().setTextSize(0, C7080b.m37805e(C4662R.dimen.navi_dimens_17dp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getButton1() {
        return (TextView) this.f28918b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getButton2() {
        return (TextView) this.f28919c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getButton3() {
        return (TextView) this.f28920d.getValue();
    }

    private final List<TextView> getButtons() {
        return (List) this.f28926j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout getFlButton1() {
        return (FrameLayout) this.f28921e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout getFlButton2() {
        return (FrameLayout) this.f28922f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout getFlButton3() {
        return (FrameLayout) this.f28923g.getValue();
    }

    private final List<FrameLayout> getFlButtons() {
        return (List) this.f28927k.getValue();
    }

    private final FrameLayout getFlClose() {
        return (FrameLayout) this.f28924h.getValue();
    }

    private final ImageView getIvClose() {
        return (ImageView) this.f28925i.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.f28917a.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m30344a(C6221d c6221d) {
        c6221d.getClass();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightFeedbackView", "[update] " + c6221d);
        }
        getTitle().setText(c6221d.m30376e());
        int i10 = 0;
        for (Object obj : c6221d.m30372b()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            C6218a c6218a = (C6218a) obj;
            TextView textView = (TextView) C20771a0.m97535a0(getButtons(), i10);
            if (textView != null) {
                m30331a(textView, c6218a);
            }
            FrameLayout frameLayout = (FrameLayout) C20771a0.m97535a0(getFlButtons(), i10);
            if (frameLayout != null) {
                m30330a(frameLayout, i10, c6218a);
            }
            i10 = i11;
        }
        getFlClose().setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.lightfeedback.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightFeedbackView.m30333a(this.f28960a, view);
            }
        });
        C7080b.m37789a(getIvClose(), C4662R.drawable.bnav_ugc_main_card_close_icon);
        C7080b.m37791a(getTitle(), C4662R.color.nsdk_rg_light_notification_title);
    }

    public final InterfaceC6206b getOnClickListener() {
        return this.f28928l;
    }

    public final void setOnClickListener(InterfaceC6206b interfaceC6206b) {
        this.f28928l = interfaceC6206b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.LightFeedbackView$a */
    public static final class C6205a {
        public /* synthetic */ C6205a(C15509j c15509j) {
            this();
        }

        private C6205a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m30336b(int i10) {
        for (FrameLayout frameLayout : getFlButtons()) {
            frameLayout.getClass();
            frameLayout.setPadding(i10, i10, i10, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30333a(LightFeedbackView lightFeedbackView, View view) {
        lightFeedbackView.getClass();
        InterfaceC6206b interfaceC6206b = lightFeedbackView.f28928l;
        if (interfaceC6206b != null) {
            interfaceC6206b.mo30346b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30343a(int i10, boolean z10) {
        if (z10) {
            return;
        }
        if (i10 == 2) {
            m30327a();
        } else {
            m30335b();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30327a() {
        m30329a(C7080b.m37804d(C4662R.dimen.navi_dimens_56dp));
        m30328a(C7080b.m37805e(C4662R.dimen.navi_dimens_13dp));
        m30336b(C7080b.m37804d(C4662R.dimen.navi_dimens_3dp));
        getTitle().setTextSize(0, C7080b.m37805e(C4662R.dimen.navi_dimens_15dp));
    }

    public /* synthetic */ LightFeedbackView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightFeedbackView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m30329a(int i10) {
        for (TextView textView : getButtons()) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = i10;
            textView.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30328a(float f10) {
        Iterator<T> it = getButtons().iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setTextSize(0, f10);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30331a(TextView textView, C6218a c6218a) {
        textView.setVisibility(0);
        textView.setText(c6218a.m30348b());
        C7080b.m37787a((View) textView, C4662R.drawable.nsdk_light_notification_button_bg);
    }

    /* JADX INFO: renamed from: a */
    private final void m30330a(FrameLayout frameLayout, final int i10, final C6218a c6218a) {
        frameLayout.setVisibility(0);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.lightfeedback.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightFeedbackView.m30332a(this.f28957a, i10, c6218a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30332a(LightFeedbackView lightFeedbackView, int i10, C6218a c6218a, View view) {
        lightFeedbackView.getClass();
        c6218a.getClass();
        InterfaceC6206b interfaceC6206b = lightFeedbackView.f28928l;
        if (interfaceC6206b != null) {
            interfaceC6206b.mo30345a(i10, c6218a);
        }
    }
}
