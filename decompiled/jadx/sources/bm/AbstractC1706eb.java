package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.eb */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1706eb extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f7825A;

    /* JADX INFO: renamed from: B */
    public final TextView f7826B;

    /* JADX INFO: renamed from: C */
    public final TextView f7827C;

    /* JADX INFO: renamed from: D */
    public final ImageView f7828D;

    /* JADX INFO: renamed from: E */
    public final TextView f7829E;

    /* JADX INFO: renamed from: F */
    public final TextView f7830F;

    public AbstractC1706eb(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.f7825A = textView;
        this.f7826B = textView2;
        this.f7827C = textView3;
        this.f7828D = imageView;
        this.f7829E = textView4;
        this.f7830F = textView5;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1706eb m8384O(View view) {
        return m8385P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1706eb m8385P(View view, Object obj) {
        return (AbstractC1706eb) AbstractC0901o.m4532i(obj, view, R.layout.item_sport);
    }
}
