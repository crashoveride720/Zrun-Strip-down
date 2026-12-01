package bm;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.qa */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1868qa extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8647A;

    /* JADX INFO: renamed from: B */
    public final RecyclerView f8648B;

    /* JADX INFO: renamed from: C */
    public final TextView f8649C;

    public AbstractC1868qa(Object obj, View view, int i10, TextView textView, RecyclerView recyclerView, TextView textView2) {
        super(obj, view, i10);
        this.f8647A = textView;
        this.f8648B = recyclerView;
        this.f8649C = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1868qa m8484O(View view) {
        return m8485P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1868qa m8485P(View view, Object obj) {
        return (AbstractC1868qa) AbstractC0901o.m4532i(obj, view, R.layout.item_nested_horizontal_rv);
    }
}
