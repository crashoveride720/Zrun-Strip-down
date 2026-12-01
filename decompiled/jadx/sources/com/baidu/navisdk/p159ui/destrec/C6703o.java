package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import com.baidu.p057b.C3582i;
import com.baidu.tts.client.SpeechSynthesizer;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C6703o extends BNLinearLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final String f31681a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6638b f31682b;

    /* JADX INFO: renamed from: c */
    private final TextView f31683c;

    /* JADX INFO: renamed from: d */
    private final ImageView f31684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6703o(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31681a = str;
        this.f31682b = interfaceC6638b;
        setOrientation(0);
        setMinimumHeight(interfaceC6638b.mo26157a(str, C4662R.dimen.navi_dimens_13dp));
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_img_text, this, str);
        this.f31683c = (TextView) findViewById(C4662R.id.bnav_dest_rec_it_text);
        this.f31684d = (ImageView) findViewById(C4662R.id.bnav_dest_rec_it_left_drawable);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX INFO: renamed from: a */
    private final void m33730a(ImageView imageView, String str, String str2) {
        int iMo26157a;
        if (imageView == null || str == null || str.length() == 0) {
            return;
        }
        imageView.setVisibility(0);
        switch (str) {
            case "0":
                this.f31682b.mo26166a(imageView, C4662R.drawable.nsdk_drawable_dest_rec_element_white_park_icon);
                break;
            case "1":
                this.f31682b.mo26166a(imageView, C4662R.drawable.nsdk_drawable_dest_rec_element_dest_icon);
                break;
            case "2":
                this.f31682b.mo26166a(imageView, C4662R.drawable.nsdk_drawable_charge_white_icon);
                break;
            default:
                imageView.setImageDrawable(null);
                imageView.setVisibility(8);
                break;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(0);
        if (m33732a(str2) || str2.length() < 5) {
            boolean zM79938b = C15526s.m79938b(str, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            InterfaceC6638b interfaceC6638b = this.f31682b;
            iMo26157a = zM79938b ? interfaceC6638b.mo26157a(this.f31681a, C4662R.dimen.navi_dimens_2dp) : interfaceC6638b.mo26157a(this.f31681a, C4662R.dimen.navi_dimens_3dp);
        } else {
            iMo26157a = this.f31682b.mo26157a(this.f31681a, C4662R.dimen.navi_dimens_2dp);
        }
        marginLayoutParams.setMarginEnd(iMo26157a);
        imageView.setLayoutParams(marginLayoutParams);
    }

    public /* synthetic */ C6703o(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    private final void m33731a(String str, String str2) {
        int iMo26157a;
        if (!m33732a(str2) && str2.length() >= 5) {
            iMo26157a = this.f31682b.mo26157a(this.f31681a, C4662R.dimen.navi_dimens_12dp);
        } else {
            iMo26157a = this.f31682b.mo26157a(this.f31681a, C4662R.dimen.navi_dimens_13dp);
        }
        TextView textView = this.f31683c;
        if (textView != null) {
            textView.setTextSize(0, iMo26157a);
        }
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        TextView textView;
        c4889e.getClass();
        if (c4889e.f23245b.length() > 0 && (textView = this.f31683c) != null) {
            textView.setText(c4889e.f23245b);
        }
        m33730a(this.f31684d, c4889e.f23246c, c4889e.f23245b);
        m33731a(c4889e.f23246c, c4889e.f23245b);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m33732a(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (Character.isDigit(str.charAt(i10))) {
                return true;
            }
        }
        return false;
    }
}
