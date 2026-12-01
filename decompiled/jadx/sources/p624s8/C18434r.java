package p624s8;

import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p365h9.C14196k;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15924f;
import p510o8.C16718q;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: s8.r */
/* JADX INFO: loaded from: classes3.dex */
public class C18434r<Model, Data> implements InterfaceC18431o<Model, Data> {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC18431o<Model, Data>> f94025a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18591e<List<Throwable>> f94026b;

    /* JADX INFO: renamed from: s8.r$a */
    public static class a<Data> implements InterfaceC8217d<Data>, InterfaceC8217d.a<Data> {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC8217d<Data>> f94027a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18591e<List<Throwable>> f94028b;

        /* JADX INFO: renamed from: c */
        public int f94029c;

        /* JADX INFO: renamed from: d */
        public EnumC8205g f94030d;

        /* JADX INFO: renamed from: e */
        public InterfaceC8217d.a<? super Data> f94031e;

        /* JADX INFO: renamed from: f */
        public List<Throwable> f94032f;

        /* JADX INFO: renamed from: g */
        public boolean f94033g;

        public a(List<InterfaceC8217d<Data>> list, InterfaceC18591e<List<Throwable>> interfaceC18591e) {
            this.f94028b = interfaceC18591e;
            C14196k.m74655c(list);
            this.f94027a = list;
            this.f94029c = 0;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<Data> mo43683a() {
            return this.f94027a.get(0).mo43683a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
            List<Throwable> list = this.f94032f;
            if (list != null) {
                this.f94028b.mo75878a(list);
            }
            this.f94032f = null;
            Iterator<InterfaceC8217d<Data>> it = this.f94027a.iterator();
            while (it.hasNext()) {
                it.next().mo43688b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
        /* JADX INFO: renamed from: c */
        public void mo43696c(Exception exc) {
            ((List) C14196k.m74656d(this.f94032f)).add(exc);
            m89438g();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        public void cancel() {
            this.f94033g = true;
            Iterator<InterfaceC8217d<Data>> it = this.f94027a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: d */
        public EnumC15919a mo43690d() {
            return this.f94027a.get(0).mo43690d();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super Data> aVar) {
            this.f94030d = enumC8205g;
            this.f94031e = aVar;
            this.f94032f = this.f94028b.mo75879b();
            this.f94027a.get(this.f94029c).mo43691e(enumC8205g, this);
            if (this.f94033g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d.a
        /* JADX INFO: renamed from: f */
        public void mo43697f(Data data) {
            if (data != null) {
                this.f94031e.mo43697f(data);
            } else {
                m89438g();
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m89438g() {
            if (this.f94033g) {
                return;
            }
            if (this.f94029c < this.f94027a.size() - 1) {
                this.f94029c++;
                mo43691e(this.f94030d, this.f94031e);
            } else {
                C14196k.m74656d(this.f94032f);
                this.f94031e.mo43696c(new C16718q("Fetch failed", new ArrayList(this.f94032f)));
            }
        }
    }

    public C18434r(List<InterfaceC18431o<Model, Data>> list, InterfaceC18591e<List<Throwable>> interfaceC18591e) {
        this.f94025a = list;
        this.f94026b = interfaceC18591e;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: a */
    public boolean mo89366a(Model model) {
        Iterator<InterfaceC18431o<Model, Data>> it = this.f94025a.iterator();
        while (it.hasNext()) {
            if (it.next().mo89366a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: b */
    public InterfaceC18431o.a<Data> mo89367b(Model model, int i10, int i11, C15927i c15927i) {
        InterfaceC18431o.a<Data> aVarMo89367b;
        int size = this.f94025a.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC15924f interfaceC15924f = null;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC18431o<Model, Data> interfaceC18431o = this.f94025a.get(i12);
            if (interfaceC18431o.mo89366a(model) && (aVarMo89367b = interfaceC18431o.mo89367b(model, i10, i11, c15927i)) != null) {
                interfaceC15924f = aVarMo89367b.f94018a;
                arrayList.add(aVarMo89367b.f94020c);
            }
        }
        if (arrayList.isEmpty() || interfaceC15924f == null) {
            return null;
        }
        return new InterfaceC18431o.a<>(interfaceC15924f, new a(arrayList, this.f94026b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f94025a.toArray()) + '}';
    }
}
