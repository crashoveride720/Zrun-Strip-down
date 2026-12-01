package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.q8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1866q8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ConstraintLayout f8640A;

    /* JADX INFO: renamed from: B */
    public final TextView f8641B;

    /* JADX INFO: renamed from: C */
    public final TextView f8642C;

    /* JADX INFO: renamed from: D */
    public final TextView f8643D;

    /* JADX INFO: renamed from: E */
    public final ImageView f8644E;

    public AbstractC1866q8(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView) {
        super(obj, view, i10);
        this.f8640A = constraintLayout;
        this.f8641B = textView;
        this.f8642C = textView2;
        this.f8643D = textView3;
        this.f8644E = imageView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1866q8 m8480O(View view) {
        return m8481P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1866q8 m8481P(View view, Object obj) {
        return (AbstractC1866q8) AbstractC0901o.m4532i(obj, view, R.layout.item_contact);
    }
}
