package ag;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: ag.r */
/* JADX INFO: loaded from: classes4.dex */
public class C0224r extends AbstractC0222p {

    /* JADX INFO: renamed from: ag.r$a */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (C0224r.this.f933e.isEmpty()) {
                return;
            }
            outline.setPath(C0224r.this.f933e);
        }
    }

    public C0224r(View view) {
        m1146l(view);
    }

    /* JADX INFO: renamed from: l */
    private void m1146l(View view) {
        view.setOutlineProvider(new a());
    }

    @Override // ag.AbstractC0222p
    /* JADX INFO: renamed from: b */
    public void mo1130b(View view) {
        view.setClipToOutline(!mo1138j());
        if (mo1138j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // ag.AbstractC0222p
    /* JADX INFO: renamed from: j */
    public boolean mo1138j() {
        return this.f929a;
    }
}
