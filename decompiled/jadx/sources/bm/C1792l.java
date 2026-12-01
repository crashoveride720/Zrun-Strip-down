package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.l */
/* JADX INFO: loaded from: classes5.dex */
public class C1792l extends AbstractC1778k {

    /* JADX INFO: renamed from: K */
    public static final AbstractC0901o.i f8306K;

    /* JADX INFO: renamed from: L */
    public static final SparseIntArray f8307L;

    /* JADX INFO: renamed from: I */
    public final ConstraintLayout f8308I;

    /* JADX INFO: renamed from: J */
    public long f8309J;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(9);
        f8306K = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8307L = sparseIntArray;
        sparseIntArray.put(R.id.input_container, 2);
        sparseIntArray.put(R.id.input_et, 3);
        sparseIntArray.put(R.id.voice_iv, 4);
        sparseIntArray.put(R.id.generate_btn, 5);
        sparseIntArray.put(R.id.generating_pb, 6);
        sparseIntArray.put(R.id.result_rv, 7);
        sparseIntArray.put(R.id.loading_tv, 8);
    }

    public C1792l(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (Button) objArr[5], (ProgressBar) objArr[6], (ConstraintLayout) objArr[2], (EditText) objArr[3], (TextView) objArr[8], (RecyclerView) objArr[7], (AbstractC1939w3) objArr[1], (ImageView) objArr[4]);
        this.f8309J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f8308I = constraintLayout;
        constraintLayout.setTag(null);
        m4546G(this.f8236G);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8435O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8309J |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8435O((AbstractC1939w3) obj, i11);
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
            this.f8309J = 0L;
        }
        AbstractC0901o.m4534m(this.f8236G);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f8309J != 0) {
                    return true;
                }
                return this.f8236G.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f8309J = 2L;
        }
        this.f8236G.mo4560w();
        m4545E();
    }

    public C1792l(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 9, f8306K, f8307L));
    }
}
