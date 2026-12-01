package p668v;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import java.util.Iterator;
import java.util.List;
import p022b0.AbstractC1440y0;
import p022b0.C1374h2;
import p742y.C20303h1;

/* JADX INFO: renamed from: v.i */
/* JADX INFO: loaded from: classes.dex */
public class C19153i {

    /* JADX INFO: renamed from: a */
    public final boolean f96951a;

    /* JADX INFO: renamed from: b */
    public final boolean f96952b;

    /* JADX INFO: renamed from: c */
    public final boolean f96953c;

    public C19153i(C1374h2 c1374h2, C1374h2 c1374h3) {
        this.f96951a = c1374h3.m7333a(TextureViewIsClosedQuirk.class);
        this.f96952b = c1374h2.m7333a(PreviewOrientationIncorrectQuirk.class);
        this.f96953c = c1374h2.m7333a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public void m92638a(List<AbstractC1440y0> list) {
        if (!m92639b() || list == null) {
            return;
        }
        Iterator<AbstractC1440y0> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo7631d();
        }
        C20303h1.m95784a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    /* JADX INFO: renamed from: b */
    public boolean m92639b() {
        return this.f96951a || this.f96952b || this.f96953c;
    }
}
