package com.baidu.navisdk.pronavi.test.uiadapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.test.uiadapter.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5968a {

    /* JADX INFO: renamed from: a */
    private RelativeLayout f28184a;

    /* JADX INFO: renamed from: b */
    private TextView f28185b;

    /* JADX INFO: renamed from: c */
    private TextView f28186c;

    /* JADX INFO: renamed from: d */
    private TextView f28187d;

    /* JADX INFO: renamed from: e */
    private TextView f28188e;

    /* JADX INFO: renamed from: f */
    private ImageView f28189f;

    public C5968a(Context context) {
        context.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final void m29053a(InterfaceC6638b interfaceC6638b) {
        if (interfaceC6638b == null) {
            return;
        }
        RelativeLayout relativeLayout = this.f28184a;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            C15526s.m79949m("testRootView");
            relativeLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = -1;
        marginLayoutParams.height = interfaceC6638b.mo26156a(90);
        marginLayoutParams.topMargin = interfaceC6638b.mo26156a(3);
        marginLayoutParams.leftMargin = interfaceC6638b.mo26156a(9);
        marginLayoutParams.rightMargin = interfaceC6638b.mo26156a(9);
        TextView textView = this.f28185b;
        if (textView == null) {
            C15526s.m79949m("distText");
            textView = null;
        }
        textView.setTextSize(0, interfaceC6638b.mo26154a(42.0f));
        TextView textView2 = this.f28186c;
        if (textView2 == null) {
            C15526s.m79949m("distUnitTextView");
            textView2 = null;
        }
        textView2.setTextSize(0, interfaceC6638b.mo26154a(20.0f));
        TextView textView3 = this.f28187d;
        if (textView3 == null) {
            C15526s.m79949m("gotoText");
            textView3 = null;
        }
        textView3.setTextSize(0, interfaceC6638b.mo26154a(20.0f));
        TextView textView4 = this.f28188e;
        if (textView4 == null) {
            C15526s.m79949m("roadNameText");
            textView4 = null;
        }
        textView4.setTextSize(0, interfaceC6638b.mo26154a(21.0f));
        ImageView imageView = this.f28189f;
        if (imageView == null) {
            C15526s.m79949m("turnIcon");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        layoutParams2.width = interfaceC6638b.mo26156a(40);
        layoutParams2.height = interfaceC6638b.mo26156a(40);
        RelativeLayout relativeLayout3 = this.f28184a;
        if (relativeLayout3 == null) {
            C15526s.m79949m("testRootView");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.requestLayout();
    }

    /* JADX INFO: renamed from: a */
    public final View m29052a(Context context, ViewGroup viewGroup, InterfaceC6638b interfaceC6638b) {
        context.getClass();
        viewGroup.getClass();
        interfaceC6638b.getClass();
        View viewM33345a = InterfaceC6638b.a.m33345a(interfaceC6638b, context, C4662R.layout.nsdk_layout_rg_test_ui_adapter_guide, viewGroup, false, null, 16, null);
        if (viewM33345a != null) {
            View viewFindViewById = viewM33345a.findViewById(C4662R.id.test_screen_adapter);
            viewFindViewById.getClass();
            this.f28184a = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = viewM33345a.findViewById(C4662R.id.test_screen_adapter_dist);
            viewFindViewById2.getClass();
            this.f28185b = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewM33345a.findViewById(C4662R.id.test_screen_adapter_dist_unit);
            viewFindViewById3.getClass();
            this.f28186c = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewM33345a.findViewById(C4662R.id.test_screen_adapter_goto);
            viewFindViewById4.getClass();
            this.f28187d = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewM33345a.findViewById(C4662R.id.test_screen_adapter_road_name);
            viewFindViewById5.getClass();
            this.f28188e = (TextView) viewFindViewById5;
            View viewFindViewById6 = viewM33345a.findViewById(C4662R.id.test_screen_adapter_turn_icon);
            viewFindViewById6.getClass();
            this.f28189f = (ImageView) viewFindViewById6;
        }
        return viewM33345a;
    }
}
