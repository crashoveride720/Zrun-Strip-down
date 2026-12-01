package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6691c extends BNLinearLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final TextView f31647a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6691c(String str, InterfaceC6638b interfaceC6638b, boolean z10, Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        interfaceC6638b.getClass();
        context.getClass();
        interfaceC6638b.mo26158a(context, z10 ? C4662R.layout.nsdk_layou_dest_rec_element_blue_point_text_pro_nav : C4662R.layout.nsdk_layou_dest_rec_element_blue_point_text_befor_nav, this, str);
        setOrientation(0);
        this.f31647a = (TextView) findViewById(C4662R.id.text);
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        c4889e.getClass();
        TextView textView = this.f31647a;
        if (textView == null) {
            return;
        }
        textView.setText(c4889e.f23245b);
    }

    public /* synthetic */ C6691c(String str, InterfaceC6638b interfaceC6638b, boolean z10, Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(str, interfaceC6638b, z10, context, (i11 & 16) != 0 ? null : attributeSet, (i11 & 32) != 0 ? 0 : i10);
    }
}
