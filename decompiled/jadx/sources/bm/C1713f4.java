package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RoundedVideoView;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.f4 */
/* JADX INFO: loaded from: classes5.dex */
public class C1713f4 extends AbstractC1699e4 {

    /* JADX INFO: renamed from: L */
    public static final AbstractC0901o.i f7857L;

    /* JADX INFO: renamed from: M */
    public static final SparseIntArray f7858M;

    /* JADX INFO: renamed from: J */
    public final ConstraintLayout f7859J;

    /* JADX INFO: renamed from: K */
    public long f7860K;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(10);
        f7857L = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7858M = sparseIntArray;
        sparseIntArray.put(R.id.relativeLayout2, 2);
        sparseIntArray.put(R.id.bg_iv, 3);
        sparseIntArray.put(R.id.video_view, 4);
        sparseIntArray.put(R.id.time_overlay, 5);
        sparseIntArray.put(R.id.video_iv, 6);
        sparseIntArray.put(R.id.push_bt, 7);
        sparseIntArray.put(R.id.video_selection_container, 8);
        sparseIntArray.put(R.id.f69571rv, 9);
    }

    public C1713f4(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ImageView) objArr[3], (ThemeButton) objArr[7], (RelativeLayout) objArr[2], (RecyclerView) objArr[9], (ImageView) objArr[5], (AbstractC1939w3) objArr[1], (ImageView) objArr[6], (LinearLayout) objArr[8], (RoundedVideoView) objArr[4]);
        this.f7860K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7859J = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7773F);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8390O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7860K |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8390O((AbstractC1939w3) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f7860K = 0L;
        }
        AbstractC0901o.m4534m(this.f7773F);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7860K != 0) {
                    return true;
                }
                return this.f7773F.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7860K = 2L;
        }
        this.f7773F.mo4560w();
        m4545E();
    }

    public C1713f4(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 10, f7857L, f7858M));
    }
}
