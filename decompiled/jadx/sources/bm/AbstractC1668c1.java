package bm;

import android.view.View;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.zijun.zrun.p266ui.mine.feedback.C12763a;

/* JADX INFO: renamed from: bm.c1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1668c1 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final TextView f7551A;

    /* JADX INFO: renamed from: B */
    public final NestedScrollView f7552B;

    /* JADX INFO: renamed from: C */
    public final TextView f7553C;

    /* JADX INFO: renamed from: D */
    public final TextInputEditText f7554D;

    /* JADX INFO: renamed from: E */
    public final TextInputLayout f7555E;

    /* JADX INFO: renamed from: F */
    public final MaterialButton f7556F;

    /* JADX INFO: renamed from: G */
    public final AbstractC1939w3 f7557G;

    /* JADX INFO: renamed from: H */
    public C12763a f7558H;

    public AbstractC1668c1(Object obj, View view, int i10, TextView textView, NestedScrollView nestedScrollView, TextView textView2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, MaterialButton materialButton, AbstractC1939w3 abstractC1939w3) {
        super(obj, view, i10);
        this.f7551A = textView;
        this.f7552B = nestedScrollView;
        this.f7553C = textView2;
        this.f7554D = textInputEditText;
        this.f7555E = textInputLayout;
        this.f7556F = materialButton;
        this.f7557G = abstractC1939w3;
    }

    /* JADX INFO: renamed from: O */
    public abstract void mo8359O(C12763a c12763a);
}
