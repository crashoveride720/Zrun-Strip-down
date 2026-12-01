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

/* JADX INFO: renamed from: bm.l5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1798l5 extends AbstractC1784k5 {

    /* JADX INFO: renamed from: J */
    public static final AbstractC0901o.i f8330J = null;

    /* JADX INFO: renamed from: K */
    public static final SparseIntArray f8331K;

    /* JADX INFO: renamed from: H */
    public final NestedScrollView f8332H;

    /* JADX INFO: renamed from: I */
    public long f8333I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8331K = sparseIntArray;
        sparseIntArray.put(R.id.progress_container, 1);
        sparseIntArray.put(R.id.videoView, 2);
        sparseIntArray.put(R.id.divider1, 3);
        sparseIntArray.put(R.id.select_images_title, 4);
        sparseIntArray.put(R.id.historyRv, 5);
        sparseIntArray.put(R.id.syncButton, 6);
    }

    public C1798l5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (View) objArr[3], (RecyclerView) objArr[5], (FrameLayout) objArr[1], (TextView) objArr[4], (ThemeButton) objArr[6], (RoundedVideoView) objArr[2]);
        this.f8333I = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f8332H = nestedScrollView;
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
        m8439O((C2427o0) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m8439O(C2427o0 c2427o0) {
        this.f8273G = c2427o0;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8333I = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8333I != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8333I = 2L;
        }
        m4545E();
    }

    public C1798l5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f8330J, f8331K));
    }
}
