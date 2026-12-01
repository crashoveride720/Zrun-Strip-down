package bm;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.cb */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1678cb extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f7636A;

    /* JADX INFO: renamed from: B */
    public final TextView f7637B;

    /* JADX INFO: renamed from: C */
    public final View f7638C;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f7639D;

    /* JADX INFO: renamed from: E */
    public final TextView f7640E;

    public AbstractC1678cb(Object obj, View view, int i10, TextView textView, TextView textView2, View view2, ConstraintLayout constraintLayout, TextView textView3) {
        super(obj, view, i10);
        this.f7636A = textView;
        this.f7637B = textView2;
        this.f7638C = view2;
        this.f7639D = constraintLayout;
        this.f7640E = textView3;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1678cb m8366O(View view) {
        return m8367P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1678cb m8367P(View view, Object obj) {
        return (AbstractC1678cb) AbstractC0901o.m4532i(obj, view, R.layout.item_schedule_reminder);
    }
}
