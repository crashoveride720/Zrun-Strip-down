package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.sb */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1895sb extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8758A;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f8759B;

    /* JADX INFO: renamed from: C */
    public final TextView f8760C;

    public AbstractC1895sb(Object obj, View view, int i10, ImageView imageView, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i10);
        this.f8758A = imageView;
        this.f8759B = constraintLayout;
        this.f8760C = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1895sb m8499O(View view) {
        return m8500P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1895sb m8500P(View view, Object obj) {
        return (AbstractC1895sb) AbstractC0901o.m4532i(obj, view, R.layout.item_week);
    }
}
