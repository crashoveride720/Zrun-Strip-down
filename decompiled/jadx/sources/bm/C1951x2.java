package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.x2 */
/* JADX INFO: loaded from: classes5.dex */
public class C1951x2 extends AbstractC1938w2 {

    /* JADX INFO: renamed from: U */
    public static final AbstractC0901o.i f9031U;

    /* JADX INFO: renamed from: V */
    public static final SparseIntArray f9032V;

    /* JADX INFO: renamed from: S */
    public final LinearLayout f9033S;

    /* JADX INFO: renamed from: T */
    public long f9034T;

    static {
        AbstractC0901o.i iVar = new AbstractC0901o.i(19);
        f9031U = iVar;
        iVar.m4562a(0, new String[]{"activity_toolbar"}, new int[]{1}, new int[]{R.layout.activity_toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9032V = sparseIntArray;
        sparseIntArray.put(R.id.tv_status, 2);
        sparseIntArray.put(R.id.btn_view_schedule, 3);
        sparseIntArray.put(R.id.et_add_title, 4);
        sparseIntArray.put(R.id.et_add_time, 5);
        sparseIntArray.put(R.id.et_add_location, 6);
        sparseIntArray.put(R.id.btn_add_schedule, 7);
        sparseIntArray.put(R.id.et_delete_id, 8);
        sparseIntArray.put(R.id.btn_delete_schedule, 9);
        sparseIntArray.put(R.id.et_update_id, 10);
        sparseIntArray.put(R.id.et_update_new_title, 11);
        sparseIntArray.put(R.id.et_update_new_time, 12);
        sparseIntArray.put(R.id.btn_update_schedule, 13);
        sparseIntArray.put(R.id.et_search_keyword, 14);
        sparseIntArray.put(R.id.btn_search_schedule, 15);
        sparseIntArray.put(R.id.et_custom_input, 16);
        sparseIntArray.put(R.id.btn_custom_request, 17);
        sparseIntArray.put(R.id.tv_result, 18);
    }

    public C1951x2(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 1, (Button) objArr[7], (Button) objArr[17], (Button) objArr[9], (Button) objArr[15], (Button) objArr[13], (Button) objArr[3], (EditText) objArr[6], (EditText) objArr[5], (EditText) objArr[4], (EditText) objArr[16], (EditText) objArr[8], (EditText) objArr[14], (EditText) objArr[10], (EditText) objArr[12], (EditText) objArr[11], (AbstractC1939w3) objArr[1], (TextView) objArr[18], (TextView) objArr[2]);
        this.f9034T = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f9033S = linearLayout;
        linearLayout.setTag(null);
        m4546G(this.f8955P);
        m4548I(view);
        mo4560w();
    }

    /* JADX INFO: renamed from: O */
    private boolean m8533O(AbstractC1939w3 abstractC1939w3, int i10) {
        if (i10 != 0) {
            return false;
        }
        synchronized (this) {
            this.f9034T |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: A */
    public boolean mo4543A(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return m8533O((AbstractC1939w3) obj, i11);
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
            this.f9034T = 0L;
        }
        AbstractC0901o.m4534m(this.f8955P);
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                if (this.f9034T != 0) {
                    return true;
                }
                return this.f8955P.mo4559u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f9034T = 2L;
        }
        this.f8955P.mo4560w();
        m4545E();
    }

    public C1951x2(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 19, f9031U, f9032V));
    }
}
