package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2258g0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.k7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1786k7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8280A;

    /* JADX INFO: renamed from: B */
    public final TextView f8281B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8282C;

    /* JADX INFO: renamed from: D */
    public final CardView f8283D;

    /* JADX INFO: renamed from: E */
    public C2258g0 f8284E;

    public AbstractC1786k7(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, CardView cardView) {
        super(obj, view, i10);
        this.f8280A = textView;
        this.f8281B = textView2;
        this.f8282C = imageView;
        this.f8283D = cardView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1786k7 m8422O(View view) {
        return m8423P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1786k7 m8423P(View view, Object obj) {
        return (AbstractC1786k7) AbstractC0901o.m4532i(obj, view, R.layout.home_stress_card);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8424Q(C2258g0 c2258g0);
}
