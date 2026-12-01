package p560pi;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: pi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C17464a extends RecyclerView.AbstractC1133o {

    /* JADX INFO: renamed from: d */
    public int f89044d;

    /* JADX INFO: renamed from: e */
    public int f89045e;

    /* JADX INFO: renamed from: f */
    public boolean f89046f;

    public C17464a(int i10, int i11, boolean z10) {
        this.f89044d = i10;
        this.f89045e = i11;
        this.f89046f = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i10 = this.f89044d;
        int i11 = childAdapterPosition % i10;
        boolean z10 = this.f89046f;
        int i12 = this.f89045e;
        if (z10) {
            rect.left = i12 - ((i11 * i12) / i10);
            rect.right = ((i11 + 1) * i12) / i10;
            if (childAdapterPosition < i10) {
                rect.top = i12;
            }
            rect.bottom = i12;
            return;
        }
        rect.left = (i11 * i12) / i10;
        rect.right = i12 - (((i11 + 1) * i12) / i10);
        if (childAdapterPosition < i10) {
            rect.top = i12;
        }
        rect.bottom = i12;
    }
}
