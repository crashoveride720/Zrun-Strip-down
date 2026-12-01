package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.graphics.Color;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C6695g extends BNRelativeLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final String f31663a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6638b f31664b;

    /* JADX INFO: renamed from: c */
    private final int f31665c;

    /* JADX INFO: renamed from: d */
    private final boolean f31666d;

    /* JADX INFO: renamed from: e */
    private final TextView f31667e;

    /* JADX INFO: renamed from: f */
    private final TextView f31668f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6695g(String str, InterfaceC6638b interfaceC6638b, int i10, boolean z10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31663a = str;
        this.f31664b = interfaceC6638b;
        this.f31665c = i10;
        this.f31666d = z10;
        interfaceC6638b.mo26158a(context, z10 ? C4662R.layout.nsdk_layout_dest_rec_element_label_text_pro_nav : C4662R.layout.nsdk_layout_dest_rec_element_label_text_before_nav, this, str);
        TextView textView = (TextView) findViewById(C4662R.id.tag_text);
        this.f31667e = textView;
        interfaceC6638b.mo26164a((View) textView, m33722b(i10));
        if (textView != null) {
            textView.setTextColor(m33723c(i10));
        }
        TextView textView2 = (TextView) findViewById(C4662R.id.summary_text);
        this.f31668f = textView2;
        interfaceC6638b.mo26164a((View) textView2, m33721a(i10));
        TextPaint paint = textView2 != null ? textView2.getPaint() : null;
        if (paint == null) {
            return;
        }
        paint.setFakeBoldText(true);
    }

    /* JADX INFO: renamed from: b */
    private final int m33722b(int i10) {
        if (i10 != 5) {
            return i10 != 6 ? C4662R.drawable.nsdk_drawable_dest_rec_element_tag_yellow_bg : C4662R.drawable.nsdk_drawable_dest_rec_element_tag_green_bg;
        }
        return C4662R.drawable.nsdk_drawable_dest_rec_element_tag_red_bg;
    }

    /* JADX INFO: renamed from: c */
    private final int m33723c(int i10) {
        String str;
        if (i10 != 5) {
            str = i10 != 6 ? "#FF8C19" : "#19BFB7";
        } else {
            str = "#FF4D4D";
        }
        return Color.parseColor(str);
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        c4889e.getClass();
        int length = c4889e.f23245b.length();
        TextView textView = this.f31667e;
        if (length > 0) {
            if (textView != null) {
                textView.setText(c4889e.f23245b);
            }
            TextView textView2 = this.f31667e;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView3 = this.f31667e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (textView3 != null ? textView3.getLayoutParams() : null) instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) this.f31667e.getLayoutParams() : null;
        String str = c4889e.f23246c;
        if (str == null || str.length() == 0) {
            TextView textView4 = this.f31668f;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                TextView textView5 = this.f31667e;
                if (textView5 != null) {
                    textView5.setLayoutParams(marginLayoutParams);
                }
            }
            boolean z10 = this.f31666d;
            InterfaceC6638b interfaceC6638b = this.f31664b;
            int iMo26157a = z10 ? interfaceC6638b.mo26157a(this.f31663a, C4662R.dimen.navi_dimens_4dp) : interfaceC6638b.mo26156a(4);
            TextView textView6 = this.f31667e;
            if (textView6 != null) {
                textView6.setPadding(iMo26157a, getPaddingTop(), iMo26157a, getPaddingBottom());
                return;
            }
            return;
        }
        TextView textView7 = this.f31668f;
        if (textView7 != null) {
            textView7.setText(c4889e.f23246c);
        }
        TextView textView8 = this.f31668f;
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
        if (marginLayoutParams != null) {
            boolean z11 = this.f31666d;
            InterfaceC6638b interfaceC6638b2 = this.f31664b;
            marginLayoutParams.setMarginStart(-(z11 ? interfaceC6638b2.mo26157a(this.f31663a, C4662R.dimen.navi_dimens_3dp) : interfaceC6638b2.mo26156a(3)));
            TextView textView9 = this.f31667e;
            if (textView9 != null) {
                textView9.setLayoutParams(marginLayoutParams);
            }
        }
        boolean z12 = this.f31666d;
        InterfaceC6638b interfaceC6638b3 = this.f31664b;
        int i10 = -(z12 ? interfaceC6638b3.mo26157a(this.f31663a, C4662R.dimen.navi_dimens_7dp) : interfaceC6638b3.mo26156a(7));
        boolean z13 = this.f31666d;
        InterfaceC6638b interfaceC6638b4 = this.f31664b;
        int iMo26157a2 = z13 ? interfaceC6638b4.mo26157a(this.f31663a, C4662R.dimen.navi_dimens_4dp) : interfaceC6638b4.mo26156a(4);
        TextView textView10 = this.f31667e;
        if (textView10 != null) {
            textView10.setPadding(i10, getPaddingTop(), iMo26157a2, getPaddingBottom());
        }
    }

    public /* synthetic */ C6695g(String str, InterfaceC6638b interfaceC6638b, int i10, boolean z10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, z10, context, (i12 & 32) != 0 ? null : attributeSet, (i12 & 64) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    private final int m33721a(int i10) {
        if (i10 == 5) {
            return C4662R.drawable.nsdk_drawable_dest_rec_element_label_red_bg;
        }
        if (i10 != 6) {
            return C4662R.drawable.nsdk_drawable_dest_rec_element_label_yellow_bg;
        }
        return C4662R.drawable.nsdk_drawable_dest_rec_element_label_green_bg;
    }
}
