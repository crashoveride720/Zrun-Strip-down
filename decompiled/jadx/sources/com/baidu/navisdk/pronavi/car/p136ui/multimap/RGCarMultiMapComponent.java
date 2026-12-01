package com.baidu.navisdk.pronavi.car.p136ui.multimap;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.multimap.C6241a;
import com.baidu.navisdk.pronavi.p154ui.multimap.RGMultiMapComponent;

/* JADX INFO: loaded from: classes2.dex */
public final class RGCarMultiMapComponent extends RGMultiMapComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RGCarMultiMapComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
        contextMo20774a.getClass();
        m30492a(new C6241a(contextMo20774a, C4662R.drawable.nsdk_rg_hd_view_shadow, C4662R.drawable.nsdk_rg_map_view_land_shadow));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.RGMultiMapComponent
    /* JADX INFO: renamed from: N */
    public void mo26221N() {
        ViewGroup viewGroupM30491M = m30491M();
        ViewGroup.LayoutParams layoutParams = viewGroupM30491M != null ? viewGroupM30491M.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.width = m30490L().mo27608d(false);
            layoutParams2.height = m30490L().mo27601a(false);
            layoutParams2.gravity = 8388691;
            layoutParams2.bottomMargin = m30490L().mo27610f();
            layoutParams2.topMargin = 0;
            layoutParams2.leftMargin = m30490L().mo27607d();
            ViewGroup viewGroupM30491M2 = m30491M();
            if (viewGroupM30491M2 != null) {
                viewGroupM30491M2.setBackgroundResource(m30490L().mo27606c(false));
            }
            ViewGroup viewGroupM30491M3 = m30491M();
            if (viewGroupM30491M3 != null) {
                viewGroupM30491M3.requestLayout();
            }
        }
    }
}
