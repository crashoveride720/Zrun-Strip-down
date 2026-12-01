package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import nl.C16509h;
import p770z1.C20936a;

/* JADX INFO: renamed from: bm.na */
/* JADX INFO: loaded from: classes5.dex */
public class C1829na extends AbstractC1816ma {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8473E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8474F = null;

    /* JADX INFO: renamed from: D */
    public long f8475D;

    public C1829na(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ConstraintLayout) objArr[0], (TextView) objArr[1]);
        this.f8475D = -1L;
        this.f8424A.setTag(null);
        this.f8425B.setTag(null);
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
        if (4 != i10) {
            return false;
        }
        mo8450Q((C16509h) obj);
        return true;
    }

    @Override // bm.AbstractC1816ma
    /* JADX INFO: renamed from: Q */
    public void mo8450Q(C16509h c16509h) {
        this.f8426C = c16509h;
        synchronized (this) {
            this.f8475D |= 1;
        }
        notifyPropertyChanged(4);
        super.m4545E();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        synchronized (this) {
            j10 = this.f8475D;
            this.f8475D = 0L;
        }
        C16509h c16509h = this.f8426C;
        long j11 = j10 & 3;
        String strM82989i = (j11 == 0 || c16509h == null) ? null : c16509h.m82989i();
        if (j11 != 0) {
            C20936a.m98117b(this.f8425B, strM82989i);
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8475D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8475D = 2L;
        }
        m4545E();
    }

    public C1829na(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 2, f8473E, f8474F));
    }
}
