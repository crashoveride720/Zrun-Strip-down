package lk;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mapapi.map.MapView;
import com.zijun.baidu.R$id;

/* JADX INFO: renamed from: lk.b */
/* JADX INFO: loaded from: classes5.dex */
public class C15750b extends AbstractC15749a {

    /* JADX INFO: renamed from: W */
    public static final AbstractC0901o.i f83992W = null;

    /* JADX INFO: renamed from: X */
    public static final SparseIntArray f83993X;

    /* JADX INFO: renamed from: U */
    public final RelativeLayout f83994U;

    /* JADX INFO: renamed from: V */
    public long f83995V;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f83993X = sparseIntArray;
        sparseIntArray.put(R$id.mapview, 1);
        sparseIntArray.put(R$id.ll_poiview, 2);
        sparseIntArray.put(R$id.rc_poiview, 3);
        sparseIntArray.put(R$id.btn_back_home, 4);
        sparseIntArray.put(R$id.top_search_layout, 5);
        sparseIntArray.put(R$id.btn_back_search, 6);
        sparseIntArray.put(R$id.ed_start, 7);
        sparseIntArray.put(R$id.ed_end, 8);
        sparseIntArray.put(R$id.iv_switchadd, 9);
        sparseIntArray.put(R$id.ll_navitype_bike, 10);
        sparseIntArray.put(R$id.iv_navitype_bike, 11);
        sparseIntArray.put(R$id.tv_navitype_bike, 12);
        sparseIntArray.put(R$id.ll_navitype_walk, 13);
        sparseIntArray.put(R$id.iv_navitype_walk, 14);
        sparseIntArray.put(R$id.tv_navitype_walk, 15);
        sparseIntArray.put(R$id.ll_navitype_drive, 16);
        sparseIntArray.put(R$id.iv_navitype_drive, 17);
        sparseIntArray.put(R$id.tv_navitype_drive, 18);
        sparseIntArray.put(R$id.ll_startnavi_content, 19);
        sparseIntArray.put(R$id.btn_startnavi, 20);
    }

    public C15750b(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (ImageButton) objArr[4], (ImageButton) objArr[6], (Button) objArr[20], (EditText) objArr[8], (EditText) objArr[7], (ImageView) objArr[11], (ImageView) objArr[17], (ImageView) objArr[14], (ImageButton) objArr[9], (LinearLayout) objArr[10], (LinearLayout) objArr[16], (LinearLayout) objArr[13], (LinearLayout) objArr[2], (LinearLayout) objArr[19], (MapView) objArr[1], (RecyclerView) objArr[3], (LinearLayout) objArr[5], (TextView) objArr[12], (TextView) objArr[18], (TextView) objArr[15]);
        this.f83995V = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f83994U = relativeLayout;
        relativeLayout.setTag(null);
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
            this.f83995V = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f83995V != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f83995V = 1L;
        }
        m4545E();
    }

    public C15750b(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 21, f83992W, f83993X));
    }
}
