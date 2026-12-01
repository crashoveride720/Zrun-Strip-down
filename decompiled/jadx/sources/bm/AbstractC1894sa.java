package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.sa */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1894sa extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8755A;

    /* JADX INFO: renamed from: B */
    public final TextView f8756B;

    /* JADX INFO: renamed from: C */
    public final Switch f8757C;

    public AbstractC1894sa(Object obj, View view, int i10, ImageView imageView, TextView textView, Switch r10) {
        super(obj, view, i10);
        this.f8755A = imageView;
        this.f8756B = textView;
        this.f8757C = r10;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1894sa m8497O(View view) {
        return m8498P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1894sa m8498P(View view, Object obj) {
        return (AbstractC1894sa) AbstractC0901o.m4532i(obj, view, R.layout.item_notification);
    }
}
