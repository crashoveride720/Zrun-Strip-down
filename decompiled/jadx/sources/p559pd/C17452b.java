package p559pd;

import android.content.Context;
import com.google.android.gms.common.internal.C8690k;
import p490n6.C16412h0;
import p515od.AbstractC16759l;
import p515od.C16756i;
import p515od.C16768u;
import p515od.C16769v;

/* JADX INFO: renamed from: pd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C17452b extends AbstractC16759l {
    public C17452b(Context context) {
        super(context, 0);
        C8690k.m45798j(context, "Context cannot be null");
    }

    public C16756i[] getAdSizes() {
        return this.f87034a.m93539j();
    }

    public InterfaceC17454d getAppEventListener() {
        return this.f87034a.m93541l();
    }

    public C16768u getVideoController() {
        return this.f87034a.m93530B();
    }

    public C16769v getVideoOptions() {
        return this.f87034a.m93533b();
    }

    public void setAdSizes(C16756i... c16756iArr) {
        if (c16756iArr == null || c16756iArr.length <= 0) {
            C16412h0.m82600a("The supported ad sizes must contain at least one valid ad size.");
        } else {
            this.f87034a.m93548s(c16756iArr);
        }
    }

    public void setAppEventListener(InterfaceC17454d interfaceC17454d) {
        this.f87034a.m93550u(interfaceC17454d);
    }

    public void setManualImpressionsEnabled(boolean z10) {
        this.f87034a.m93551v(z10);
    }

    public void setVideoOptions(C16769v c16769v) {
        this.f87034a.m93532a(c16769v);
    }
}
