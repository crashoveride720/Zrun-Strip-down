package bm;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.mcxtzhang.swipemenulib.SwipeMenuLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.oa */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1842oa extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ConstraintLayout f8538A;

    /* JADX INFO: renamed from: B */
    public final TextView f8539B;

    /* JADX INFO: renamed from: C */
    public final TextView f8540C;

    /* JADX INFO: renamed from: D */
    public final TextView f8541D;

    /* JADX INFO: renamed from: E */
    public final SwipeMenuLayout f8542E;

    public AbstractC1842oa(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, SwipeMenuLayout swipeMenuLayout) {
        super(obj, view, i10);
        this.f8538A = constraintLayout;
        this.f8539B = textView;
        this.f8540C = textView2;
        this.f8541D = textView3;
        this.f8542E = swipeMenuLayout;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1842oa m8465O(View view) {
        return m8466P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1842oa m8466P(View view, Object obj) {
        return (AbstractC1842oa) AbstractC0901o.m4532i(obj, view, R.layout.item_music);
    }
}
