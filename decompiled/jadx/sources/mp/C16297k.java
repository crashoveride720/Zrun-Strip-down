package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15497d;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C16297k extends AbstractC16315n2<Byte, byte[], C16292j> implements InterfaceC14675b<byte[]> {

    /* JADX INFO: renamed from: c */
    public static final C16297k f85503c = new C16297k();

    public C16297k() {
        super(C15114a.m78175v(C15497d.f83324a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, byte[] bArr, int i10) {
        interfaceC15833d.getClass();
        bArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80940x(getDescriptor(), i11, bArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(byte[] bArr) {
        bArr.getClass();
        return bArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public byte[] mo82191s() {
        return new byte[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16292j c16292j, boolean z10) {
        interfaceC15832c.getClass();
        c16292j.getClass();
        c16292j.m82309e(interfaceC15832c.mo80904q(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16292j mo82158l(byte[] bArr) {
        bArr.getClass();
        return new C16292j(bArr);
    }
}
