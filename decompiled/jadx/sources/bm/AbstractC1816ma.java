package bm;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;
import nl.C16509h;

/* JADX INFO: renamed from: bm.ma */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1816ma extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ConstraintLayout f8424A;

    /* JADX INFO: renamed from: B */
    public final TextView f8425B;

    /* JADX INFO: renamed from: C */
    public C16509h f8426C;

    public AbstractC1816ma(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, i10);
        this.f8424A = constraintLayout;
        this.f8425B = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1816ma m8448O(View view) {
        return m8449P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1816ma m8449P(View view, Object obj) {
        return (AbstractC1816ma) AbstractC0901o.m4532i(obj, view, R.layout.item_msg_right);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8450Q(C16509h c16509h);
}
