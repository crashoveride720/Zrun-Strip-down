package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6692d extends ConstraintLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final String f31648a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6638b f31649b;

    /* JADX INFO: renamed from: c */
    private final int f31650c;

    /* JADX INFO: renamed from: d */
    private final TextView f31651d;

    /* JADX INFO: renamed from: e */
    private final TextView f31652e;

    /* JADX INFO: renamed from: f */
    private final TextView f31653f;

    /* JADX INFO: renamed from: g */
    private final ImageView f31654g;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6692d(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31648a = str;
        this.f31649b = interfaceC6638b;
        this.f31650c = i10;
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_complex_view, this, str);
        this.f31651d = (TextView) findViewById(C4662R.id.bnav_dest_rec_element_small_text1);
        this.f31653f = (TextView) findViewById(C4662R.id.bnav_dest_rec_element_big_text);
        this.f31652e = (TextView) findViewById(C4662R.id.bnav_dest_rec_element_small_text2);
        ImageView imageView = (ImageView) findViewById(C4662R.id.bnav_dest_rec_it_left_drawable);
        this.f31654g = imageView;
        imageView.setVisibility(getLeftDrawableVisibility());
        m33712a(imageView, i10);
    }

    private final int getLeftDrawableVisibility() {
        return 0;
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        ImageView imageView;
        c4889e.getClass();
        String str = c4889e.f23246c;
        if (str == null || str.length() == 0) {
            TextView textView = this.f31651d;
            if (textView != null) {
                textView.setText(c4889e.f23245b);
            }
            float fMo26157a = this.f31649b.mo26157a(this.f31648a, C4662R.dimen.navi_dimens_13dp);
            TextView textView2 = this.f31651d;
            if (textView2 != null) {
                textView2.setTextSize(0, fMo26157a);
            }
            TextView textView3 = this.f31651d;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
            }
            C0724d c0724d = new C0724d();
            c0724d.m3609o(this);
            TextView textView4 = this.f31651d;
            if (textView4 == null || (imageView = this.f31654g) == null) {
                return;
            }
            c0724d.m3612r(imageView.getId(), 6, 0, 6);
            c0724d.m3612r(imageView.getId(), 3, 0, 3);
            c0724d.m3612r(imageView.getId(), 4, 0, 4);
            c0724d.m3600X(imageView.getId(), 0.5f);
            c0724d.m3612r(textView4.getId(), 6, imageView.getId(), 7);
            c0724d.m3612r(textView4.getId(), 3, 0, 3);
            c0724d.m3612r(textView4.getId(), 4, 0, 4);
            c0724d.m3600X(textView4.getId(), 0.5f);
            c0724d.m3597U(textView4.getId(), 6, this.f31649b.mo26170b(C4662R.dimen.navi_dimens_2dp));
            c0724d.m3604i(this);
            return;
        }
        List listM93879P0 = C19614g0.m93879P0(c4889e.f23245b, new String[]{"%s"}, false, 0, 6, null);
        if (listM93879P0.size() < 2) {
            TextView textView5 = this.f31651d;
            if (textView5 == null) {
                return;
            }
            textView5.setText(c4889e.f23245b);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DestRecComplexView", "text=" + c4889e.f23245b + ", summaryText=" + c4889e.f23246c + ", list=" + listM93879P0);
        }
        int i10 = C4662R.dimen.navi_dimens_20dp;
        int i11 = C4662R.dimen.navi_dimens_12dp;
        String str2 = c4889e.f23246c;
        int length = str2 != null ? str2.length() : 0;
        int length2 = ((String) listM93879P0.get(1)).length() - 1;
        if (length >= 4 && length2 >= 4) {
            i10 = C4662R.dimen.navi_dimens_14dp;
            i11 = C4662R.dimen.navi_dimens_10dp;
        } else if (length2 >= 3) {
            i10 = C4662R.dimen.navi_dimens_16dp;
            i11 = C4662R.dimen.navi_dimens_10dp;
        }
        float fMo26157a2 = this.f31649b.mo26157a(this.f31648a, i10);
        float fMo26157a3 = this.f31649b.mo26157a(this.f31648a, i11);
        TextView textView6 = this.f31651d;
        if (textView6 != null) {
            textView6.setTextSize(0, fMo26157a3);
        }
        TextView textView7 = this.f31652e;
        if (textView7 != null) {
            textView7.setTextSize(0, fMo26157a3);
        }
        TextView textView8 = this.f31653f;
        if (textView8 != null) {
            textView8.setTextSize(0, fMo26157a2);
        }
        TextView textView9 = this.f31651d;
        TextPaint paint = textView9 != null ? textView9.getPaint() : null;
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        TextView textView10 = this.f31652e;
        TextPaint paint2 = textView10 != null ? textView10.getPaint() : null;
        if (paint2 != null) {
            paint2.setFakeBoldText(true);
        }
        TextView textView11 = this.f31651d;
        if (textView11 != null) {
            textView11.setText((CharSequence) listM93879P0.get(0));
        }
        TextView textView12 = this.f31652e;
        if (textView12 != null) {
            textView12.setText((CharSequence) listM93879P0.get(1));
        }
        TextView textView13 = this.f31653f;
        if (textView13 == null) {
            return;
        }
        textView13.setText(c4889e.f23246c);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C6692d(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    private final void m33712a(ImageView imageView, int i10) {
        if (i10 == 20) {
            this.f31649b.mo26166a(imageView, C4662R.drawable.nsdk_drawable_dest_rec_element_white_park_icon);
        } else {
            if (i10 != 25) {
                return;
            }
            this.f31649b.mo26166a(imageView, C4662R.drawable.nsdk_drawable_charge_white_icon);
        }
    }
}
