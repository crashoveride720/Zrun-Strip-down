package p755yc;

import java.nio.ByteBuffer;
import p456ld.C15678a;
import p701wb.AbstractC19695j;

/* JADX INFO: renamed from: yc.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20612e extends AbstractC19695j<C20617j, AbstractC20618k, C20615h> implements InterfaceC20614g {

    /* JADX INFO: renamed from: n */
    public final String f101432n;

    /* JADX INFO: renamed from: yc.e$a */
    public class a extends AbstractC20618k {
        public a() {
        }

        @Override // p701wb.AbstractC19693h
        /* JADX INFO: renamed from: r */
        public void mo94194r() {
            AbstractC20612e.this.m94209r(this);
        }
    }

    public AbstractC20612e(String str) {
        super(new C20617j[2], new AbstractC20618k[2]);
        this.f101432n = str;
        m94212u(1024);
    }

    @Override // p701wb.AbstractC19695j
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final C20615h mo94201j(C20617j c20617j, AbstractC20618k abstractC20618k, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C15678a.m80393e(c20617j.f98371c);
            abstractC20618k.m97193s(c20617j.f98373e, mo820z(byteBuffer.array(), byteBuffer.limit(), z10), c20617j.f101435i);
            abstractC20618k.m94170g(Integer.MIN_VALUE);
            return null;
        } catch (C20615h e10) {
            return e10;
        }
    }

    @Override // p755yc.InterfaceC20614g
    /* JADX INFO: renamed from: b */
    public void mo97182b(long j10) {
    }

    @Override // p701wb.AbstractC19695j
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final C20617j mo94198g() {
        return new C20617j();
    }

    @Override // p701wb.AbstractC19695j
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final AbstractC20618k mo94199h() {
        return new a();
    }

    @Override // p701wb.AbstractC19695j
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final C20615h mo94200i(Throwable th2) {
        return new C20615h("Unexpected decode error", th2);
    }

    /* JADX INFO: renamed from: z */
    public abstract InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) throws C20615h;
}
