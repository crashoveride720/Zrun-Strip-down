package p668v;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p644u.C18916c;
import p742y.C20303h1;

/* JADX INFO: renamed from: v.m */
/* JADX INFO: loaded from: classes.dex */
public class C19157m {

    /* JADX INFO: renamed from: a */
    public final String f96956a;

    /* JADX INFO: renamed from: b */
    public final ExtraSupportedOutputSizeQuirk f96957b = (ExtraSupportedOutputSizeQuirk) C18916c.m91908b(ExtraSupportedOutputSizeQuirk.class);

    /* JADX INFO: renamed from: c */
    public final C19149e f96958c;

    public C19157m(String str) {
        this.f96956a = str;
        this.f96958c = new C19149e(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m92642a(List<Size> list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f96957b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrM2908c = extraSupportedOutputSizeQuirk.m2908c(i10);
        if (sizeArrM2908c.length > 0) {
            list.addAll(Arrays.asList(sizeArrM2908c));
        }
    }

    /* JADX INFO: renamed from: b */
    public Size[] m92643b(Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        m92642a(arrayList, i10);
        m92644c(arrayList, i10);
        if (arrayList.isEmpty()) {
            C20303h1.m95795l("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    /* JADX INFO: renamed from: c */
    public final void m92644c(List<Size> list, int i10) {
        List<Size> listM92630a = this.f96958c.m92630a(i10);
        if (listM92630a.isEmpty()) {
            return;
        }
        list.removeAll(listM92630a);
    }
}
