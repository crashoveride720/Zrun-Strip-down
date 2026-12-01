package bm;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.o9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1841o9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final Switch f8536A;

    /* JADX INFO: renamed from: B */
    public final TextView f8537B;

    public AbstractC1841o9(Object obj, View view, int i10, Switch r10, TextView textView) {
        super(obj, view, i10);
        this.f8536A = r10;
        this.f8537B = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1841o9 m8463O(View view) {
        return m8464P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1841o9 m8464P(View view, Object obj) {
        return (AbstractC1841o9) AbstractC0901o.m4532i(obj, view, R.layout.item_drink_head);
    }
}
