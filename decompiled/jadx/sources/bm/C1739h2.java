package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.h2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1739h2 extends AbstractC1725g2 {

    /* JADX INFO: renamed from: S */
    public static final AbstractC0901o.i f8016S;

    /* JADX INFO: renamed from: T */
    public static final SparseIntArray f8017T;

    /* JADX INFO: renamed from: Q */
    public final ConstraintLayout f8018Q;

    /* JADX INFO: renamed from: R */
    public long f8019R;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(17);
        f8016S = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8017T = sparseIntArray;
        sparseIntArray.put(R.id.not_disturb_rl, 2);
        sparseIntArray.put(R.id.not_disturb_switch, 3);
        sparseIntArray.put(R.id.start_time_rl, 4);
        sparseIntArray.put(R.id.not_disturb_start_time_tv, 5);
        sparseIntArray.put(R.id.end_time_rl, 6);
        sparseIntArray.put(R.id.not_disturb_end_time_tv, 7);
        sparseIntArray.put(R.id.raise_wrist_rl, 8);
        sparseIntArray.put(R.id.raise_wrist_switch, 9);
        sparseIntArray.put(R.id.screen_time_rl, 10);
        sparseIntArray.put(R.id.screen_time_tv, 11);
        sparseIntArray.put(R.id.time_mode_rl, 12);
        sparseIntArray.put(R.id.time_mode_tv, 13);
        sparseIntArray.put(R.id.length_unit_mode_rl, 14);
        sparseIntArray.put(R.id.length_unit_mode_tv, 15);
        sparseIntArray.put(R.id.device_upgrade_rl, 16);
    }

    public C1739h2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (RelativeLayout) objArr[16], (RelativeLayout) objArr[6], (RelativeLayout) objArr[14], (TextView) objArr[15], (TextView) objArr[7], (RelativeLayout) objArr[2], (TextView) objArr[5], (Switch) objArr[3], (RelativeLayout) objArr[8], (Switch) objArr[9], (RelativeLayout) objArr[10], (TextView) objArr[11], (RelativeLayout) objArr[4], (RelativeLayout) objArr[12], (TextView) objArr[13], (AbstractC1939w3) objArr[1]);
        this.f8019R = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8018Q = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7927P);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8403O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8019R |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8403O((AbstractC1939w3) obj, i11);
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
            this.f8019R = 0L;
        }
        AbstractC0901o.m4534m(this.f7927P);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8019R != 0) {
                    return true;
                }
                return this.f7927P.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8019R = 2L;
        }
        this.f7927P.mo4560w();
        m4545E();
    }

    public C1739h2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 17, f8016S, f8017T));
    }
}
