package bm;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.y7 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1969y7 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ConstraintLayout f9112A;

    /* JADX INFO: renamed from: B */
    public final TextView f9113B;

    /* JADX INFO: renamed from: C */
    public final Switch f9114C;

    /* JADX INFO: renamed from: D */
    public final TextView f9115D;

    public AbstractC1969y7(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, Switch r10, TextView textView2) {
        super(obj, view, i10);
        this.f9112A = constraintLayout;
        this.f9113B = textView;
        this.f9114C = r10;
        this.f9115D = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1969y7 m8538O(View view) {
        return m8539P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1969y7 m8539P(View view, Object obj) {
        return (AbstractC1969y7) AbstractC0901o.m4532i(obj, view, R.layout.item_alarm_clock);
    }
}
