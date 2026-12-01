package p320f2;

import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p343g2.C13814b;

/* JADX INFO: renamed from: f2.h */
/* JADX INFO: loaded from: classes.dex */
public class C13493h {

    /* JADX INFO: renamed from: f2.h$a */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f75541a;

        public a(ByteBuffer byteBuffer) {
            this.f75541a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // p320f2.C13493h.c
        /* JADX INFO: renamed from: a */
        public void mo72194a(int i10) throws IOException {
            ByteBuffer byteBuffer = this.f75541a;
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // p320f2.C13493h.c
        /* JADX INFO: renamed from: b */
        public int mo72195b() throws IOException {
            return this.f75541a.getInt();
        }

        @Override // p320f2.C13493h.c
        /* JADX INFO: renamed from: c */
        public long mo72196c() throws IOException {
            return C13493h.m72192c(this.f75541a.getInt());
        }

        @Override // p320f2.C13493h.c
        public long getPosition() {
            return this.f75541a.position();
        }

        @Override // p320f2.C13493h.c
        public int readUnsignedShort() throws IOException {
            return C13493h.m72193d(this.f75541a.getShort());
        }
    }

    /* JADX INFO: renamed from: f2.h$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final long f75542a;

        /* JADX INFO: renamed from: b */
        public final long f75543b;

        public b(long j10, long j11) {
            this.f75542a = j10;
            this.f75543b = j11;
        }

        /* JADX INFO: renamed from: a */
        public long m72197a() {
            return this.f75542a;
        }
    }

    /* JADX INFO: renamed from: f2.h$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo72194a(int i10) throws IOException;

        /* JADX INFO: renamed from: b */
        int mo72195b() throws IOException;

        /* JADX INFO: renamed from: c */
        long mo72196c() throws IOException;

        long getPosition();

        int readUnsignedShort() throws IOException;
    }

    /* JADX INFO: renamed from: a */
    public static b m72190a(c cVar) throws IOException {
        long jMo72196c;
        cVar.mo72194a(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            C2923a0.m12816a("Cannot read metadata.");
            return null;
        }
        cVar.mo72194a(6);
        int i10 = 0;
        while (true) {
            if (i10 >= unsignedShort) {
                jMo72196c = -1;
                break;
            }
            int iMo72195b = cVar.mo72195b();
            cVar.mo72194a(4);
            jMo72196c = cVar.mo72196c();
            cVar.mo72194a(4);
            if (1835365473 == iMo72195b) {
                break;
            }
            i10++;
        }
        if (jMo72196c != -1) {
            cVar.mo72194a((int) (jMo72196c - cVar.getPosition()));
            cVar.mo72194a(12);
            long jMo72196c2 = cVar.mo72196c();
            for (int i11 = 0; i11 < jMo72196c2; i11++) {
                int iMo72195b2 = cVar.mo72195b();
                long jMo72196c3 = cVar.mo72196c();
                long jMo72196c4 = cVar.mo72196c();
                if (1164798569 == iMo72195b2 || 1701669481 == iMo72195b2) {
                    return new b(jMo72196c3 + jMo72196c, jMo72196c4);
                }
            }
        }
        C2923a0.m12816a("Cannot read metadata.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C13814b m72191b(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m72190a(new a(byteBufferDuplicate)).m72197a());
        return C13814b.m73301h(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: c */
    public static long m72192c(int i10) {
        return ((long) i10) & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    public static int m72193d(short s10) {
        return s10 & 65535;
    }
}
