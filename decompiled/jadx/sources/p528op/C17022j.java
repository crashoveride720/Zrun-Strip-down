package p528op;

import p739xn.C20215b0;
import p739xn.C20239u;
import p739xn.C20241w;
import p739xn.C20243y;

/* JADX INFO: renamed from: op.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C17022j extends C17018h {

    /* JADX INFO: renamed from: c */
    public final boolean f87643c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17022j(InterfaceC17032o interfaceC17032o, boolean z10) {
        super(interfaceC17032o);
        interfaceC17032o.getClass();
        this.f87643c = z10;
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: e */
    public void mo84572e(byte b10) {
        boolean z10 = this.f87643c;
        String strM95633e = C20239u.m95633e(C20239u.m95630b(b10));
        if (z10) {
            mo84581n(strM95633e);
        } else {
            m84578k(strM95633e);
        }
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: i */
    public void mo84576i(int i10) {
        boolean z10 = this.f87643c;
        String unsignedString = Integer.toUnsignedString(C20241w.m95653b(i10));
        if (z10) {
            mo84581n(unsignedString);
        } else {
            m84578k(unsignedString);
        }
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: j */
    public void mo84577j(long j10) {
        boolean z10 = this.f87643c;
        String unsignedString = Long.toUnsignedString(C20243y.m95676b(j10));
        if (z10) {
            mo84581n(unsignedString);
        } else {
            m84578k(unsignedString);
        }
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: l */
    public void mo84579l(short s10) {
        boolean z10 = this.f87643c;
        String strM95577e = C20215b0.m95577e(C20215b0.m95574b(s10));
        if (z10) {
            mo84581n(strM95577e);
        } else {
            m84578k(strM95577e);
        }
    }
}
