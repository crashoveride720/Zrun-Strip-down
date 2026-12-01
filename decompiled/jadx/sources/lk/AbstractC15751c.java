package lk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import com.zijun.baidu.R$layout;

/* JADX INFO: renamed from: lk.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15751c extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f83996A;

    /* JADX INFO: renamed from: B */
    public final ConstraintLayout f83997B;

    /* JADX INFO: renamed from: C */
    public final TextView f83998C;

    /* JADX INFO: renamed from: D */
    public final TextView f83999D;

    public AbstractC15751c(Object obj, View view, int i10, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f83996A = imageView;
        this.f83997B = constraintLayout;
        this.f83998C = textView;
        this.f83999D = textView2;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC15751c m80878O(View view) {
        return m80879P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC15751c m80879P(View view, Object obj) {
        return (AbstractC15751c) AbstractC0901o.m4532i(obj, view, R$layout.item_poi);
    }
}
