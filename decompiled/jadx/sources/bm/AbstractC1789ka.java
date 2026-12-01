package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;
import nl.C16509h;

/* JADX INFO: renamed from: bm.ka */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1789ka extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8291A;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f8292B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8293C;

    /* JADX INFO: renamed from: D */
    public final TextView f8294D;

    /* JADX INFO: renamed from: E */
    public C16509h f8295E;

    public AbstractC1789ka(Object obj, View view, int i10, ImageView imageView, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView) {
        super(obj, view, i10);
        this.f8291A = imageView;
        this.f8292B = constraintLayout;
        this.f8293C = imageView2;
        this.f8294D = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1789ka m8430O(View view) {
        return m8431P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1789ka m8431P(View view, Object obj) {
        return (AbstractC1789ka) AbstractC0901o.m4532i(obj, view, R.layout.item_msg_left);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8432Q(C16509h c16509h);
}
