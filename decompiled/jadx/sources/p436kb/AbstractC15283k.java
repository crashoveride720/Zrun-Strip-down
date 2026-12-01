package p436kb;

import android.graphics.DashPathEffect;
import com.github.mikephil.charting.data.Entry;
import java.util.List;
import p513ob.InterfaceC16739g;
import sb.AbstractC18453i;

/* JADX INFO: renamed from: kb.k */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15283k<T extends Entry> extends AbstractC15275c<T> implements InterfaceC16739g<T> {

    /* JADX INFO: renamed from: A */
    public DashPathEffect f82679A;

    /* JADX INFO: renamed from: x */
    public boolean f82680x;

    /* JADX INFO: renamed from: y */
    public boolean f82681y;

    /* JADX INFO: renamed from: z */
    public float f82682z;

    public AbstractC15283k(List<T> list, String str) {
        super(list, str);
        this.f82680x = true;
        this.f82681y = true;
        this.f82682z = 0.5f;
        this.f82679A = null;
        this.f82682z = AbstractC18453i.m89520e(0.5f);
    }

    @Override // p513ob.InterfaceC16739g
    /* JADX INFO: renamed from: B0 */
    public boolean mo79124B0() {
        return this.f82681y;
    }

    @Override // p513ob.InterfaceC16739g
    /* JADX INFO: renamed from: J */
    public boolean mo79125J() {
        return this.f82680x;
    }

    /* JADX INFO: renamed from: O0 */
    public void m79126O0(float f10, float f11, float f12) {
        this.f82679A = new DashPathEffect(new float[]{f10, f11}, f12);
    }

    /* JADX INFO: renamed from: P0 */
    public void m79127P0(boolean z10) {
        this.f82681y = z10;
    }

    @Override // p513ob.InterfaceC16739g
    /* JADX INFO: renamed from: Y */
    public float mo79128Y() {
        return this.f82682z;
    }

    @Override // p513ob.InterfaceC16739g
    /* JADX INFO: renamed from: k0 */
    public DashPathEffect mo79129k0() {
        return this.f82679A;
    }
}
