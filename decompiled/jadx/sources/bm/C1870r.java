package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.r */
/* JADX INFO: loaded from: classes5.dex */
public class C1870r extends AbstractC1857q {

    /* JADX INFO: renamed from: M */
    public static final AbstractC0901o.i f8652M;

    /* JADX INFO: renamed from: N */
    public static final SparseIntArray f8653N;

    /* JADX INFO: renamed from: K */
    public final ConstraintLayout f8654K;

    /* JADX INFO: renamed from: L */
    public long f8655L;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(11);
        f8652M = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8653N = sparseIntArray;
        sparseIntArray.put(R.id.background_iv, 2);
        sparseIntArray.put(R.id.altitude_title_tv, 3);
        sparseIntArray.put(R.id.altitude_value_tv, 4);
        sparseIntArray.put(R.id.hint_tv, 5);
        sparseIntArray.put(R.id.info_container, 6);
        sparseIntArray.put(R.id.longitude_tv, 7);
        sparseIntArray.put(R.id.pressure_tv, 8);
        sparseIntArray.put(R.id.latitude_tv, 9);
        sparseIntArray.put(R.id.city_tv, 10);
    }

    public C1870r(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[3], (TextView) objArr[4], (ImageView) objArr[2], (TextView) objArr[10], (TextView) objArr[5], (LinearLayout) objArr[6], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[8], (AbstractC1939w3) objArr[1]);
        this.f8655L = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8654K = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8603J);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8488O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8655L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8488O((AbstractC1939w3) obj, i11);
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
            this.f8655L = 0L;
        }
        AbstractC0901o.m4534m(this.f8603J);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8655L != 0) {
                    return true;
                }
                return this.f8603J.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8655L = 2L;
        }
        this.f8603J.mo4560w();
        m4545E();
    }

    public C1870r(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 11, f8652M, f8653N));
    }
}
