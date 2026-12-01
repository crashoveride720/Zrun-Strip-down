package com.baidu.navisdk.p159ui.chargelist.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.p159ui.chargelist.C6658d;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6659a;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeListHeadLocation extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    private ImageView f31606a;

    /* JADX INFO: renamed from: b */
    private TextView f31607b;

    public /* synthetic */ ChargeListHeadLocation(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.bnav_layout_charge_list_location_head, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.charge_list_head_location_img);
        viewFindViewById.getClass();
        this.f31606a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_head_info);
        viewFindViewById2.getClass();
        this.f31607b = (TextView) viewFindViewById2;
    }

    /* JADX INFO: renamed from: a */
    public final void m33683a(boolean z10, AbstractC4903i abstractC4903i) {
        abstractC4903i.getClass();
        if (z10) {
            setVisibility(8);
            return;
        }
        ImageView imageView = null;
        if (!(abstractC4903i instanceof C6662d)) {
            if (abstractC4903i instanceof C6659a) {
                TextView textView = this.f31607b;
                if (textView == null) {
                    C15526s.m79949m("headInfo");
                    textView = null;
                }
                C6659a c6659a = (C6659a) abstractC4903i;
                textView.setText(c6659a.m33546i());
                ImageView imageView2 = this.f31606a;
                if (imageView2 == null) {
                    C15526s.m79949m("locationImg");
                } else {
                    imageView = imageView2;
                }
                imageView.setBackgroundResource(C6658d.f31480a.m33540a(abstractC4903i.mo22360a()));
                setVisibility(TextUtils.isEmpty(c6659a.m33546i()) ? 8 : 0);
                return;
            }
            return;
        }
        int iMo22364d = abstractC4903i.mo22364d();
        if (iMo22364d == 0 || iMo22364d == 2 || iMo22364d == 3) {
            TextView textView2 = this.f31607b;
            if (textView2 == null) {
                C15526s.m79949m("headInfo");
                textView2 = null;
            }
            textView2.setText(((C6662d) abstractC4903i).m33562o());
            ImageView imageView3 = this.f31606a;
            if (imageView3 == null) {
                C15526s.m79949m("locationImg");
            } else {
                imageView = imageView3;
            }
            imageView.setBackgroundResource(C6658d.f31480a.m33540a(abstractC4903i.mo22360a()));
            setVisibility(0);
        }
        setVisibility(TextUtils.isEmpty(((C6662d) abstractC4903i).m33562o()) ? 8 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListHeadLocation(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListHeadLocation(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeListHeadLocation(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        initView();
    }
}
