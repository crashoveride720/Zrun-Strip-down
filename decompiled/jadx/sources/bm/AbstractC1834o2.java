package bm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;

/* JADX INFO: renamed from: bm.o2 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1834o2 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final ImageView f8497A;

    /* JADX INFO: renamed from: B */
    public final RecyclerView f8498B;

    /* JADX INFO: renamed from: C */
    public final TextView f8499C;

    /* JADX INFO: renamed from: D */
    public final StateLayout f8500D;

    /* JADX INFO: renamed from: E */
    public final AbstractC1939w3 f8501E;

    public AbstractC1834o2(Object obj, View view, int i10, ImageView imageView, RecyclerView recyclerView, TextView textView, StateLayout stateLayout, AbstractC1939w3 abstractC1939w3) {
        super(obj, view, i10);
        this.f8497A = imageView;
        this.f8498B = recyclerView;
        this.f8499C = textView;
        this.f8500D = stateLayout;
        this.f8501E = abstractC1939w3;
    }
}
