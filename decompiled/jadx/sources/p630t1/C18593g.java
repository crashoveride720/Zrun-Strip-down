package p630t1;

/* JADX INFO: renamed from: t1.g */
/* JADX INFO: loaded from: classes.dex */
public class C18593g<T> extends C18592f<T> {

    /* JADX INFO: renamed from: c */
    public final Object f94417c;

    public C18593g(int i10) {
        super(i10);
        this.f94417c = new Object();
    }

    @Override // p630t1.C18592f, p630t1.InterfaceC18591e
    /* JADX INFO: renamed from: a */
    public boolean mo75878a(T t10) {
        boolean zMo75878a;
        t10.getClass();
        synchronized (this.f94417c) {
            zMo75878a = super.mo75878a(t10);
        }
        return zMo75878a;
    }

    @Override // p630t1.C18592f, p630t1.InterfaceC18591e
    /* JADX INFO: renamed from: b */
    public T mo75879b() {
        T t10;
        synchronized (this.f94417c) {
            t10 = (T) super.mo75879b();
        }
        return t10;
    }
}
