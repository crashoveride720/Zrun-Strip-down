package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.c8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1675c8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7626A;

    /* JADX INFO: renamed from: B */
    public final TextView f7627B;

    /* JADX INFO: renamed from: C */
    public final ConstraintLayout f7628C;

    public AbstractC1675c8(Object obj, View view, int i10, ImageView imageView, TextView textView, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.f7626A = imageView;
        this.f7627B = textView;
        this.f7628C = constraintLayout;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1675c8 m8362O(View view) {
        return m8363P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1675c8 m8363P(View view, Object obj) {
        return (AbstractC1675c8) AbstractC0901o.m4532i(obj, view, R.layout.item_audio_function);
    }
}
