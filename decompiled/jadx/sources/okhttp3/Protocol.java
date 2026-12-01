package okhttp3;

import java.io.IOException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p614rp.C18217d1;

/* JADX INFO: loaded from: classes5.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final Companion Companion = new Companion(null);
    private final String protocol;

    Protocol(String str) {
        this.protocol = str;
    }

    public static final Protocol get(String str) throws IOException {
        return Companion.get(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final Protocol get(String str) throws IOException {
            str.getClass();
            Protocol protocol = Protocol.HTTP_1_0;
            if (C15526s.m79938b(str, protocol.protocol)) {
                return protocol;
            }
            Protocol protocol2 = Protocol.HTTP_1_1;
            if (C15526s.m79938b(str, protocol2.protocol)) {
                return protocol2;
            }
            Protocol protocol3 = Protocol.H2_PRIOR_KNOWLEDGE;
            if (C15526s.m79938b(str, protocol3.protocol)) {
                return protocol3;
            }
            Protocol protocol4 = Protocol.HTTP_2;
            if (C15526s.m79938b(str, protocol4.protocol)) {
                return protocol4;
            }
            Protocol protocol5 = Protocol.SPDY_3;
            if (C15526s.m79938b(str, protocol5.protocol)) {
                return protocol5;
            }
            Protocol protocol6 = Protocol.QUIC;
            if (C15526s.m79938b(str, protocol6.protocol)) {
                return protocol6;
            }
            C18217d1.m88556a("Unexpected protocol: ", str);
            return null;
        }

        private Companion() {
        }
    }
}
