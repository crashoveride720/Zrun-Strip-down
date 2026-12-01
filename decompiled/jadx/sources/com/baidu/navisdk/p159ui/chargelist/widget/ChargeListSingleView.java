package com.baidu.navisdk.p159ui.chargelist.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.p159ui.chargelist.C6658d;
import com.baidu.navisdk.p159ui.chargelist.C6663e;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6659a;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeListSingleView extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    public ChargeListItemView f31623a;

    /* JADX INFO: renamed from: b */
    private ChargeListHeadLocation f31624b;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f31625c;

    /* JADX INFO: renamed from: d */
    private TextView f31626d;

    public /* synthetic */ ChargeListSingleView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m33701b(int i10) {
        return i10 == 2;
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.bnav_layout_charge_list_single, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.charge_list_single_head_location_container);
        viewFindViewById.getClass();
        this.f31624b = (ChargeListHeadLocation) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_single_item);
        viewFindViewById2.getClass();
        setChargeListItemView((ChargeListItemView) viewFindViewById2);
        View viewFindViewById3 = findViewById(C4662R.id.charge_list_bubble_container);
        viewFindViewById3.getClass();
        this.f31625c = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.charge_list_other_des);
        viewFindViewById4.getClass();
        this.f31626d = (TextView) viewFindViewById4;
    }

    /* JADX INFO: renamed from: a */
    public final void m33702a(int i10, AbstractC4903i abstractC4903i) {
        int iMo22360a;
        abstractC4903i.getClass();
        int iMo22364d = abstractC4903i.mo22364d();
        RelativeLayout relativeLayout = null;
        int i11 = 0;
        if (iMo22364d != 0) {
            if (iMo22364d != 1) {
                if ((iMo22364d == 2 || iMo22364d == 3) && (abstractC4903i instanceof C6659a)) {
                    int iMo22360a2 = abstractC4903i.mo22360a();
                    C6659a c6659a = (C6659a) abstractC4903i;
                    int size = c6659a.m33545h().size();
                    TextView textView = this.f31626d;
                    if (size > 0) {
                        if (textView == null) {
                            C15526s.m79949m("des");
                            textView = null;
                        }
                        textView.setText(c6659a.m33545h().get(0));
                    } else {
                        if (textView == null) {
                            C15526s.m79949m("des");
                            textView = null;
                        }
                        textView.setText("");
                    }
                    C6663e c6663e = C6663e.f31518a;
                    TextView textView2 = this.f31626d;
                    if (textView2 == null) {
                        C15526s.m79949m("des");
                        textView2 = null;
                    }
                    c6663e.m33572a(textView2, m33701b(i10), C6658d.f31480a.m33544c(iMo22364d));
                    getChargeListItemView().setVisibility(8);
                    RelativeLayout relativeLayout2 = this.f31625c;
                    if (relativeLayout2 == null) {
                        C15526s.m79949m("listBubbleContainer");
                        relativeLayout2 = null;
                    }
                    relativeLayout2.setVisibility(0);
                    ChargeListHeadLocation chargeListHeadLocation = this.f31624b;
                    if (chargeListHeadLocation == null) {
                        C15526s.m79949m("listHeadLocationContainer");
                        chargeListHeadLocation = null;
                    }
                    chargeListHeadLocation.m33683a(m33700a(i10), abstractC4903i);
                    i11 = iMo22360a2;
                }
            } else if (abstractC4903i instanceof C6662d) {
                iMo22360a = abstractC4903i.mo22360a();
                getChargeListItemView().setVisibility(0);
                RelativeLayout relativeLayout3 = this.f31625c;
                if (relativeLayout3 == null) {
                    C15526s.m79949m("listBubbleContainer");
                    relativeLayout3 = null;
                }
                relativeLayout3.setVisibility(8);
                ChargeListHeadLocation chargeListHeadLocation2 = this.f31624b;
                if (chargeListHeadLocation2 == null) {
                    C15526s.m79949m("listHeadLocationContainer");
                    chargeListHeadLocation2 = null;
                }
                chargeListHeadLocation2.setVisibility(8);
                getChargeListItemView().m33699a(i10, (C6662d) abstractC4903i);
                i11 = iMo22360a;
            }
        } else if (abstractC4903i instanceof C6662d) {
            iMo22360a = abstractC4903i.mo22360a();
            getChargeListItemView().setVisibility(0);
            RelativeLayout relativeLayout4 = this.f31625c;
            if (relativeLayout4 == null) {
                C15526s.m79949m("listBubbleContainer");
                relativeLayout4 = null;
            }
            relativeLayout4.setVisibility(8);
            ChargeListHeadLocation chargeListHeadLocation3 = this.f31624b;
            if (chargeListHeadLocation3 == null) {
                C15526s.m79949m("listHeadLocationContainer");
                chargeListHeadLocation3 = null;
            }
            chargeListHeadLocation3.m33683a(m33700a(i10), abstractC4903i);
            getChargeListItemView().m33699a(i10, (C6662d) abstractC4903i);
            i11 = iMo22360a;
        }
        C6663e c6663e2 = C6663e.f31518a;
        c6663e2.m33571a(this, m33701b(i10), C6658d.f31480a.m33543b(i11, abstractC4903i.mo22364d(), m33700a(i10)));
        RelativeLayout relativeLayout5 = this.f31625c;
        if (relativeLayout5 == null) {
            C15526s.m79949m("listBubbleContainer");
        } else {
            relativeLayout = relativeLayout5;
        }
        c6663e2.m33571a(relativeLayout, m33701b(i10), C4662R.drawable.bnav_energy_item_normal_radius_bg);
    }

    public final ChargeListItemView getChargeListItemView() {
        ChargeListItemView chargeListItemView = this.f31623a;
        if (chargeListItemView != null) {
            return chargeListItemView;
        }
        C15526s.m79949m("chargeListItemView");
        return null;
    }

    public final void setChargeListItemView(ChargeListItemView chargeListItemView) {
        chargeListItemView.getClass();
        this.f31623a = chargeListItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListSingleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListSingleView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeListSingleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        initView();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m33700a(int i10) {
        return i10 == 2;
    }
}
