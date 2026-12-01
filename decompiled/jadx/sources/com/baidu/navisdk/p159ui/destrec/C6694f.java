package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C6694f extends BNLinearLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final String f31658a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6638b f31659b;

    /* JADX INFO: renamed from: c */
    private final int f31660c;

    /* JADX INFO: renamed from: d */
    private final TextView f31661d;

    /* JADX INFO: renamed from: e */
    private final ImageView f31662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6694f(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31658a = str;
        this.f31659b = interfaceC6638b;
        this.f31660c = i10;
        setOrientation(0);
        interfaceC6638b.mo26164a(this, m33713a(i10));
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_img_text, this, str);
        TextView textView = (TextView) findViewById(C4662R.id.bnav_dest_rec_it_text);
        this.f31661d = textView;
        ImageView imageView = (ImageView) findViewById(C4662R.id.bnav_dest_rec_it_left_drawable);
        this.f31662e = imageView;
        if (textView != null) {
            textView.setTextColor(m33717b(i10));
        }
        m33718b(textView, i10);
        m33720c(textView, i10);
        m33716a(textView, i10);
        m33715a(imageView, i10);
        imageView.setVisibility(m33719c(i10));
        m33714a();
    }

    /* JADX INFO: renamed from: a */
    private final void m33716a(TextView textView, int i10) {
        if (i10 == 13) {
            int iMo26157a = this.f31659b.mo26157a(this.f31658a, C4662R.dimen.navi_dimens_12dp);
            if (textView != null) {
                textView.setTextSize(0, iMo26157a);
                return;
            }
            return;
        }
        if (i10 != 24) {
            return;
        }
        int iMo26157a2 = this.f31659b.mo26157a(this.f31658a, C4662R.dimen.navi_dimens_11dp);
        if (textView != null) {
            textView.setTextSize(0, iMo26157a2);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m33718b(TextView textView, int i10) {
        if (i10 == 8) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = this.f31659b.mo26157a(this.f31658a, C4662R.dimen.navi_dimens_3dp);
            marginLayoutParams.rightMargin = this.f31659b.mo26157a(this.f31658a, C4662R.dimen.navi_dimens_3dp);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m33720c(TextView textView, int i10) {
        if (i10 == 13) {
            textView.setTypeface(Typeface.DEFAULT);
            TextPaint paint = textView.getPaint();
            if (paint == null) {
                return;
            }
            paint.setFakeBoldText(true);
            return;
        }
        if (i10 != 24 && i10 != 18 && i10 != 19) {
            switch (i10) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    textView.setTypeface(Typeface.DEFAULT);
                    break;
            }
            return;
        }
        textView.setTypeface(Typeface.DEFAULT_BOLD);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    /* JADX INFO: renamed from: b */
    private final int m33717b(int i10) {
        String str;
        if (i10 == 8) {
            str = "#1454B8";
        } else if (i10 == 18) {
            str = "#F4304D";
        } else if (i10 != 19) {
            str = "#FFFFFF";
        } else {
            str = "#1454B8";
        }
        return Color.parseColor(str);
    }

    /* JADX INFO: renamed from: a */
    private final int m33713a(int i10) {
        if (i10 != 18 && i10 != 19) {
            switch (i10) {
                case 8:
                    return C4662R.drawable.bnav_rg_dest_rec_element_img_text_white_bg;
                case 9:
                    return C4662R.drawable.bnav_rg_dest_rec_element_img_text_yellow_bg;
                case 10:
                    return C4662R.drawable.bnav_rg_dest_rec_element_img_text_red_bg;
                default:
                    return 0;
            }
        }
        return C4662R.drawable.bnav_rg_dest_rec_element_img_text_white_bg_4_radius;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000f  */
    /* JADX INFO: renamed from: a */
    private final void m33714a() {
        int iMo26157a;
        int i10 = this.f31660c;
        if (i10 == 18 || i10 == 19) {
            iMo26157a = this.f31659b.mo26157a(this.f31658a, C4662R.dimen.navi_dimens_17dp);
        } else {
            switch (i10) {
                case 8:
                case 9:
                case 10:
                    iMo26157a = this.f31659b.mo26157a(this.f31658a, C4662R.dimen.navi_dimens_17dp);
                    break;
                default:
                    iMo26157a = 0;
                    break;
            }
        }
        setMinimumHeight(iMo26157a);
    }

    /* JADX INFO: renamed from: c */
    private final int m33719c(int i10) {
        return (i10 == 9 || i10 == 10 || i10 == 18 || i10 == 19) ? 0 : 8;
    }

    /* JADX INFO: renamed from: a */
    private final void m33715a(ImageView imageView, int i10) {
        if (imageView == null) {
            return;
        }
        if (i10 == 18) {
            this.f31659b.mo26166a(imageView, C4662R.drawable.nsdk_drawable_dest_rec_element_red_park_icon);
        } else {
            if (i10 != 19) {
                return;
            }
            this.f31659b.mo26166a(imageView, C4662R.drawable.nsdk_drawable_dest_rec_element_blue_park_icon);
        }
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        TextView textView;
        c4889e.getClass();
        if (c4889e.f23245b.length() <= 0 || (textView = this.f31661d) == null) {
            return;
        }
        textView.setText(c4889e.f23245b);
    }

    public /* synthetic */ C6694f(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }
}
