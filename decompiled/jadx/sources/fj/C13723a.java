package fj;

/* JADX INFO: renamed from: fj.a */
/* JADX INFO: loaded from: classes2.dex */
public class C13723a<T> implements InterfaceC13724b<T> {

    /* JADX INFO: renamed from: a */
    public Class<? extends T> f76572a;

    public C13723a(Class<? extends T> cls) {
        this.f76572a = cls;
    }

    @Override // fj.InterfaceC13724b
    /* JADX INFO: renamed from: a */
    public T mo73102a() throws IllegalAccessException, InstantiationException {
        return this.f76572a.newInstance();
    }
}
