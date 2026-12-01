package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ck */
/* JADX INFO: loaded from: classes3.dex */
public class C11826ck {

    /* JADX INFO: renamed from: a */
    private final AbstractC11850dg f67239a;

    /* JADX INFO: renamed from: b */
    private final C11863dt f67240b;

    public C11826ck(InterfaceC11852di interfaceC11852di) {
        C11863dt c11863dt = new C11863dt();
        this.f67240b = c11863dt;
        this.f67239a = interfaceC11852di.mo64986a(c11863dt);
    }

    /* JADX INFO: renamed from: a */
    private Object m64888a(byte b10, byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        try {
            try {
                C11845db c11845dbM64889j = m64889j(bArr, interfaceC11830co, interfaceC11830coArr);
                if (c11845dbM64889j != null) {
                    if (b10 != 2) {
                        if (b10 != 3) {
                            if (b10 != 4) {
                                if (b10 != 6) {
                                    if (b10 != 8) {
                                        if (b10 != 100) {
                                            if (b10 != 10) {
                                                if (b10 == 11 && c11845dbM64889j.f67320b == 11) {
                                                    String strMo64985z = this.f67239a.mo64985z();
                                                    this.f67240b.m65038e();
                                                    this.f67239a.mo65014B();
                                                    return strMo64985z;
                                                }
                                            } else if (c11845dbM64889j.f67320b == 10) {
                                                Long lValueOf = Long.valueOf(this.f67239a.mo64983x());
                                                this.f67240b.m65038e();
                                                this.f67239a.mo65014B();
                                                return lValueOf;
                                            }
                                        } else if (c11845dbM64889j.f67320b == 11) {
                                            ByteBuffer byteBufferMo64942A = this.f67239a.mo64942A();
                                            this.f67240b.m65038e();
                                            this.f67239a.mo65014B();
                                            return byteBufferMo64942A;
                                        }
                                    } else if (c11845dbM64889j.f67320b == 8) {
                                        Integer numValueOf = Integer.valueOf(this.f67239a.mo64982w());
                                        this.f67240b.m65038e();
                                        this.f67239a.mo65014B();
                                        return numValueOf;
                                    }
                                } else if (c11845dbM64889j.f67320b == 6) {
                                    Short shValueOf = Short.valueOf(this.f67239a.mo64981v());
                                    this.f67240b.m65038e();
                                    this.f67239a.mo65014B();
                                    return shValueOf;
                                }
                            } else if (c11845dbM64889j.f67320b == 4) {
                                Double dValueOf = Double.valueOf(this.f67239a.mo64984y());
                                this.f67240b.m65038e();
                                this.f67239a.mo65014B();
                                return dValueOf;
                            }
                        } else if (c11845dbM64889j.f67320b == 3) {
                            Byte bValueOf = Byte.valueOf(this.f67239a.mo64980u());
                            this.f67240b.m65038e();
                            this.f67239a.mo65014B();
                            return bValueOf;
                        }
                    } else if (c11845dbM64889j.f67320b == 2) {
                        Boolean boolValueOf = Boolean.valueOf(this.f67239a.mo64979t());
                        this.f67240b.m65038e();
                        this.f67239a.mo65014B();
                        return boolValueOf;
                    }
                }
                this.f67240b.m65038e();
                this.f67239a.mo65014B();
                return null;
            } catch (Exception e10) {
                throw new C11829cn(e10);
            }
        } catch (Throwable th2) {
            this.f67240b.m65038e();
            this.f67239a.mo65014B();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    private C11845db m64889j(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        this.f67240b.m65036a(bArr);
        int length = interfaceC11830coArr.length + 1;
        InterfaceC11830co[] interfaceC11830coArr2 = new InterfaceC11830co[length];
        int i10 = 0;
        interfaceC11830coArr2[0] = interfaceC11830co;
        int i11 = 0;
        while (i11 < interfaceC11830coArr.length) {
            int i12 = i11 + 1;
            interfaceC11830coArr2[i12] = interfaceC11830coArr[i11];
            i11 = i12;
        }
        this.f67239a.mo64969j();
        C11845db c11845dbMo64971l = null;
        while (i10 < length) {
            c11845dbMo64971l = this.f67239a.mo64971l();
            if (c11845dbMo64971l.f67320b == 0 || c11845dbMo64971l.f67321c > interfaceC11830coArr2[i10].mo64790a()) {
                return null;
            }
            if (c11845dbMo64971l.f67321c != interfaceC11830coArr2[i10].mo64790a()) {
                C11853dj.m65023a(this.f67239a, c11845dbMo64971l.f67320b);
                this.f67239a.mo64972m();
            } else {
                i10++;
                if (i10 < length) {
                    this.f67239a.mo64969j();
                }
            }
        }
        return c11845dbMo64971l;
    }

    /* JADX INFO: renamed from: b */
    public Byte m64895b(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (Byte) m64888a((byte) 3, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: c */
    public Double m64896c(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (Double) m64888a((byte) 4, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: d */
    public Short m64897d(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (Short) m64888a((byte) 6, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: e */
    public Integer m64898e(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (Integer) m64888a((byte) 8, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: f */
    public Long m64899f(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (Long) m64888a((byte) 10, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: g */
    public String m64900g(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (String) m64888a((byte) 11, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: h */
    public ByteBuffer m64901h(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (ByteBuffer) m64888a((byte) 100, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: i */
    public Short m64902i(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        try {
            try {
                if (m64889j(bArr, interfaceC11830co, interfaceC11830coArr) == null) {
                    this.f67240b.m65038e();
                    this.f67239a.mo65014B();
                    return null;
                }
                this.f67239a.mo64969j();
                Short shValueOf = Short.valueOf(this.f67239a.mo64971l().f67321c);
                this.f67240b.m65038e();
                this.f67239a.mo65014B();
                return shValueOf;
            } catch (Exception e10) {
                throw new C11829cn(e10);
            }
        } catch (Throwable th2) {
            this.f67240b.m65038e();
            this.f67239a.mo65014B();
            throw th2;
        }
    }

    public C11826ck() {
        this(new C11844da.a());
    }

    /* JADX INFO: renamed from: a */
    public void m64892a(InterfaceC11823ch interfaceC11823ch, String str, String str2) throws C11829cn {
        try {
            try {
                m64893a(interfaceC11823ch, str.getBytes(str2));
                this.f67239a.mo65014B();
            } catch (UnsupportedEncodingException unused) {
                throw new C11829cn("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } catch (Throwable th2) {
            this.f67239a.mo65014B();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64894a(InterfaceC11823ch interfaceC11823ch, byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        try {
            try {
                if (m64889j(bArr, interfaceC11830co, interfaceC11830coArr) != null) {
                    interfaceC11823ch.read(this.f67239a);
                }
                this.f67240b.m65038e();
                this.f67239a.mo65014B();
            } catch (Exception e10) {
                throw new C11829cn(e10);
            }
        } catch (Throwable th2) {
            this.f67240b.m65038e();
            this.f67239a.mo65014B();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public Boolean m64890a(byte[] bArr, InterfaceC11830co interfaceC11830co, InterfaceC11830co... interfaceC11830coArr) throws C11829cn {
        return (Boolean) m64888a((byte) 2, bArr, interfaceC11830co, interfaceC11830coArr);
    }

    /* JADX INFO: renamed from: a */
    public void m64893a(InterfaceC11823ch interfaceC11823ch, byte[] bArr) throws C11829cn {
        try {
            this.f67240b.m65036a(bArr);
            interfaceC11823ch.read(this.f67239a);
        } finally {
            this.f67240b.m65038e();
            this.f67239a.mo65014B();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64891a(InterfaceC11823ch interfaceC11823ch, String str) throws C11829cn {
        m64893a(interfaceC11823ch, str.getBytes());
    }
}
