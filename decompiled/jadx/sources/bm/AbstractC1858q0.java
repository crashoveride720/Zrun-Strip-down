package bm;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;

/* JADX INFO: renamed from: bm.q0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1858q0 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final RecyclerView f8604A;

    /* JADX INFO: renamed from: B */
    public final StateLayout f8605B;

    /* JADX INFO: renamed from: C */
    public final FrameLayout f8606C;

    /* JADX INFO: renamed from: D */
    public final ProgressBar f8607D;

    /* JADX INFO: renamed from: E */
    public final TextView f8608E;

    /* JADX INFO: renamed from: F */
    public final AbstractC1939w3 f8609F;

    public AbstractC1858q0(Object obj, View view, int i10, RecyclerView recyclerView, StateLayout stateLayout, FrameLayout frameLayout, ProgressBar progressBar, TextView textView, AbstractC1939w3 abstractC1939w3) {
        super(obj, view, i10);
        this.f8604A = recyclerView;
        this.f8605B = stateLayout;
        this.f8606C = frameLayout;
        this.f8607D = progressBar;
        this.f8608E = textView;
        this.f8609F = abstractC1939w3;
    }
}
