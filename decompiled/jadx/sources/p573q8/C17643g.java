package p573q8;

import android.annotation.SuppressLint;
import p365h9.C14193h;
import p477m8.InterfaceC15924f;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: q8.g */
/* JADX INFO: loaded from: classes3.dex */
public class C17643g extends C14193h<InterfaceC15924f, InterfaceC16723v<?>> implements InterfaceC17644h {

    /* JADX INFO: renamed from: e */
    public InterfaceC17644h.a f90178e;

    public C17643g(long j10) {
        super(j10);
    }

    @Override // p573q8.InterfaceC17644h
    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: a */
    public void mo86148a(int i10) {
        if (i10 >= 40) {
            m74641b();
        } else if (i10 >= 20 || i10 == 15) {
            m74649m(m74644h() / 2);
        }
    }

    @Override // p573q8.InterfaceC17644h
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC16723v mo86149c(InterfaceC15924f interfaceC15924f) {
        return (InterfaceC16723v) super.m74648l(interfaceC15924f);
    }

    @Override // p573q8.InterfaceC17644h
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC16723v mo86150d(InterfaceC15924f interfaceC15924f, InterfaceC16723v interfaceC16723v) {
        return (InterfaceC16723v) super.m74647k(interfaceC15924f, interfaceC16723v);
    }

    @Override // p573q8.InterfaceC17644h
    /* JADX INFO: renamed from: e */
    public void mo86151e(InterfaceC17644h.a aVar) {
        this.f90178e = aVar;
    }

    @Override // p365h9.C14193h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int mo74645i(InterfaceC16723v<?> interfaceC16723v) {
        return interfaceC16723v == null ? super.mo74645i(null) : interfaceC16723v.getSize();
    }

    @Override // p365h9.C14193h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo74646j(InterfaceC15924f interfaceC15924f, InterfaceC16723v<?> interfaceC16723v) {
        InterfaceC17644h.a aVar = this.f90178e;
        if (aVar == null || interfaceC16723v == null) {
            return;
        }
        aVar.mo83666d(interfaceC16723v);
    }
}
