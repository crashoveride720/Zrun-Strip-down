package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.e9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1704e9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7819A;

    /* JADX INFO: renamed from: B */
    public final ImageView f7820B;

    /* JADX INFO: renamed from: C */
    public final TextView f7821C;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f7822D;

    public AbstractC1704e9(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, TextView textView, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.f7819A = imageView;
        this.f7820B = imageView2;
        this.f7821C = textView;
        this.f7822D = constraintLayout;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1704e9 m8380O(View view) {
        return m8381P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1704e9 m8381P(View view, Object obj) {
        return (AbstractC1704e9) AbstractC0901o.m4532i(obj, view, R.layout.item_device_function);
    }
}
