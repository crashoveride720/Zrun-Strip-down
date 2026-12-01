package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2249d0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.w6 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1942w6 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final CardView f8981A;

    /* JADX INFO: renamed from: B */
    public final CardView f8982B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8983C;

    /* JADX INFO: renamed from: D */
    public final ImageView f8984D;

    /* JADX INFO: renamed from: E */
    public final TextView f8985E;

    /* JADX INFO: renamed from: F */
    public final TextView f8986F;

    /* JADX INFO: renamed from: G */
    public final ImageView f8987G;

    /* JADX INFO: renamed from: H */
    public final ImageView f8988H;

    /* JADX INFO: renamed from: I */
    public final TextView f8989I;

    /* JADX INFO: renamed from: J */
    public final TextView f8990J;

    /* JADX INFO: renamed from: K */
    public C2249d0 f8991K;

    public AbstractC1942w6(Object obj, View view, int i10, CardView cardView, CardView cardView2, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, ImageView imageView3, ImageView imageView4, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.f8981A = cardView;
        this.f8982B = cardView2;
        this.f8983C = imageView;
        this.f8984D = imageView2;
        this.f8985E = textView;
        this.f8986F = textView2;
        this.f8987G = imageView3;
        this.f8988H = imageView4;
        this.f8989I = textView3;
        this.f8990J = textView4;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1942w6 m8521O(View view) {
        return m8522P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1942w6 m8522P(View view, Object obj) {
        return (AbstractC1942w6) AbstractC0901o.m4532i(obj, view, R.layout.home_blood_card_layout);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8523Q(C2249d0 c2249d0);
}
