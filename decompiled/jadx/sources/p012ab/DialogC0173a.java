package p012ab;

import android.app.Activity;
import android.view.View;
import bb.InterfaceC1573b;
import com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout;
import p753ya.AbstractViewOnClickListenerC20579i;

/* JADX INFO: renamed from: ab.a */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC0173a extends AbstractViewOnClickListenerC20579i {

    /* JADX INFO: renamed from: k */
    public DateWheelLayout f676k;

    /* JADX INFO: renamed from: l */
    public InterfaceC1573b f677l;

    public DialogC0173a(Activity activity) {
        super(activity);
    }

    @Override // p753ya.AbstractViewOnClickListenerC20579i
    /* JADX INFO: renamed from: A */
    public void mo797A() {
    }

    @Override // p753ya.AbstractViewOnClickListenerC20579i
    /* JADX INFO: renamed from: B */
    public void mo798B() {
        if (this.f677l != null) {
            this.f677l.mo8236a(this.f676k.getSelectedYear(), this.f676k.getSelectedMonth(), this.f676k.getSelectedDay());
        }
    }

    /* JADX INFO: renamed from: C */
    public final DateWheelLayout m799C() {
        return this.f676k;
    }

    /* JADX INFO: renamed from: D */
    public void m800D(InterfaceC1573b interfaceC1573b) {
        this.f677l = interfaceC1573b;
    }

    @Override // p753ya.AbstractViewOnClickListenerC20579i
    /* JADX INFO: renamed from: v */
    public View mo801v() {
        DateWheelLayout dateWheelLayout = new DateWheelLayout(this.f101229a);
        this.f676k = dateWheelLayout;
        return dateWheelLayout;
    }
}
