package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.va */
/* JADX INFO: loaded from: classes5.dex */
public class C1933va extends AbstractC1920ua {

    /* JADX INFO: renamed from: F */
    public static final AbstractC0901o.i f8921F = null;

    /* JADX INFO: renamed from: G */
    public static final SparseIntArray f8922G;

    /* JADX INFO: renamed from: E */
    public long f8923E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8922G = sparseIntArray;
        sparseIntArray.put(R.id.offline_item_name_tv, 1);
        sparseIntArray.put(R.id.offline_item_date_tv, 2);
        sparseIntArray.put(R.id.offline_item_check_iv, 3);
    }

    public C1933va(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (LinearLayout) objArr[0], (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.f8923E = -1L;
        this.f8870A.setTag(null);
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
            this.f8923E = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8923E != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8923E = 1L;
        }
        m4545E();
    }

    public C1933va(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 4, f8921F, f8922G));
    }
}
