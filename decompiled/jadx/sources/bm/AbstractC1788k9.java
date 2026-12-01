package bm;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DialShapeImageView;

/* JADX INFO: renamed from: bm.k9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1788k9 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final RelativeLayout f8288A;

    /* JADX INFO: renamed from: B */
    public final TextView f8289B;

    /* JADX INFO: renamed from: C */
    public final DialShapeImageView f8290C;

    public AbstractC1788k9(Object obj, View view, int i10, RelativeLayout relativeLayout, TextView textView, DialShapeImageView dialShapeImageView) {
        super(obj, view, i10);
        this.f8288A = relativeLayout;
        this.f8289B = textView;
        this.f8290C = dialShapeImageView;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1788k9 m8428O(View view) {
        return m8429P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1788k9 m8429P(View view, Object obj) {
        return (AbstractC1788k9) AbstractC0901o.m4532i(obj, view, R.layout.item_dial);
    }
}
