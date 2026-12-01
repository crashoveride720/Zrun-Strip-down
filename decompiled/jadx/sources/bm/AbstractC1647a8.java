package bm;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.a8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1647a8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final LinearLayout f7459A;

    /* JADX INFO: renamed from: B */
    public final TextView f7460B;

    /* JADX INFO: renamed from: C */
    public final TextView f7461C;

    /* JADX INFO: renamed from: D */
    public final TextView f7462D;

    public AbstractC1647a8(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.f7459A = linearLayout;
        this.f7460B = textView;
        this.f7461C = textView2;
        this.f7462D = textView3;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1647a8 m8341O(View view) {
        return m8342P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1647a8 m8342P(View view, Object obj) {
        return (AbstractC1647a8) AbstractC0901o.m4532i(obj, view, R.layout.item_app_permission);
    }
}
