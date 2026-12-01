package p432k7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15652p;
import p509o7.C16697e;
import p509o7.InterfaceC16698f;
import p554p7.C17413n;
import p572q7.C17632q;
import p572q7.InterfaceC17618c;
import p598r7.AbstractC18014b;
import p676v7.C19217b;
import p676v7.C19238w;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.d */
/* JADX INFO: loaded from: classes.dex */
public class C15248d implements InterfaceC15249e, InterfaceC15257m, AbstractC15637a.b, InterfaceC16698f {

    /* JADX INFO: renamed from: a */
    public final C19238w.a f82405a;

    /* JADX INFO: renamed from: b */
    public final RectF f82406b;

    /* JADX INFO: renamed from: c */
    public final C19238w f82407c;

    /* JADX INFO: renamed from: d */
    public final Matrix f82408d;

    /* JADX INFO: renamed from: e */
    public final Path f82409e;

    /* JADX INFO: renamed from: f */
    public final RectF f82410f;

    /* JADX INFO: renamed from: g */
    public final String f82411g;

    /* JADX INFO: renamed from: h */
    public final boolean f82412h;

    /* JADX INFO: renamed from: i */
    public final List<InterfaceC15247c> f82413i;

    /* JADX INFO: renamed from: j */
    public final C2546i0 f82414j;

    /* JADX INFO: renamed from: k */
    public List<InterfaceC15257m> f82415k;

    /* JADX INFO: renamed from: l */
    public C15652p f82416l;

    public C15248d(C2546i0 c2546i0, AbstractC18014b abstractC18014b, String str, boolean z10, List<InterfaceC15247c> list, C17413n c17413n) {
        this.f82405a = new C19238w.a();
        this.f82406b = new RectF();
        this.f82407c = new C19238w();
        this.f82408d = new Matrix();
        this.f82409e = new Path();
        this.f82410f = new RectF();
        this.f82411g = str;
        this.f82414j = c2546i0;
        this.f82412h = z10;
        this.f82413i = list;
        if (c17413n != null) {
            C15652p c15652pM85158b = c17413n.m85158b();
            this.f82416l = c15652pM85158b;
            c15652pM85158b.m80307a(abstractC18014b);
            this.f82416l.m80308b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC15247c interfaceC15247c = list.get(size);
            if (interfaceC15247c instanceof InterfaceC15254j) {
                arrayList.add((InterfaceC15254j) interfaceC15247c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC15254j) arrayList.get(size2)).mo78920h(list.listIterator(list.size()));
        }
    }

