package p764ym;

import androidx.databinding.AbstractC0901o;
import androidx.fragment.app.FragmentActivity;
import p034bl.AbstractC1636e;
import p674v5.AbstractC19207a;

/* JADX INFO: renamed from: ym.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20739n0 extends AbstractC19207a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20739n0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        fragmentActivity.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return 3;
    }

    @Override // p674v5.AbstractC19207a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public AbstractC1636e<? extends AbstractC0901o> mo10457f(int i10) {
        if (i10 == 0) {
            return new C20724i0();
        }
        if (i10 != 1) {
            return i10 != 2 ? new C20724i0() : new C20733l0();
        }
        return new C20742o0();
    }
}
