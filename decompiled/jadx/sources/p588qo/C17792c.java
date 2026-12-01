package p588qo;

import kotlin.reflect.InterfaceC15545k;

/* JADX INFO: renamed from: qo.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C17792c<T> implements InterfaceC17793d<Object, T> {

    /* JADX INFO: renamed from: a */
    public T f91562a;

    @Override // p588qo.InterfaceC17793d
    /* JADX INFO: renamed from: a */
    public void mo87019a(Object obj, InterfaceC15545k<?> interfaceC15545k, T t10) {
        interfaceC15545k.getClass();
        t10.getClass();
        this.f91562a = t10;
    }

    @Override // p588qo.InterfaceC17793d
    /* JADX INFO: renamed from: b */
    public T mo87020b(Object obj, InterfaceC15545k<?> interfaceC15545k) {
        interfaceC15545k.getClass();
        T t10 = this.f91562a;
        if (t10 != null) {
            return t10;
        }
        C17791b.m87018a("Property ", interfaceC15545k.getName(), " should be initialized before get.");
        return null;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("NotNullProperty(");
        if (this.f91562a != null) {
            str = "value=" + this.f91562a;
        } else {
            str = "value not initialized yet";
        }
        sb2.append(str);
        sb2.append(')');
        return sb2.toString();
    }
}
