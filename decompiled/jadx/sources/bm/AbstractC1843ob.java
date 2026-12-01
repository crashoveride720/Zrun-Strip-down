package bm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ob */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1843ob extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8543A;

    /* JADX INFO: renamed from: B */
    public final ImageView f8544B;

    /* JADX INFO: renamed from: C */
    public final FrameLayout f8545C;

    public AbstractC1843ob(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.f8543A = imageView;
        this.f8544B = imageView2;
        this.f8545C = frameLayout;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1843ob m8467O(View view) {
        return m8468P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1843ob m8468P(View view, Object obj) {
        return (AbstractC1843ob) AbstractC0901o.m4532i(obj, view, R.layout.item_video_dial);
    }
}
