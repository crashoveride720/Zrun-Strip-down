package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.a9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1648a9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7463A;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f7464B;

    /* JADX INFO: renamed from: C */
    public final TextView f7465C;

    /* JADX INFO: renamed from: D */
    public final TextView f7466D;

    public AbstractC1648a9(Object obj, View view, int i10, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f7463A = imageView;
        this.f7464B = constraintLayout;
        this.f7465C = textView;
        this.f7466D = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1648a9 m8343O(View view) {
        return m8344P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1648a9 m8344P(View view, Object obj) {
        return (AbstractC1648a9) AbstractC0901o.m4532i(obj, view, R.layout.item_device);
    }
}
