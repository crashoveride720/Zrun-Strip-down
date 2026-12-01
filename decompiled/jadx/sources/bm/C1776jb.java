package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.mcxtzhang.swipemenulib.SwipeMenuLayout;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.jb */
/* JADX INFO: loaded from: classes5.dex */
public class C1776jb extends AbstractC1762ib {

    /* JADX INFO: renamed from: K */
    public static final AbstractC0901o.i f8221K = null;

    /* JADX INFO: renamed from: L */
    public static final SparseIntArray f8222L;

    /* JADX INFO: renamed from: I */
    public final SwipeMenuLayout f8223I;

    /* JADX INFO: renamed from: J */
    public long f8224J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8222L = sparseIntArray;
        sparseIntArray.put(R.id.card_record, 1);
        sparseIntArray.put(R.id.iv_type_icon, 2);
        sparseIntArray.put(R.id.tv_type, 3);
        sparseIntArray.put(R.id.tv_distance, 4);
        sparseIntArray.put(R.id.tv_time, 5);
        sparseIntArray.put(R.id.tv_duration, 6);
        sparseIntArray.put(R.id.tv_speed, 7);
        sparseIntArray.put(R.id.tv_delete, 8);
    }

    public C1776jb(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (CardView) objArr[1], (ImageView) objArr[2], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[3]);
        this.f8224J = -1L;
        SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) objArr[0];
        this.f8223I = swipeMenuLayout;
        swipeMenuLayout.setTag(null);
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
            this.f8224J = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8224J != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8224J = 1L;
        }
        m4545E();
    }

    public C1776jb(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 9, f8221K, f8222L));
    }
}
