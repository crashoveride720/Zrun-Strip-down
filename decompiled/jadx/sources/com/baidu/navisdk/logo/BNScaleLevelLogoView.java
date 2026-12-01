package com.baidu.navisdk.logo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNScaleLevelViewPlugin;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class BNScaleLevelLogoView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private View f22900a;

    /* JADX INFO: renamed from: b */
    private RelativeLayout f22901b;

    /* JADX INFO: renamed from: c */
    private TextView f22902c;

    /* JADX INFO: renamed from: d */
    private TextView f22903d;

    /* JADX INFO: renamed from: e */
    private View f22904e;

    /* JADX INFO: renamed from: f */
    private boolean f22905f;

    /* JADX INFO: renamed from: g */
    private int f22906g;

    /* JADX INFO: renamed from: h */
    private boolean f22907h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNScaleLevelLogoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            this.f22905f = interfaceC4704lM21161k.mo19965Y();
        }
        m21991a();
    }

    /* JADX INFO: renamed from: a */
    private final void m21988a(int i10) {
        m21993b();
        View view = this.f22900a;
        if (view != null) {
            view.setVisibility(0);
        }
        if (i10 == 1) {
            RelativeLayout relativeLayout = this.f22901b;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            View view2 = this.f22904e;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        View view3 = this.f22904e;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f22901b;
        if (relativeLayout2 == null || this.f22905f) {
            return;
        }
        relativeLayout2.setVisibility(0);
    }

    /* JADX INFO: renamed from: b */
    public final void m21993b() {
        if (this.f22900a == null) {
            this.f22900a = C7080b.m37783a(getContext(), getLayoutId(), this, true);
            View viewFindViewById = findViewById(C4662R.id.bnav_rg_map_scale_layout);
            if (viewFindViewById == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout");
                return;
            }
            this.f22901b = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = findViewById(C4662R.id.bnav_rg_scale_title);
            if (viewFindViewById2 == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.widget.TextView");
                return;
            }
            this.f22902c = (TextView) viewFindViewById2;
            View viewFindViewById3 = findViewById(C4662R.id.bnav_rg_scale_indicator);
            if (viewFindViewById3 == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.widget.TextView");
                return;
            }
            this.f22903d = (TextView) viewFindViewById3;
            View viewFindViewById4 = findViewById(C4662R.id.app_name);
            if (viewFindViewById4 == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.widget.ImageView");
                return;
            }
            ImageView imageView = (ImageView) viewFindViewById4;
            this.f22904e = findViewById(C4662R.id.bnav_rg_baidu_map_logo);
            if (C4820j.m21710e()) {
                imageView.setVisibility(8);
            }
            imageView.setVisibility(8);
            m21992a(C7080b.m37800b());
        }
    }

    public int getLayoutId() {
        return (this.f22907h && this.f22906g == 2) ? C4662R.layout.nsdk_layout_icar_scale_and_logo : C4662R.layout.nsdk_layout_rg_scale_and_logo;
    }

    public final int getOrientation() {
        return this.f22906g;
    }

    public final void setICar(boolean z10) {
        this.f22907h = z10;
    }

    public final void setMarginLeft(int i10) {
        View view = this.f22900a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.leftMargin != i10) {
                marginLayoutParams.leftMargin = i10;
                View view2 = this.f22900a;
                view2.getClass();
                view2.requestLayout();
            }
        }
    }

    public final void setOrientation(int i10) {
        this.f22906g = i10;
    }

    public /* synthetic */ BNScaleLevelLogoView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNScaleLevelLogoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final void m21991a() {
        new BNScaleLevelViewPlugin(new BNScaleLevelViewPlugin.SwitchModeCallback() { // from class: com.baidu.navisdk.logo.a
            @Override // com.baidu.navisdk.ui.widget.BNScaleLevelViewPlugin.SwitchModeCallback
            public final void switchMode(int i10) {
                BNScaleLevelLogoView.m21989a(this.f22908a, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m21989a(BNScaleLevelLogoView bNScaleLevelLogoView, int i10) {
        bNScaleLevelLogoView.getClass();
        bNScaleLevelLogoView.m21988a(i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m21992a(boolean z10) {
    }
}
