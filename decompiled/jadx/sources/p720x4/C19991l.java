package p720x4;

import java.util.Iterator;
import java.util.List;
import kg.AbstractC15407z;
import p567q2.InterfaceC17579p0;
import p631t2.C18598a;

/* JADX INFO: renamed from: x4.l */
/* JADX INFO: loaded from: classes.dex */
public final class C19991l {

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<C19938a0> f99146a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17579p0 f99147b;

    /* JADX INFO: renamed from: c */
    public final C19964f1 f99148c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public final boolean f99149d;

    /* JADX INFO: renamed from: e */
    public final boolean f99150e;

    /* JADX INFO: renamed from: f */
    public final boolean f99151f;

    /* JADX INFO: renamed from: g */
    public final int f99152g;

    /* JADX INFO: renamed from: h */
    public final boolean f99153h;

    public C19991l(List<C19938a0> list, InterfaceC17579p0 interfaceC17579p0, C19964f1 c19964f1, boolean z10, boolean z11, boolean z12, int i10, boolean z13) {
        C18598a.m90013b((z11 && z10) ? false : true, "Audio transmuxing and audio track forcing are not allowed together.");
        C18598a.m90013b(m94876c(list), "Composition must have at least one non-looping sequence.");
        this.f99146a = AbstractC15407z.m79735w(list);
        this.f99147b = interfaceC17579p0;
        this.f99148c = c19964f1;
        this.f99150e = z11;
        this.f99151f = z12;
        this.f99149d = z10;
        this.f99152g = i10;
        this.f99153h = z13;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m94876c(List<C19938a0> list) {
        Iterator<C19938a0> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().f98847b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public b m94877a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public boolean m94878b() {
        for (int i10 = 0; i10 < this.f99146a.size(); i10++) {
            if (this.f99146a.get(i10).m94577b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x4.l$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public AbstractC15407z<C19938a0> f99154a;

        /* JADX INFO: renamed from: b */
        public InterfaceC17579p0 f99155b;

        /* JADX INFO: renamed from: c */
        public C19964f1 f99156c;

        /* JADX INFO: renamed from: d */
        public boolean f99157d;

        /* JADX INFO: renamed from: e */
        public boolean f99158e;

        /* JADX INFO: renamed from: f */
        public boolean f99159f;

        /* JADX INFO: renamed from: g */
        public int f99160g;

        /* JADX INFO: renamed from: h */
        public boolean f99161h;

        public b(C19991l c19991l) {
            this.f99154a = c19991l.f99146a;
            this.f99155b = c19991l.f99147b;
            this.f99156c = c19991l.f99148c;
            this.f99157d = c19991l.f99149d;
            this.f99158e = c19991l.f99150e;
            this.f99159f = c19991l.f99151f;
            this.f99160g = c19991l.f99152g;
            this.f99161h = c19991l.f99153h;
        }

        /* JADX INFO: renamed from: a */
        public C19991l m94879a() {
            AbstractC15407z<C19938a0> abstractC15407zM79747m;
            boolean z10 = false;
            if (this.f99157d) {
                AbstractC15407z.a aVar = new AbstractC15407z.a();
                for (int i10 = 0; i10 < this.f99154a.size(); i10++) {
                    aVar.mo79454a(this.f99154a.get(i10).m94576a().m94583f(this.f99157d).m94582e());
                }
                abstractC15407zM79747m = aVar.m79747m();
            } else {
                abstractC15407zM79747m = this.f99154a;
            }
            AbstractC15407z<C19938a0> abstractC15407z = abstractC15407zM79747m;
            InterfaceC17579p0 interfaceC17579p0 = this.f99155b;
            C19964f1 c19964f1 = this.f99156c;
            boolean z11 = this.f99157d;
            boolean z12 = this.f99158e;
            boolean z13 = this.f99159f;
            int i11 = this.f99160g;
            if (this.f99161h && i11 == 0) {
                z10 = true;
            }
            return new C19991l(abstractC15407z, interfaceC17579p0, c19964f1, z11, z12, z13, i11, z10);
        }

        /* JADX INFO: renamed from: b */
        public b m94880b(List<C19938a0> list) {
            C18598a.m90013b(!list.isEmpty(), "The composition must contain at least one EditedMediaItemSequence.");
            this.f99154a = AbstractC15407z.m79735w(list);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m94881c(boolean z10) {
            this.f99159f = z10;
            return this;
        }

        public b(C19938a0 c19938a0, C19938a0... c19938a0Arr) {
            this(new AbstractC15407z.a().mo79454a(c19938a0).m79744j(c19938a0Arr).m79747m());
        }

        public b(List<C19938a0> list) {
            C18598a.m90013b(!list.isEmpty(), "The composition must contain at least one EditedMediaItemSequence.");
            this.f99154a = AbstractC15407z.m79735w(list);
            this.f99155b = InterfaceC17579p0.f89701a;
            this.f99156c = C19964f1.f99016c;
        }
    }
}
