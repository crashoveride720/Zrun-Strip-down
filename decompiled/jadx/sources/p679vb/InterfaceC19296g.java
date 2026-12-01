package p679vb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.g */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC19296g {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f97496a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: vb.g$a */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final a f97497e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f97498a;

        /* JADX INFO: renamed from: b */
        public final int f97499b;

        /* JADX INFO: renamed from: c */
        public final int f97500c;

        /* JADX INFO: renamed from: d */
        public final int f97501d;

        public a(int i10, int i11, int i12) {
            this.f97498a = i10;
            this.f97499b = i11;
            this.f97500c = i12;
            this.f97501d = C15703m0.m80645o0(i12) ? C15703m0.m80614Y(i12, i11) : -1;
        }

        public String toString() {
            int i10 = this.f97498a;
            int i11 = this.f97499b;
            int i12 = this.f97500c;
            StringBuilder sb2 = new StringBuilder(83);
            sb2.append("AudioFormat[sampleRate=");
            sb2.append(i10);
            sb2.append(", channelCount=");
            sb2.append(i11);
            sb2.append(", encoding=");
            sb2.append(i12);
            sb2.append(']');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: vb.g$b */
    public static final class b extends Exception {
        public b(a aVar) {
            String strValueOf = String.valueOf(aVar);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
            sb2.append("Unhandled format: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo93236a();

    /* JADX INFO: renamed from: b */
    ByteBuffer mo93237b();

    /* JADX INFO: renamed from: c */
    void mo93181c(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: d */
    void mo93238d();

    /* JADX INFO: renamed from: e */
    a mo93239e(a aVar) throws b;

    void flush();

    boolean isActive();

    void reset();
}
