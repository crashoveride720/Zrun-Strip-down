package p294e1;

import java.util.ArrayList;
import p023b1.C1449c;

/* JADX INFO: renamed from: e1.n */
/* JADX INFO: loaded from: classes.dex */
public class C13254n extends C13245e {

    /* JADX INFO: renamed from: V0 */
    public ArrayList<C13245e> f74653V0 = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public void m71316a(C13245e c13245e) {
        this.f74653V0.add(c13245e);
        if (c13245e.m71092M() != null) {
            ((C13254n) c13245e.m71092M()).m71318y1(c13245e);
        }
        c13245e.m71138h1(this);
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: v0 */
    public void mo71176v0() {
        this.f74653V0.clear();
        super.mo71176v0();
    }

    /* JADX INFO: renamed from: w1 */
    public ArrayList<C13245e> m71317w1() {
        return this.f74653V0;
    }

    /* JADX INFO: renamed from: x1 */
    public void mo71220x1() {
        ArrayList<C13245e> arrayList = this.f74653V0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C13245e c13245e = this.f74653V0.get(i10);
            if (c13245e instanceof C13254n) {
                ((C13254n) c13245e).mo71220x1();
            }
        }
    }

    /* JADX INFO: renamed from: y1 */
    public void m71318y1(C13245e c13245e) {
        this.f74653V0.remove(c13245e);
        c13245e.mo71176v0();
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: z0 */
    public void mo71185z0(C1449c c1449c) {
        super.mo71185z0(c1449c);
        int size = this.f74653V0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f74653V0.get(i10).mo71185z0(c1449c);
        }
    }

    /* JADX INFO: renamed from: z1 */
    public void m71319z1() {
        this.f74653V0.clear();
    }
}
