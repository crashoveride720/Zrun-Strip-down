package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.ic */
/* JADX INFO: loaded from: classes5.dex */
public class C1763ic extends AbstractC1749hc {

    /* JADX INFO: renamed from: V */
    public static final AbstractC0901o.i f8173V;

    /* JADX INFO: renamed from: W */
    public static final SparseIntArray f8174W;

    /* JADX INFO: renamed from: T */
    public final LinearLayout f8175T;

    /* JADX INFO: renamed from: U */
    public long f8176U;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(20);
        f8173V = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8174W = sparseIntArray;
        sparseIntArray.put(R.id.container_main, 2);
        sparseIntArray.put(R.id.switch_enable_period, 3);
        sparseIntArray.put(R.id.period_info_container, 4);
        sparseIntArray.put(R.id.llyout_period_length, 5);
        sparseIntArray.put(R.id.text_period_length, 6);
        sparseIntArray.put(R.id.llyout_cycle_length, 7);
        sparseIntArray.put(R.id.text_cycle_length, 8);
        sparseIntArray.put(R.id.llyout_last_period_date, 9);
        sparseIntArray.put(R.id.text_last_period_date, 10);
        sparseIntArray.put(R.id.container_main1, 11);
        sparseIntArray.put(R.id.switch_enable_reminder, 12);
        sparseIntArray.put(R.id.period_tip_container, 13);
        sparseIntArray.put(R.id.llyout_menses_reminder, 14);
        sparseIntArray.put(R.id.text_menses_reminder, 15);
        sparseIntArray.put(R.id.llyout_ovulation_reminder, 16);
        sparseIntArray.put(R.id.text_ovulation_reminder, 17);
        sparseIntArray.put(R.id.llyout_reminder_time, 18);
        sparseIntArray.put(R.id.text_reminder_time, 19);
    }

    public C1763ic(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (LinearLayout) objArr[2], (LinearLayout) objArr[11], (LinearLayout) objArr[7], (LinearLayout) objArr[9], (LinearLayout) objArr[14], (LinearLayout) objArr[16], (LinearLayout) objArr[5], (LinearLayout) objArr[18], (LinearLayout) objArr[4], (LinearLayout) objArr[13], (ToggleButton) objArr[3], (ToggleButton) objArr[12], (TextView) objArr[8], (TextView) objArr[10], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[6], (TextView) objArr[19], (AbstractC1939w3) objArr[1]);
        this.f8176U = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f8175T = linearLayout;
        linearLayout.setTag(null);
        m4546G(this.f8072S);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8416O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8176U |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8416O((AbstractC1939w3) obj, i11);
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
            this.f8176U = 0L;
        }
        AbstractC0901o.m4534m(this.f8072S);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8176U != 0) {
                    return true;
                }
                return this.f8072S.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8176U = 2L;
        }
        this.f8072S.mo4560w();
        m4545E();
    }

    public C1763ic(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 20, f8173V, f8174W));
    }
}
