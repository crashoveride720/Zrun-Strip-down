package bm;

import android.view.View;
import androidx.databinding.AbstractC0901o;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: renamed from: bm.a2 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1641a2 extends AbstractC0901o {

    /* JADX INFO: renamed from: A */
    public final SmartRefreshLayout f7407A;

    /* JADX INFO: renamed from: B */
    public final RecyclerView f7408B;

    /* JADX INFO: renamed from: C */
    public final AbstractC1939w3 f7409C;

    public AbstractC1641a2(Object obj, View view, int i10, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView, AbstractC1939w3 abstractC1939w3) {
        super(obj, view, i10);
        this.f7407A = smartRefreshLayout;
        this.f7408B = recyclerView;
        this.f7409C = abstractC1939w3;
    }
}
