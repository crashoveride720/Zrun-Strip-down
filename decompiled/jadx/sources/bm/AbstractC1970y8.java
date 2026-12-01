package bm;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.y8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1970y8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f9116A;

    /* JADX INFO: renamed from: B */
    public final TextView f9117B;

    public AbstractC1970y8(Object obj, View view, int i10, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f9116A = textView;
        this.f9117B = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1970y8 m8540O(View view) {
        return m8541P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1970y8 m8541P(View view, Object obj) {
        return (AbstractC1970y8) AbstractC0901o.m4532i(obj, view, R.layout.item_detail_data);
    }
}
