package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.e8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1703e8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7817A;

    /* JADX INFO: renamed from: B */
    public final TextView f7818B;

    public AbstractC1703e8(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.f7817A = imageView;
        this.f7818B = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1703e8 m8378O(View view) {
        return m8379P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1703e8 m8379P(View view, Object obj) {
        return (AbstractC1703e8) AbstractC0901o.m4532i(obj, view, R.layout.item_auto_start_step);
    }
}
