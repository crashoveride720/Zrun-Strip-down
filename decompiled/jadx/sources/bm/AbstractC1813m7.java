package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2261h0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.m7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1813m7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8413A;

    /* JADX INFO: renamed from: B */
    public final TextView f8414B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8415C;

    /* JADX INFO: renamed from: D */
    public final CardView f8416D;

    /* JADX INFO: renamed from: E */
    public C2261h0 f8417E;

    public AbstractC1813m7(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, CardView cardView) {
        super(obj, view, i10);
        this.f8413A = textView;
        this.f8414B = textView2;
        this.f8415C = imageView;
        this.f8416D = cardView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1813m7 m8441O(View view) {
        return m8442P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1813m7 m8442P(View view, Object obj) {
        return (AbstractC1813m7) AbstractC0901o.m4532i(obj, view, R.layout.home_temp_card);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8443Q(C2261h0 c2261h0);
}
