package p657ud;

import ae.C0195o;
import android.os.RemoteException;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.ads.w63;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: renamed from: ud.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C19065n extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC19069r f96684a;

    public C19065n(BinderC19069r binderC19069r) {
        Objects.requireNonNull(binderC19069r);
        this.f96684a = binderC19069r;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        BinderC19069r binderC19069r = this.f96684a;
        if (binderC19069r.m92430g6() != null) {
            try {
                binderC19069r.m92430g6().mo48518Z(w63.m57261d(1, null, null));
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m910i("#007 Could not call remote method.", e10);
            }
        }
        BinderC19069r binderC19069r2 = this.f96684a;
        if (binderC19069r2.m92430g6() != null) {
            try {
                binderC19069r2.m92430g6().mo48519b(0);
            } catch (RemoteException e11) {
                int i11 = C21183m1.f102850b;
                C0195o.m910i("#007 Could not call remote method.", e11);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        BinderC19069r binderC19069r = this.f96684a;
        if (str.startsWith(binderC19069r.m92427d6())) {
            return false;
        }
        if (str.startsWith("gmsg://noAdLoaded")) {
            if (binderC19069r.m92430g6() != null) {
                try {
                    binderC19069r.m92430g6().mo48518Z(w63.m57261d(3, null, null));
                } catch (RemoteException e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m910i("#007 Could not call remote method.", e10);
                }
            }
            BinderC19069r binderC19069r2 = this.f96684a;
            if (binderC19069r2.m92430g6() != null) {
                try {
                    binderC19069r2.m92430g6().mo48519b(3);
                } catch (RemoteException e11) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m910i("#007 Could not call remote method.", e11);
                }
            }
            this.f96684a.m92425b6(0);
            return true;
        }
        if (str.startsWith("gmsg://scriptLoadFailed")) {
            BinderC19069r binderC19069r3 = this.f96684a;
            if (binderC19069r3.m92430g6() != null) {
                try {
                    binderC19069r3.m92430g6().mo48518Z(w63.m57261d(1, null, null));
                } catch (RemoteException e12) {
                    int i12 = C21183m1.f102850b;
                    C0195o.m910i("#007 Could not call remote method.", e12);
                }
            }
            BinderC19069r binderC19069r4 = this.f96684a;
            if (binderC19069r4.m92430g6() != null) {
                try {
                    binderC19069r4.m92430g6().mo48519b(0);
                } catch (RemoteException e13) {
                    int i13 = C21183m1.f102850b;
                    C0195o.m910i("#007 Could not call remote method.", e13);
                }
            }
            this.f96684a.m92425b6(0);
            return true;
        }
        if (str.startsWith("gmsg://adResized")) {
            BinderC19069r binderC19069r5 = this.f96684a;
            if (binderC19069r5.m92430g6() != null) {
                try {
                    binderC19069r5.m92430g6().mo48521i();
                } catch (RemoteException e14) {
                    int i14 = C21183m1.f102850b;
                    C0195o.m910i("#007 Could not call remote method.", e14);
                }
            }
            BinderC19069r binderC19069r6 = this.f96684a;
            binderC19069r6.m92425b6(binderC19069r6.m92424a6(str));
            return true;
        }
        if (str.startsWith("gmsg://")) {
            return true;
        }
        BinderC19069r binderC19069r7 = this.f96684a;
        if (binderC19069r7.m92430g6() != null) {
            try {
                binderC19069r7.m92430g6().mo48520e();
                binderC19069r7.m92430g6().mo48522j();
            } catch (RemoteException e15) {
                int i15 = C21183m1.f102850b;
                C0195o.m910i("#007 Could not call remote method.", e15);
            }
        }
        this.f96684a.m92428e6(str);
        return true;
    }
}
