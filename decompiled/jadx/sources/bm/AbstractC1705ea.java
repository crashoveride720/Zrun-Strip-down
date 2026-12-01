package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ea */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1705ea extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f7823A;

    /* JADX INFO: renamed from: B */
    public final TextView f7824B;

    public AbstractC1705ea(Object obj, View view, int i10, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.f7823A = imageView;
        this.f7824B = textView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1705ea m8382O(View view) {
        return m8383P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1705ea m8383P(View view, Object obj) {
        return (AbstractC1705ea) AbstractC0901o.m4532i(obj, view, R.layout.item_list_dial);
    }
}
