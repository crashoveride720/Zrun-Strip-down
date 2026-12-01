package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.i9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1760i9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8156A;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f8157B;

    /* JADX INFO: renamed from: C */
    public final TextView f8158C;

    /* JADX INFO: renamed from: D */
    public final TextView f8159D;

    public AbstractC1760i9(Object obj, View view, int i10, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f8156A = imageView;
        this.f8157B = constraintLayout;
        this.f8158C = textView;
        this.f8159D = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1760i9 m8410O(View view) {
        return m8411P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1760i9 m8411P(View view, Object obj) {
        return (AbstractC1760i9) AbstractC0901o.m4532i(obj, view, R.layout.item_device_type);
    }
}
