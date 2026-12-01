package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ua */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1920ua extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final LinearLayout f8870A;

    /* JADX INFO: renamed from: B */
    public final ImageView f8871B;

    /* JADX INFO: renamed from: C */
    public final TextView f8872C;

    /* JADX INFO: renamed from: D */
    public final TextView f8873D;

    public AbstractC1920ua(Object obj, View view, int i10, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f8870A = linearLayout;
        this.f8871B = imageView;
        this.f8872C = textView;
        this.f8873D = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1920ua m8515O(View view) {
        return m8516P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1920ua m8516P(View view, Object obj) {
        return (AbstractC1920ua) AbstractC0901o.m4532i(obj, view, R.layout.item_offline_record);
    }
}
