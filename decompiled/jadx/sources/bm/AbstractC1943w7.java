package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.w7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1943w7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ConstraintLayout f8992A;

    /* JADX INFO: renamed from: B */
    public final ImageView f8993B;

    /* JADX INFO: renamed from: C */
    public final RelativeLayout f8994C;

    /* JADX INFO: renamed from: D */
    public final ImageView f8995D;

    /* JADX INFO: renamed from: E */
    public final TextView f8996E;

    public AbstractC1943w7(Object obj, View view, int i10, ConstraintLayout constraintLayout, ImageView imageView, RelativeLayout relativeLayout, ImageView imageView2, TextView textView) {
        super(obj, view, i10);
        this.f8992A = constraintLayout;
        this.f8993B = imageView;
        this.f8994C = relativeLayout;
        this.f8995D = imageView2;
        this.f8996E = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1943w7 m8524O(View view) {
        return m8525P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1943w7 m8525P(View view, Object obj) {
        return (AbstractC1943w7) AbstractC0901o.m4532i(obj, view, R.layout.item_ai_style);
    }
}
