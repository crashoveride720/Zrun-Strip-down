package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.h3 */
/* JADX INFO: loaded from: classes5.dex */
public class C1740h3 extends AbstractC1726g3 {

    /* JADX INFO: renamed from: P */
    public static final AbstractC0901o.i f8020P;

    /* JADX INFO: renamed from: Q */
    public static final SparseIntArray f8021Q;

    /* JADX INFO: renamed from: N */
    public final ConstraintLayout f8022N;

    /* JADX INFO: renamed from: O */
    public long f8023O;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(14);
        f8020P = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8021Q = sparseIntArray;
        sparseIntArray.put(R.id.select_ll, 2);
        sparseIntArray.put(R.id.select_sport_mode_rl, 3);
        sparseIntArray.put(R.id.sport_type_tv, 4);
        sparseIntArray.put(R.id.select_time_rl, 5);
        sparseIntArray.put(R.id.select_time_tv, 6);
        sparseIntArray.put(R.id.summary_ll, 7);
        sparseIntArray.put(R.id.time_tv, 8);
        sparseIntArray.put(R.id.distance_tv, 9);
        sparseIntArray.put(R.id.duration_tv, 10);
        sparseIntArray.put(R.id.frequency_tv, 11);
        sparseIntArray.put(R.id.kcal_tv, 12);
        sparseIntArray.put(R.id.f69571rv, 13);
    }

    public C1740h3(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[12], (RecyclerView) objArr[13], (LinearLayout) objArr[2], (RelativeLayout) objArr[3], (RelativeLayout) objArr[5], (TextView) objArr[6], (TextView) objArr[4], (LinearLayout) objArr[7], (TextView) objArr[8], (AbstractC1939w3) objArr[1]);
        this.f8023O = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8022N = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7940M);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8404O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8023O |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8404O((AbstractC1939w3) obj, i11);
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
            this.f8023O = 0L;
        }
        AbstractC0901o.m4534m(this.f7940M);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8023O != 0) {
                    return true;
                }
                return this.f7940M.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8023O = 2L;
        }
        this.f7940M.mo4560w();
        m4545E();
    }

    public C1740h3(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 14, f8020P, f8021Q));
    }
}
