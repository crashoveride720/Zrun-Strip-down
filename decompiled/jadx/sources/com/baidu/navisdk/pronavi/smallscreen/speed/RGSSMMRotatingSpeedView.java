package com.baidu.navisdk.pronavi.smallscreen.speed;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.RGMMRotatingSpeedView;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSSMMRotatingSpeedView extends RGMMRotatingSpeedView {
    static {
        new C5934a(null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RGSSMMRotatingSpeedView(C5978b c5978b, AttributeSet attributeSet) {
        c5978b.getClass();
        Context contextMo20774a = c5978b.mo20774a();
        contextMo20774a.getClass();
        this(contextMo20774a, attributeSet, 0, c5978b);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.RGMMRotatingSpeedView
    /* JADX INFO: renamed from: a */
    public int mo28868a(String str) {
        InterfaceC6638b interfaceC6638bM26176A;
        str.getClass();
        int i10 = C4662R.dimen.nsdk_rg_ss_green_speed_speed_text_size;
        C5978b uiContext = getUiContext();
        return (uiContext == null || (interfaceC6638bM26176A = uiContext.m26176A()) == null) ? getContext().getResources().getDimensionPixelOffset(i10) : interfaceC6638bM26176A.mo26157a("ace_speed", i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.RGMMRotatingSpeedView
    public int getLayoutId() {
        return C4662R.layout.nsdk_layout_rg_ss_green_light_top_speed_part;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.speed.RGSSMMRotatingSpeedView$a */
    public static final class C5934a {
        public /* synthetic */ C5934a(C15509j c15509j) {
            this();
        }

        private C5934a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSSMMRotatingSpeedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ RGSSMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10, c5978b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSSMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b) {
        super(context, attributeSet, i10, c5978b);
        context.getClass();
    }

    public /* synthetic */ RGSSMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSSMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSSMMRotatingSpeedView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.RGMMRotatingSpeedView
    /* JADX INFO: renamed from: a */
    public void mo28869a(Context context, C5978b c5978b) {
        context.getClass();
        if (c5978b == null) {
            super.mo28869a(context, c5978b);
        } else {
            c5978b.m26176A().mo26159a(context, getLayoutId(), this, true, "ace_speed");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.RGMMRotatingSpeedView
    /* JADX INFO: renamed from: a */
    public void mo28870a(View view, int i10) {
        C20221e0 c20221e0;
        InterfaceC6638b interfaceC6638bM26176A;
        view.getClass();
        C5978b uiContext = getUiContext();
        if (uiContext == null || (interfaceC6638bM26176A = uiContext.m26176A()) == null) {
            c20221e0 = null;
        } else {
            interfaceC6638bM26176A.mo26164a(view, i10);
            c20221e0 = C20221e0.f100007a;
        }
        if (c20221e0 == null) {
            super.mo28870a(view, i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.RGMMRotatingSpeedView
    /* JADX INFO: renamed from: a */
    public void mo28871a(TextView textView, int i10) {
        C20221e0 c20221e0;
        InterfaceC6638b interfaceC6638bM26176A;
        textView.getClass();
        C5978b uiContext = getUiContext();
        if (uiContext == null || (interfaceC6638bM26176A = uiContext.m26176A()) == null) {
            c20221e0 = null;
        } else {
            interfaceC6638bM26176A.mo26167a(textView, i10);
            c20221e0 = C20221e0.f100007a;
        }
        if (c20221e0 == null) {
            super.mo28871a(textView, i10);
        }
    }
}
