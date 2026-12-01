package p466lp;

import kp.InterfaceC15559f;
import p399ip.InterfaceC14674a;

/* JADX INFO: renamed from: lp.e */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15834e {
    /* JADX INFO: renamed from: A */
    String mo80881A();

    /* JADX INFO: renamed from: E */
    boolean mo80885E();

    /* JADX INFO: renamed from: G */
    byte mo80887G();

    /* JADX INFO: renamed from: c */
    InterfaceC15832c mo80893c(InterfaceC15559f interfaceC15559f);

    /* JADX INFO: renamed from: k */
    int mo80898k();

    /* JADX INFO: renamed from: l */
    Void mo80899l();

    /* JADX INFO: renamed from: m */
    int mo80900m(InterfaceC15559f interfaceC15559f);

    /* JADX INFO: renamed from: n */
    long mo80901n();

    /* JADX INFO: renamed from: p */
    default <T> T mo80903p(InterfaceC14674a<? extends T> interfaceC14674a) {
        interfaceC14674a.getClass();
        return interfaceC14674a.deserialize(this);
    }

    /* JADX INFO: renamed from: r */
    short mo80905r();

    /* JADX INFO: renamed from: s */
    float mo80906s();

    /* JADX INFO: renamed from: u */
    double mo80907u();

    /* JADX INFO: renamed from: v */
    boolean mo80908v();

    /* JADX INFO: renamed from: w */
    char mo80909w();

    /* JADX INFO: renamed from: x */
    InterfaceC15834e mo80910x(InterfaceC15559f interfaceC15559f);
}
