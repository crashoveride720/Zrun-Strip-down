package p359h3;

import java.util.Objects;
import p567q2.C17577o0;
import p631t2.C18598a;
import p745y2.C20523y3;

/* JADX INFO: renamed from: h3.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C14123f0 {

    /* JADX INFO: renamed from: a */
    public final int f77969a;

    /* JADX INFO: renamed from: b */
    public final C20523y3[] f77970b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14142y[] f77971c;

    /* JADX INFO: renamed from: d */
    public final C17577o0 f77972d;

    /* JADX INFO: renamed from: e */
    public final Object f77973e;

    public C14123f0(C20523y3[] c20523y3Arr, InterfaceC14142y[] interfaceC14142yArr, C17577o0 c17577o0, Object obj) {
        C18598a.m90012a(c20523y3Arr.length == interfaceC14142yArr.length);
        this.f77970b = c20523y3Arr;
        this.f77971c = (InterfaceC14142y[]) interfaceC14142yArr.clone();
        this.f77972d = c17577o0;
        this.f77973e = obj;
        this.f77969a = c20523y3Arr.length;
    }

    /* JADX INFO: renamed from: a */
    public boolean m74378a(C14123f0 c14123f0) {
        if (c14123f0 == null || c14123f0.f77971c.length != this.f77971c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f77971c.length; i10++) {
            if (!m74379b(c14123f0, i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m74379b(C14123f0 c14123f0, int i10) {
        return c14123f0 != null && Objects.equals(this.f77970b[i10], c14123f0.f77970b[i10]) && Objects.equals(this.f77971c[i10], c14123f0.f77971c[i10]);
    }

    /* JADX INFO: renamed from: c */
    public boolean m74380c(int i10) {
        return this.f77970b[i10] != null;
    }
}
