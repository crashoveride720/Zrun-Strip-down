package p624s8;

import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import p350g9.C13927d;
import p477m8.C15927i;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: s8.x */
/* JADX INFO: loaded from: classes3.dex */
public class C18440x<Model> implements InterfaceC18431o<Model, Model> {

    /* JADX INFO: renamed from: a */
    public static final C18440x<?> f94054a = new C18440x<>();

    /* JADX INFO: renamed from: s8.x$a */
    public static class a<Model> implements InterfaceC18432p<Model, Model> {

        /* JADX INFO: renamed from: a */
        public static final a<?> f94055a = new a<>();

        @Deprecated
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public static <T> a<T> m89464a() {
            return (a<T>) f94055a;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Model, Model> mo89371d(C18435s c18435s) {
            return C18440x.m89463c();
        }
    }

    /* JADX INFO: renamed from: s8.x$b */
    public static class b<Model> implements InterfaceC8217d<Model> {

        /* JADX INFO: renamed from: a */
        public final Model f94056a;

        public b(Model model) {
            this.f94056a = model;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<Model> mo43683a() {
            return (Class<Model>) this.f94056a.getClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: d */
        public EnumC15919a mo43690d() {
            return EnumC15919a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super Model> aVar) {
            aVar.mo43697f(this.f94056a);
        }
    }

    @Deprecated
    public C18440x() {
    }

    /* JADX INFO: renamed from: c */
    public static <T> C18440x<T> m89463c() {
        return (C18440x<T>) f94054a;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: a */
    public boolean mo89366a(Model model) {
        return true;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: b */
    public InterfaceC18431o.a<Model> mo89367b(Model model, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(model), new b(model));
    }
}
