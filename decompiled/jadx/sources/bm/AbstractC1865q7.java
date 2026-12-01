package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2264i0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.q7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1865q7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8635A;

    /* JADX INFO: renamed from: B */
    public final TextView f8636B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8637C;

    /* JADX INFO: renamed from: D */
    public final CardView f8638D;

    /* JADX INFO: renamed from: E */
    public C2264i0 f8639E;

    public AbstractC1865q7(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, CardView cardView) {
        super(obj, view, i10);
        this.f8635A = textView;
        this.f8636B = textView2;
        this.f8637C = imageView;
        this.f8638D = cardView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1865q7 m8477O(View view) {
        return m8478P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1865q7 m8478P(View view, Object obj) {
        return (AbstractC1865q7) AbstractC0901o.m4532i(obj, view, R.layout.home_uric_acid_card);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8479Q(C2264i0 c2264i0);
}
