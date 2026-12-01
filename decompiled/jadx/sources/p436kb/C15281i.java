package p436kb;

import android.graphics.Color;
import android.graphics.DashPathEffect;
import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;
import lb.C15673b;
import lb.InterfaceC15675d;
import p513ob.InterfaceC16737e;

/* JADX INFO: renamed from: kb.i */
/* JADX INFO: loaded from: classes3.dex */
public class C15281i extends AbstractC15282j<Entry> implements InterfaceC16737e {

    /* JADX INFO: renamed from: G */
    public a f82659G;

    /* JADX INFO: renamed from: H */
    public List<Integer> f82660H;

    /* JADX INFO: renamed from: I */
    public int f82661I;

    /* JADX INFO: renamed from: J */
    public float f82662J;

    /* JADX INFO: renamed from: K */
    public float f82663K;

    /* JADX INFO: renamed from: L */
    public float f82664L;

    /* JADX INFO: renamed from: M */
    public DashPathEffect f82665M;

    /* JADX INFO: renamed from: N */
    public InterfaceC15675d f82666N;

    /* JADX INFO: renamed from: O */
    public boolean f82667O;

    /* JADX INFO: renamed from: P */
    public boolean f82668P;

    /* JADX INFO: renamed from: kb.i$a */
    public enum a {
        LINEAR,
        STEPPED,
        CUBIC_BEZIER,
        HORIZONTAL_BEZIER
    }

    public C15281i(List<Entry> list, String str) {
        super(list, str);
        this.f82659G = a.LINEAR;
        this.f82660H = null;
        this.f82661I = -1;
        this.f82662J = 8.0f;
        this.f82663K = 4.0f;
        this.f82664L = 0.2f;
        this.f82665M = null;
        this.f82666N = new C15673b();
        this.f82667O = true;
        this.f82668P = true;
        if (this.f82660H == null) {
            this.f82660H = new ArrayList();
        }
        this.f82660H.clear();
        this.f82660H.add(Integer.valueOf(Color.rgb(140, 234, 255)));
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: D0 */
    public boolean mo79102D0() {
        return this.f82668P;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: L */
    public int mo79103L() {
        return this.f82660H.size();
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: S */
    public InterfaceC15675d mo79104S() {
        return this.f82666N;
    }

    /* JADX INFO: renamed from: U0 */
    public void m79105U0(boolean z10) {
        this.f82667O = z10;
    }

    /* JADX INFO: renamed from: V0 */
    public void m79106V0(a aVar) {
        this.f82659G = aVar;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: a0 */
    public DashPathEffect mo79107a0() {
        return this.f82665M;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: d0 */
    public float mo79108d0() {
        return this.f82662J;
    }

    @Override // p513ob.InterfaceC16737e
    public a getMode() {
        return this.f82659G;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: i */
    public boolean mo79109i() {
        return this.f82665M != null;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: k */
    public int mo79110k() {
        return this.f82661I;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: o */
    public float mo79111o() {
        return this.f82664L;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: u0 */
    public int mo79112u0(int i10) {
        return this.f82660H.get(i10).intValue();
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: x0 */
    public boolean mo79113x0() {
        return this.f82667O;
    }

    @Override // p513ob.InterfaceC16737e
    /* JADX INFO: renamed from: z0 */
    public float mo79114z0() {
        return this.f82663K;
    }
}
