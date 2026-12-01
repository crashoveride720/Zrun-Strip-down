package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RangeProgressBar;

/* JADX INFO: renamed from: bm.h7 */
/* JADX INFO: loaded from: classes5.dex */
public class C1744h7 extends AbstractC1730g7 {

    /* JADX INFO: renamed from: G */
    public static final AbstractC0901o.i f8036G = null;

    /* JADX INFO: renamed from: H */
    public static final SparseIntArray f8037H;

    /* JADX INFO: renamed from: F */
    public long f8038F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8037H = sparseIntArray;
        sparseIntArray.put(R.id.home_sport_icon, 1);
        sparseIntArray.put(R.id.data_name_tv, 2);
        sparseIntArray.put(R.id.data_tv, 3);
        sparseIntArray.put(R.id.rang_progress_bar, 4);
    }

    public C1744h7(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[2], (TextView) objArr[3], (ImageView) objArr[1], (RangeProgressBar) objArr[4], (CardView) objArr[0]);
        this.f8038F = -1L;
        this.f7982E.setTag(null);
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
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        synchronized (this) {
            this.f8038F = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8038F != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8038F = 1L;
        }
        m4545E();
    }

    public C1744h7(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 5, f8036G, f8037H));
    }
}
