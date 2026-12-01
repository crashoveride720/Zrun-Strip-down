package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.graphics.Color;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C6699k extends BNRelativeLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6638b f31675a;

    /* JADX INFO: renamed from: b */
    private final TextView f31676b;

    /* JADX INFO: renamed from: c */
    private final ImageView f31677c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6699k(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31675a = interfaceC6638b;
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_round_white_bg_text, this, str);
        TextView textView = (TextView) findViewById(C4662R.id.text);
        this.f31676b = textView;
        this.f31677c = (ImageView) findViewById(C4662R.id.icon);
        TextPaint paint = textView != null ? textView.getPaint() : null;
        if (paint == null) {
            return;
        }
        paint.setFakeBoldText(true);
    }

    /* JADX INFO: renamed from: a */
    private final void m33727a(ImageView imageView, String str) {
        if (imageView == null || str == null || str.length() == 0) {
            if (imageView != null) {
                imageView.setImageDrawable(null);
            }
        } else {
            imageView.setVisibility(0);
            if (C15526s.m79938b(str, "0")) {
                this.f31675a.mo26166a(imageView, C4662R.drawable.nsdk_drawable_dest_rec_element_blue_navi_icon);
            } else {
                imageView.setImageDrawable(null);
                imageView.setVisibility(8);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        c4889e.getClass();
        m33727a(this.f31677c, c4889e.f23246c);
        m33728a(this.f31676b, c4889e.f23245b, c4889e.f23246c);
        this.f31675a.mo26164a(this, C4662R.drawable.bnav_rg_parking_item_white_bg);
    }

    /* JADX INFO: renamed from: a */
    private final void m33728a(TextView textView, String str, String str2) {
        if (textView == null) {
            return;
        }
        textView.setText(str);
        if (str2 == null || str2.length() == 0) {
            return;
        }
        if (C15526s.m79938b(str2, "0")) {
            textView.setTextColor(Color.parseColor("#3377FF"));
        } else {
            textView.setTextColor(Color.parseColor("#3377FF"));
        }
    }

    public /* synthetic */ C6699k(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }
}
