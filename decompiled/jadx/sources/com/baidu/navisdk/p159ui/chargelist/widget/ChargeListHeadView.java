package com.baidu.navisdk.p159ui.chargelist.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.chargelist.C6658d;
import com.baidu.navisdk.p159ui.chargelist.C6663e;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeListHeadView extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    public ChargeListItemView f31608a;

    /* JADX INFO: renamed from: b */
    private ChargeListHeadLocation f31609b;

    public /* synthetic */ ChargeListHeadView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m33685b(int i10) {
        return i10 == 2;
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.bnav_layout_charge_list_view_head, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.charge_list_head_location_container);
        viewFindViewById.getClass();
        this.f31609b = (ChargeListHeadLocation) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_head_item);
        viewFindViewById2.getClass();
        setChargeListItemView((ChargeListItemView) viewFindViewById2);
    }

    /* JADX INFO: renamed from: a */
    public final void m33686a(int i10, C6662d c6662d) {
        c6662d.getClass();
        C6663e.f31518a.m33571a(this, m33685b(i10), C6658d.m33539a(C6658d.f31480a, 1, c6662d.mo22360a(), false, 4, null));
        getChargeListItemView().m33699a(i10, c6662d);
        ChargeListHeadLocation chargeListHeadLocation = this.f31609b;
        if (chargeListHeadLocation == null) {
            C15526s.m79949m("listHeadLocationContainer");
            chargeListHeadLocation = null;
        }
        chargeListHeadLocation.m33683a(m33684a(i10), c6662d);
    }

    public final ChargeListItemView getChargeListItemView() {
        ChargeListItemView chargeListItemView = this.f31608a;
        if (chargeListItemView != null) {
            return chargeListItemView;
        }
        C15526s.m79949m("chargeListItemView");
        return null;
    }

    public final void setChargeListItemView(ChargeListItemView chargeListItemView) {
        chargeListItemView.getClass();
        this.f31608a = chargeListItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListHeadView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeListHeadView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        initView();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m33684a(int i10) {
        return i10 == 2;
    }
}
