package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import cn.C2427o0;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RoundedVideoView;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.r5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1876r5 extends AbstractC1863q5 {

    /* JADX INFO: renamed from: J */
    public static final AbstractC0901o.i f8675J = null;

    /* JADX INFO: renamed from: K */
    public static final SparseIntArray f8676K;

    /* JADX INFO: renamed from: H */
    public final NestedScrollView f8677H;

    /* JADX INFO: renamed from: I */
    public long f8678I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8676K = sparseIntArray;
        sparseIntArray.put(R.id.progress_container, 1);
        sparseIntArray.put(R.id.videoView, 2);
        sparseIntArray.put(R.id.divider1, 3);
        sparseIntArray.put(R.id.select_images_title, 4);
        sparseIntArray.put(R.id.historyRv, 5);
        sparseIntArray.put(R.id.syncButton, 6);
    }

    public C1876r5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (View) objArr[3], (RecyclerView) objArr[5], (FrameLayout) objArr[1], (TextView) objArr[4], (ThemeButton) objArr[6], (RoundedVideoView) objArr[2]);
        this.f8678I = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f8677H = nestedScrollView;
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
        m8493O((C2427o0) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m8493O(C2427o0 c2427o0) {
        this.f8633G = c2427o0;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8678I = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8678I != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8678I = 2L;
        }
        m4545E();
    }

    public C1876r5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f8675J, f8676K));
    }
}
