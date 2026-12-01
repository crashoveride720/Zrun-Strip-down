package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C6696h extends BNLinearLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final TextView f31669a;

    /* JADX INFO: renamed from: b */
    private final ImageView f31670b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6696h(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        setOrientation(1);
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_more, this, str);
        this.f31669a = (TextView) findViewById(C4662R.id.bnav_dest_rec_it_text);
        this.f31670b = (ImageView) findViewById(C4662R.id.bnav_dest_rec_it_left_drawable);
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        TextView textView;
        c4889e.getClass();
        if (c4889e.f23245b.length() <= 0 || (textView = this.f31669a) == null) {
            return;
        }
        textView.setText(c4889e.f23245b);
    }

    public /* synthetic */ C6696h(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }
}
