package bm;

import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.mcxtzhang.swipemenulib.SwipeMenuLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.kb */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1790kb extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final CardView f8296A;

    /* JADX INFO: renamed from: B */
    public final TextView f8297B;

    /* JADX INFO: renamed from: C */
    public final SwipeMenuLayout f8298C;

    /* JADX INFO: renamed from: D */
    public final TextView f8299D;

    /* JADX INFO: renamed from: E */
    public final TextView f8300E;

    /* JADX INFO: renamed from: F */
    public final TextView f8301F;

    public AbstractC1790kb(Object obj, View view, int i10, CardView cardView, TextView textView, SwipeMenuLayout swipeMenuLayout, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.f8296A = cardView;
        this.f8297B = textView;
        this.f8298C = swipeMenuLayout;
        this.f8299D = textView2;
        this.f8300E = textView3;
        this.f8301F = textView4;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1790kb m8433O(View view) {
        return m8434P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1790kb m8434P(View view, Object obj) {
        return (AbstractC1790kb) AbstractC0901o.m4532i(obj, view, R.layout.item_sport_track);
    }
}
