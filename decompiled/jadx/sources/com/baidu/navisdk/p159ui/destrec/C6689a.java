package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6689a extends BNLinearLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final String f31638a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6638b f31639b;

    /* JADX INFO: renamed from: c */
    private final int f31640c;

    /* JADX INFO: renamed from: d */
    private final TextView f31641d;

    /* JADX INFO: renamed from: e */
    private final TextView f31642e;

    /* JADX INFO: renamed from: f */
    private final View f31643f;

    /* JADX INFO: renamed from: g */
    private final View f31644g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6689a(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31638a = str;
        this.f31639b = interfaceC6638b;
        this.f31640c = i10;
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_two_text, this, str);
        setOrientation(1);
        this.f31641d = (TextView) findViewById(C4662R.id.left_text);
        this.f31642e = (TextView) findViewById(C4662R.id.right_text);
        View viewFindViewById = findViewById(C4662R.id.divide_line);
        this.f31644g = viewFindViewById;
        this.f31643f = findViewById(C4662R.id.split_view);
        setLineVisibleState(viewFindViewById);
        setLeftText(i10);
        setRightText(i10);
    }

    private final void setLeftText(int i10) {
        TextView textView = this.f31641d;
        if (i10 != 27) {
            if (textView != null) {
                textView.setTextSize(0, this.f31639b.mo26157a(this.f31638a, C4662R.dimen.navi_dimens_12dp));
            }
        } else if (textView != null) {
            textView.setTextSize(0, this.f31639b.mo26157a(this.f31638a, C4662R.dimen.navi_dimens_13dp));
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    private final void setLineVisibleState(View view) {
        int i10 = this.f31640c;
        if (i10 != 17) {
            if (i10 != 21) {
                if (i10 != 31) {
                    if (i10 != 27 && i10 != 28) {
                        return;
                    }
                }
            }
            view.setVisibility(0);
            return;
        }
        view.setVisibility(8);
    }

    private final void setRightText(int i10) {
        if (i10 == 27 || i10 == 28) {
            TextView textView = this.f31642e;
            if (textView != null) {
                textView.setTextSize(0, this.f31639b.mo26157a(this.f31638a, C4662R.dimen.navi_dimens_12dp));
                return;
            }
            return;
        }
        TextView textView2 = this.f31642e;
        if (textView2 != null) {
            textView2.setTextSize(0, this.f31639b.mo26157a(this.f31638a, C4662R.dimen.navi_dimens_13dp));
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        String str;
        c4889e.getClass();
        if (c4889e.f23245b.length() == 0 || (str = c4889e.f23246c) == null || str.length() == 0) {
            View view = this.f31643f;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = this.f31643f;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        int i10 = this.f31640c;
        if (i10 == 21 || i10 == 28 || i10 == 31) {
            TextView textView = this.f31641d;
            if (textView != null) {
                textView.setText(c4889e.f23245b);
            }
            TextView textView2 = this.f31642e;
            if (textView2 == null) {
                return;
            }
            textView2.setText(c4889e.f23246c);
            return;
        }
        TextView textView3 = this.f31641d;
        if (textView3 != null) {
            textView3.setText(c4889e.f23246c);
        }
        TextView textView4 = this.f31642e;
        if (textView4 == null) {
            return;
        }
        textView4.setText(c4889e.f23245b);
    }

    public /* synthetic */ C6689a(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }
}
