package p330fc;

import android.util.Pair;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import md.C15952a;
import md.C15954c;
import md.C15955d;
import md.C15957f;
import p416jg.InterfaceC14884g;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15686e;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;
import p490n6.C16412h0;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19284a;
import p679vb.C19286b;
import p679vb.C19288c;
import p679vb.C19295f0;
import p754yb.C20592k;
import p754yb.C20600s;

/* JADX INFO: renamed from: fc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13639b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f76200a = C15703m0.m80631h0("OpusHead");

    /* JADX INFO: renamed from: fc.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f76201a;

        /* JADX INFO: renamed from: b */
        public int f76202b;

        /* JADX INFO: renamed from: c */
        public int f76203c;

        /* JADX INFO: renamed from: d */
        public long f76204d;

        /* JADX INFO: renamed from: e */
        public final boolean f76205e;

        /* JADX INFO: renamed from: f */
        public final C15681b0 f76206f;

        /* JADX INFO: renamed from: g */
        public final C15681b0 f76207g;

        /* JADX INFO: renamed from: h */
        public int f76208h;

        /* JADX INFO: renamed from: i */
        public int f76209i;

        public a(C15681b0 c15681b0, C15681b0 c15681b1, boolean z10) throws C18798j2 {
            this.f76207g = c15681b0;
            this.f76206f = c15681b1;
            this.f76205e = z10;
            c15681b1.m80434P(12);
            this.f76201a = c15681b1.m80426H();
            c15681b0.m80434P(12);
            this.f76209i = c15681b0.m80426H();
            C20592k.m97108a(c15681b0.m80449n() == 1, "first_chunk must be 1");
            this.f76202b = -1;
        }

        /* JADX INFO: renamed from: a */
        public boolean m72752a() {
            int i10 = this.f76202b + 1;
            this.f76202b = i10;
            if (i10 == this.f76201a) {
                return false;
            }
            boolean z10 = this.f76205e;
            C15681b0 c15681b0 = this.f76206f;
            this.f76204d = z10 ? c15681b0.m80427I() : c15681b0.m80424F();
            if (this.f76202b == this.f76208h) {
                this.f76203c = this.f76207g.m80426H();
                this.f76207g.m80435Q(4);
                int i11 = this.f76209i - 1;
                this.f76209i = i11;
                this.f76208h = i11 > 0 ? this.f76207g.m80426H() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: fc.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        int mo72753a();

        /* JADX INFO: renamed from: b */
        int mo72754b();

        /* JADX INFO: renamed from: c */
        int mo72755c();
    }

    /* JADX INFO: renamed from: fc.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C13653p[] f76210a;

        /* JADX INFO: renamed from: b */
        public C18822o1 f76211b;

        /* JADX INFO: renamed from: c */
        public int f76212c;

        /* JADX INFO: renamed from: d */
        public int f76213d = 0;

        public c(int i10) {
            this.f76210a = new C13653p[i10];
        }
    }

    /* JADX INFO: renamed from: fc.b$d */
    public static final class d implements b {

        /* JADX INFO: renamed from: a */
        public final int f76214a;

        /* JADX INFO: renamed from: b */
        public final int f76215b;

        /* JADX INFO: renamed from: c */
        public final C15681b0 f76216c;

        public d(AbstractC13638a.b bVar, C18822o1 c18822o1) {
            C15681b0 c15681b0 = bVar.f76199b;
            this.f76216c = c15681b0;
            c15681b0.m80434P(12);
            int iM80426H = c15681b0.m80426H();
            if ("audio/raw".equals(c18822o1.f95614l)) {
                int iM80614Y = C15703m0.m80614Y(c18822o1.f95597A, c18822o1.f95627y);
                if (iM80426H == 0 || iM80426H % iM80614Y != 0) {
                    StringBuilder sb2 = new StringBuilder(88);
                    sb2.append("Audio sample size mismatch. stsd sample size: ");
                    sb2.append(iM80614Y);
                    sb2.append(", stsz sample size: ");
                    sb2.append(iM80426H);
                    C15710s.m80717i("AtomParsers", sb2.toString());
                    iM80426H = iM80614Y;
                }
            }
            this.f76214a = iM80426H == 0 ? -1 : iM80426H;
            this.f76215b = c15681b0.m80426H();
        }

        @Override // p330fc.C13639b.b
        /* JADX INFO: renamed from: a */
        public int mo72753a() {
            int i10 = this.f76214a;
            return i10 == -1 ? this.f76216c.m80426H() : i10;
        }

        @Override // p330fc.C13639b.b
        /* JADX INFO: renamed from: b */
        public int mo72754b() {
            return this.f76214a;
        }

        @Override // p330fc.C13639b.b
        /* JADX INFO: renamed from: c */
        public int mo72755c() {
            return this.f76215b;
        }
    }

    /* JADX INFO: renamed from: fc.b$e */
    public static final class e implements b {

        /* JADX INFO: renamed from: a */
        public final C15681b0 f76217a;

        /* JADX INFO: renamed from: b */
        public final int f76218b;

        /* JADX INFO: renamed from: c */
        public final int f76219c;

        /* JADX INFO: renamed from: d */
        public int f76220d;

        /* JADX INFO: renamed from: e */
        public int f76221e;

        public e(AbstractC13638a.b bVar) {
            C15681b0 c15681b0 = bVar.f76199b;
            this.f76217a = c15681b0;
            c15681b0.m80434P(12);
            this.f76219c = c15681b0.m80426H() & 255;
            this.f76218b = c15681b0.m80426H();
        }

        @Override // p330fc.C13639b.b
        /* JADX INFO: renamed from: a */
        public int mo72753a() {
            int i10 = this.f76219c;
            if (i10 == 8) {
                return this.f76217a.m80422D();
            }
            if (i10 == 16) {
                return this.f76217a.m80428J();
            }
            int i11 = this.f76220d;
            this.f76220d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f76221e & 15;
            }
            int iM80422D = this.f76217a.m80422D();
            this.f76221e = iM80422D;
            return (iM80422D & 240) >> 4;
        }

        @Override // p330fc.C13639b.b
        /* JADX INFO: renamed from: b */
        public int mo72754b() {
            return -1;
        }

        @Override // p330fc.C13639b.b
        /* JADX INFO: renamed from: c */
        public int mo72755c() {
            return this.f76218b;
        }
    }

    /* JADX INFO: renamed from: fc.b$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final int f76222a;

        /* JADX INFO: renamed from: b */
        public final long f76223b;

        /* JADX INFO: renamed from: c */
        public final int f76224c;

        public f(int i10, long j10, int i11) {
            this.f76222a = i10;
            this.f76223b = j10;
            this.f76224c = i11;
        }
    }

    /* JADX INFO: renamed from: A */
    public static List<C13655r> m72722A(AbstractC13638a.a aVar, C20600s c20600s, long j10, DrmInitData drmInitData, boolean z10, boolean z11, InterfaceC14884g<C13652o, C13652o> interfaceC14884g) throws C18798j2 {
        C13652o c13652oApply;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < aVar.f76198d.size(); i10++) {
            AbstractC13638a.a aVar2 = aVar.f76198d.get(i10);
            if (aVar2.f76195a == 1953653099 && (c13652oApply = interfaceC14884g.apply(m72751z(aVar2, (AbstractC13638a.b) C15678a.m80393e(aVar.m72721g(1836476516)), j10, drmInitData, z10, z11))) != null) {
                arrayList.add(m72747v(c13652oApply, (AbstractC13638a.a) C15678a.m80393e(((AbstractC13638a.a) C15678a.m80393e(((AbstractC13638a.a) C15678a.m80393e(aVar2.m72720f(1835297121))).m72720f(1835626086))).m72720f(1937007212)), c20600s));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    public static Pair<Metadata, Metadata> m72723B(AbstractC13638a.b bVar) {
        C15681b0 c15681b0 = bVar.f76199b;
        c15681b0.m80434P(8);
        Metadata metadataM72724C = null;
        Metadata metadataM72746u = null;
        while (c15681b0.m80436a() >= 8) {
            int iM80440e = c15681b0.m80440e();
            int iM80449n = c15681b0.m80449n();
            int iM80449n2 = c15681b0.m80449n();
            if (iM80449n2 == 1835365473) {
                c15681b0.m80434P(iM80440e);
                metadataM72724C = m72724C(c15681b0, iM80440e + iM80449n);
            } else if (iM80449n2 == 1936553057) {
                c15681b0.m80434P(iM80440e);
                metadataM72746u = m72746u(c15681b0, iM80440e + iM80449n);
            }
            c15681b0.m80434P(iM80440e + iM80449n);
        }
        return Pair.create(metadataM72724C, metadataM72746u);
    }

    /* JADX INFO: renamed from: C */
    public static Metadata m72724C(C15681b0 c15681b0, int i10) {
        c15681b0.m80435Q(8);
        m72730e(c15681b0);
        while (c15681b0.m80440e() < i10) {
            int iM80440e = c15681b0.m80440e();
            int iM80449n = c15681b0.m80449n();
            if (c15681b0.m80449n() == 1768715124) {
                c15681b0.m80434P(iM80440e);
                return m72737l(c15681b0, iM80440e + iM80449n);
            }
            c15681b0.m80434P(iM80440e + iM80449n);
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public static void m72725D(C15681b0 c15681b0, int i10, int i11, int i12, int i13, int i14, DrmInitData drmInitData, c cVar, int i15) throws C18798j2 {
        String str;
        byte[] bArr;
        float f10;
        List<byte[]> list;
        String str2;
        int i16 = i11;
        int i17 = i12;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        c cVar2 = cVar;
        c15681b0.m80434P(i16 + 16);
        c15681b0.m80435Q(16);
        int iM80428J = c15681b0.m80428J();
        int iM80428J2 = c15681b0.m80428J();
        c15681b0.m80435Q(50);
        int iM80440e = c15681b0.m80440e();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, C13653p> pairM72744s = m72744s(c15681b0, i16, i17);
            if (pairM72744s != null) {
                iIntValue = ((Integer) pairM72744s.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((C13653p) pairM72744s.second).f76343b);
                cVar2.f76210a[i15] = (C13653p) pairM72744s.second;
            }
            c15681b0.m80434P(iM80440e);
        }
        String str3 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fM72742q = 1.0f;
        byte[] bArrM72743r = null;
        String str4 = null;
        List<byte[]> listM79720D = null;
        int i18 = -1;
        int iM81466b = -1;
        int i19 = -1;
        int iM81467c = -1;
        ByteBuffer byteBufferM72726a = null;
        boolean z10 = false;
        while (iM80440e - i16 < i17) {
            c15681b0.m80434P(iM80440e);
            int iM80440e2 = c15681b0.m80440e();
            int iM80449n = c15681b0.m80449n();
            if (iM80449n == 0 && c15681b0.m80440e() - i11 == i17) {
                break;
            }
            C20592k.m97108a(iM80449n > 0, "childAtomSize must be positive");
            int iM80449n2 = c15681b0.m80449n();
            if (iM80449n2 == 1635148611) {
                C20592k.m97108a(str == null, null);
                c15681b0.m80434P(iM80440e2 + 8);
                C15952a c15952aM81464b = C15952a.m81464b(c15681b0);
                listM79720D = c15952aM81464b.f84487a;
                cVar2.f76212c = c15952aM81464b.f84488b;
                if (!z10) {
                    fM72742q = c15952aM81464b.f84491e;
                }
                str4 = c15952aM81464b.f84492f;
                str2 = "video/avc";
            } else if (iM80449n2 == 1752589123) {
                C20592k.m97108a(str == null, null);
                c15681b0.m80434P(iM80440e2 + 8);
                C15957f c15957fM81484a = C15957f.m81484a(c15681b0);
                listM79720D = c15957fM81484a.f84516a;
                cVar2.f76212c = c15957fM81484a.f84517b;
                if (!z10) {
                    fM72742q = c15957fM81484a.f84520e;
                }
                str4 = c15957fM81484a.f84521f;
                str2 = "video/hevc";
            } else {
                if (iM80449n2 == 1685480259 || iM80449n2 == 1685485123) {
                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                    iIntValue = iIntValue;
                    str3 = str3;
                    bArr = bArrM72743r;
                    f10 = fM72742q;
                    list = listM79720D;
                    C15955d c15955dM81469a = C15955d.m81469a(c15681b0);
                    if (c15955dM81469a != null) {
                        str4 = c15955dM81469a.f84501c;
                        str = "video/dolby-vision";
                    }
                } else if (iM80449n2 == 1987076931) {
                    C20592k.m97108a(str == null, null);
                    str2 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                } else {
                    if (iM80449n2 == 1635135811) {
                        C20592k.m97108a(str == null, null);
                        str2 = "video/av01";
                    } else if (iM80449n2 == 1668050025) {
                        if (byteBufferM72726a == null) {
                            byteBufferM72726a = m72726a();
                        }
                        ByteBuffer byteBuffer = byteBufferM72726a;
                        byteBuffer.position(21);
                        byteBuffer.putShort(c15681b0.m80461z());
                        byteBuffer.putShort(c15681b0.m80461z());
                        byteBufferM72726a = byteBuffer;
                    } else if (iM80449n2 == 1835295606) {
                        if (byteBufferM72726a == null) {
                            byteBufferM72726a = m72726a();
                        }
                        ByteBuffer byteBuffer2 = byteBufferM72726a;
                        short sM80461z = c15681b0.m80461z();
                        short sM80461z2 = c15681b0.m80461z();
                        short sM80461z3 = c15681b0.m80461z();
                        short sM80461z4 = c15681b0.m80461z();
                        short sM80461z5 = c15681b0.m80461z();
                        short sM80461z6 = c15681b0.m80461z();
                        List<byte[]> list2 = listM79720D;
                        short sM80461z7 = c15681b0.m80461z();
                        byte[] bArr2 = bArrM72743r;
                        short sM80461z8 = c15681b0.m80461z();
                        long jM80424F = c15681b0.m80424F();
                        long jM80424F2 = c15681b0.m80424F();
                        byteBuffer2.position(1);
                        byteBuffer2.putShort(sM80461z5);
                        byteBuffer2.putShort(sM80461z6);
                        byteBuffer2.putShort(sM80461z);
                        byteBuffer2.putShort(sM80461z2);
                        byteBuffer2.putShort(sM80461z3);
                        byteBuffer2.putShort(sM80461z4);
                        byteBuffer2.putShort(sM80461z7);
                        byteBuffer2.putShort(sM80461z8);
                        byteBuffer2.putShort((short) (jM80424F / 10000));
                        byteBuffer2.putShort((short) (jM80424F2 / 10000));
                        byteBufferM72726a = byteBuffer2;
                        listM79720D = list2;
                        bArrM72743r = bArr2;
                        fM72742q = fM72742q;
                    } else {
                        drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                        iIntValue = iIntValue;
                        str3 = str3;
                        bArr = bArrM72743r;
                        f10 = fM72742q;
                        list = listM79720D;
                        if (iM80449n2 == 1681012275) {
                            C20592k.m97108a(str == null, null);
                            str = str3;
                        } else if (iM80449n2 == 1702061171) {
                            C20592k.m97108a(str == null, null);
                            Pair<String, byte[]> pairM72734i = m72734i(c15681b0, iM80440e2);
                            String str5 = (String) pairM72734i.first;
                            byte[] bArr3 = (byte[]) pairM72734i.second;
                            listM79720D = bArr3 != null ? AbstractC15407z.m79720D(bArr3) : list;
                            str = str5;
                            bArrM72743r = bArr;
                            fM72742q = f10;
                        } else if (iM80449n2 == 1885434736) {
                            fM72742q = m72742q(c15681b0, iM80440e2);
                            listM79720D = list;
                            bArrM72743r = bArr;
                            z10 = true;
                        } else {
                            if (iM80449n2 == 1937126244) {
                                bArrM72743r = m72743r(c15681b0, iM80440e2, iM80449n);
                                listM79720D = list;
                            } else if (iM80449n2 == 1936995172) {
                                int iM80422D = c15681b0.m80422D();
                                c15681b0.m80435Q(3);
                                if (iM80422D == 0) {
                                    int iM80422D2 = c15681b0.m80422D();
                                    if (iM80422D2 == 0) {
                                        i18 = 0;
                                    } else if (iM80422D2 == 1) {
                                        i18 = 1;
                                    } else if (iM80422D2 == 2) {
                                        i18 = 2;
                                    } else if (iM80422D2 == 3) {
                                        i18 = 3;
                                    }
                                }
                            } else if (iM80449n2 == 1668246642) {
                                int iM80449n3 = c15681b0.m80449n();
                                if (iM80449n3 == 1852009592 || iM80449n3 == 1852009571) {
                                    int iM80428J3 = c15681b0.m80428J();
                                    int iM80428J4 = c15681b0.m80428J();
                                    c15681b0.m80435Q(2);
                                    boolean z11 = iM80449n == 19 && (c15681b0.m80422D() & 128) != 0;
                                    iM81466b = C15954c.m81466b(iM80428J3);
                                    i19 = z11 ? 1 : 2;
                                    iM81467c = C15954c.m81467c(iM80428J4);
                                } else {
                                    String strValueOf = String.valueOf(AbstractC13638a.m72715a(iM80449n3));
                                    C15710s.m80717i("AtomParsers", strValueOf.length() != 0 ? "Unsupported color type: ".concat(strValueOf) : new String("Unsupported color type: "));
                                }
                            }
                            fM72742q = f10;
                        }
                    }
                    iM80440e += iM80449n;
                    i16 = i11;
                    i17 = i12;
                    cVar2 = cVar;
                    iIntValue = iIntValue;
                    str3 = str3;
                    drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
                }
                listM79720D = list;
                bArrM72743r = bArr;
                fM72742q = f10;
                iM80440e += iM80449n;
                i16 = i11;
                i17 = i12;
                cVar2 = cVar;
                iIntValue = iIntValue;
                str3 = str3;
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
            }
            str = str2;
            iM80440e += iM80449n;
            i16 = i11;
            i17 = i12;
            cVar2 = cVar;
            iIntValue = iIntValue;
            str3 = str3;
            drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType;
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        byte[] bArr4 = bArrM72743r;
        float f11 = fM72742q;
        List<byte[]> list3 = listM79720D;
        if (str == null) {
            return;
        }
        C18822o1.b bVarM91456M = new C18822o1.b().m91461R(i13).m91474e0(str).m91452I(str4).m91479j0(iM80428J).m91460Q(iM80428J2).m91470a0(f11).m91473d0(i14).m91471b0(bArr4).m91477h0(i18).m91463T(list3).m91456M(drmInitData2);
        int i20 = iM81466b;
        int i21 = i19;
        int i22 = iM81467c;
        if (i20 != -1 || i21 != -1 || i22 != -1 || byteBufferM72726a != null) {
            bVarM91456M.m91453J(new C15954c(i20, i21, i22, byteBufferM72726a != null ? byteBufferM72726a.array() : null));
        }
        cVar.f76211b = bVarM91456M.m91448E();
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m72726a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m72727b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[C15703m0.m80646p(4, 0, length)] && jArr[C15703m0.m80646p(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    /* JADX INFO: renamed from: c */
    public static int m72728c(C15681b0 c15681b0, int i10, int i11, int i12) throws C18798j2 {
        int iM80440e = c15681b0.m80440e();
        C20592k.m97108a(iM80440e >= i11, null);
        while (iM80440e - i11 < i12) {
            c15681b0.m80434P(iM80440e);
            int iM80449n = c15681b0.m80449n();
            C20592k.m97108a(iM80449n > 0, "childAtomSize must be positive");
            if (c15681b0.m80449n() == i10) {
                return iM80440e;
            }
            iM80440e += iM80449n;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m72729d(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    /* JADX INFO: renamed from: e */
    public static void m72730e(C15681b0 c15681b0) {
        int iM80440e = c15681b0.m80440e();
        c15681b0.m80435Q(4);
        if (c15681b0.m80449n() != 1751411826) {
            iM80440e += 4;
        }
        c15681b0.m80434P(iM80440e);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0171  */
    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:105:0x0183  */
    /* JADX WARN: Code duplicated, block: B:108:0x019a  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:149:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0168  */
    /* JADX INFO: renamed from: f */
    public static void m72731f(C15681b0 c15681b0, int i10, int i11, int i12, int i13, String str, boolean z10, DrmInitData drmInitData, c cVar, int i14) throws C18798j2 {
        int iM80428J;
        int iM80423E;
        int iM80449n;
        int iM80426H;
        String str2;
        String str3;
        int i15;
        String str4;
        String str5;
        List<byte[]> listM79720D;
        int iM80449n2;
        boolean z11;
        int iM80449n3;
        int iM72728c;
        byte[] bArr;
        boolean z12;
        int i16 = i11;
        int i17 = i12;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        c15681b0.m80434P(i16 + 16);
        if (z10) {
            iM80428J = c15681b0.m80428J();
            c15681b0.m80435Q(6);
        } else {
            c15681b0.m80435Q(8);
            iM80428J = 0;
        }
        if (iM80428J == 0 || iM80428J == 1) {
            int iM80428J2 = c15681b0.m80428J();
            c15681b0.m80435Q(6);
            iM80423E = c15681b0.m80423E();
            c15681b0.m80434P(c15681b0.m80440e() - 4);
            iM80449n = c15681b0.m80449n();
            if (iM80428J == 1) {
                c15681b0.m80435Q(16);
            }
            iM80426H = iM80428J2;
        } else {
            if (iM80428J != 2) {
                return;
            }
            c15681b0.m80435Q(16);
            iM80423E = (int) Math.round(c15681b0.m80447l());
            iM80426H = c15681b0.m80426H();
            c15681b0.m80435Q(20);
            iM80449n = 0;
        }
        int iM80440e = c15681b0.m80440e();
        int iIntValue = i10;
        if (iIntValue == 1701733217) {
            Pair<Integer, C13653p> pairM72744s = m72744s(c15681b0, i16, i17);
            if (pairM72744s != null) {
                iIntValue = ((Integer) pairM72744s.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((C13653p) pairM72744s.second).f76343b);
                cVar.f76210a[i14] = (C13653p) pairM72744s.second;
            }
            c15681b0.m80434P(iM80440e);
        }
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue == 1819304813 || iIntValue == 1936684916) {
                    i15 = 2;
                } else if (iIntValue == 1953984371) {
                    i15 = 268435456;
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    str2 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = "audio/alac";
                } else if (iIntValue == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (iIntValue == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (iIntValue == 1332770163) {
                    str2 = "audio/opus";
                } else if (iIntValue == 1716281667) {
                    str2 = "audio/flac";
                } else if (iIntValue == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i15 = -1;
                    str3 = null;
                }
                str4 = str3;
                str5 = null;
                listM79720D = null;
                while (iM80440e - i16 < i17) {
                    c15681b0.m80434P(iM80440e);
                    iM80449n2 = c15681b0.m80449n();
                    if (iM80449n2 > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    C20592k.m97108a(z11, "childAtomSize must be positive");
                    iM80449n3 = c15681b0.m80449n();
                    if (iM80449n3 == 1835557187) {
                        int i18 = iM80449n2 - 13;
                        byte[] bArr2 = new byte[i18];
                        c15681b0.m80434P(iM80440e + 13);
                        c15681b0.m80445j(bArr2, 0, i18);
                        listM79720D = AbstractC15407z.m79720D(bArr2);
                    } else {
                        if (iM80449n3 != 1702061171 || (z10 && iM80449n3 == 2002876005)) {
                            if (iM80449n3 == 1702061171) {
                                iM72728c = iM80440e;
                            } else {
                                iM72728c = m72728c(c15681b0, 1702061171, iM80440e, iM80449n2);
                            }
                            if (iM72728c != -1) {
                                Pair<String, byte[]> pairM72734i = m72734i(c15681b0, iM72728c);
                                str4 = (String) pairM72734i.first;
                                bArr = (byte[]) pairM72734i.second;
                                if (bArr != null) {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C19284a.b bVarM93142e = C19284a.m93142e(bArr);
                                        iM80423E = bVarM93142e.f97414a;
                                        iM80426H = bVarM93142e.f97415b;
                                        str5 = bVarM93142e.f97416c;
                                    }
                                    listM79720D = AbstractC15407z.m79720D(bArr);
                                }
                            }
                        } else {
                            if (iM80449n3 == 1684103987) {
                                c15681b0.m80434P(iM80440e + 8);
                                cVar.f76211b = C19286b.m93160c(c15681b0, Integer.toString(i13), str, drmInitDataCopyWithSchemeType);
                            } else if (iM80449n3 == 1684366131) {
                                c15681b0.m80434P(iM80440e + 8);
                                cVar.f76211b = C19286b.m93164g(c15681b0, Integer.toString(i13), str, drmInitDataCopyWithSchemeType);
                            } else if (iM80449n3 == 1684103988) {
                                c15681b0.m80434P(iM80440e + 8);
                                cVar.f76211b = C19288c.m93175b(c15681b0, Integer.toString(i13), str, drmInitDataCopyWithSchemeType);
                            } else if (iM80449n3 == 1684892784) {
                                if (iM80449n <= 0) {
                                    StringBuilder sb2 = new StringBuilder(60);
                                    sb2.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                    sb2.append(iM80449n);
                                    throw C18798j2.m91184a(sb2.toString(), null);
                                }
                                iM80423E = iM80449n;
                                iM80426H = 2;
                            } else if (iM80449n3 == 1684305011) {
                                cVar.f76211b = new C18822o1.b().m91461R(i13).m91474e0(str4).m91451H(iM80426H).m91475f0(iM80423E).m91456M(drmInitDataCopyWithSchemeType).m91465V(str).m91448E();
                            } else if (iM80449n3 == 1682927731) {
                                int i19 = iM80449n2 - 8;
                                byte[] bArr3 = f76200a;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i19);
                                c15681b0.m80434P(iM80440e + 8);
                                c15681b0.m80445j(bArrCopyOf, bArr3.length, i19);
                                listM79720D = C19295f0.m93231a(bArrCopyOf);
                            } else if (iM80449n3 == 1684425825) {
                                byte[] bArr4 = new byte[iM80449n2 - 8];
                                bArr4[0] = 102;
                                bArr4[1] = CommandCode.COMMAND_OPERATE_MASSIVE_DIAL;
                                bArr4[2] = CommandCode.COMMAND_RET_BIND;
                                bArr4[3] = CommandCode.COMMAND_GET_NOTIFY_STATE;
                                c15681b0.m80434P(iM80440e + 12);
                                c15681b0.m80445j(bArr4, 4, iM80449n2 - 12);
                                listM79720D = AbstractC15407z.m79720D(bArr4);
                            } else if (iM80449n3 == 1634492771) {
                                int i20 = iM80449n2 - 12;
                                byte[] bArr5 = new byte[i20];
                                c15681b0.m80434P(iM80440e + 12);
                                c15681b0.m80445j(bArr5, 0, i20);
                                Pair<Integer, Integer> pairM80490e = C15686e.m80490e(bArr5);
                                int iIntValue2 = ((Integer) pairM80490e.first).intValue();
                                int iIntValue3 = ((Integer) pairM80490e.second).intValue();
                                listM79720D = AbstractC15407z.m79720D(bArr5);
                                iM80423E = iIntValue2;
                                iM80426H = iIntValue3;
                            } else {
                                z12 = false;
                            }
                            z12 = false;
                        }
                        iM80440e += iM80449n2;
                        i16 = i11;
                        i17 = i12;
                    }
                    iM80440e += iM80449n2;
                    i16 = i11;
                    i17 = i12;
                }
                if (cVar.f76211b == null || str4 == null) {
                }
                cVar.f76211b = new C18822o1.b().m91461R(i13).m91474e0(str4).m91452I(str5).m91451H(iM80426H).m91475f0(iM80423E).m91468Y(i15).m91463T(listM79720D).m91456M(drmInitDataCopyWithSchemeType).m91465V(str).m91448E();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i15 = -1;
        str4 = str3;
        str5 = null;
        listM79720D = null;
        while (iM80440e - i16 < i17) {
            c15681b0.m80434P(iM80440e);
            iM80449n2 = c15681b0.m80449n();
            if (iM80449n2 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            C20592k.m97108a(z11, "childAtomSize must be positive");
            iM80449n3 = c15681b0.m80449n();
            if (iM80449n3 == 1835557187) {
                int i110 = iM80449n2 - 13;
                byte[] bArr6 = new byte[i110];
                c15681b0.m80434P(iM80440e + 13);
                c15681b0.m80445j(bArr6, 0, i110);
                listM79720D = AbstractC15407z.m79720D(bArr6);
            } else {
                if (iM80449n3 != 1702061171) {
                    if (iM80449n3 == 1702061171) {
                        iM72728c = iM80440e;
                    } else {
                        iM72728c = m72728c(c15681b0, 1702061171, iM80440e, iM80449n2);
                    }
                    if (iM72728c != -1) {
                        Pair<String, byte[]> pairM72734i2 = m72734i(c15681b0, iM72728c);
                        str4 = (String) pairM72734i2.first;
                        bArr = (byte[]) pairM72734i2.second;
                        if (bArr != null) {
                            if ("audio/mp4a-latm".equals(str4)) {
                                C19284a.b bVarM93142e2 = C19284a.m93142e(bArr);
                                iM80423E = bVarM93142e2.f97414a;
                                iM80426H = bVarM93142e2.f97415b;
                                str5 = bVarM93142e2.f97416c;
                            }
                            listM79720D = AbstractC15407z.m79720D(bArr);
                        }
                    }
                } else {
                    if (iM80449n3 == 1702061171) {
                        iM72728c = iM80440e;
                    } else {
                        iM72728c = m72728c(c15681b0, 1702061171, iM80440e, iM80449n2);
                    }
                    if (iM72728c != -1) {
                        Pair<String, byte[]> pairM72734i3 = m72734i(c15681b0, iM72728c);
                        str4 = (String) pairM72734i3.first;
                        bArr = (byte[]) pairM72734i3.second;
                        if (bArr != null) {
                            if ("audio/mp4a-latm".equals(str4)) {
                                C19284a.b bVarM93142e3 = C19284a.m93142e(bArr);
                                iM80423E = bVarM93142e3.f97414a;
                                iM80426H = bVarM93142e3.f97415b;
                                str5 = bVarM93142e3.f97416c;
                            }
                            listM79720D = AbstractC15407z.m79720D(bArr);
                        }
                    }
                }
                iM80440e += iM80449n2;
                i16 = i11;
                i17 = i12;
            }
            iM80440e += iM80449n2;
            i16 = i11;
            i17 = i12;
        }
        if (cVar.f76211b == null) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static Pair<Integer, C13653p> m72732g(C15681b0 c15681b0, int i10, int i11) throws C18798j2 {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strM80419A = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            c15681b0.m80434P(i12);
            int iM80449n = c15681b0.m80449n();
            int iM80449n2 = c15681b0.m80449n();
            if (iM80449n2 == 1718775137) {
                numValueOf = Integer.valueOf(c15681b0.m80449n());
            } else if (iM80449n2 == 1935894637) {
                c15681b0.m80435Q(4);
                strM80419A = c15681b0.m80419A(4);
            } else if (iM80449n2 == 1935894633) {
                i13 = i12;
                i14 = iM80449n;
            }
            i12 += iM80449n;
        }
        if (!"cenc".equals(strM80419A) && !"cbc1".equals(strM80419A) && !"cens".equals(strM80419A) && !"cbcs".equals(strM80419A)) {
            return null;
        }
        C20592k.m97108a(numValueOf != null, "frma atom is mandatory");
        C20592k.m97108a(i13 != -1, "schi atom is mandatory");
        C13653p c13653pM72745t = m72745t(c15681b0, i13, i14, strM80419A);
        C20592k.m97108a(c13653pM72745t != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (C13653p) C15703m0.m80634j(c13653pM72745t));
    }

    /* JADX INFO: renamed from: h */
    public static Pair<long[], long[]> m72733h(AbstractC13638a.a aVar) {
        AbstractC13638a.b bVarM72721g = aVar.m72721g(1701606260);
        if (bVarM72721g == null) {
            return null;
        }
        C15681b0 c15681b0 = bVarM72721g.f76199b;
        c15681b0.m80434P(8);
        int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
        int iM80426H = c15681b0.m80426H();
        long[] jArr = new long[iM80426H];
        long[] jArr2 = new long[iM80426H];
        for (int i10 = 0; i10 < iM80426H; i10++) {
            jArr[i10] = iM72717c == 1 ? c15681b0.m80427I() : c15681b0.m80424F();
            jArr2[i10] = iM72717c == 1 ? c15681b0.m80458w() : c15681b0.m80449n();
            if (c15681b0.m80461z() != 1) {
                C16412h0.m82600a("Unsupported media rate.");
                return null;
            }
            c15681b0.m80435Q(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX INFO: renamed from: i */
    public static Pair<String, byte[]> m72734i(C15681b0 c15681b0, int i10) {
        c15681b0.m80434P(i10 + 12);
        c15681b0.m80435Q(1);
        m72735j(c15681b0);
        c15681b0.m80435Q(2);
        int iM80422D = c15681b0.m80422D();
        if ((iM80422D & 128) != 0) {
            c15681b0.m80435Q(2);
        }
        if ((iM80422D & 64) != 0) {
            c15681b0.m80435Q(c15681b0.m80428J());
        }
        if ((iM80422D & 32) != 0) {
            c15681b0.m80435Q(2);
        }
        c15681b0.m80435Q(1);
        m72735j(c15681b0);
        String strM80733f = C15714w.m80733f(c15681b0.m80422D());
        if ("audio/mpeg".equals(strM80733f) || "audio/vnd.dts".equals(strM80733f) || "audio/vnd.dts.hd".equals(strM80733f)) {
            return Pair.create(strM80733f, null);
        }
        c15681b0.m80435Q(12);
        c15681b0.m80435Q(1);
        int iM72735j = m72735j(c15681b0);
        byte[] bArr = new byte[iM72735j];
        c15681b0.m80445j(bArr, 0, iM72735j);
        return Pair.create(strM80733f, bArr);
    }

    /* JADX INFO: renamed from: j */
    public static int m72735j(C15681b0 c15681b0) {
        int iM80422D = c15681b0.m80422D();
        int i10 = iM80422D & 127;
        while ((iM80422D & 128) == 128) {
            iM80422D = c15681b0.m80422D();
            i10 = (i10 << 7) | (iM80422D & 127);
        }
        return i10;
    }

    /* JADX INFO: renamed from: k */
    public static int m72736k(C15681b0 c15681b0) {
        c15681b0.m80434P(16);
        return c15681b0.m80449n();
    }

    /* JADX INFO: renamed from: l */
    public static Metadata m72737l(C15681b0 c15681b0, int i10) {
        c15681b0.m80435Q(8);
        ArrayList arrayList = new ArrayList();
        while (c15681b0.m80440e() < i10) {
            Metadata.Entry entryM72812c = C13645h.m72812c(c15681b0);
            if (entryM72812c != null) {
                arrayList.add(entryM72812c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: m */
    public static Pair<Long, String> m72738m(C15681b0 c15681b0) {
        c15681b0.m80434P(8);
        int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
        c15681b0.m80435Q(iM72717c == 0 ? 8 : 16);
        long jM80424F = c15681b0.m80424F();
        c15681b0.m80435Q(iM72717c == 0 ? 4 : 8);
        int iM80428J = c15681b0.m80428J();
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append((char) (((iM80428J >> 10) & 31) + 96));
        sb2.append((char) (((iM80428J >> 5) & 31) + 96));
        sb2.append((char) ((iM80428J & 31) + 96));
        return Pair.create(Long.valueOf(jM80424F), sb2.toString());
    }

    /* JADX INFO: renamed from: n */
    public static Metadata m72739n(AbstractC13638a.a aVar) {
        AbstractC13638a.b bVarM72721g = aVar.m72721g(1751411826);
        AbstractC13638a.b bVarM72721g2 = aVar.m72721g(1801812339);
        AbstractC13638a.b bVarM72721g3 = aVar.m72721g(1768715124);
        if (bVarM72721g == null || bVarM72721g2 == null || bVarM72721g3 == null || m72736k(bVarM72721g.f76199b) != 1835299937) {
            return null;
        }
        C15681b0 c15681b0 = bVarM72721g2.f76199b;
        c15681b0.m80434P(12);
        int iM80449n = c15681b0.m80449n();
        String[] strArr = new String[iM80449n];
        for (int i10 = 0; i10 < iM80449n; i10++) {
            int iM80449n2 = c15681b0.m80449n();
            c15681b0.m80435Q(4);
            strArr[i10] = c15681b0.m80419A(iM80449n2 - 8);
        }
        C15681b0 c15681b1 = bVarM72721g3.f76199b;
        c15681b1.m80434P(8);
        ArrayList arrayList = new ArrayList();
        while (c15681b1.m80436a() > 8) {
            int iM80440e = c15681b1.m80440e();
            int iM80449n3 = c15681b1.m80449n();
            int iM80449n4 = c15681b1.m80449n() - 1;
            if (iM80449n4 < 0 || iM80449n4 >= iM80449n) {
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Skipped metadata with unknown key index: ");
                sb2.append(iM80449n4);
                C15710s.m80717i("AtomParsers", sb2.toString());
            } else {
                MdtaMetadataEntry mdtaMetadataEntryM72815f = C13645h.m72815f(c15681b1, iM80440e + iM80449n3, strArr[iM80449n4]);
                if (mdtaMetadataEntryM72815f != null) {
                    arrayList.add(mdtaMetadataEntryM72815f);
                }
            }
            c15681b1.m80434P(iM80440e + iM80449n3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: o */
    public static void m72740o(C15681b0 c15681b0, int i10, int i11, int i12, c cVar) {
        c15681b0.m80434P(i11 + 16);
        if (i10 == 1835365492) {
            c15681b0.m80459x();
            String strM80459x = c15681b0.m80459x();
            if (strM80459x != null) {
                cVar.f76211b = new C18822o1.b().m91461R(i12).m91474e0(strM80459x).m91448E();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static long m72741p(C15681b0 c15681b0) {
        c15681b0.m80434P(8);
        c15681b0.m80435Q(AbstractC13638a.m72717c(c15681b0.m80449n()) != 0 ? 16 : 8);
        return c15681b0.m80424F();
    }

    /* JADX INFO: renamed from: q */
    public static float m72742q(C15681b0 c15681b0, int i10) {
        c15681b0.m80434P(i10 + 8);
        return c15681b0.m80426H() / c15681b0.m80426H();
    }

    /* JADX INFO: renamed from: r */
    public static byte[] m72743r(C15681b0 c15681b0, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            c15681b0.m80434P(i12);
            int iM80449n = c15681b0.m80449n();
            if (c15681b0.m80449n() == 1886547818) {
                return Arrays.copyOfRange(c15681b0.m80439d(), i12, iM80449n + i12);
            }
            i12 += iM80449n;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static Pair<Integer, C13653p> m72744s(C15681b0 c15681b0, int i10, int i11) throws C18798j2 {
        Pair<Integer, C13653p> pairM72732g;
        int iM80440e = c15681b0.m80440e();
        while (iM80440e - i10 < i11) {
            c15681b0.m80434P(iM80440e);
            int iM80449n = c15681b0.m80449n();
            C20592k.m97108a(iM80449n > 0, "childAtomSize must be positive");
            if (c15681b0.m80449n() == 1936289382 && (pairM72732g = m72732g(c15681b0, iM80440e, iM80449n)) != null) {
                return pairM72732g;
            }
            iM80440e += iM80449n;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static C13653p m72745t(C15681b0 c15681b0, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            c15681b0.m80434P(i14);
            int iM80449n = c15681b0.m80449n();
            if (c15681b0.m80449n() == 1952804451) {
                int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
                c15681b0.m80435Q(1);
                if (iM72717c == 0) {
                    c15681b0.m80435Q(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iM80422D = c15681b0.m80422D();
                    i12 = iM80422D & 15;
                    i13 = (iM80422D & 240) >> 4;
                }
                boolean z10 = c15681b0.m80422D() == 1;
                int iM80422D2 = c15681b0.m80422D();
                byte[] bArr2 = new byte[16];
                c15681b0.m80445j(bArr2, 0, 16);
                if (z10 && iM80422D2 == 0) {
                    int iM80422D3 = c15681b0.m80422D();
                    bArr = new byte[iM80422D3];
                    c15681b0.m80445j(bArr, 0, iM80422D3);
                }
                return new C13653p(z10, str, iM80422D2, bArr2, i13, i12, bArr);
            }
            i14 += iM80449n;
        }
    }

    /* JADX INFO: renamed from: u */
    public static Metadata m72746u(C15681b0 c15681b0, int i10) {
        c15681b0.m80435Q(12);
        while (c15681b0.m80440e() < i10) {
            int iM80440e = c15681b0.m80440e();
            int iM80449n = c15681b0.m80449n();
            if (c15681b0.m80449n() == 1935766900) {
                if (iM80449n < 14) {
                    return null;
                }
                c15681b0.m80435Q(5);
                int iM80422D = c15681b0.m80422D();
                if (iM80422D != 12 && iM80422D != 13) {
                    return null;
                }
                float f10 = iM80422D == 12 ? 240.0f : 120.0f;
                c15681b0.m80435Q(1);
                return new Metadata(new SmtaMetadataEntry(f10, c15681b0.m80422D()));
            }
            c15681b0.m80434P(iM80440e + iM80449n);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [int] */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX INFO: renamed from: v */
    public static C13655r m72747v(C13652o c13652o, AbstractC13638a.a aVar, C20600s c20600s) throws C18798j2 {
        b eVar;
        boolean z10;
        int iM80426H;
        int iM80426H2;
        int iM80426H3;
        boolean z11;
        long j10;
        long[] jArrCopyOf;
        int i10;
        int i11;
        long j11;
        boolean z12;
        int[] iArr;
        long[] jArr;
        ?? r10;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i12;
        boolean z13;
        int i13;
        int i14;
        AbstractC13638a.b bVarM72721g = aVar.m72721g(1937011578);
        if (bVarM72721g != null) {
            eVar = new d(bVarM72721g, c13652o.f76336f);
        } else {
            AbstractC13638a.b bVarM72721g2 = aVar.m72721g(1937013298);
            if (bVarM72721g2 == null) {
                throw C18798j2.m91184a("Track has no sample table size information", null);
            }
            eVar = new e(bVarM72721g2);
        }
        int iMo72755c = eVar.mo72755c();
        if (iMo72755c == 0) {
            return new C13655r(c13652o, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        AbstractC13638a.b bVarM72721g3 = aVar.m72721g(1937007471);
        if (bVarM72721g3 == null) {
            bVarM72721g3 = (AbstractC13638a.b) C15678a.m80393e(aVar.m72721g(1668232756));
            z10 = true;
        } else {
            z10 = false;
        }
        C15681b0 c15681b0 = bVarM72721g3.f76199b;
        C15681b0 c15681b1 = ((AbstractC13638a.b) C15678a.m80393e(aVar.m72721g(1937011555))).f76199b;
        C15681b0 c15681b2 = ((AbstractC13638a.b) C15678a.m80393e(aVar.m72721g(1937011827))).f76199b;
        AbstractC13638a.b bVarM72721g4 = aVar.m72721g(1937011571);
        C15681b0 c15681b3 = bVarM72721g4 != null ? bVarM72721g4.f76199b : null;
        AbstractC13638a.b bVarM72721g5 = aVar.m72721g(1668576371);
        C15681b0 c15681b4 = bVarM72721g5 != null ? bVarM72721g5.f76199b : null;
        a aVar2 = new a(c15681b1, c15681b0, z10);
        c15681b2.m80434P(12);
        int iM80426H4 = c15681b2.m80426H() - 1;
        int iM80426H5 = c15681b2.m80426H();
        int iM80426H6 = c15681b2.m80426H();
        if (c15681b4 != null) {
            c15681b4.m80434P(12);
            iM80426H = c15681b4.m80426H();
        } else {
            iM80426H = 0;
        }
        if (c15681b3 != null) {
            c15681b3.m80434P(12);
            iM80426H3 = c15681b3.m80426H();
            if (iM80426H3 > 0) {
                iM80426H2 = c15681b3.m80426H() - 1;
                z11 = false;
            } else {
                iM80426H2 = -1;
                z11 = false;
                c15681b3 = null;
            }
        } else {
            iM80426H2 = -1;
            iM80426H3 = 0;
            z11 = false;
        }
        int iMo72754b = eVar.mo72754b();
        String str = c13652o.f76336f.f95614l;
        boolean z14 = (iMo72754b == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iM80426H4 == 0 && iM80426H == 0 && iM80426H3 == 0)) ? z11 ? 1 : 0 : true;
        b bVar = eVar;
        if (z14) {
            int i15 = aVar2.f76201a;
            long[] jArr2 = new long[i15];
            int[] iArr5 = new int[i15];
            while (aVar2.m72752a()) {
                int i16 = aVar2.f76202b;
                jArr2[i16] = aVar2.f76204d;
                iArr5[i16] = aVar2.f76203c;
            }
            C13641d.b bVarM72759a = C13641d.m72759a(iMo72754b, jArr2, iArr5, iM80426H6);
            long[] jArr3 = bVarM72759a.f76229a;
            iArr = bVarM72759a.f76230b;
            int i17 = bVarM72759a.f76231c;
            long[] jArr4 = bVarM72759a.f76232d;
            int[] iArr6 = bVarM72759a.f76233e;
            j11 = bVarM72759a.f76234f;
            jArr = jArr3;
            r10 = i17;
            jArrCopyOf = jArr4;
            iArr2 = iArr6;
            j10 = 0;
        } else {
            long[] jArr5 = new long[iMo72755c];
            j10 = 0;
            int[] iArrCopyOf = new int[iMo72755c];
            jArrCopyOf = new long[iMo72755c];
            C15681b0 c15681b5 = c15681b4;
            int[] iArrCopyOf2 = new int[iMo72755c];
            C15681b0 c15681b6 = c15681b3;
            int iM80426H7 = iM80426H2;
            int i18 = z11 ? 1 : 0;
            int iM80449n = i18;
            int i19 = iM80449n == true ? 1 : 0;
            int i20 = i19;
            long j12 = 0;
            long j13 = 0;
            int i21 = iM80426H;
            int iM80449n2 = iM80426H6;
            int i22 = iM80426H5;
            int i23 = iM80426H4;
            int i24 = i20 == true ? 1 : 0;
            while (true) {
                if (i18 >= iMo72755c) {
                    boolean z15 = iMo72755c == true ? 1 : 0;
                    i10 = i22;
                    i11 = i19;
                    break;
                }
                long j14 = j13;
                int i25 = i19;
                boolean zM72752a = true;
                while (i25 == 0) {
                    zM72752a = aVar2.m72752a();
                    if (!zM72752a) {
                        break;
                    }
                    int i26 = i22;
                    long j15 = aVar2.f76204d;
                    i25 = aVar2.f76203c;
                    j14 = j15;
                    i22 = i26;
                    iM80449n2 = iM80449n2;
                    iMo72755c = iMo72755c == true ? 1 : 0;
                }
                int i27 = iMo72755c;
                i10 = i22;
                int i28 = iM80449n2;
                if (!zM72752a) {
                    C15710s.m80717i("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr5, i18);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i18);
                    jArr5 = jArrCopyOf2;
                    iMo72755c = i18;
                    i11 = i25;
                    break;
                }
                if (c15681b5 != null) {
                    int iM80426H8 = i20 == true ? 1 : 0;
                    while (iM80426H8 == 0 && i21 > 0) {
                        iM80426H8 = c15681b5.m80426H();
                        iM80449n = c15681b5.m80449n();
                        i21--;
                    }
                    i20 = iM80426H8 - 1;
                }
                jArr5[i18] = j14;
                int iMo72753a = bVar.mo72753a();
                iArrCopyOf[i18] = iMo72753a;
                if (iMo72753a > i24) {
                    i24 = iMo72753a;
                }
                jArrCopyOf[i18] = j12 + ((long) iM80449n);
                iArrCopyOf2[i18] = c15681b6 == null ? 1 : z11 ? 1 : 0;
                if (i18 == iM80426H7) {
                    iArrCopyOf2[i18] = 1;
                    iM80426H3--;
                    if (iM80426H3 > 0) {
                        iM80426H7 = ((C15681b0) C15678a.m80393e(c15681b6)).m80426H() - 1;
                    }
                }
                j12 += (long) i28;
                int iM80426H9 = i10 - 1;
                if (iM80426H9 != 0 || i23 <= 0) {
                    iM80449n2 = i28;
                } else {
                    iM80426H9 = c15681b2.m80426H();
                    i23--;
                    iM80449n2 = c15681b2.m80449n();
                }
                i22 = iM80426H9;
                long j16 = j14 + ((long) iArrCopyOf[i18]);
                i19 = i25 - 1;
                i18++;
                j13 = j16;
                iMo72755c = i27 == true ? 1 : 0;
            }
            j11 = j12 + ((long) iM80449n);
            if (c15681b5 == null) {
                z12 = true;
                break;
            }
            while (true) {
                if (i21 <= 0) {
                    z12 = true;
                    break;
                }
                if (c15681b5.m80426H() != 0) {
                    z12 = z11 ? 1 : 0;
                    break;
                }
                c15681b5.m80449n();
                i21--;
            }
            if (iM80426H3 != 0 || i10 != 0 || i11 != 0 || i23 != 0 || i20 != 0 || !z12) {
                int i29 = c13652o.f76331a;
                String str2 = !z12 ? ", ctts invalid" : "";
                StringBuilder sb2 = new StringBuilder(str2.length() + BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER);
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(i29);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(iM80426H3);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i10);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i11);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i23);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i20 == true ? 1 : 0 ? 1 : 0);
                sb2.append(str2);
                C15710s.m80717i("AtomParsers", sb2.toString());
            }
            iArr = iArrCopyOf;
            jArr = jArr5;
            r10 = i24 == true ? 1 : 0;
            iArr2 = iArrCopyOf2;
        }
        long j17 = j11;
        long jM80582D0 = C15703m0.m80582D0(j17, 1000000L, c13652o.f76333c);
        long[] jArr6 = c13652o.f76338h;
        if (jArr6 == null) {
            C15703m0.m80584E0(jArrCopyOf, 1000000L, c13652o.f76333c);
            return new C13655r(c13652o, jArr, iArr, r10 == true ? 1 : 0, jArrCopyOf, iArr2, jM80582D0);
        }
        int[] iArr7 = iArr;
        int i30 = iMo72755c;
        int[] iArr8 = iArr7;
        int[] iArr9 = iArr8;
        if (jArr6.length == 1) {
            iArr9 = iArr8;
            if (c13652o.f76332b == 1) {
                iArr9 = iArr8;
                if (jArrCopyOf.length >= 2) {
                    long j18 = ((long[]) C15678a.m80393e(c13652o.f76339i))[z11 ? 1 : 0];
                    long jM80582D1 = j18 + C15703m0.m80582D0(c13652o.f76338h[z11 ? 1 : 0], c13652o.f76333c, c13652o.f76334d);
                    long[] jArr7 = jArr;
                    long[] jArr8 = jArrCopyOf;
                    boolean zM72727b = m72727b(jArr8, j17, j18, jM80582D1);
                    jArrCopyOf = jArr8;
                    j17 = j17;
                    if (zM72727b) {
                        long jM80582D2 = C15703m0.m80582D0(j18 - jArrCopyOf[z11 ? 1 : 0], c13652o.f76336f.f95628z, c13652o.f76333c);
                        long jM80582D3 = C15703m0.m80582D0(j17 - jM80582D1, c13652o.f76336f.f95628z, c13652o.f76333c);
                        if ((jM80582D2 != j10 || jM80582D3 != j10) && jM80582D2 <= 2147483647L && jM80582D3 <= 2147483647L) {
                            c20600s.f101362a = (int) jM80582D2;
                            c20600s.f101363b = (int) jM80582D3;
                            C15703m0.m80584E0(jArrCopyOf, 1000000L, c13652o.f76333c);
                            return new C13655r(c13652o, jArr7, iArr8, r10 == true ? 1 : 0, jArrCopyOf, iArr2, C15703m0.m80582D0(c13652o.f76338h[z11 ? 1 : 0], 1000000L, c13652o.f76334d));
                        }
                    }
                    jArr = jArr7;
                    iArr9 = iArr8;
                }
            }
        }
        long[] jArr9 = c13652o.f76338h;
        if (jArr9.length == 1 && jArr9[z11 ? 1 : 0] == j10) {
            long j19 = ((long[]) C15678a.m80393e(c13652o.f76339i))[z11 ? 1 : 0];
            for (int i31 = z11 ? 1 : 0; i31 < jArrCopyOf.length; i31++) {
                jArrCopyOf[i31] = C15703m0.m80582D0(jArrCopyOf[i31] - j19, 1000000L, c13652o.f76333c);
            }
            return new C13655r(c13652o, jArr, iArr9, r10 == true ? 1 : 0, jArrCopyOf, iArr2, C15703m0.m80582D0(j17 - j19, 1000000L, c13652o.f76333c));
        }
        boolean z16 = c13652o.f76332b == 1 ? true : z11 ? 1 : 0;
        int[] iArr10 = new int[jArr9.length];
        int[] iArr11 = new int[jArr9.length];
        long[] jArr10 = (long[]) C15678a.m80393e(c13652o.f76339i);
        int i32 = z11 ? 1 : 0;
        boolean z17 = i32 == true ? 1 : 0;
        int i33 = z17 ? 1 : 0;
        int i34 = i33;
        boolean z18 = z17;
        while (true) {
            long[] jArr11 = c13652o.f76338h;
            iArr3 = iArr11;
            if (i32 >= jArr11.length) {
                break;
            }
            int[] iArr12 = iArr10;
            long[] jArr12 = jArr10;
            long j20 = jArr12[i32];
            if (j20 != -1) {
                long j21 = jArr11[i32];
                i12 = i32;
                boolean z19 = z18 ? 1 : 0;
                long jM80582D4 = C15703m0.m80582D0(j21, c13652o.f76333c, c13652o.f76334d);
                iArr4 = iArr12;
                iArr4[i12 == true ? 1 : 0] = C15703m0.m80632i(jArrCopyOf, j20, true, true);
                long j22 = j20 + jM80582D4;
                z13 = z11;
                iArr3[i12 == true ? 1 : 0] = C15703m0.m80624e(jArrCopyOf, j22, z16, z13);
                while (true) {
                    i13 = iArr4[i12 == true ? 1 : 0];
                    i14 = iArr3[i12 == true ? 1 : 0];
                    if (i13 >= i14 || (iArr2[i13] & 1) != 0) {
                        break;
                    }
                    iArr4[i12 == true ? 1 : 0] = i13 + 1;
                }
                i33 += i14 - i13;
                z18 = (z19 ? 1 : 0) | (i34 != i13 ? true : z13 ? 1 : 0);
                i34 = i14;
            } else {
                iArr4 = iArr12;
                i12 = i32;
                boolean z20 = z18 ? 1 : 0;
                z13 = z11;
            }
            jArr10 = jArr12;
            z11 = z13;
            iArr11 = iArr3;
            i32 = i12 + 1;
            iArr10 = iArr4;
            z18 = z18;
        }
        int[] iArr13 = iArr10;
        boolean z21 = z11;
        boolean z22 = (z18 ? 1 : 0 ? 1 : 0) | (i33 != i30 ? true : z21);
        long[] jArr13 = z22 != 0 ? new long[i33] : jArr;
        int[] iArr14 = z22 != 0 ? new int[i33] : iArr9;
        if (z22 != 0) {
            r10 = z21;
        }
        int[] iArr15 = z22 != 0 ? new int[i33] : iArr2;
        long[] jArr14 = new long[i33];
        ?? r12 = z21;
        long j23 = j10;
        boolean z23 = z22;
        int[] iArr16 = iArr9;
        ?? r11 = r10;
        ?? r13 = z21;
        while (r13 < c13652o.f76338h.length) {
            long j24 = c13652o.f76339i[r13];
            int i35 = iArr13[r13];
            boolean z24 = z23;
            int i36 = iArr3[r13];
            ?? r38 = r11;
            if (z24 != 0) {
                int i37 = i36 - i35;
                System.arraycopy(jArr, i35, jArr13, r12, i37);
                System.arraycopy(iArr16, i35, iArr14, r12, i37);
                System.arraycopy(iArr2, i35, iArr15, r12, i37);
            }
            int i38 = r38 == true ? 1 : 0;
            int[] iArr17 = iArr16;
            ?? r14 = r12;
            while (i35 < i36) {
                long[] jArr15 = jArr;
                int[] iArr18 = iArr17;
                long jM80582D5 = C15703m0.m80582D0(j23, 1000000L, c13652o.f76334d);
                long j25 = jArrCopyOf[i35] - j24;
                long[] jArr16 = jArrCopyOf;
                int[] iArr19 = iArr2;
                long j26 = j10;
                jArr14[r14] = jM80582D5 + C15703m0.m80582D0(Math.max(j26, j25), 1000000L, c13652o.f76333c);
                if (z24 != 0 && iArr14[r14] > i38) {
                    i38 = iArr18[i35];
                }
                i35++;
                j10 = j26;
                jArr = jArr15;
                iArr17 = iArr18;
                iArr2 = iArr19;
                jArrCopyOf = jArr16;
                i38 = i38;
                r14++;
            }
            j23 += c13652o.f76338h[r13];
            z23 = z24;
            jArr = jArr;
            iArr16 = iArr17;
            iArr2 = iArr2;
            jArrCopyOf = jArrCopyOf;
            r11 = i38;
            r13++;
            r12 = r14;
        }
        return new C13655r(c13652o, jArr13, iArr14, r11, jArr14, iArr15, C15703m0.m80582D0(j23, 1000000L, c13652o.f76334d));
    }

    /* JADX INFO: renamed from: w */
    public static c m72748w(C15681b0 c15681b0, int i10, int i11, String str, DrmInitData drmInitData, boolean z10) throws C18798j2 {
        c15681b0.m80434P(12);
        int iM80449n = c15681b0.m80449n();
        c cVar = new c(iM80449n);
        int i12 = 0;
        while (i12 < iM80449n) {
            int iM80440e = c15681b0.m80440e();
            int iM80449n2 = c15681b0.m80449n();
            C20592k.m97108a(iM80449n2 > 0, "childAtomSize must be positive");
            int iM80449n3 = c15681b0.m80449n();
            if (iM80449n3 == 1635148593 || iM80449n3 == 1635148595 || iM80449n3 == 1701733238 || iM80449n3 == 1831958048 || iM80449n3 == 1836070006 || iM80449n3 == 1752589105 || iM80449n3 == 1751479857 || iM80449n3 == 1932670515 || iM80449n3 == 1211250227 || iM80449n3 == 1987063864 || iM80449n3 == 1987063865 || iM80449n3 == 1635135537 || iM80449n3 == 1685479798 || iM80449n3 == 1685479729 || iM80449n3 == 1685481573 || iM80449n3 == 1685481521) {
                c cVar2 = cVar;
                int i13 = i12;
                m72725D(c15681b0, iM80449n3, iM80440e, iM80449n2, i10, i11, drmInitData, cVar2, i13);
                cVar = cVar2;
                i12 = i13;
            } else if (iM80449n3 == 1836069985 || iM80449n3 == 1701733217 || iM80449n3 == 1633889587 || iM80449n3 == 1700998451 || iM80449n3 == 1633889588 || iM80449n3 == 1835823201 || iM80449n3 == 1685353315 || iM80449n3 == 1685353317 || iM80449n3 == 1685353320 || iM80449n3 == 1685353324 || iM80449n3 == 1685353336 || iM80449n3 == 1935764850 || iM80449n3 == 1935767394 || iM80449n3 == 1819304813 || iM80449n3 == 1936684916 || iM80449n3 == 1953984371 || iM80449n3 == 778924082 || iM80449n3 == 778924083 || iM80449n3 == 1835557169 || iM80449n3 == 1835560241 || iM80449n3 == 1634492771 || iM80449n3 == 1634492791 || iM80449n3 == 1970037111 || iM80449n3 == 1332770163 || iM80449n3 == 1716281667) {
                c cVar3 = cVar;
                m72731f(c15681b0, iM80449n3, iM80440e, iM80449n2, i10, str, z10, drmInitData, cVar3, i12);
                cVar = cVar3;
            } else if (iM80449n3 == 1414810956 || iM80449n3 == 1954034535 || iM80449n3 == 2004251764 || iM80449n3 == 1937010800 || iM80449n3 == 1664495672) {
                m72749x(c15681b0, iM80449n3, iM80440e, iM80449n2, i10, str, cVar);
            } else if (iM80449n3 == 1835365492) {
                m72740o(c15681b0, iM80449n3, iM80440e, i10, cVar);
            } else if (iM80449n3 == 1667329389) {
                cVar.f76211b = new C18822o1.b().m91461R(i10).m91474e0("application/x-camera-motion").m91448E();
            }
            c15681b0.m80434P(iM80440e + iM80449n2);
            i12++;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: x */
    public static void m72749x(C15681b0 c15681b0, int i10, int i11, int i12, int i13, String str, c cVar) {
        c15681b0.m80434P(i11 + 16);
        String str2 = "application/ttml+xml";
        AbstractC15407z abstractC15407zM79720D = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                c15681b0.m80445j(bArr, 0, i14);
                abstractC15407zM79720D = AbstractC15407z.m79720D(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else if (i10 != 1664495672) {
                C11759a0.m64510a();
                return;
            } else {
                cVar.f76213d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        cVar.f76211b = new C18822o1.b().m91461R(i13).m91474e0(str2).m91465V(str).m91478i0(j10).m91463T(abstractC15407zM79720D).m91448E();
    }

    /* JADX INFO: renamed from: y */
    public static f m72750y(C15681b0 c15681b0) {
        long j10;
        c15681b0.m80434P(8);
        int iM72717c = AbstractC13638a.m72717c(c15681b0.m80449n());
        c15681b0.m80435Q(iM72717c == 0 ? 8 : 16);
        int iM80449n = c15681b0.m80449n();
        c15681b0.m80435Q(4);
        int iM80440e = c15681b0.m80440e();
        int i10 = iM72717c == 0 ? 4 : 8;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i12 >= i10) {
                c15681b0.m80435Q(i10);
                break;
            }
            if (c15681b0.m80439d()[iM80440e + i12] != -1) {
                long jM80424F = iM72717c == 0 ? c15681b0.m80424F() : c15681b0.m80427I();
                if (jM80424F == 0) {
                    break;
                }
                j10 = jM80424F;
                break;
            }
            i12++;
        }
        c15681b0.m80435Q(16);
        int iM80449n2 = c15681b0.m80449n();
        int iM80449n3 = c15681b0.m80449n();
        c15681b0.m80435Q(4);
        int iM80449n4 = c15681b0.m80449n();
        int iM80449n5 = c15681b0.m80449n();
        if (iM80449n2 == 0 && iM80449n3 == 65536 && iM80449n4 == -65536 && iM80449n5 == 0) {
            i11 = 90;
        } else if (iM80449n2 == 0 && iM80449n3 == -65536 && iM80449n4 == 65536 && iM80449n5 == 0) {
            i11 = 270;
        } else if (iM80449n2 == -65536 && iM80449n3 == 0 && iM80449n4 == 0 && iM80449n5 == -65536) {
            i11 = 180;
        }
        return new f(iM80449n, j10, i11);
    }

    /* JADX INFO: renamed from: z */
    public static C13652o m72751z(AbstractC13638a.a aVar, AbstractC13638a.b bVar, long j10, DrmInitData drmInitData, boolean z10, boolean z11) throws C18798j2 {
        long[] jArr;
        long[] jArr2;
        AbstractC13638a.a aVarM72720f;
        Pair<long[], long[]> pairM72733h;
        AbstractC13638a.a aVar2 = (AbstractC13638a.a) C15678a.m80393e(aVar.m72720f(1835297121));
        int iM72729d = m72729d(m72736k(((AbstractC13638a.b) C15678a.m80393e(aVar2.m72721g(1751411826))).f76199b));
        if (iM72729d == -1) {
            return null;
        }
        f fVarM72750y = m72750y(((AbstractC13638a.b) C15678a.m80393e(aVar.m72721g(1953196132))).f76199b);
        long j11 = j10 == -9223372036854775807L ? fVarM72750y.f76223b : j10;
        long jM72741p = m72741p(bVar.f76199b);
        long jM80582D0 = j11 != -9223372036854775807L ? C15703m0.m80582D0(j11, 1000000L, jM72741p) : -9223372036854775807L;
        AbstractC13638a.a aVar3 = (AbstractC13638a.a) C15678a.m80393e(((AbstractC13638a.a) C15678a.m80393e(aVar2.m72720f(1835626086))).m72720f(1937007212));
        Pair<Long, String> pairM72738m = m72738m(((AbstractC13638a.b) C15678a.m80393e(aVar2.m72721g(1835296868))).f76199b);
        c cVarM72748w = m72748w(((AbstractC13638a.b) C15678a.m80393e(aVar3.m72721g(1937011556))).f76199b, fVarM72750y.f76222a, fVarM72750y.f76224c, (String) pairM72738m.second, drmInitData, z11);
        if (z10 || (aVarM72720f = aVar.m72720f(1701082227)) == null || (pairM72733h = m72733h(aVarM72720f)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM72733h.first;
            jArr2 = (long[]) pairM72733h.second;
            jArr = jArr3;
        }
        if (cVarM72748w.f76211b == null) {
            return null;
        }
        return new C13652o(fVarM72750y.f76222a, iM72729d, ((Long) pairM72738m.first).longValue(), jM72741p, jM80582D0, cVarM72748w.f76211b, cVarM72748w.f76213d, cVarM72748w.f76210a, cVarM72748w.f76212c, jArr, jArr2);
    }
}
