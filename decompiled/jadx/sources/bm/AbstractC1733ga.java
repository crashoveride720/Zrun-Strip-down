package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ga */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1733ga extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7996A;

    /* JADX INFO: renamed from: B */
    public final TextView f7997B;

    public AbstractC1733ga(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.f7996A = imageView;
        this.f7997B = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1733ga m8398O(View view) {
        return m8399P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1733ga m8399P(View view, Object obj) {
        return (AbstractC1733ga) AbstractC0901o.m4532i(obj, view, R.layout.item_list_dial_grid);
    }
}
