package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C6693e extends ConstraintLayout implements InterfaceC6701m {

    /* JADX INFO: renamed from: a */
    private final TextView f31655a;

    /* JADX INFO: renamed from: b */
    private final TextView f31656b;

    /* JADX INFO: renamed from: c */
    private final ImageView f31657c;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6693e(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        interfaceC6638b.getClass();
        context.getClass();
        interfaceC6638b.mo26158a(context, C4662R.layout.nsdk_layout_dest_rec_element_full_state_view, this, str);
        this.f31655a = (TextView) findViewById(C4662R.id.bnav_dest_rec_element_small_text);
        this.f31656b = (TextView) findViewById(C4662R.id.bnav_dest_rec_element_big_text);
        this.f31657c = (ImageView) findViewById(C4662R.id.bnav_dest_rec_it_left_drawable);
    }

    @Override // com.baidu.navisdk.p159ui.destrec.InterfaceC6701m
    /* JADX INFO: renamed from: a */
    public void mo33709a(C4889e c4889e) {
        c4889e.getClass();
        List listM93879P0 = C19614g0.m93879P0(c4889e.f23245b, new String[]{"%s"}, false, 0, 6, null);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DestRecFullStateView", "data=" + c4889e + ", list=" + listM93879P0);
        }
        if (listM93879P0.size() >= 2) {
            TextView textView = this.f31655a;
            if (textView != null) {
                textView.setText((CharSequence) listM93879P0.get(1));
            }
            TextView textView2 = this.f31656b;
            if (textView2 == null) {
                return;
            }
            String str = c4889e.f23246c;
            if (str == null) {
                str = "";
            }
            textView2.setText(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C6693e(String str, InterfaceC6638b interfaceC6638b, int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(str, interfaceC6638b, i10, context, (i12 & 16) != 0 ? null : attributeSet, (i12 & 32) != 0 ? 0 : i11);
    }
}
