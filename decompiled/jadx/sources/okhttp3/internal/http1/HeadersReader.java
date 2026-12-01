package okhttp3.internal.http1;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import kotlin.jvm.internal.C15509j;
import okhttp3.Headers;
import p614rp.InterfaceC18235l;

/* JADX INFO: loaded from: classes5.dex */
public final class HeadersReader {
    public static final Companion Companion = new Companion(null);
    private static final int HEADER_LIMIT = 262144;
    private long headerLimit;
    private final InterfaceC18235l source;

    public HeadersReader(InterfaceC18235l interfaceC18235l) {
        interfaceC18235l.getClass();
        this.source = interfaceC18235l;
        this.headerLimit = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    public final InterfaceC18235l getSource() {
        return this.source;
    }

    public final Headers readHeaders() throws IOException {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String line = readLine();
            if (line.length() == 0) {
                return builder.build();
            }
            builder.addLenient$okhttp(line);
        }
    }

    public final String readLine() throws IOException {
        String strMo88613H = this.source.mo88613H(this.headerLimit);
        this.headerLimit -= (long) strMo88613H.length();
        return strMo88613H;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
