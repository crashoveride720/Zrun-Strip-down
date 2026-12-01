package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.p1 */
/* JADX INFO: loaded from: classes5.dex */
public class C1846p1 extends AbstractC1833o1 {

    /* JADX INFO: renamed from: M */
    public static final AbstractC0901o.i f8554M;

    /* JADX INFO: renamed from: N */
    public static final SparseIntArray f8555N;

    /* JADX INFO: renamed from: K */
    public final ConstraintLayout f8556K;

    /* JADX INFO: renamed from: L */
    public long f8557L;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(11);
        f8554M = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8555N = sparseIntArray;
        sparseIntArray.put(R.id.title_tv, 2);
        sparseIntArray.put(R.id.time_tv, 3);
        sparseIntArray.put(R.id.content_rl, 4);
        sparseIntArray.put(R.id.f69571rv, 5);
        sparseIntArray.put(R.id.audio_player_container, 6);
        sparseIntArray.put(R.id.btn_play_audio, 7);
        sparseIntArray.put(R.id.tv_current_play_time, 8);
        sparseIntArray.put(R.id.audio_progress_bar, 9);
        sparseIntArray.put(R.id.tv_total_play_time, 10);
    }

    public C1846p1(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ConstraintLayout) objArr[6], (ProgressBar) objArr[9], (ImageView) objArr[7], (RelativeLayout) objArr[4], (RecyclerView) objArr[5], (TextView) objArr[3], (TextView) objArr[2], (AbstractC1939w3) objArr[1], (TextView) objArr[8], (TextView) objArr[10]);
        this.f8557L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8556K = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8494H);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8471O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8557L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8471O((AbstractC1939w3) obj, i11);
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
            this.f8557L = 0L;
        }
        AbstractC0901o.m4534m(this.f8494H);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8557L != 0) {
                    return true;
                }
                return this.f8494H.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8557L = 2L;
        }
        this.f8494H.mo4560w();
        m4545E();
    }

    public C1846p1(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 11, f8554M, f8555N));
    }
}
