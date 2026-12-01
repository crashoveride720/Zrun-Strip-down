package p372hg;

import android.os.Bundle;
import android.util.Log;
import com.google.android.play.core.hsdp.service.C10550d;
import gg.AbstractBinderC13955i;
import java.util.Objects;

/* JADX INFO: renamed from: hg.g */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC14328g extends AbstractBinderC13955i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10550d f78978a;

    public /* synthetic */ AbstractBinderC14328g(C10550d c10550d, C14332i c14332i) {
        Objects.requireNonNull(c10550d);
        this.f78978a = c10550d;
    }

    /* JADX INFO: renamed from: J */
    public abstract void mo61597J(String str);

    @Override // gg.InterfaceC13956j
    /* JADX INFO: renamed from: U */
    public final void mo73787U(Bundle bundle) {
        int i10 = bundle.getInt("hsdpStatusCode", 1);
        if (!bundle.containsKey("hsdpStatusCode")) {
            Log.w("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find status code");
        }
        String string = bundle.getString("targetPackage", "");
        if (Log.isLoggable("HsdpClientImpl", 4)) {
            Log.i("HsdpClientImpl", "HsdpServiceListener.onStateChange: " + i10 + " for target package: " + string);
        }
        if (string.isEmpty()) {
            Log.e("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find target package");
        }
        switch (i10) {
            case 1:
                mo61601z0(string, i10, bundle.getString("errorMessage", "HSDP service unknown status"));
                break;
            case 2:
                break;
            case 3:
                mo61599n1(string);
                break;
            case 4:
                mo61600s(string);
                break;
            case 5:
                mo61597J(string);
                break;
            case 6:
                mo61601z0(string, i10, bundle.getString("errorMessage", "HSDP service error"));
                break;
            case 7:
                mo61598X(string);
                break;
            case 8:
                mo61601z0(string, i10, bundle.getString("errorMessage", "HSDP service cancelled"));
                break;
            default:
                Log.w("HsdpClientImpl", "Ignoring HSDP service unsupported status code: " + i10 + " for target package: " + string);
                break;
        }
    }

    @Override // gg.InterfaceC13956j
    /* JADX INFO: renamed from: V */
    public final void mo73788V(Bundle bundle) {
        this.f78978a.m61615c();
    }

    /* JADX INFO: renamed from: X */
    public abstract void mo61598X(String str);

    /* JADX INFO: renamed from: n1 */
    public abstract void mo61599n1(String str);

    /* JADX INFO: renamed from: s */
    public abstract void mo61600s(String str);

    /* JADX INFO: renamed from: z0 */
    public abstract void mo61601z0(String str, int i10, String str2);
}
