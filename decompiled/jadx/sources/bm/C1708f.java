package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.ThemeButton;

/* JADX INFO: renamed from: bm.f */
/* JADX INFO: loaded from: classes5.dex */
public class C1708f extends AbstractC1694e {

    /* JADX INFO: renamed from: U */
    public static final AbstractC0901o.i f7837U;

    /* JADX INFO: renamed from: V */
    public static final SparseIntArray f7838V;

    /* JADX INFO: renamed from: S */
    public final ConstraintLayout f7839S;

    /* JADX INFO: renamed from: T */
    public long f7840T;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(19);
        f7837U = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7838V = sparseIntArray;
        sparseIntArray.put(R.id.relativeLayout, 2);
        sparseIntArray.put(R.id.time_wheel_layout, 3);
        sparseIntArray.put(R.id.repeat_tv, 4);
        sparseIntArray.put(R.id.linearLayout, 5);
        sparseIntArray.put(R.id.tv_remind_repeat_mon, 6);
        sparseIntArray.put(R.id.tv_remind_repeat_tue, 7);
        sparseIntArray.put(R.id.tv_remind_repeat_wed, 8);
        sparseIntArray.put(R.id.tv_remind_repeat_thu, 9);
        sparseIntArray.put(R.id.tv_remind_repeat_fri, 10);
        sparseIntArray.put(R.id.tv_remind_repeat_sat, 11);
        sparseIntArray.put(R.id.tv_remind_repeat_sun, 12);
        sparseIntArray.put(R.id.ring_tv_rl, 13);
        sparseIntArray.put(R.id.ring_tv, 14);
        sparseIntArray.put(R.id.switch_s, 15);
        sparseIntArray.put(R.id.ring_select_rl, 16);
        sparseIntArray.put(R.id.ring_name_tv, 17);
        sparseIntArray.put(R.id.delete_bt, 18);
    }

    public C1708f(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (ThemeButton) objArr[18], (LinearLayout) objArr[5], (RelativeLayout) objArr[2], (TextView) objArr[4], (TextView) objArr[17], (RelativeLayout) objArr[16], (TextView) objArr[14], (RelativeLayout) objArr[13], (Switch) objArr[15], (TimeWheelLayout) objArr[3], (AbstractC1939w3) objArr[1], (TextView) objArr[10], (TextView) objArr[6], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[8]);
        this.f7840T = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7839S = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f7705K);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8386O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f7840T |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8386O((AbstractC1939w3) obj, i11);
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
            this.f7840T = 0L;
        }
        AbstractC0901o.m4534m(this.f7705K);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f7840T != 0) {
                    return true;
                }
                return this.f7705K.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7840T = 2L;
        }
        this.f7705K.mo4560w();
        m4545E();
    }

    public C1708f(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 19, f7837U, f7838V));
    }
}
