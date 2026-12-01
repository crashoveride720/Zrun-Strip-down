package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.util.C7080b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C6697i extends AppCompatTextView implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6638b f31671a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6697i(String str, InterfaceC6638b interfaceC6638b, int i10, boolean z10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31671a = interfaceC6638b;
        setIncludeFontPadding(false);
        setGravity(16);
        setTextSize(0, z10 ? interfaceC6638b.mo26157a(str, C4662R.dimen.navi_dimens_12dp) : interfaceC6638b.mo26156a(12));
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        m33724a(i10, z10);
        setTag(C4662R.id.id_flow_layout_is_reduce_width_to_show, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    private final void m33724a(int i10, boolean z10) {
        int i11 = C4662R.color.nsdk_color_dest_rec_element_text_black;
        if (i10 == 15) {
            i11 = C4662R.color.nsdk_color_dest_rec_element_text_gray;
        }
        if (z10) {
            this.f31671a.mo26167a((TextView) this, i11);
        } else {
            setTextColor(C7080b.m37778a(i11, true));
        }
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        c4889e.getClass();
        setText(Html.fromHtml(c4889e.f23245b));
    }

    public /* synthetic */ C6697i(String str, InterfaceC6638b interfaceC6638b, int i10, boolean z10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, z10, context, (i12 & 32) != 0 ? null : attributeSet, (i12 & 64) != 0 ? 16842884 : i11);
    }
}
