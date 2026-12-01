package bm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.i8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1759i8 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final FrameLayout f8153A;

    /* JADX INFO: renamed from: B */
    public final ImageView f8154B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8155C;

    public AbstractC1759i8(Object obj, View view, int i10, FrameLayout frameLayout, ImageView imageView, ImageView imageView2) {
        super(obj, view, i10);
        this.f8153A = frameLayout;
        this.f8154B = imageView;
        this.f8155C = imageView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1759i8 m8408O(View view) {
        return m8409P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1759i8 m8409P(View view, Object obj) {
        return (AbstractC1759i8) AbstractC0901o.m4532i(obj, view, R.layout.item_badge_history);
    }
}
