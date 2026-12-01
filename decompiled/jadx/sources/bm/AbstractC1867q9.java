package bm;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.q9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1867q9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8645A;

    /* JADX INFO: renamed from: B */
    public final TextView f8646B;

    public AbstractC1867q9(Object obj, View view, int i10, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f8645A = textView;
        this.f8646B = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1867q9 m8482O(View view) {
        return m8483P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1867q9 m8483P(View view, Object obj) {
        return (AbstractC1867q9) AbstractC0901o.m4532i(obj, view, R.layout.item_drink_setting);
    }
}
