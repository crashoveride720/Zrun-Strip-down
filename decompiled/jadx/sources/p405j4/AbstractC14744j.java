package p405j4;

import java.nio.ByteBuffer;
import p631t2.C18598a;
import p692w2.AbstractC19654h;

/* JADX INFO: renamed from: j4.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14744j extends AbstractC19654h<C14750p, AbstractC14751q, C14747m> implements InterfaceC14746l {

    /* JADX INFO: renamed from: o */
    public final String f80360o;

    /* JADX INFO: renamed from: j4.j$a */
    public class a extends AbstractC14751q {
        public a() {
        }

        @Override // p692w2.AbstractC19653g
        /* JADX INFO: renamed from: s */
        public void mo9040s() {
            AbstractC14744j.this.m94071t(this);
        }
    }

    public AbstractC14744j(String str) {
        super(new C14750p[2], new AbstractC14751q[2]);
        this.f80360o = str;
        m94074w(1024);
    }

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final C14747m mo9036k(Throwable th2) {
        return new C14747m("Unexpected decode error", th2);
    }

    /* JADX INFO: renamed from: B */
    public abstract InterfaceC14745k mo73319B(byte[] bArr, int i10, boolean z10) throws C14747m;

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final C14747m mo9037l(C14750p c14750p, AbstractC14751q abstractC14751q, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c14750p.f98245d);
            abstractC14751q.m76490t(c14750p.f98247f, mo73319B(byteBuffer.array(), byteBuffer.limit(), z10), c14750p.f80376j);
            abstractC14751q.f98255d = false;
            return null;
        } catch (C14747m e10) {
            return e10;
        }
    }

    @Override // p405j4.InterfaceC14746l
    /* JADX INFO: renamed from: b */
    public void mo76478b(long j10) {
    }

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final C14750p mo9034i() {
        return new C14750p();
    }

    @Override // p692w2.AbstractC19654h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final AbstractC14751q mo9035j() {
        return new a();
    }
}
