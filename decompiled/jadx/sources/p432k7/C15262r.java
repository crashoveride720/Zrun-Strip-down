package p432k7;

import android.graphics.Path;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import java.util.ArrayList;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15649m;
import p509o7.C16697e;
import p572q7.C17633r;
import p572q7.C17635t;
import p598r7.AbstractC18014b;
import p676v7.C19226k;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.r */
/* JADX INFO: loaded from: classes.dex */
public class C15262r implements InterfaceC15257m, AbstractC15637a.b, InterfaceC15255k {

    /* JADX INFO: renamed from: b */
    public final String f82520b;

    /* JADX INFO: renamed from: c */
    public final boolean f82521c;

    /* JADX INFO: renamed from: d */
    public final C2546i0 f82522d;

    /* JADX INFO: renamed from: e */
    public final C15649m f82523e;

    /* JADX INFO: renamed from: f */
    public boolean f82524f;

    /* JADX INFO: renamed from: a */
    public final Path f82519a = new Path();

    /* JADX INFO: renamed from: g */
    public final C15246b f82525g = new C15246b();

    public C15262r(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17633r c17633r) {
        this.f82520b = c17633r.m86112b();
        this.f82521c = c17633r.m86114d();
        this.f82522d = c2546i0;
        C15649m c15649mMo85148a = c17633r.m86113c().mo85148a();
        this.f82523e = c15649mMo85148a;
        abstractC18014b.m87812j(c15649mMo85148a);
        c15649mMo85148a.m80250a(this);
    }

    /* JADX INFO: renamed from: h */
    private void m78933h() {
        this.f82524f = false;
        this.f82522d.invalidateSelf();
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        m78933h();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[SYNTHETIC] */
    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC15247c interfaceC15247c = list.get(i10);
            if (interfaceC15247c instanceof C15265u) {
                C15265u c15265u = (C15265u) interfaceC15247c;
                if (c15265u.m78938k() == C17635t.a.SIMULTANEOUSLY) {
                    this.f82525g.m78903a(c15265u);
                    c15265u.m78934c(this);
                } else if (!(interfaceC15247c instanceof InterfaceC15263s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    InterfaceC15263s interfaceC15263s = (InterfaceC15263s) interfaceC15247c;
                    interfaceC15263s.mo78929e(this);
                    arrayList.add(interfaceC15263s);
                }
            } else if (!(interfaceC15247c instanceof InterfaceC15263s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                InterfaceC15263s interfaceC15263s2 = (InterfaceC15263s) interfaceC15247c;
                interfaceC15263s2.mo78929e(this);
                arrayList.add(interfaceC15263s2);
            }
        }
        this.f82523e.m80299s(arrayList);
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: c */
    public void mo78895c(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        C19226k.m92839k(c16697e, i10, list, c16697e2, this);
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82520b;
    }

    @Override // p432k7.InterfaceC15257m
    public Path getPath() {
        if (this.f82524f && !this.f82523e.m80260k()) {
            return this.f82519a;
        }
        this.f82519a.reset();
        if (this.f82521c) {
            this.f82524f = true;
            return this.f82519a;
        }
        Path pathMo80257h = this.f82523e.mo80257h();
        Path path = this.f82519a;
        if (pathMo80257h == null) {
            return path;
        }
        path.set(pathMo80257h);
        this.f82519a.setFillType(Path.FillType.EVEN_ODD);
        this.f82525g.m78904b(this.f82519a);
        this.f82524f = true;
        return this.f82519a;
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        if (t10 == InterfaceC2560p0.f12062P) {
            this.f82523e.m80264o(c19679c);
        }
    }
}
