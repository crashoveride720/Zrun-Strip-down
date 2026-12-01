package p668v;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import java.util.ArrayList;
import java.util.Comparator;
import p038c0.C2070d;
import p644u.C18916c;

/* JADX INFO: renamed from: v.w */
/* JADX INFO: loaded from: classes.dex */
public class C19167w {

    /* JADX INFO: renamed from: b */
    public static final Size f96973b = new Size(320, 240);

    /* JADX INFO: renamed from: c */
    public static final Comparator<Size> f96974c = new C2070d();

    /* JADX INFO: renamed from: a */
    public final RepeatingStreamConstraintForVideoRecordingQuirk f96975a = (RepeatingStreamConstraintForVideoRecordingQuirk) C18916c.m91908b(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    /* JADX INFO: renamed from: a */
    public Size[] m92662a(Size[] sizeArr) {
        if (this.f96975a == null || !RepeatingStreamConstraintForVideoRecordingQuirk.m2971c()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f96974c.compare(size, f96973b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
