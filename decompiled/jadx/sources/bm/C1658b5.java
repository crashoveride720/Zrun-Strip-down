package bm;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import com.zijun.zrun.R;

/* JADX INFO: renamed from: bm.b5 */
/* JADX INFO: loaded from: classes5.dex */
public class C1658b5 extends AbstractC1644a5 {

    /* JADX INFO: renamed from: U */
    public static final AbstractC0901o.i f7506U = null;

    /* JADX INFO: renamed from: V */
    public static final SparseIntArray f7507V;

    /* JADX INFO: renamed from: S */
    public final ConstraintLayout f7508S;

    /* JADX INFO: renamed from: T */
    public long f7509T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7507V = sparseIntArray;
        sparseIntArray.put(R.id.home_bar, 1);
        sparseIntArray.put(R.id.video_voice_rl, 2);
        sparseIntArray.put(R.id.voice_icon, 3);
        sparseIntArray.put(R.id.switch_voice, 4);
        sparseIntArray.put(R.id.video_quality_rl, 5);
        sparseIntArray.put(R.id.video_quality_icon, 6);
        sparseIntArray.put(R.id.hd_tv, 7);
        sparseIntArray.put(R.id.video_frame_rate_rl, 8);
        sparseIntArray.put(R.id.video_frame_rate_icon, 9);
        sparseIntArray.put(R.id.fps_tv, 10);
        sparseIntArray.put(R.id.firmware_upgrade_rl, 11);
        sparseIntArray.put(R.id.firmware_upgrade_icon, 12);
        sparseIntArray.put(R.id.unbind_device_rl, 13);
        sparseIntArray.put(R.id.unbind_device_icon, 14);
        sparseIntArray.put(R.id.feedback_rl, 15);
        sparseIntArray.put(R.id.feedback_icon, 16);
        sparseIntArray.put(R.id.app_version_rl, 17);
        sparseIntArray.put(R.id.app_version_icon, 18);
    }

    public C1658b5(InterfaceC0891f interfaceC0891f, View view, Object[] objArr) {
        super(interfaceC0891f, view, 0, (AppCompatImageView) objArr[18], (RelativeLayout) objArr[17], (AppCompatImageView) objArr[16], (RelativeLayout) objArr[15], (AppCompatImageView) objArr[12], (RelativeLayout) objArr[11], (TextView) objArr[10], (TextView) objArr[7], (RelativeLayout) objArr[1], (Switch) objArr[4], (AppCompatImageView) objArr[14], (RelativeLayout) objArr[13], (AppCompatImageView) objArr[9], (RelativeLayout) objArr[8], (AppCompatImageView) objArr[6], (RelativeLayout) objArr[5], (RelativeLayout) objArr[2], (AppCompatImageView) objArr[3]);
        this.f7509T = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f7508S = constraintLayout;
        constraintLayout.setTag(null);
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
            this.f7509T = 0L;
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: u */
    public boolean mo4559u() {
        synchronized (this) {
            try {
                return this.f7509T != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.AbstractC0901o
    /* JADX INFO: renamed from: w */
    public void mo4560w() {
        synchronized (this) {
            this.f7509T = 1L;
        }
        m4545E();
    }

    public C1658b5(InterfaceC0891f interfaceC0891f, View view) {
        this(interfaceC0891f, view, AbstractC0901o.m4542z(interfaceC0891f, view, 19, f7506U, f7507V));
    }
}
