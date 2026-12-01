package bm;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ab */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1650ab extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f7476A;

    /* JADX INFO: renamed from: B */
    public final TextView f7477B;

    /* JADX INFO: renamed from: C */
    public final TextView f7478C;

    public AbstractC1650ab(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.f7476A = textView;
        this.f7477B = textView2;
        this.f7478C = textView3;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1650ab m8348O(View view) {
        return m8349P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1650ab m8349P(View view, Object obj) {
        return (AbstractC1650ab) AbstractC0901o.m4532i(obj, view, R.layout.item_record_speaker_translated);
    }
}
