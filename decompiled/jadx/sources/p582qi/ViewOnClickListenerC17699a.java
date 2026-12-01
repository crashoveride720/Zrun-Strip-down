package p582qi;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$style;
import dj.C13125k;
import vi.InterfaceC19521f;

/* JADX INFO: renamed from: qi.a */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC17699a extends DialogInterfaceOnCancelListenerC0987n implements View.OnClickListener {

    /* JADX INFO: renamed from: d */
    public TextView f90411d;

    /* JADX INFO: renamed from: e */
    public TextView f90412e;

    /* JADX INFO: renamed from: f */
    public TextView f90413f;

    /* JADX INFO: renamed from: g */
    public InterfaceC19521f f90414g;

    /* JADX INFO: renamed from: l */
    public static ViewOnClickListenerC17699a m86317l() {
        return new ViewOnClickListenerC17699a();
    }

    /* JADX INFO: renamed from: k */
    public final void m86318k() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(C13125k.m70564c(getContext()), -2);
        window.setGravity(80);
        window.setWindowAnimations(R$style.PictureThemeDialogFragmentAnim);
    }

    /* JADX INFO: renamed from: m */
    public void m86319m(InterfaceC19521f interfaceC19521f) {
        this.f90414g = interfaceC19521f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        InterfaceC19521f interfaceC19521f = this.f90414g;
        if (interfaceC19521f != null) {
            if (id2 == R$id.picture_tv_photo) {
                interfaceC19521f.mo63416a(view, 0);
            }
            if (id2 == R$id.picture_tv_video) {
                this.f90414g.mo63416a(view, 1);
            }
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (getDialog() != null) {
            getDialog().requestWindowFeature(1);
            if (getDialog().getWindow() != null) {
                getDialog().getWindow().setBackgroundDrawableResource(R.color.transparent);
            }
        }
        return layoutInflater.inflate(R$layout.picture_dialog_camera_selected, viewGroup);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        m86318k();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f90411d = (TextView) view.findViewById(R$id.picture_tv_photo);
        this.f90412e = (TextView) view.findViewById(R$id.picture_tv_video);
        this.f90413f = (TextView) view.findViewById(R$id.picture_tv_cancel);
        this.f90412e.setOnClickListener(this);
        this.f90411d.setOnClickListener(this);
        this.f90413f.setOnClickListener(this);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n
    public void show(FragmentManager fragmentManager, String str) {
        AbstractC0994q0 abstractC0994q0M4873p = fragmentManager.m4873p();
        abstractC0994q0M4873p.m5116e(this, str);
        abstractC0994q0M4873p.mo4964i();
    }
}
