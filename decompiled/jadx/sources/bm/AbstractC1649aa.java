package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2267j0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.aa */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1649aa extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ConstraintLayout f7467A;

    /* JADX INFO: renamed from: B */
    public final ImageView f7468B;

    /* JADX INFO: renamed from: C */
    public final ImageView f7469C;

    /* JADX INFO: renamed from: D */
    public final ImageView f7470D;

    /* JADX INFO: renamed from: E */
    public final ImageView f7471E;

    /* JADX INFO: renamed from: F */
    public final LinearLayout f7472F;

    /* JADX INFO: renamed from: G */
    public final TextView f7473G;

    /* JADX INFO: renamed from: H */
    public final TextView f7474H;

    /* JADX INFO: renamed from: I */
    public C2267j0 f7475I;

    public AbstractC1649aa(Object obj, View view, int i10, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f7467A = constraintLayout;
        this.f7468B = imageView;
        this.f7469C = imageView2;
        this.f7470D = imageView3;
        this.f7471E = imageView4;
        this.f7472F = linearLayout;
        this.f7473G = textView;
        this.f7474H = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1649aa m8345O(View view) {
        return m8346P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1649aa m8346P(View view, Object obj) {
        return (AbstractC1649aa) AbstractC0901o.m4532i(obj, view, R.layout.item_interpretation_history);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8347Q(C2267j0 c2267j0);
}
