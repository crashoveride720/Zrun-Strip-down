package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import p770z1.C20936a;

/* JADX INFO: renamed from: bm.l8 */
/* JADX INFO: loaded from: classes5.dex */
public class C1801l8 extends AbstractC1787k8 {

    /* JADX INFO: renamed from: E */
    public static final AbstractC0901o.i f8341E = null;

    /* JADX INFO: renamed from: F */
    public static final SparseIntArray f8342F = null;

    /* JADX INFO: renamed from: D */
    public long f8343D;

    public C1801l8(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (LinearLayout) objArr[0], (TextView) objArr[1]);
        this.f8343D = -1L;
        this.f8285A.setTag(null);
        this.f8286B.setTag(null);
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
        if (1 != i10) {
            return false;
        }
        mo8427Q((Boolean) obj);
        return true;
    }

    @Override // bm.AbstractC1787k8
    /* JADX INFO: renamed from: Q */
    public void mo8427Q(Boolean bool) {
        this.f8287C = bool;
        synchronized (this) {
            this.f8343D |= 1;
        }
        notifyPropertyChanged(1);
        super.m4545E();
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: k */
    public void mo4554k() {
        long j10;
        float dimension;
        int iM4538r;
        synchronized (this) {
            j10 = this.f8343D;
            this.f8343D = 0L;
        }
        Boolean bool = this.f8287C;
        long j11 = j10 & 3;
        if (j11 != 0) {
            boolean zM4525F = AbstractC0901o.m4525F(bool);
            if (j11 != 0) {
                j10 |= zM4525F ? 40L : 20L;
            }
            dimension = this.f8286B.getResources().getDimension(zM4525F ? R.dimen.dimen_24sp : R.dimen.dimen_20sp);
            iM4538r = AbstractC0901o.m4538r(this.f8286B, zM4525F ? R.color.font_color_2 : R.color.tab_unselected_color);
        } else {
            dimension = LlmConfig.TEMPERATURE_MIN;
            iM4538r = 0;
        }
        if ((j10 & 3) != 0) {
            this.f8286B.setTextColor(iM4538r);
            C20936a.m98118c(this.f8286B, dimension);
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f8343D != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8343D = 2L;
        }
        m4545E();
    }

    public C1801l8(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 2, f8341E, f8342F));
    }
}
