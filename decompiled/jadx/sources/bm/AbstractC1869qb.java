package bm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.qb */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1869qb extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8650A;

    /* JADX INFO: renamed from: B */
    public final FrameLayout f8651B;

    public AbstractC1869qb(Object obj, View view, int i10, ImageView imageView, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.f8650A = imageView;
        this.f8651B = frameLayout;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1869qb m8486O(View view) {
        return m8487P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1869qb m8487P(View view, Object obj) {
        return (AbstractC1869qb) AbstractC0901o.m4532i(obj, view, R.layout.item_video_dial_head);
    }
}
