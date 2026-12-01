package p466lp;

import kp.InterfaceC15559f;
import p399ip.InterfaceC14685l;
import p563pp.AbstractC17522c;

/* JADX INFO: renamed from: lp.f */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15835f {
    /* JADX INFO: renamed from: A */
    default InterfaceC15833d mo80913A(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo80921c(interfaceC15559f);
    }

    /* JADX INFO: renamed from: D */
    void mo80916D(int i10);

    /* JADX INFO: renamed from: E */
    void mo80946E(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: G */
    void mo80918G(String str);

    /* JADX INFO: renamed from: b */
    AbstractC17522c mo80947b();

    /* JADX INFO: renamed from: c */
    InterfaceC15833d mo80921c(InterfaceC15559f interfaceC15559f);

    /* JADX INFO: renamed from: e */
    void mo80922e(double d10);

    /* JADX INFO: renamed from: g */
    void mo80924g(byte b10);

    /* JADX INFO: renamed from: m */
    default <T> void mo80930m(InterfaceC14685l<? super T> interfaceC14685l, T t10) {
        interfaceC14685l.getClass();
        if (interfaceC14685l.getDescriptor().mo79983b()) {
            mo80933q(interfaceC14685l, t10);
        } else if (t10 == null) {
            mo80948p();
        } else {
            mo80942z();
            mo80933q(interfaceC14685l, t10);
        }
    }

    /* JADX INFO: renamed from: n */
    void mo80931n(long j10);

    /* JADX INFO: renamed from: p */
    void mo80948p();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    default <T> void mo80933q(InterfaceC14685l<? super T> interfaceC14685l, T t10) {
        interfaceC14685l.getClass();
        interfaceC14685l.serialize(this, t10);
    }

    /* JADX INFO: renamed from: r */
    void mo80934r(short s10);

    /* JADX INFO: renamed from: t */
    void mo80936t(boolean z10);

    /* JADX INFO: renamed from: u */
    InterfaceC15835f mo80937u(InterfaceC15559f interfaceC15559f);

    /* JADX INFO: renamed from: v */
    void mo80938v(float f10);

    /* JADX INFO: renamed from: y */
    void mo80941y(char c10);

    /* JADX INFO: renamed from: z */
    default void mo80942z() {
    }
}
