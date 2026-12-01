package bm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.u9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1919u9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8868A;

    /* JADX INFO: renamed from: B */
    public final FrameLayout f8869B;

    public AbstractC1919u9(Object obj, View view, int i10, ImageView imageView, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.f8868A = imageView;
        this.f8869B = frameLayout;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1919u9 m8513O(View view) {
        return m8514P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1919u9 m8514P(View view, Object obj) {
        return (AbstractC1919u9) AbstractC0901o.m4532i(obj, view, R.layout.item_head_badge);
    }
}
