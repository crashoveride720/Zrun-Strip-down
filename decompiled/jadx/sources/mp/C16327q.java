package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15501f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C16327q extends AbstractC16315n2<Character, char[], C16322p> implements InterfaceC14675b<char[]> {

    /* JADX INFO: renamed from: c */
    public static final C16327q f85537c = new C16327q();

    public C16327q() {
        super(C15114a.m78176w(C15501f.f83326a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, char[] cArr, int i10) {
        interfaceC15833d.getClass();
        cArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80935s(getDescriptor(), i11, cArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(char[] cArr) {
        cArr.getClass();
        return cArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public char[] mo82191s() {
        return new char[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16322p c16322p, boolean z10) {
        interfaceC15832c.getClass();
        c16322p.getClass();
        c16322p.m82380e(interfaceC15832c.mo80882B(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16322p mo82158l(char[] cArr) {
        cArr.getClass();
        return new C16322p(cArr);
    }
}
