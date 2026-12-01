package p319f1;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: f1.f */
/* JADX INFO: loaded from: classes.dex */
public class C13475f implements InterfaceC13473d {

    /* JADX INFO: renamed from: d */
    public AbstractC13485p f75466d;

    /* JADX INFO: renamed from: f */
    public int f75468f;

    /* JADX INFO: renamed from: g */
    public int f75469g;

    /* JADX INFO: renamed from: a */
    public InterfaceC13473d f75463a = null;

    /* JADX INFO: renamed from: b */
    public boolean f75464b = false;

    /* JADX INFO: renamed from: c */
    public boolean f75465c = false;

    /* JADX INFO: renamed from: e */
    public a f75467e = a.UNKNOWN;

    /* JADX INFO: renamed from: h */
    public int f75470h = 1;

    /* JADX INFO: renamed from: i */
    public C13476g f75471i = null;

    /* JADX INFO: renamed from: j */
    public boolean f75472j = false;

    /* JADX INFO: renamed from: k */
    public List<InterfaceC13473d> f75473k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public List<C13475f> f75474l = new ArrayList();

    /* JADX INFO: renamed from: f1.f$a */
    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C13475f(AbstractC13485p abstractC13485p) {
        this.f75466d = abstractC13485p;
    }

    @Override // p319f1.InterfaceC13473d
    /* JADX INFO: renamed from: a */
    public void mo72110a(InterfaceC13473d interfaceC13473d) {
        Iterator<C13475f> it = this.f75474l.iterator();
        while (it.hasNext()) {
            if (!it.next().f75472j) {
                return;
            }
        }
        this.f75465c = true;
        InterfaceC13473d interfaceC13473d2 = this.f75463a;
        if (interfaceC13473d2 != null) {
            interfaceC13473d2.mo72110a(this);
        }
        if (this.f75464b) {
            this.f75466d.mo72110a(this);
            return;
        }
        C13475f c13475f = null;
        int i10 = 0;
        for (C13475f c13475f2 : this.f75474l) {
            if (!(c13475f2 instanceof C13476g)) {
                i10++;
                c13475f = c13475f2;
            }
        }
        if (c13475f != null && i10 == 1 && c13475f.f75472j) {
            C13476g c13476g = this.f75471i;
            if (c13476g != null) {
                if (!c13476g.f75472j) {
                    return;
                } else {
                    this.f75468f = this.f75470h * c13476g.f75469g;
                }
            }
            mo72135d(c13475f.f75469g + this.f75468f);
        }
        InterfaceC13473d interfaceC13473d3 = this.f75463a;
        if (interfaceC13473d3 != null) {
            interfaceC13473d3.mo72110a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m72133b(InterfaceC13473d interfaceC13473d) {
        this.f75473k.add(interfaceC13473d);
        if (this.f75472j) {
            interfaceC13473d.mo72110a(interfaceC13473d);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m72134c() {
        this.f75474l.clear();
        this.f75473k.clear();
        this.f75472j = false;
        this.f75469g = 0;
        this.f75465c = false;
        this.f75464b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo72135d(int i10) {
        if (this.f75472j) {
            return;
        }
        this.f75472j = true;
        this.f75469g = i10;
        for (InterfaceC13473d interfaceC13473d : this.f75473k) {
            interfaceC13473d.mo72110a(interfaceC13473d);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f75466d.f75516b.m71175v());
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(this.f75467e);
        sb2.append("(");
        sb2.append(this.f75472j ? Integer.valueOf(this.f75469g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f75474l.size());
        sb2.append(":d=");
        sb2.append(this.f75473k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
