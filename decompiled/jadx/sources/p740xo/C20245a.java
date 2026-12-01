package p740xo;

import com.qix.library.command.CommandCode;
import java.io.Serializable;
import kotlin.jvm.internal.C15509j;
import p687vo.C19606c0;
import p739xn.C20243y;

/* JADX INFO: renamed from: xo.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C20245a implements Comparable<C20245a>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final a f100047c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C20245a f100048d = new C20245a(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f100049a;

    /* JADX INFO: renamed from: b */
    public final long f100050b;

    public C20245a(long j10, long j11) {
        this.f100049a = j10;
        this.f100050b = j11;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C20245a c20245a) {
        c20245a.getClass();
        long j10 = this.f100049a;
        return j10 != c20245a.f100049a ? Long.compareUnsigned(C20243y.m95676b(j10), C20243y.m95676b(c20245a.f100049a)) : Long.compareUnsigned(C20243y.m95676b(this.f100050b), C20243y.m95676b(c20245a.f100050b));
    }

    /* JADX INFO: renamed from: c */
    public final String m95700c() {
        byte[] bArr = new byte[36];
        C20246b.m95704a(this.f100049a, bArr, 0, 0, 4);
        bArr[8] = CommandCode.COMMAND_REQ_SPORT_DATA;
        C20246b.m95704a(this.f100049a, bArr, 9, 4, 6);
        bArr[13] = CommandCode.COMMAND_REQ_SPORT_DATA;
        C20246b.m95704a(this.f100049a, bArr, 14, 6, 8);
        bArr[18] = CommandCode.COMMAND_REQ_SPORT_DATA;
        C20246b.m95704a(this.f100050b, bArr, 19, 0, 2);
        bArr[23] = CommandCode.COMMAND_REQ_SPORT_DATA;
        C20246b.m95704a(this.f100050b, bArr, 24, 2, 8);
        return C19606c0.m93809B(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20245a)) {
            return false;
        }
        C20245a c20245a = (C20245a) obj;
        return this.f100049a == c20245a.f100049a && this.f100050b == c20245a.f100050b;
    }

    public int hashCode() {
        return Long.hashCode(this.f100049a ^ this.f100050b);
    }

    public String toString() {
        return m95700c();
    }

    /* JADX INFO: renamed from: xo.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C20245a m95701a(long j10, long j11) {
            return (j10 == 0 && j11 == 0) ? m95702b() : new C20245a(j10, j11, null);
        }

        /* JADX INFO: renamed from: b */
        public final C20245a m95702b() {
            return C20245a.f100048d;
        }

        /* JADX INFO: renamed from: c */
        public final C20245a m95703c(String str) {
            str.getClass();
            int length = str.length();
            if (length == 32) {
                return C20246b.m95705b(str);
            }
            if (length == 36) {
                return C20246b.m95706c(str);
            }
            throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + C20247c.m95710g(str, 64) + "\" of length " + str.length());
        }

        public a() {
        }
    }

    public /* synthetic */ C20245a(long j10, long j11, C15509j c15509j) {
        this(j10, j11);
    }
}
