package bm;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.k8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1787k8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final LinearLayout f8285A;

    /* JADX INFO: renamed from: B */
    public final TextView f8286B;

    /* JADX INFO: renamed from: C */
    public Boolean f8287C;

    public AbstractC1787k8(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i10);
        this.f8285A = linearLayout;
        this.f8286B = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1787k8 m8425O(View view) {
        return m8426P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1787k8 m8426P(View view, Object obj) {
        return (AbstractC1787k8) AbstractC0901o.m4532i(obj, view, R.layout.item_badge_tab);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8427Q(Boolean bool);
}
