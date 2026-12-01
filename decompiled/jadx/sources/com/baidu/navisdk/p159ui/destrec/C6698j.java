package com.baidu.navisdk.p159ui.destrec;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C6698j extends ConstraintLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final int f31672a;

    /* JADX INFO: renamed from: b */
    private final ImageView f31673b;

    /* JADX INFO: renamed from: c */
    private final TextView f31674c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6698j(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31672a = i10;
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_button_view, this, str);
        this.f31673b = (ImageView) findViewById(C4662R.id.iv_icon);
        TextView textView = (TextView) findViewById(C4662R.id.tv_tips);
        this.f31674c = textView;
        textView.setTextColor(m33726b(i10));
    }

    /* JADX INFO: renamed from: b */
    private final int m33726b(int i10) {
        return C7080b.m37796b(i10 == 30 ? C4662R.color.nsdk_dest_rec_operate_button_red_text_color : C4662R.color.nsdk_dest_rec_operate_button_green_text_color);
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        c4889e.getClass();
        ImageView imageView = this.f31673b;
        if (imageView != null) {
            ComponentCallbacks2C8200b.m43549u(getContext()).m43646o(c4889e.f23246c).m71603Z(m33725a(c4889e.f23244a)).m71621k(m33725a(c4889e.f23244a)).m43606D0(imageView);
        }
        TextView textView = this.f31674c;
        if (textView == null) {
            return;
        }
        textView.setText(c4889e.f23245b);
    }

    public /* synthetic */ C6698j(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? R.attr.textViewStyle : i11);
    }

    /* JADX INFO: renamed from: a */
    private final int m33725a(int i10) {
        if (i10 == 30) {
            return C4662R.drawable.nsdk_drawable_dest_rec_go_charge_red_icon;
        }
        return C4662R.drawable.nsdk_drawable_dest_rec_go_charge_green_icon;
    }
}
