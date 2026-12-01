package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import cm.C2267j0;
import com.zijun.zrun.R;
import p770z1.C20936a;

/* JADX INFO: renamed from: bm.ba */
/* JADX INFO: loaded from: classes5.dex */
public class C1663ba extends AbstractC1649aa {

    /* JADX INFO: renamed from: K */
    public static final AbstractC0901o.i f7523K = null;

    /* JADX INFO: renamed from: L */
    public static final SparseIntArray f7524L;

    /* JADX INFO: renamed from: J */
    public long f7525J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7524L = sparseIntArray;
        sparseIntArray.put(R.id.line_iv, 3);
        sparseIntArray.put(R.id.llActions, 4);
        sparseIntArray.put(R.id.ivView, 5);
        sparseIntArray.put(R.id.ivRename, 6);
        sparseIntArray.put(R.id.ivDelete, 7);
    }

    public C1663ba(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ConstraintLayout) objArr[0], (ImageView) objArr[7], (ImageView) objArr[6], (ImageView) objArr[5], (ImageView) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[2], (TextView) objArr[1]);
        this.f7525J = -1L;
        this.f7467A.setTag(null);
        this.f7473G.setTag(null);
        this.f7474H.setTag(null);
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
        if (2 != i10) {
            return false;
        }
        mo8347Q((C2267j0) obj);
        return true;
    }

    @Override // bm.AbstractC1649aa
    /* JADX INFO: renamed from: Q */
    public void mo8347Q(C2267j0 c2267j0) {
        this.f7475I = c2267j0;
        synchronized (this) {
            this.f7525J |= 1;
        }
        notifyPropertyChanged(2);
        super.m4545E();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        String strM9472c;
        String strM9470a;
        synchronized (this) {
            j10 = this.f7525J;
            this.f7525J = 0L;
        }
        C2267j0 c2267j0 = this.f7475I;
        long j11 = j10 & 3;
        if (j11 == 0 || c2267j0 == null) {
            strM9472c = null;
            strM9470a = null;
        } else {
            strM9472c = c2267j0.m9472c();
            strM9470a = c2267j0.m9470a();
        }
        if (j11 != 0) {
            C20936a.m98117b(this.f7473G, strM9470a);
            C20936a.m98117b(this.f7474H, strM9472c);
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7525J != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7525J = 2L;
        }
        m4545E();
    }

    public C1663ba(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 8, f7523K, f7524L));
    }
}
