package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.c7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1674c7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f7622A;

    /* JADX INFO: renamed from: B */
    public final ImageView f7623B;

    /* JADX INFO: renamed from: C */
    public final CardView f7624C;

    /* JADX INFO: renamed from: D */
    public final TextView f7625D;

    public AbstractC1674c7(Object obj, View view, int i10, TextView textView, ImageView imageView, CardView cardView, TextView textView2) {
        super(obj, view, i10);
        this.f7622A = textView;
        this.f7623B = imageView;
        this.f7624C = cardView;
        this.f7625D = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1674c7 m8360O(View view) {
        return m8361P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1674c7 m8361P(View view, Object obj) {
        return (AbstractC1674c7) AbstractC0901o.m4532i(obj, view, R.layout.home_menstrual_period_card);
    }
}
