package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.m8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1814m8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8418A;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f8419B;

    /* JADX INFO: renamed from: C */
    public final TextView f8420C;

    public AbstractC1814m8(Object obj, View view, int i10, ImageView imageView, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i10);
        this.f8418A = imageView;
        this.f8419B = constraintLayout;
        this.f8420C = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1814m8 m8444O(View view) {
        return m8445P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1814m8 m8445P(View view, Object obj) {
        return (AbstractC1814m8) AbstractC0901o.m4532i(obj, view, R.layout.item_card);
    }
}
