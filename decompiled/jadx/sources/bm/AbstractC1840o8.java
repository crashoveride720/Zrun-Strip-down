package bm;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.o8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1840o8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final View f8532A;

    /* JADX INFO: renamed from: B */
    public final FrameLayout f8533B;

    /* JADX INFO: renamed from: C */
    public final View f8534C;

    /* JADX INFO: renamed from: D */
    public Boolean f8535D;

    public AbstractC1840o8(Object obj, View view, int i10, View view2, FrameLayout frameLayout, View view3) {
        super(obj, view, i10);
        this.f8532A = view2;
        this.f8533B = frameLayout;
        this.f8534C = view3;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1840o8 m8461O(View view) {
        return m8462P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1840o8 m8462P(View view, Object obj) {
        return (AbstractC1840o8) AbstractC0901o.m4532i(obj, view, R.layout.item_color_selector);
    }
}
