package bm;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.u7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1917u7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8866A;

    public AbstractC1917u7(Object obj, View view, int i10, ImageView imageView) {
        super(obj, view, i10);
        this.f8866A = imageView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1917u7 m8509O(View view) {
        return m8510P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1917u7 m8510P(View view, Object obj) {
        return (AbstractC1917u7) AbstractC0901o.m4532i(obj, view, R.layout.item_ai_result);
    }
}
