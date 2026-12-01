package p668v;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import p022b0.C1374h2;

/* JADX INFO: renamed from: v.n */
/* JADX INFO: loaded from: classes.dex */
public class C19158n {

    /* JADX INFO: renamed from: a */
    public final boolean f96959a;

    /* JADX INFO: renamed from: b */
    public boolean f96960b = false;

    public C19158n(C1374h2 c1374h2) {
        this.f96959a = c1374h2.m7334b(AutoFlashUnderExposedQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public void m92645a() {
        this.f96960b = false;
    }

    /* JADX INFO: renamed from: b */
    public void m92646b() {
        this.f96960b = true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m92647c(int i10) {
        return this.f96960b && i10 == 0 && this.f96959a;
    }
}