    /* JADX INFO: renamed from: h */
    public static List<InterfaceC15247c> m78905h(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b, List<InterfaceC17618c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC15247c interfaceC15247cMo85157a = list.get(i10).mo85157a(c2546i0, c2547j, abstractC18014b);
            if (interfaceC15247cMo85157a != null) {
                arrayList.add(interfaceC15247cMo85157a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static C17413n m78906j(List<InterfaceC17618c> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC17618c interfaceC17618c = list.get(i10);
            if (interfaceC17618c instanceof C17413n) {
                return (C17413n) interfaceC17618c;
            }
        }
        return null;
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        this.f82414j.invalidateSelf();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f82413i.size());
        arrayList.addAll(list);
        for (int size = this.f82413i.size() - 1; size >= 0; size--) {
            InterfaceC15247c interfaceC15247c = this.f82413i.get(size);
            interfaceC15247c.mo78894b(arrayList, this.f82413i.subList(0, size));
            arrayList.add(interfaceC15247c);
        }
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: c */
    public void mo78895c(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        if (c16697e.m83566g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c16697e2 = c16697e2.m83560a(getName());
                if (c16697e.m83562c(getName(), i10)) {
                    list.add(c16697e2.m83568i(this));
                }
            }
            if (c16697e.m83567h(getName(), i10)) {
                int iM83564e = i10 + c16697e.m83564e(getName(), i10);
                for (int i11 = 0; i11 < this.f82413i.size(); i11++) {
                    InterfaceC15247c interfaceC15247c = this.f82413i.get(i11);
                    if (interfaceC15247c instanceof InterfaceC16698f) {
                        ((InterfaceC16698f) interfaceC15247c).mo78895c(c16697e, iM83564e, list, c16697e2);
                    }
                }
            }
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: d */
    public void mo78896d(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        if (this.f82412h) {
            return;
        }
        this.f82408d.set(matrix);
        C15652p c15652p = this.f82416l;
        if (c15652p != null) {
            this.f82408d.preConcat(c15652p.m80312f());
            i10 = (int) (((((this.f82416l.m80314h() == null ? 100 : this.f82416l.m80314h().mo80257h().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = (this.f82414j.m10801f0() && m78910n() && i10 != 255) || (c19217b != null && this.f82414j.m10802g0() && m78910n());
        int i11 = z10 ? 255 : i10;
        if (z10) {
            this.f82406b.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            mo78897g(this.f82406b, matrix, true);
            C19238w.a aVar = this.f82405a;
            aVar.f97200a = i10;
            if (c19217b != null) {
                c19217b.m92782b(aVar);
                c19217b = null;
            } else {
                aVar.f97203d = null;
            }
            canvas = this.f82407c.m92859i(canvas, this.f82406b, this.f82405a);
        } else if (c19217b != null) {
            C19217b c19217b2 = new C19217b(c19217b);
            c19217b2.m92789i(i11);
            c19217b = c19217b2;
        }
        for (int size = this.f82413i.size() - 1; size >= 0; size--) {
            InterfaceC15247c interfaceC15247c = this.f82413i.get(size);
            if (interfaceC15247c instanceof InterfaceC15249e) {
                ((InterfaceC15249e) interfaceC15247c).mo78896d(canvas, this.f82408d, i11, c19217b);
            }
        }
        if (z10) {
            this.f82407c.m92855e();
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        this.f82408d.set(matrix);
        C15652p c15652p = this.f82416l;
        if (c15652p != null) {
            this.f82408d.preConcat(c15652p.m80312f());
        }
        this.f82410f.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        for (int size = this.f82413i.size() - 1; size >= 0; size--) {
            InterfaceC15247c interfaceC15247c = this.f82413i.get(size);
            if (interfaceC15247c instanceof InterfaceC15249e) {
                ((InterfaceC15249e) interfaceC15247c).mo78897g(this.f82410f, this.f82408d, z10);
                rectF.union(this.f82410f);
            }
        }
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82411g;
    }

    @Override // p432k7.InterfaceC15257m
    public Path getPath() {
        this.f82408d.reset();
        C15652p c15652p = this.f82416l;
        if (c15652p != null) {
            this.f82408d.set(c15652p.m80312f());
        }
        this.f82409e.reset();
        if (this.f82412h) {
            return this.f82409e;
        }
        for (int size = this.f82413i.size() - 1; size >= 0; size--) {
            InterfaceC15247c interfaceC15247c = this.f82413i.get(size);
            if (interfaceC15247c instanceof InterfaceC15257m) {
                this.f82409e.addPath(((InterfaceC15257m) interfaceC15247c).getPath(), this.f82408d);
            }
        }
        return this.f82409e;
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        C15652p c15652p = this.f82416l;
        if (c15652p != null) {
            c15652p.m80309c(t10, c19679c);
        }
    }

    /* JADX INFO: renamed from: k */
    public List<InterfaceC15247c> m78907k() {
        return this.f82413i;
    }

    /* JADX INFO: renamed from: l */
    public List<InterfaceC15257m> m78908l() {
        if (this.f82415k == null) {
            this.f82415k = new ArrayList();
            for (int i10 = 0; i10 < this.f82413i.size(); i10++) {
                InterfaceC15247c interfaceC15247c = this.f82413i.get(i10);
                if (interfaceC15247c instanceof InterfaceC15257m) {
                    this.f82415k.add((InterfaceC15257m) interfaceC15247c);
                }
            }
        }
        return this.f82415k;
    }

    /* JADX INFO: renamed from: m */
    public Matrix m78909m() {
        C15652p c15652p = this.f82416l;
        if (c15652p != null) {
            return c15652p.m80312f();
        }
        this.f82408d.reset();
        return this.f82408d;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m78910n() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f82413i.size(); i11++) {
            if ((this.f82413i.get(i11) instanceof InterfaceC15249e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public C15248d(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17632q c17632q, C2547j c2547j) {
        this(c2546i0, abstractC18014b, c17632q.m86110c(), c17632q.m86111d(), m78905h(c2546i0, c2547j, abstractC18014b, c17632q.m86109b()), m78906j(c17632q.m86109b()));
    }
}
