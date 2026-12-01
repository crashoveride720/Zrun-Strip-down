package p332fe;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.f70;
import com.google.android.gms.internal.ads.h70;
import com.google.android.gms.internal.ads.x70;
import p515od.InterfaceC16762o;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.C19458v3;
import p680vd.C19466x;

/* JADX INFO: renamed from: fe.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C13667d extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f76469a;

    /* JADX INFO: renamed from: b */
    public final x70 f76470b;

    public C13667d(Context context) {
        super(context);
        this.f76469a = m72984e(context);
        this.f76470b = m72985f();
    }

    /* JADX INFO: renamed from: a */
    public final View m72980a(String str) {
        x70 x70Var = this.f76470b;
        if (x70Var != null) {
            try {
                InterfaceC19071a interfaceC19071aMo47357o = x70Var.mo47357o(str);
                if (interfaceC19071aMo47357o != null) {
                    return (View) BinderC19072b.m92463z0(interfaceC19071aMo47357o);
                }
            } catch (RemoteException e10) {
                C0195o.m905d("Unable to call getAssetView on delegate", e10);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        super.bringChildToFront(this.f76469a);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m72981b(InterfaceC16762o interfaceC16762o) {
        x70 x70Var = this.f76470b;
        if (x70Var == null) {
            return;
        }
        try {
            if (interfaceC16762o instanceof C19458v3) {
                x70Var.mo47346N2(((C19458v3) interfaceC16762o).m93615b());
            } else if (interfaceC16762o == null) {
                x70Var.mo47346N2(null);
            } else {
                C0195o.m902a("Use MediaContent provided by NativeAd.getMediaContent");
            }
        } catch (RemoteException e10) {
            C0195o.m905d("Unable to call setMediaContent on delegate", e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f76469a;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m72982c(ImageView.ScaleType scaleType) {
        x70 x70Var = this.f76470b;
        if (x70Var == null || scaleType == null) {
            return;
        }
        try {
            x70Var.mo47359u1(BinderC19072b.m92462n1(scaleType));
        } catch (RemoteException e10) {
            C0195o.m905d("Unable to call setMediaViewImageScaleType on delegate", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m72983d(String str, View view) {
        x70 x70Var = this.f76470b;
        if (x70Var == null) {
            return;
        }
        try {
            x70Var.mo47336D2(str, BinderC19072b.m92462n1(view));
        } catch (RemoteException e10) {
            C0195o.m905d("Unable to call setAssetView on delegate", e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        x70 x70Var = this.f76470b;
        if (x70Var != null) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44165ud)).booleanValue()) {
                try {
                    x70Var.mo47344M1(BinderC19072b.m92462n1(motionEvent));
                } catch (RemoteException e10) {
                    C0195o.m905d("Unable to call handleTouchEvent on delegate", e10);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public final FrameLayout m72984e(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        return frameLayout;
    }

    /* JADX INFO: renamed from: f */
    public final x70 m72985f() {
        if (isInEditMode()) {
            return null;
        }
        FrameLayout frameLayout = this.f76469a;
        return C19466x.m93623b().m93600e(frameLayout.getContext(), this, frameLayout);
    }

    public C13664a getAdChoicesView() {
        View viewM72980a = m72980a("3011");
        if (viewM72980a instanceof C13664a) {
            return (C13664a) viewM72980a;
        }
        return null;
    }

    public final View getAdvertiserView() {
        return m72980a("3005");
    }

    public final View getBodyView() {
        return m72980a("3004");
    }

    public final View getCallToActionView() {
        return m72980a("3002");
    }

    public final View getHeadlineView() {
        return m72980a("3001");
    }

    public final View getIconView() {
        return m72980a("3003");
    }

    public final View getImageView() {
        return m72980a("3008");
    }

    public final C13665b getMediaView() {
        View viewM72980a = m72980a("3010");
        if (viewM72980a instanceof C13665b) {
            return (C13665b) viewM72980a;
        }
        if (viewM72980a == null) {
            return null;
        }
        C0195o.m902a("View is not an instance of MediaView");
        return null;
    }

    public final View getPriceView() {
        return m72980a("3007");
    }

    public final View getStarRatingView() {
        return m72980a("3009");
    }

    public final View getStoreView() {
        return m72980a("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        x70 x70Var = this.f76470b;
        if (x70Var == null) {
            return;
        }
        try {
            x70Var.mo47350S1(BinderC19072b.m92462n1(view), i10);
        } catch (RemoteException e10) {
            C0195o.m905d("Unable to call onVisibilityChanged on delegate", e10);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        super.addView(this.f76469a);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f76469a == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(C13664a c13664a) {
        m72983d("3011", c13664a);
    }

    public final void setAdvertiserView(View view) {
        m72983d("3005", view);
    }

    public final void setBodyView(View view) {
        m72983d("3004", view);
    }

    public final void setCallToActionView(View view) {
        m72983d("3002", view);
    }

    public final void setClickConfirmingView(View view) {
        x70 x70Var = this.f76470b;
        if (x70Var == null) {
            return;
        }
        try {
            x70Var.mo47355f1(BinderC19072b.m92462n1(view));
        } catch (RemoteException e10) {
            C0195o.m905d("Unable to call setClickConfirmingView on delegate", e10);
        }
    }

    public final void setHeadlineView(View view) {
        m72983d("3001", view);
    }

    public final void setIconView(View view) {
        m72983d("3003", view);
    }

    public final void setImageView(View view) {
        m72983d("3008", view);
    }

    public final void setMediaView(C13665b c13665b) {
        m72983d("3010", c13665b);
        if (c13665b == null) {
            return;
        }
        c13665b.m72951a(new f70() { // from class: fe.f
            @Override // com.google.android.gms.internal.ads.f70
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo49070a(InterfaceC16762o interfaceC16762o) {
                this.f76472a.m72981b(interfaceC16762o);
            }
        });
        c13665b.m72952b(new h70() { // from class: fe.e
            @Override // com.google.android.gms.internal.ads.h70
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo50189a(ImageView.ScaleType scaleType) {
                this.f76471a.m72982c(scaleType);
            }
        });
    }

    public void setNativeAd(NativeAd nativeAd) {
        x70 x70Var = this.f76470b;
        if (x70Var == null) {
            return;
        }
        try {
            x70Var.mo47347O((InterfaceC19071a) nativeAd.mo45574d());
        } catch (RemoteException e10) {
            C0195o.m905d("Unable to call setNativeAd on delegate", e10);
        }
    }

    public final void setPriceView(View view) {
        m72983d("3007", view);
    }

    public final void setStarRatingView(View view) {
        m72983d("3009", view);
    }

    public final void setStoreView(View view) {
        m72983d("3006", view);
    }
}
