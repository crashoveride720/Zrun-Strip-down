package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2262h1;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RoundCornerProgressBar;

/* JADX INFO: renamed from: bm.o7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1839o7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8519A;

    /* JADX INFO: renamed from: B */
    public final TextView f8520B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8521C;

    /* JADX INFO: renamed from: D */
    public final TextView f8522D;

    /* JADX INFO: renamed from: E */
    public final AppCompatImageView f8523E;

    /* JADX INFO: renamed from: F */
    public final RoundCornerProgressBar f8524F;

    /* JADX INFO: renamed from: G */
    public final LinearLayout f8525G;

    /* JADX INFO: renamed from: H */
    public final TextView f8526H;

    /* JADX INFO: renamed from: I */
    public final TextView f8527I;

    /* JADX INFO: renamed from: J */
    public final TextView f8528J;

    /* JADX INFO: renamed from: K */
    public final AppCompatImageView f8529K;

    /* JADX INFO: renamed from: L */
    public final TextView f8530L;

    /* JADX INFO: renamed from: M */
    public C2262h1 f8531M;

    public AbstractC1839o7(Object obj, View view, int i10, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2, AppCompatImageView appCompatImageView, RoundCornerProgressBar roundCornerProgressBar, LinearLayout linearLayout, TextView textView3, TextView textView4, TextView textView5, AppCompatImageView appCompatImageView2, TextView textView6) {
        super(obj, view, i10);
        this.f8519A = imageView;
        this.f8520B = textView;
        this.f8521C = imageView2;
        this.f8522D = textView2;
        this.f8523E = appCompatImageView;
        this.f8524F = roundCornerProgressBar;
        this.f8525G = linearLayout;
        this.f8526H = textView3;
        this.f8527I = textView4;
        this.f8528J = textView5;
        this.f8529K = appCompatImageView2;
        this.f8530L = textView6;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1839o7 m8459O(View view) {
        return m8460P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1839o7 m8460P(View view, Object obj) {
        return (AbstractC1839o7) AbstractC0901o.m4532i(obj, view, R.layout.home_top_step_card);
    }
}
