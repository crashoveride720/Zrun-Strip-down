package gf;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0536e;
import androidx.core.view.C0762c1;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.material.R$dimen;
import com.google.android.material.navigation.AbstractC10427c;
import com.google.android.material.navigation.AbstractC10429e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: gf.b */
/* JADX INFO: loaded from: classes4.dex */
public class C13946b extends AbstractC10429e {

    /* JADX INFO: renamed from: H */
    public final int f77386H;

    /* JADX INFO: renamed from: I */
    public final int f77387I;

    /* JADX INFO: renamed from: J */
    public final int f77388J;

    /* JADX INFO: renamed from: K */
    public final int f77389K;

    /* JADX INFO: renamed from: L */
    public boolean f77390L;

    /* JADX INFO: renamed from: M */
    public final List<Integer> f77391M;

    public C13946b(Context context) {
        super(context);
        this.f77391M = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f77386H = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_max_width);
        this.f77387I = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_min_width);
        this.f77388J = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_max_width);
        this.f77389K = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_min_width);
    }

    @Override // com.google.android.material.navigation.AbstractC10429e
    /* JADX INFO: renamed from: g */
    public AbstractC10427c mo60867g(Context context) {
        return new C13945a(context);
    }

    /* JADX INFO: renamed from: n */
    public boolean m73777n() {
        return this.f77390L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                if (C0762c1.m3952A(this) == 1) {
                    int i17 = i14 - measuredWidth;
                    childAt.layout(i17 - childAt.getMeasuredWidth(), 0, i17, i15);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i15);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        C0536e menu = getMenu();
        int size = View.MeasureSpec.getSize(i10);
        int size2 = menu.m2148G().size();
        int childCount = getChildCount();
        this.f77391M.clear();
        int size3 = View.MeasureSpec.getSize(i11);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, MemoryConstants.f12967GB);
        if (m60868h(getLabelVisibilityMode(), size2) && m73777n()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int iMax = this.f77389K;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f77388J, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i14 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f77387I * i14), Math.min(iMax, this.f77388J));
            int i15 = size - iMin;
            int iMin2 = Math.min(i15 / (i14 != 0 ? i14 : 1), this.f77386H);
            int i16 = i15 - (i14 * iMin2);
            int i17 = 0;
            while (i17 < childCount) {
                if (getChildAt(i17).getVisibility() != 8) {
                    i13 = i17 == getSelectedItemPosition() ? iMin : iMin2;
                    if (i16 > 0) {
                        i13++;
                        i16--;
                    }
                } else {
                    i13 = 0;
                }
                this.f77391M.add(Integer.valueOf(i13));
                i17++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), this.f77388J);
            int i18 = size - (size2 * iMin3);
            for (int i19 = 0; i19 < childCount; i19++) {
                if (getChildAt(i19).getVisibility() == 8) {
                    i12 = 0;
                } else if (i18 > 0) {
                    i12 = iMin3 + 1;
                    i18--;
                } else {
                    i12 = iMin3;
                }
                this.f77391M.add(Integer.valueOf(i12));
            }
        }
        int measuredWidth = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f77391M.get(i20).intValue(), MemoryConstants.f12967GB), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(measuredWidth, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        this.f77390L = z10;
    }
}
