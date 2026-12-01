package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2255f0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.e7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1702e7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f7812A;

    /* JADX INFO: renamed from: B */
    public final TextView f7813B;

    /* JADX INFO: renamed from: C */
    public final ImageView f7814C;

    /* JADX INFO: renamed from: D */
    public final CardView f7815D;

    /* JADX INFO: renamed from: E */
    public C2255f0 f7816E;

    public AbstractC1702e7(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, CardView cardView) {
        super(obj, view, i10);
        this.f7812A = textView;
        this.f7813B = textView2;
        this.f7814C = imageView;
        this.f7815D = cardView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1702e7 m8375O(View view) {
        return m8376P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1702e7 m8376P(View view, Object obj) {
        return (AbstractC1702e7) AbstractC0901o.m4532i(obj, view, R.layout.home_met_card);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8377Q(C2255f0 c2255f0);
}
