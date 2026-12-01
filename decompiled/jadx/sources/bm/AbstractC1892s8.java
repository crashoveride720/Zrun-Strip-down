package bm;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.s8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1892s8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8751A;

    public AbstractC1892s8(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.f8751A = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1892s8 m8495O(View view) {
        return m8496P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1892s8 m8496P(View view, Object obj) {
        return (AbstractC1892s8) AbstractC0901o.m4532i(obj, view, R.layout.item_contact_footer);
    }
}
