package p565q0;

import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import androidx.camera.extensions.internal.compat.quirk.CrashWhenOnDisableTooSoon;
import androidx.camera.extensions.internal.compat.quirk.ExtensionDisabledQuirk;
import androidx.camera.extensions.internal.compat.quirk.GetAvailableKeysNeedsOnInit;
import java.util.ArrayList;
import java.util.List;
import p022b0.C1361e2;
import p022b0.InterfaceC1356d2;

/* JADX INFO: renamed from: q0.c */
/* JADX INFO: loaded from: classes.dex */
public class C17530c {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC1356d2> m85561a(C1361e2 c1361e2) {
        ArrayList arrayList = new ArrayList();
        if (c1361e2.m7268a(ExtensionDisabledQuirk.class, ExtensionDisabledQuirk.m3143f())) {
            arrayList.add(new ExtensionDisabledQuirk());
        }
        if (c1361e2.m7268a(CrashWhenOnDisableTooSoon.class, CrashWhenOnDisableTooSoon.m3139c())) {
            arrayList.add(new CrashWhenOnDisableTooSoon());
        }
        if (c1361e2.m7268a(GetAvailableKeysNeedsOnInit.class, GetAvailableKeysNeedsOnInit.m3144c())) {
            arrayList.add(new GetAvailableKeysNeedsOnInit());
        }
        if (c1361e2.m7268a(CaptureOutputSurfaceOccupiedQuirk.class, CaptureOutputSurfaceOccupiedQuirk.m3138c())) {
            arrayList.add(new CaptureOutputSurfaceOccupiedQuirk());
        }
        return arrayList;
    }
}
