package bm;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.m9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1815m9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8421A;

    /* JADX INFO: renamed from: B */
    public final TextView f8422B;

    /* JADX INFO: renamed from: C */
    public final Switch f8423C;

    public AbstractC1815m9(Object obj, View view, int i10, TextView textView, TextView textView2, Switch r10) {
        super(obj, view, i10);
        this.f8421A = textView;
        this.f8422B = textView2;
        this.f8423C = r10;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1815m9 m8446O(View view) {
        return m8447P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1815m9 m8447P(View view, Object obj) {
        return (AbstractC1815m9) AbstractC0901o.m4532i(obj, view, R.layout.item_drink);
    }
}
