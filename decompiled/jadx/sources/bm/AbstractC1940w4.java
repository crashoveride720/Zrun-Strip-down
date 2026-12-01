package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.AbstractC0901o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import cn.C2427o0;

/* JADX INFO: renamed from: bm.w4 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1940w4 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final LinearLayout f8963A;

    /* JADX INFO: renamed from: B */
    public final TextView f8964B;

    /* JADX INFO: renamed from: C */
    public final ImageView f8965C;

    /* JADX INFO: renamed from: D */
    public final AppCompatImageView f8966D;

    /* JADX INFO: renamed from: E */
    public final RecyclerView f8967E;

    /* JADX INFO: renamed from: F */
    public final ViewPager2 f8968F;

    /* JADX INFO: renamed from: G */
    public C2427o0 f8969G;

    public AbstractC1940w4(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, ImageView imageView, AppCompatImageView appCompatImageView, RecyclerView recyclerView, ViewPager2 viewPager2) {
        super(obj, view, i10);
        this.f8963A = linearLayout;
        this.f8964B = textView;
        this.f8965C = imageView;
        this.f8966D = appCompatImageView;
        this.f8967E = recyclerView;
        this.f8968F = viewPager2;
    }

    /* JADX INFO: renamed from: O */
    public abstract void mo8520O(C2427o0 c2427o0);
}
