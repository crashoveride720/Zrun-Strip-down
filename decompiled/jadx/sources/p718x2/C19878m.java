package p718x2;

import android.content.Context;
import androidx.media3.effect.C1079d;
import androidx.media3.effect.InterfaceC1084i;
import p567q2.C17564i;
import p567q2.InterfaceC17570l;

/* JADX INFO: renamed from: x2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C19878m implements InterfaceC19920w1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17570l f98745a;

    /* JADX INFO: renamed from: b */
    public final C17564i f98746b;

    public C19878m(InterfaceC17570l interfaceC17570l, C17564i c17564i) {
        this.f98745a = interfaceC17570l;
        this.f98746b = c17564i;
    }

    @Override // p718x2.InterfaceC19920w1
    /* JADX INFO: renamed from: a */
    public InterfaceC1084i mo94516a(Context context, boolean z10) {
        return new C1079d(context, this.f98745a, this.f98746b);
    }
}
