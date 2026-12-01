package p638t9;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: t9.b */
/* JADX INFO: loaded from: classes3.dex */
public class C18747b extends RecyclerView.AbstractC1122d0 {

    /* JADX INFO: renamed from: G */
    public final SparseArray<View> f95195G;

    public C18747b(View view) {
        super(view);
        this.f95195G = new SparseArray<>();
    }

    /* JADX INFO: renamed from: c */
    public <T extends View> T m90906c(int i10) {
        T t10 = (T) this.f95195G.get(i10);
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) this.itemView.findViewById(i10);
        this.f95195G.put(i10, t11);
        return t11;
    }
}
