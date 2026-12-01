package okhttp3;

import java.security.cert.Certificate;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;

/* JADX INFO: loaded from: classes5.dex */
public final class Handshake$Companion$handshake$1 extends AbstractC15528u implements InterfaceC16556a<List<? extends Certificate>> {
    final /* synthetic */ List<Certificate> $peerCertificatesCopy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$Companion$handshake$1(List<? extends Certificate> list) {
        super(0);
        this.$peerCertificatesCopy = list;
    }

    @Override // no.InterfaceC16556a
    public final List<? extends Certificate> invoke() {
        return this.$peerCertificatesCopy;
    }
}
