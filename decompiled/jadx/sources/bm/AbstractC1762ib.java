package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ib */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1762ib extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final CardView f8165A;

    /* JADX INFO: renamed from: B */
    public final ImageView f8166B;

    /* JADX INFO: renamed from: C */
    public final TextView f8167C;

    /* JADX INFO: renamed from: D */
    public final TextView f8168D;

    /* JADX INFO: renamed from: E */
    public final TextView f8169E;

    /* JADX INFO: renamed from: F */
    public final TextView f8170F;

    /* JADX INFO: renamed from: G */
    public final TextView f8171G;

    /* JADX INFO: renamed from: H */
    public final TextView f8172H;

    public AbstractC1762ib(Object obj, View view, int i10, CardView cardView, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i10);
        this.f8165A = cardView;
        this.f8166B = imageView;
        this.f8167C = textView;
        this.f8168D = textView2;
        this.f8169E = textView3;
        this.f8170F = textView4;
        this.f8171G = textView5;
        this.f8172H = textView6;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1762ib m8414O(View view) {
        return m8415P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1762ib m8415P(View view, Object obj) {
        return (AbstractC1762ib) AbstractC0901o.m4532i(obj, view, R.layout.item_sport_record);
    }
}
