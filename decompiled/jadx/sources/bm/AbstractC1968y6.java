package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.y6 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1968y6 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f9102A;

    /* JADX INFO: renamed from: B */
    public final ImageView f9103B;

    /* JADX INFO: renamed from: C */
    public final TextView f9104C;

    /* JADX INFO: renamed from: D */
    public final TextView f9105D;

    /* JADX INFO: renamed from: E */
    public final ImageView f9106E;

    /* JADX INFO: renamed from: F */
    public final ImageView f9107F;

    /* JADX INFO: renamed from: G */
    public final TextView f9108G;

    /* JADX INFO: renamed from: H */
    public final TextView f9109H;

    /* JADX INFO: renamed from: I */
    public final CardView f9110I;

    /* JADX INFO: renamed from: J */
    public final CardView f9111J;

    public AbstractC1968y6(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, ImageView imageView3, ImageView imageView4, TextView textView3, TextView textView4, CardView cardView, CardView cardView2) {
        super(obj, view, i10);
        this.f9102A = imageView;
        this.f9103B = imageView2;
        this.f9104C = textView;
        this.f9105D = textView2;
        this.f9106E = imageView3;
        this.f9107F = imageView4;
        this.f9108G = textView3;
        this.f9109H = textView4;
        this.f9110I = cardView;
        this.f9111J = cardView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1968y6 m8536O(View view) {
        return m8537P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1968y6 m8537P(View view, Object obj) {
        return (AbstractC1968y6) AbstractC0901o.m4532i(obj, view, R.layout.home_double_card_layout);
    }
}
