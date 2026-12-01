package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.lifecycle.LifecycleOwner;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.video.edit.widget.CircleReferenceOverlay;
import com.zijun.zrun.p266ui.video.edit.widget.ScalableVideoContainer;
import com.zijun.zrun.p266ui.video.edit.widget.VideoTimelineView;
import p500nn.C16555j;

/* JADX INFO: renamed from: bm.h4 */
/* JADX INFO: loaded from: classes5.dex */
public class C1741h4 extends AbstractC1727g4 {

    /* JADX INFO: renamed from: Q */
    public static final AbstractC0901o.i f8024Q;

    /* JADX INFO: renamed from: R */
    public static final SparseIntArray f8025R;

    /* JADX INFO: renamed from: O */
    public final ConstraintLayout f8026O;

    /* JADX INFO: renamed from: P */
    public long f8027P;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(14);
        f8024Q = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8025R = sparseIntArray;
        sparseIntArray.put(R.id.duration_text, 2);
        sparseIntArray.put(R.id.video_preview_container, 3);
        sparseIntArray.put(R.id.scalable_video_container, 4);
        sparseIntArray.put(R.id.video_view, 5);
        sparseIntArray.put(R.id.circle_reference_overlay, 6);
        sparseIntArray.put(R.id.loading_progress, 7);
        sparseIntArray.put(R.id.bottom_control_panel, 8);
        sparseIntArray.put(R.id.time_range_text, 9);
        sparseIntArray.put(R.id.video_timeline_view, 10);
        sparseIntArray.put(R.id.btn_cancel, 11);
        sparseIntArray.put(R.id.btn_play, 12);
        sparseIntArray.put(R.id.btn_confirm, 13);
    }

    public C1741h4(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LinearLayout) objArr[8], (TextView) objArr[11], (TextView) objArr[13], (ImageButton) objArr[12], (CircleReferenceOverlay) objArr[6], (TextView) objArr[2], (ProgressBar) objArr[7], (ScalableVideoContainer) objArr[4], (TextView) objArr[9], (AbstractC1939w3) objArr[1], (FrameLayout) objArr[3], (VideoTimelineView) objArr[10], (VideoView) objArr[5]);
        this.f8027P = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8026O = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7950J);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: P */
    private boolean m8405P(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8027P |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8405P((AbstractC1939w3) obj, i11);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: H */
    public void mo4547H(LifecycleOwner lifecycleOwner) {
        super.mo4547H(lifecycleOwner);
        this.f7950J.mo4547H(lifecycleOwner);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: J */
    public boolean mo4549J(int i10, Object obj) {
        if (6 != i10) {
            return false;
        }
        mo8393O((C16555j) obj);
        return true;
    }

    @Override // bm.AbstractC1727g4
    /* JADX INFO: renamed from: O */
    public void mo8393O(C16555j c16555j) {
        this.f7954N = c16555j;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8027P = 0L;
        }
        AbstractC0901o.m4534m(this.f7950J);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8027P != 0) {
                    return true;
                }
                return this.f7950J.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8027P = 4L;
        }
        this.f7950J.mo4560w();
        m4545E();
    }

    public C1741h4(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 14, f8024Q, f8025R));
    }
}
