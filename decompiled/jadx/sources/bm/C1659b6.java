package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import cn.C2427o0;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.b6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1659b6 extends AbstractC1645a6 {

    /* JADX INFO: renamed from: M */
    public static final AbstractC0901o.i f7510M = null;

    /* JADX INFO: renamed from: N */
    public static final SparseIntArray f7511N;

    /* JADX INFO: renamed from: K */
    public final NestedScrollView f7512K;

    /* JADX INFO: renamed from: L */
    public long f7513L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7511N = sparseIntArray;
        sparseIntArray.put(R.id.progress_container, 1);
        sparseIntArray.put(R.id.selected_image_view, 2);
        sparseIntArray.put(R.id.divider1, 3);
        sparseIntArray.put(R.id.select_image_title, 4);
        sparseIntArray.put(R.id.f69571rv, 5);
        sparseIntArray.put(R.id.divider2, 6);
        sparseIntArray.put(R.id.sticker_title, 7);
        sparseIntArray.put(R.id.sticker_rv, 8);
        sparseIntArray.put(R.id.syncButton, 9);
    }

    public C1659b6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (View) objArr[3], (View) objArr[6], (FrameLayout) objArr[1], (RecyclerView) objArr[5], (TextView) objArr[4], (ImageView) objArr[2], (RecyclerView) objArr[8], (TextView) objArr[7], (ThemeButton) objArr[9]);
        this.f7513L = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f7512K = nestedScrollView;
        nestedScrollView.setTag(null);
        m4548I(view);
        mo4560w();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (6 != i10) {
            return false;
        }
        m8356O((C2427o0) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m8356O(C2427o0 c2427o0) {
        this.f7452J = c2427o0;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f7513L = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7513L != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7513L = 2L;
        }
        m4545E();
    }

    public C1659b6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 10, f7510M, f7511N));
    }
}
