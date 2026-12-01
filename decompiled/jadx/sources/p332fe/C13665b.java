package p332fe;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.f70;
import com.google.android.gms.internal.ads.h70;
import com.google.android.gms.internal.ads.k80;
import p515od.InterfaceC16762o;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: fe.b */
/* JADX INFO: loaded from: classes3.dex */
public class C13665b extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC16762o f76445a;

    /* JADX INFO: renamed from: b */
    public boolean f76446b;

    /* JADX INFO: renamed from: c */
    public f70 f76447c;

    /* JADX INFO: renamed from: d */
    public ImageView.ScaleType f76448d;

    /* JADX INFO: renamed from: e */
    public boolean f76449e;

    /* JADX INFO: renamed from: f */
    public h70 f76450f;

    public C13665b(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m72951a(f70 f70Var) {
        this.f76447c = f70Var;
        if (this.f76446b) {
            f70Var.mo49070a(this.f76445a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m72952b(h70 h70Var) {
        this.f76450f = h70Var;
        if (this.f76449e) {
            h70Var.mo50189a(this.f76448d);
        }
    }

    public InterfaceC16762o getMediaContent() {
        return this.f76445a;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        this.f76449e = true;
        this.f76448d = scaleType;
        h70 h70Var = this.f76450f;
        if (h70Var != null) {
            h70Var.mo50189a(scaleType);
        }
    }

    public void setMediaContent(InterfaceC16762o interfaceC16762o) {
        boolean zMo50644q0;
        this.f76446b = true;
        this.f76445a = interfaceC16762o;
        f70 f70Var = this.f76447c;
        if (f70Var != null) {
            f70Var.mo49070a(interfaceC16762o);
        }
        if (interfaceC16762o == null) {
            return;
        }
        try {
            k80 k80VarM83919p = interfaceC16762o.m83919p();
            if (k80VarM83919p != null) {
                if (!interfaceC16762o.m83917a()) {
                    if (interfaceC16762o.m83918k()) {
                        zMo50644q0 = k80VarM83919p.mo50644q0(BinderC19072b.m92462n1(this));
                    }
                    removeAllViews();
                }
                zMo50644q0 = k80VarM83919p.mo50643d0(BinderC19072b.m92462n1(this));
                if (zMo50644q0) {
                    return;
                }
                removeAllViews();
            }
        } catch (RemoteException e10) {
            removeAllViews();
            C0195o.m905d("", e10);
        }
    }
}
