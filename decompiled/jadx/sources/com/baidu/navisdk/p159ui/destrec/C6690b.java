package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.util.C7080b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C6690b extends AppCompatTextView implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6638b f31645a;

    /* JADX INFO: renamed from: b */
    private final int f31646b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6690b(String str, InterfaceC6638b interfaceC6638b, int i10, boolean z10, Context context, AttributeSet attributeSet, int i11) {
        int iMo26156a;
        int iMo26156a2;
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        this.f31645a = interfaceC6638b;
        this.f31646b = i10;
        if (z10) {
            iMo26156a = interfaceC6638b.mo26157a(str, C4662R.dimen.navi_dimens_3dp);
            iMo26156a2 = interfaceC6638b.mo26157a(str, C4662R.dimen.navi_dimens_11dp);
        } else {
            iMo26156a = interfaceC6638b.mo26156a(3);
            iMo26156a2 = interfaceC6638b.mo26156a(11);
        }
        setPadding(iMo26156a, 0, iMo26156a, 0);
        setTextSize(0, iMo26156a2);
        m33711b(i10, z10);
        m33710a(i10, z10);
        setIncludeFontPadding(false);
        setGravity(16);
    }

    /* JADX INFO: renamed from: a */
    private final void m33710a(int i10, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = C4662R.drawable.nsdk_drawable_dest_rec_element_green_bg;
        } else if (i10 != 3) {
            i11 = i10 != 16 ? C4662R.drawable.nsdk_drawable_dest_rec_element_blue_bg : C4662R.drawable.nsdk_drawable_dest_rec_element_orange_bg;
        } else {
            i11 = C4662R.drawable.nsdk_drawable_dest_rec_element_gray_bg;
        }
        if (z10) {
            this.f31645a.mo26164a((View) this, i11);
        } else {
            setBackground(C7080b.m37802c(i11, true));
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m33711b(int i10, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = C4662R.color.nsdk_color_dest_rec_element_text_green;
        } else if (i10 != 3) {
            i11 = i10 != 16 ? C4662R.color.nsdk_color_dest_rec_element_text_blue : C4662R.color.nsdk_color_dest_rec_element_text_orange;
        } else {
            i11 = C4662R.color.nsdk_color_dest_rec_element_text_gray;
        }
        if (z10) {
            this.f31645a.mo26167a((TextView) this, i11);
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

    public /* synthetic */ C6690b(String str, InterfaceC6638b interfaceC6638b, int i10, boolean z10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, z10, context, (i12 & 32) != 0 ? null : attributeSet, (i12 & 64) != 0 ? 16842884 : i11);
    }
}
