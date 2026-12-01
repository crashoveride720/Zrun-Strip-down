package gf;

import android.content.Context;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.navigation.AbstractC10427c;

/* JADX INFO: renamed from: gf.a */
/* JADX INFO: loaded from: classes4.dex */
public class C13945a extends AbstractC10427c {
    public C13945a(Context context) {
        super(context);
    }

    @Override // com.google.android.material.navigation.AbstractC10427c
    public int getItemDefaultMarginResId() {
        return R$dimen.design_bottom_navigation_margin;
    }

    @Override // com.google.android.material.navigation.AbstractC10427c
    public int getItemLayoutResId() {
        return R$layout.design_bottom_navigation_item;
    }
}
