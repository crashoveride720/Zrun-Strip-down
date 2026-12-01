package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ca */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1677ca extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7632A;

    /* JADX INFO: renamed from: B */
    public final TextView f7633B;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f7634C;

    /* JADX INFO: renamed from: D */
    public final TextView f7635D;

    public AbstractC1677ca(Object obj, View view, int i10, ImageView imageView, TextView textView, ConstraintLayout constraintLayout, TextView textView2) {
        super(obj, view, i10);
        this.f7632A = imageView;
        this.f7633B = textView;
        this.f7634C = constraintLayout;
        this.f7635D = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1677ca m8364O(View view) {
        return m8365P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1677ca m8365P(View view, Object obj) {
        return (AbstractC1677ca) AbstractC0901o.m4532i(obj, view, R.layout.item_interpretation_language);
    }
}
