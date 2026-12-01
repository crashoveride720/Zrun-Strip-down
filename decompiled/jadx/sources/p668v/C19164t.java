package p668v;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import java.util.ArrayList;
import java.util.List;
import p022b0.AbstractC1426u2;
import p644u.C18916c;

/* JADX INFO: renamed from: v.t */
/* JADX INFO: loaded from: classes.dex */
public class C19164t {

    /* JADX INFO: renamed from: a */
    public final ExtraCroppingQuirk f96970a;

    public C19164t() {
        this((ExtraCroppingQuirk) C18916c.m91908b(ExtraCroppingQuirk.class));
    }

    /* JADX INFO: renamed from: a */
    public List<Size> m92659a(AbstractC1426u2.b bVar, List<Size> list) {
        Size sizeM2905c;
        ExtraCroppingQuirk extraCroppingQuirk = this.f96970a;
        if (extraCroppingQuirk == null || (sizeM2905c = extraCroppingQuirk.m2905c(bVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeM2905c);
        for (Size size : list) {
            if (!size.equals(sizeM2905c)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public C19164t(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f96970a = extraCroppingQuirk;
    }
}
