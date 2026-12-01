package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ha */
/* JADX INFO: loaded from: classes5.dex */
public class C1747ha extends AbstractC1733ga {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8046E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8047F;

    /* JADX INFO: renamed from: C */
    public final LinearLayout f8048C;

    /* JADX INFO: renamed from: D */
    public long f8049D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8047F = sparseIntArray;
        sparseIntArray.put(R.id.dial_iv, 1);
        sparseIntArray.put(R.id.dial_status_tv, 2);
    }

    public C1747ha(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageView) objArr[1], (TextView) objArr[2]);
        this.f8049D = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f8048C = linearLayout;
        linearLayout.setTag(null);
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
            this.f8049D = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8049D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8049D = 1L;
        }
        m4545E();
    }

    public C1747ha(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 3, f8046E, f8047F));
    }
}
