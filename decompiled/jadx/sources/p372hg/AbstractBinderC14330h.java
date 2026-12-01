package p372hg;

import android.os.Bundle;
import android.util.Log;
import com.google.android.play.core.hsdp.service.C10550d;
import gg.AbstractBinderC13957k;
import java.util.Objects;

/* JADX INFO: renamed from: hg.h */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC14330h extends AbstractBinderC13957k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10550d f78980a;

    public /* synthetic */ AbstractBinderC14330h(C10550d c10550d, C14332i c14332i) {
        Objects.requireNonNull(c10550d);
        this.f78980a = c10550d;
    }

    @Override // gg.InterfaceC13958l
    /* JADX INFO: renamed from: U */
    public final void mo73789U(Bundle bundle) {
        int i10 = bundle.getInt("hsdpPrewarmStatusCode", 1);
        if (!bundle.containsKey("hsdpPrewarmStatusCode")) {
            Log.w("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: cannot find status code");
        }
        if (Log.isLoggable("HsdpClientImpl", 3)) {
            Log.d("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: " + i10);
        }
        String string = bundle.getString("errorMessage", "");
        if (i10 != 2) {
            if (i10 != 6) {
                mo61595X(i10, string);
            } else {
                mo61596j();
            }
        }
    }

    @Override // gg.InterfaceC13958l
    /* JADX INFO: renamed from: V */
    public final void mo73790V(Bundle bundle) {
        this.f78980a.m61615c();
    }

    /* JADX INFO: renamed from: X */
    public abstract void mo61595X(int i10, String str);

    /* JADX INFO: renamed from: j */
    public abstract void mo61596j();
}
