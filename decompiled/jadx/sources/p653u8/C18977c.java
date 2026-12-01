package p653u8;

import p365h9.C14196k;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: u8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C18977c<T> implements InterfaceC16723v<T> {

    /* JADX INFO: renamed from: a */
    public final T f96449a;

    public C18977c(T t10) {
        this.f96449a = (T) C14196k.m74656d(t10);
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public void mo83702a() {
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<T> mo83704c() {
        return (Class<T>) this.f96449a.getClass();
    }

    @Override // p510o8.InterfaceC16723v
    public final T get() {
        return this.f96449a;
    }

    @Override // p510o8.InterfaceC16723v
    public final int getSize() {
        return 1;
    }
}
