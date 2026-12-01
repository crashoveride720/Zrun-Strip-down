package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.i7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1758i7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8143A;

    /* JADX INFO: renamed from: B */
    public final ImageView f8144B;

    /* JADX INFO: renamed from: C */
    public final TextView f8145C;

    /* JADX INFO: renamed from: D */
    public final CardView f8146D;

    /* JADX INFO: renamed from: E */
    public final TextView f8147E;

    /* JADX INFO: renamed from: F */
    public final TextView f8148F;

    /* JADX INFO: renamed from: G */
    public final TextView f8149G;

    /* JADX INFO: renamed from: H */
    public final TextView f8150H;

    /* JADX INFO: renamed from: I */
    public final TextView f8151I;

    /* JADX INFO: renamed from: J */
    public final TextView f8152J;

    public AbstractC1758i7(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, TextView textView, CardView cardView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i10);
        this.f8143A = imageView;
        this.f8144B = imageView2;
        this.f8145C = textView;
        this.f8146D = cardView;
        this.f8147E = textView2;
        this.f8148F = textView3;
        this.f8149G = textView4;
        this.f8150H = textView5;
        this.f8151I = textView6;
        this.f8152J = textView7;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1758i7 m8406O(View view) {
        return m8407P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1758i7 m8407P(View view, Object obj) {
        return (AbstractC1758i7) AbstractC0901o.m4532i(obj, view, R.layout.home_sport_card);
    }
}
