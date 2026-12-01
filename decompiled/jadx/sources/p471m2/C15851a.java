package p471m2;

import bo.InterfaceC2018i;
import p766yo.C20840f2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: m2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15851a implements AutoCloseable, InterfaceC20877n0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i f84127a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C15851a(InterfaceC20877n0 interfaceC20877n0) {
        this(interfaceC20877n0.mo5312Z());
        interfaceC20877n0.getClass();
    }

    @Override // p766yo.InterfaceC20877n0
    /* JADX INFO: renamed from: Z */
    public InterfaceC2018i mo5312Z() {
        return this.f84127a;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        C20840f2.m97822d(mo5312Z(), null, 1, null);
    }

    public C15851a(InterfaceC2018i interfaceC2018i) {
        interfaceC2018i.getClass();
        this.f84127a = interfaceC2018i;
    }
}
