package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import cm.C2300w0;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.wa */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1946wa extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f9001A;

    /* JADX INFO: renamed from: B */
    public final ImageView f9002B;

    /* JADX INFO: renamed from: C */
    public final ImageView f9003C;

    /* JADX INFO: renamed from: D */
    public final ConstraintLayout f9004D;

    /* JADX INFO: renamed from: E */
    public final ImageView f9005E;

    /* JADX INFO: renamed from: F */
    public final ProgressBar f9006F;

    /* JADX INFO: renamed from: G */
    public final Group f9007G;

    /* JADX INFO: renamed from: H */
    public final TextView f9008H;

    /* JADX INFO: renamed from: I */
    public final TextView f9009I;

    /* JADX INFO: renamed from: J */
    public final TextView f9010J;

    /* JADX INFO: renamed from: K */
    public final TextView f9011K;

    /* JADX INFO: renamed from: L */
    public final TextView f9012L;

    /* JADX INFO: renamed from: M */
    public C2300w0 f9013M;

    public AbstractC1946wa(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, ImageView imageView4, ProgressBar progressBar, Group group, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.f9001A = imageView;
        this.f9002B = imageView2;
        this.f9003C = imageView3;
        this.f9004D = constraintLayout;
        this.f9005E = imageView4;
        this.f9006F = progressBar;
        this.f9007G = group;
        this.f9008H = textView;
        this.f9009I = textView2;
        this.f9010J = textView3;
        this.f9011K = textView4;
        this.f9012L = textView5;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC1946wa m8528O(View view) {
        return m8529P(view, C0892g.m4507g());
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static AbstractC1946wa m8529P(View view, Object obj) {
        return (AbstractC1946wa) AbstractC0901o.m4532i(obj, view, R.layout.item_record);
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo8530Q(C2300w0 c2300w0);
}
