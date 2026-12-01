package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C6700l extends BNLinearLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final String f31678a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6638b f31679b;

    /* JADX INFO: renamed from: c */
    private final TextView f31680c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6700l(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31678a = str;
        this.f31679b = interfaceC6638b;
        setOrientation(0);
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_spannable_text, this, str);
        this.f31680c = (TextView) findViewById(C4662R.id.bnav_dest_rec_element_spannable);
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        c4889e.getClass();
        List listM93879P0 = C19614g0.m93879P0(c4889e.f23245b, new String[]{"%s"}, false, 0, 6, null);
        if (listM93879P0.size() < 2) {
            TextView textView = this.f31680c;
            if (textView == null) {
                return;
            }
            textView.setText(c4889e.f23245b);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((String) listM93879P0.get(0));
        String str = c4889e.f23246c;
        if (str == null) {
            str = "";
        }
        sb2.append(str);
        sb2.append((String) listM93879P0.get(1));
        String string = sb2.toString();
        SpannableString spannableString = new SpannableString(string);
        int length = ((String) listM93879P0.get(0)).length();
        String str2 = c4889e.f23246c;
        int length2 = (str2 != null ? str2.length() : 0) + length;
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(this.f31679b.mo26157a(this.f31678a, C4662R.dimen.navi_dimens_19dp));
        AbsoluteSizeSpan absoluteSizeSpan2 = new AbsoluteSizeSpan(this.f31679b.mo26157a(this.f31678a, C4662R.dimen.nsdk_rg_parking_rec_panel_normal_text_size));
        spannableString.setSpan(absoluteSizeSpan, length, length2, 33);
        spannableString.setSpan(absoluteSizeSpan2, 0, length, 33);
        spannableString.setSpan(absoluteSizeSpan2, length2, string.length(), 33);
        spannableString.setSpan(new StyleSpan(1), length, length2, 33);
        TextView textView2 = this.f31680c;
        if (textView2 == null) {
            return;
        }
        textView2.setText(spannableString);
    }

    public /* synthetic */ C6700l(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }
}
