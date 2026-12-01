package bm;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.y9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1971y9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ConstraintLayout f9118A;

    /* JADX INFO: renamed from: B */
    public final TextView f9119B;

    /* JADX INFO: renamed from: C */
    public final TextView f9120C;

    public AbstractC1971y9(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f9118A = constraintLayout;
        this.f9119B = textView;
        this.f9120C = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1971y9 m8542O(View view) {
        return m8543P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1971y9 m8543P(View view, Object obj) {
        return (AbstractC1971y9) AbstractC0901o.m4532i(obj, view, R.layout.item_info_setting);
    }
}
