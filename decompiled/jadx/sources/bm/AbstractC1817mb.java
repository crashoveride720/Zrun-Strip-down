package bm;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.mb */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1817mb extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f8427A;

    /* JADX INFO: renamed from: B */
    public final TextView f8428B;

    /* JADX INFO: renamed from: C */
    public final TextView f8429C;

    /* JADX INFO: renamed from: D */
    public final TextView f8430D;

    public AbstractC1817mb(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.f8427A = textView;
        this.f8428B = textView2;
        this.f8429C = textView3;
        this.f8430D = textView4;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1817mb m8451O(View view) {
        return m8452P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1817mb m8452P(View view, Object obj) {
        return (AbstractC1817mb) AbstractC0901o.m4532i(obj, view, R.layout.item_subtitle);
    }
}
