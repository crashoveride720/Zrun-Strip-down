package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.g8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1731g8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7983A;

    /* JADX INFO: renamed from: B */
    public final ImageView f7984B;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f7985C;

    /* JADX INFO: renamed from: D */
    public final TextView f7986D;

    public AbstractC1731g8(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i10);
        this.f7983A = imageView;
        this.f7984B = imageView2;
        this.f7985C = constraintLayout;
        this.f7986D = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1731g8 m8396O(View view) {
        return m8397P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1731g8 m8397P(View view, Object obj) {
        return (AbstractC1731g8) AbstractC0901o.m4532i(obj, view, R.layout.item_badge_function);
    }
}
