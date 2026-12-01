package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.d4 */
/* JADX INFO: loaded from: classes5.dex */
public class C1685d4 extends AbstractC1671c4 {

    /* JADX INFO: renamed from: H */
    public static final AbstractC0901o.i f7664H;

    /* JADX INFO: renamed from: I */
    public static final SparseIntArray f7665I;

    /* JADX INFO: renamed from: F */
    public final LinearLayout f7666F;

    /* JADX INFO: renamed from: G */
    public long f7667G;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(6);
        f7664H = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7665I = sparseIntArray;
        sparseIntArray.put(R.id.btn_select_video, 2);
        sparseIntArray.put(R.id.tv_video_info, 3);
        sparseIntArray.put(R.id.btn_start_convert, 4);
        sparseIntArray.put(R.id.progress_bar, 5);
    }

    public C1685d4(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (Button) objArr[2], (Button) objArr[4], (ProgressBar) objArr[5], (AbstractC1939w3) objArr[1], (TextView) objArr[3]);
        this.f7667G = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f7666F = linearLayout;
        linearLayout.setTag(null);
        m4546G(this.f7575D);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8373O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7667G |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8373O((AbstractC1939w3) obj, i11);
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
            this.f7667G = 0L;
        }
        AbstractC0901o.m4534m(this.f7575D);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7667G != 0) {
                    return true;
                }
                return this.f7575D.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7667G = 2L;
        }
        this.f7575D.mo4560w();
        m4545E();
    }

    public C1685d4(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 6, f7664H, f7665I));
    }
}
