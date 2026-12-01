package p647u2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p631t2.C18598a;
import p631t2.C18613h0;

/* JADX INFO: renamed from: u2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C18950h {

    /* JADX INFO: renamed from: u2.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final boolean f96304a;

        public b(e eVar, d dVar) throws c {
            int i10 = dVar.f96305a;
            C18598a.m90012a(i10 == 6 || i10 == 3);
            byte[] bArr = new byte[Math.min(4, dVar.f96306b.remaining())];
            dVar.f96306b.asReadOnlyBuffer().get(bArr);
            C18613h0 c18613h0 = new C18613h0(bArr);
            C18950h.m92100f(eVar.f96307a);
            if (c18613h0.m90064g()) {
                this.f96304a = false;
                return;
            }
            int iM90065h = c18613h0.m90065h(2);
            boolean zM90064g = c18613h0.m90064g();
            C18950h.m92100f(eVar.f96308b);
            if (!zM90064g) {
                this.f96304a = true;
                return;
            }
            boolean zM90064g2 = (iM90065h == 3 || iM90065h == 0) ? true : c18613h0.m90064g();
            c18613h0.m90074q();
            C18950h.m92100f(!eVar.f96310d);
            if (c18613h0.m90064g()) {
                C18950h.m92100f(!eVar.f96311e);
                c18613h0.m90074q();
            }
            C18950h.m92100f(eVar.f96309c);
            if (iM90065h != 3) {
                c18613h0.m90074q();
            }
            c18613h0.m90075r(eVar.f96312f);
            if (iM90065h != 2 && iM90065h != 0 && !zM90064g2) {
                c18613h0.m90075r(3);
            }
            this.f96304a = ((iM90065h == 3 || iM90065h == 0) ? 255 : c18613h0.m90065h(8)) != 0;
        }

        /* JADX INFO: renamed from: b */
        public static b m92101b(e eVar, d dVar) {
            try {
                return new b(eVar, dVar);
            } catch (c unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m92102a() {
            return this.f96304a;
        }
    }

    /* JADX INFO: renamed from: u2.h$c */
    public static class c extends Exception {
        public c() {
        }
    }

    /* JADX INFO: renamed from: u2.h$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f96305a;

        /* JADX INFO: renamed from: b */
        public final ByteBuffer f96306b;

        public d(int i10, ByteBuffer byteBuffer) {
            this.f96305a = i10;
            this.f96306b = byteBuffer;
        }
    }

    /* JADX INFO: renamed from: u2.h$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final boolean f96307a;

        /* JADX INFO: renamed from: b */
        public final boolean f96308b;

        /* JADX INFO: renamed from: c */
        public final boolean f96309c;

        /* JADX INFO: renamed from: d */
        public final boolean f96310d;

        /* JADX INFO: renamed from: e */
        public final boolean f96311e;

        /* JADX INFO: renamed from: f */
        public final int f96312f;

        /* JADX INFO: renamed from: g */
        public final int f96313g;

        /* JADX INFO: renamed from: h */
        public final int f96314h;

        /* JADX INFO: renamed from: i */
        public final int f96315i;

        /* JADX INFO: renamed from: j */
        public final boolean f96316j;

        /* JADX INFO: renamed from: k */
        public final int f96317k;

        /* JADX INFO: renamed from: l */
        public final boolean f96318l;

        /* JADX INFO: renamed from: m */
        public final boolean f96319m;

        /* JADX INFO: renamed from: n */
        public final boolean f96320n;

        /* JADX INFO: renamed from: o */
        public final boolean f96321o;

        /* JADX INFO: renamed from: p */
        public final boolean f96322p;

        /* JADX INFO: renamed from: q */
        public final int f96323q;

        /* JADX INFO: renamed from: r */
        public final byte f96324r;

        /* JADX INFO: renamed from: s */
        public final byte f96325s;

        /* JADX INFO: renamed from: t */
        public final byte f96326t;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        public e(d dVar) throws c {
            int iM90065h;
            int iM90065h2;
            boolean zM90064g;
            ?? r10;
            C18598a.m90012a(dVar.f96305a == 1);
            byte[] bArr = new byte[dVar.f96306b.remaining()];
            dVar.f96306b.asReadOnlyBuffer().get(bArr);
            C18613h0 c18613h0 = new C18613h0(bArr);
            this.f96313g = c18613h0.m90065h(3);
            c18613h0.m90074q();
            boolean zM90064g2 = c18613h0.m90064g();
            this.f96307a = zM90064g2;
            if (zM90064g2) {
                iM90065h2 = c18613h0.m90065h(5);
                this.f96308b = false;
                this.f96316j = false;
                r10 = 0;
                iM90065h = 0;
            } else {
                if (c18613h0.m90064g()) {
                    m92104b(c18613h0);
                    boolean zM90064g3 = c18613h0.m90064g();
                    this.f96308b = zM90064g3;
                    if (zM90064g3) {
                        c18613h0.m90075r(47);
                    }
                } else {
                    this.f96308b = false;
                }
                this.f96316j = c18613h0.m90064g();
                int iM90065h3 = c18613h0.m90065h(5);
                int iM90065h4 = 0;
                int i10 = 0;
                boolean z10 = false;
                iM90065h = 0;
                while (i10 <= iM90065h3) {
                    c18613h0.m90075r(12);
                    if (i10 == 0) {
                        iM90065h4 = c18613h0.m90065h(5);
                        zM90064g = z10;
                        if (iM90065h4 > 7) {
                            zM90064g = c18613h0.m90064g();
                        }
                    } else {
                        zM90064g = z10;
                        if (c18613h0.m90065h(5) > 7) {
                            c18613h0.m90074q();
                            zM90064g = z10;
                        }
                    }
                    if (this.f96308b) {
                        c18613h0.m90074q();
                    }
                    if (this.f96316j && c18613h0.m90064g()) {
                        if (i10 == 0) {
                            iM90065h = c18613h0.m90065h(4);
                        } else {
                            c18613h0.m90075r(4);
                        }
                    }
                    i10++;
                    z10 = zM90064g;
                }
                iM90065h2 = iM90065h4;
                r10 = z10;
            }
            int iM90065h5 = c18613h0.m90065h(4);
            int iM90065h6 = c18613h0.m90065h(4);
            c18613h0.m90075r(iM90065h5 + 1);
            c18613h0.m90075r(iM90065h6 + 1);
            if (this.f96307a) {
                this.f96309c = false;
            } else {
                this.f96309c = c18613h0.m90064g();
            }
            if (this.f96309c) {
                c18613h0.m90075r(4);
                c18613h0.m90075r(3);
            }
            c18613h0.m90075r(3);
            if (this.f96307a) {
                this.f96311e = true;
                this.f96310d = true;
                this.f96312f = 0;
            } else {
                c18613h0.m90075r(4);
                boolean zM90064g4 = c18613h0.m90064g();
                if (zM90064g4) {
                    c18613h0.m90075r(2);
                }
                if (c18613h0.m90064g()) {
                    this.f96310d = true;
                } else {
                    this.f96310d = c18613h0.m90064g();
                }
                if (!this.f96310d || c18613h0.m90064g()) {
                    this.f96311e = true;
                } else {
                    this.f96311e = c18613h0.m90064g();
                }
                if (zM90064g4) {
                    this.f96312f = c18613h0.m90065h(3) + 1;
                } else {
                    this.f96312f = 0;
                }
            }
            this.f96314h = iM90065h2;
            this.f96315i = r10;
            this.f96317k = iM90065h;
            c18613h0.m90075r(3);
            boolean zM90064g5 = c18613h0.m90064g();
            this.f96318l = zM90064g5;
            if (this.f96313g == 2 && zM90064g5) {
                this.f96319m = c18613h0.m90064g();
            } else {
                this.f96319m = false;
            }
            if (this.f96313g != 1) {
                this.f96320n = c18613h0.m90064g();
            } else {
                this.f96320n = false;
            }
            if (c18613h0.m90064g()) {
                this.f96324r = (byte) c18613h0.m90065h(8);
                this.f96325s = (byte) c18613h0.m90065h(8);
                this.f96326t = (byte) c18613h0.m90065h(8);
            } else {
                this.f96324r = (byte) 0;
                this.f96325s = (byte) 0;
                this.f96326t = (byte) 0;
            }
            if (this.f96320n) {
                c18613h0.m90074q();
                this.f96321o = false;
                this.f96322p = false;
                this.f96323q = 0;
            } else if (this.f96324r == 1 && this.f96325s == 13 && this.f96326t == 0) {
                this.f96321o = false;
                this.f96322p = false;
                this.f96323q = 0;
            } else {
                c18613h0.m90074q();
                int i11 = this.f96313g;
                if (i11 == 0) {
                    this.f96321o = true;
                    this.f96322p = true;
                } else if (i11 == 1) {
                    this.f96321o = false;
                    this.f96322p = false;
                } else if (this.f96319m) {
                    boolean zM90064g6 = c18613h0.m90064g();
                    this.f96321o = zM90064g6;
                    if (zM90064g6) {
                        this.f96322p = c18613h0.m90064g();
                    } else {
                        this.f96322p = false;
                    }
                } else {
                    this.f96321o = true;
                    this.f96322p = false;
                }
                if (this.f96321o && this.f96322p) {
                    this.f96323q = c18613h0.m90065h(2);
                } else {
                    this.f96323q = 0;
                }
            }
            c18613h0.m90074q();
        }

        /* JADX INFO: renamed from: a */
        public static e m92103a(d dVar) {
            try {
                return new e(dVar);
            } catch (c unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m92104b(C18613h0 c18613h0) {
            c18613h0.m90075r(64);
            if (c18613h0.m90064g()) {
                C18950h.m92098d(c18613h0);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m92097c(ByteBuffer byteBuffer) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            byte b10 = byteBuffer.get();
            i10 |= (b10 & 127) << (i11 * 7);
            if ((b10 & 128) == 0) {
                return i10;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static void m92098d(C18613h0 c18613h0) {
        int i10 = 0;
        while (!c18613h0.m90064g()) {
            i10++;
        }
        if (i10 < 32) {
            c18613h0.m90075r(i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<d> m92099e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            byte b10 = byteBufferAsReadOnlyBuffer.get();
            int i10 = (b10 >> 3) & 15;
            if (((b10 >> 2) & 1) != 0) {
                byteBufferAsReadOnlyBuffer.get();
            }
            int iM92097c = ((b10 >> 1) & 1) != 0 ? m92097c(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iM92097c);
            arrayList.add(new d(i10, byteBufferDuplicate));
            byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iM92097c);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static void m92100f(boolean z10) throws c {
        if (z10) {
            throw new c();
        }
    }
}
