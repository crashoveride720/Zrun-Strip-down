package p669v0;

import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.ArrayList;
import java.util.List;
import p022b0.C1361e2;
import p022b0.InterfaceC1356d2;

/* JADX INFO: renamed from: v0.c */
/* JADX INFO: loaded from: classes.dex */
public class C19173c {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC1356d2> m92669a(C1361e2 c1361e2) {
        ArrayList arrayList = new ArrayList();
        if (c1361e2.m7268a(SurfaceViewStretchedQuirk.class, SurfaceViewStretchedQuirk.m3258f())) {
            arrayList.add(new SurfaceViewStretchedQuirk());
        }
        if (c1361e2.m7268a(SurfaceViewNotCroppedByParentQuirk.class, SurfaceViewNotCroppedByParentQuirk.m3254c())) {
            arrayList.add(new SurfaceViewNotCroppedByParentQuirk());
        }
        return arrayList;
    }
}
