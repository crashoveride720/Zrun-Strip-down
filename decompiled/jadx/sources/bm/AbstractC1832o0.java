package bm;

import android.view.View;
import androidx.databinding.AbstractC0901o;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: renamed from: bm.o0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1832o0 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final RecyclerView f8484A;

    /* JADX INFO: renamed from: B */
    public final SmartRefreshLayout f8485B;

    /* JADX INFO: renamed from: C */
    public final AbstractC1939w3 f8486C;

    public AbstractC1832o0(Object obj, View view, int i10, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, AbstractC1939w3 abstractC1939w3) {
        super(obj, view, i10);
        this.f8484A = recyclerView;
        this.f8485B = smartRefreshLayout;
        this.f8486C = abstractC1939w3;
    }
}
