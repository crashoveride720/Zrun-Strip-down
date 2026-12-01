package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import com.google.android.material.R$animator;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.Map;
import p333ff.C13677h;
import p333ff.C13679j;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* JADX INFO: renamed from: i */
    public Map<View, Integer> f63951i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: L */
    public boolean mo61553L(View view, View view2, boolean z10, boolean z11) {
        m61579k0(view2, z10);
        return super.mo61553L(view, view2, z10, z11);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* JADX INFO: renamed from: i0 */
    public FabTransformationBehavior.C10545e mo61576i0(Context context, boolean z10) {
        int i10 = z10 ? R$animator.mtrl_fab_transformation_sheet_expand_spec : R$animator.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.C10545e c10545e = new FabTransformationBehavior.C10545e();
        c10545e.f63944a = C13677h.m73000c(context, i10);
        c10545e.f63945b = new C13679j(17, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        return c10545e;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m61579k0(View view, boolean z10) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                this.f63951i = new HashMap(childCount);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                boolean z11 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0737f) && (((CoordinatorLayout.C0737f) childAt.getLayoutParams()).m3738f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z11) {
                    Map<View, Integer> map = this.f63951i;
                    if (z10) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        C0762c1.m4037x0(childAt, 4);
                    } else if (map != null && map.containsKey(childAt)) {
                        C0762c1.m4037x0(childAt, this.f63951i.get(childAt).intValue());
                    }
                }
            }
            if (z10) {
                return;
            }
            this.f63951i = null;
        }
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
