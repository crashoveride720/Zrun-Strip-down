package sb;

import android.graphics.Matrix;

/* JADX INFO: renamed from: sb.h */
/* JADX INFO: loaded from: classes3.dex */
public class C18452h extends C18451g {
    public C18452h(C18454j c18454j) {
        super(c18454j);
    }

    @Override // sb.C18451g
    /* JADX INFO: renamed from: i */
    public void mo89511i(boolean z10) {
        this.f94090b.reset();
        Matrix matrix = this.f94090b;
        if (!z10) {
            matrix.postTranslate(this.f94091c.m89547F(), this.f94091c.m89571l() - this.f94091c.m89546E());
        } else {
            matrix.setTranslate(-(this.f94091c.m89572m() - this.f94091c.m89548G()), this.f94091c.m89571l() - this.f94091c.m89546E());
            this.f94090b.postScale(-1.0f, 1.0f);
        }
    }
}
