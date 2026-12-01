package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RangeProgressBar;

/* JADX INFO: renamed from: bm.g7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1730g7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f7978A;

    /* JADX INFO: renamed from: B */
    public final TextView f7979B;

    /* JADX INFO: renamed from: C */
    public final ImageView f7980C;

    /* JADX INFO: renamed from: D */
    public final RangeProgressBar f7981D;

    /* JADX INFO: renamed from: E */
    public final CardView f7982E;

    public AbstractC1730g7(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, RangeProgressBar rangeProgressBar, CardView cardView) {
        super(obj, view, i10);
        this.f7978A = textView;
        this.f7979B = textView2;
        this.f7980C = imageView;
        this.f7981D = rangeProgressBar;
        this.f7982E = cardView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1730g7 m8394O(View view) {
        return m8395P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1730g7 m8395P(View view, Object obj) {
        return (AbstractC1730g7) AbstractC0901o.m4532i(obj, view, R.layout.home_rectangle_card);
    }
}
