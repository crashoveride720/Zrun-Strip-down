package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import cn.C2427o0;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RoundedVideoView;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.t6 */
/* JADX INFO: loaded from: classes5.dex */
public class C1903t6 extends AbstractC1890s6 {

    /* JADX INFO: renamed from: Q */
    public static final AbstractC0901o.i f8789Q = null;

    /* JADX INFO: renamed from: R */
    public static final SparseIntArray f8790R;

    /* JADX INFO: renamed from: O */
    public final NestedScrollView f8791O;

    /* JADX INFO: renamed from: P */
    public long f8792P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8790R = sparseIntArray;
        sparseIntArray.put(R.id.progress_container, 1);
        sparseIntArray.put(R.id.bg_iv, 2);
        sparseIntArray.put(R.id.video_view, 3);
        sparseIntArray.put(R.id.duration_layout, 4);
        sparseIntArray.put(R.id.duration_value, 5);
        sparseIntArray.put(R.id.divider1, 6);
        sparseIntArray.put(R.id.divider2, 7);
        sparseIntArray.put(R.id.select_video_title, 8);
        sparseIntArray.put(R.id.f69571rv, 9);
        sparseIntArray.put(R.id.divider3, 10);
        sparseIntArray.put(R.id.history_title, 11);
        sparseIntArray.put(R.id.historyRv, 12);
        sparseIntArray.put(R.id.syncButton, 13);
    }

    public C1903t6(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[2], (View) objArr[6], (View) objArr[7], (View) objArr[10], (LinearLayout) objArr[4], (TextView) objArr[5], (RecyclerView) objArr[12], (TextView) objArr[11], (FrameLayout) objArr[1], (RecyclerView) objArr[9], (TextView) objArr[8], (ThemeButton) objArr[13], (RoundedVideoView) objArr[3]);
        this.f8792P = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f8791O = nestedScrollView;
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
        m8507O((C2427o0) obj);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m8507O(C2427o0 c2427o0) {
        this.f8744N = c2427o0;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8792P = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8792P != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8792P = 2L;
        }
        m4545E();
    }

    public C1903t6(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 14, f8789Q, f8790R));
    }
}
