package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.viewpager2.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1275a {

    /* JADX INFO: renamed from: b */
    public static final ViewGroup.MarginLayoutParams f5951b;

    /* JADX INFO: renamed from: a */
    public LinearLayoutManager f5952a;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.a$a */
    public class a implements Comparator<int[]> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f5951b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public C1275a(LinearLayoutManager linearLayoutManager) {
        this.f5952a = linearLayoutManager;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6766c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (m6766c(viewGroup.getChildAt(i10))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6767a() {
        int top;
        int i10;
        int bottom;
        int i11;
        int childCount = this.f5952a.getChildCount();
        if (childCount == 0) {
            return true;
        }
        boolean z10 = this.f5952a.getOrientation() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = this.f5952a.getChildAt(i12);
            if (childAt == null) {
                C18248r0.m88772a("null view contained in the view hierarchy");
                return false;
            }
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f5951b;
            int[] iArr2 = iArr[i12];
            if (z10) {
                top = childAt.getLeft();
                i10 = marginLayoutParams.leftMargin;
            } else {
                top = childAt.getTop();
                i10 = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i10;
            int[] iArr3 = iArr[i12];
            if (z10) {
                bottom = childAt.getRight();
                i11 = marginLayoutParams.rightMargin;
            } else {
                bottom = childAt.getBottom();
                i11 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i11;
        }
        Arrays.sort(iArr, new a());
        for (int i13 = 1; i13 < childCount; i13++) {
            if (iArr[i13 - 1][1] != iArr[i13][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i14 = iArr4[1];
        int i15 = iArr4[0];
        return i15 <= 0 && iArr[childCount - 1][1] >= i14 - i15;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6768b() {
        int childCount = this.f5952a.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m6766c(this.f5952a.getChildAt(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m6769d() {
        return (!m6767a() || this.f5952a.getChildCount() <= 1) && m6768b();
    }
}
