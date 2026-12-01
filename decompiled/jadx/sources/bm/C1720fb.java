package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.fb */
/* JADX INFO: loaded from: classes5.dex */
public class C1720fb extends AbstractC1706eb {

    /* JADX INFO: renamed from: I */
    public static final AbstractC0901o.i f7883I = null;

    /* JADX INFO: renamed from: J */
    public static final SparseIntArray f7884J;

    /* JADX INFO: renamed from: G */
    public final ConstraintLayout f7885G;

    /* JADX INFO: renamed from: H */
    public long f7886H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7884J = sparseIntArray;
        sparseIntArray.put(R.id.sport_type_iv, 1);
        sparseIntArray.put(R.id.sport_type_tv, 2);
        sparseIntArray.put(R.id.sport_distance_tv, 3);
        sparseIntArray.put(R.id.sport_time_tv, 4);
        sparseIntArray.put(R.id.time_tv, 5);
        sparseIntArray.put(R.id.speed_tv, 6);
    }

    public C1720fb(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[4], (ImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[5]);
        this.f7886H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7885G = constraintLayout;
        constraintLayout.setTag(null);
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
            this.f7886H = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7886H != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7886H = 1L;
        }
        m4545E();
    }

    public C1720fb(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 7, f7883I, f7884J));
    }
}
