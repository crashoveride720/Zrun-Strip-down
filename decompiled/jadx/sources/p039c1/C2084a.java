package p039c1;

import java.util.Arrays;

/* JADX INFO: renamed from: c1.a */
/* JADX INFO: loaded from: classes.dex */
public class C2084a extends AbstractC2085b {

    /* JADX INFO: renamed from: a */
    public final double[] f9557a;

    /* JADX INFO: renamed from: b */
    public a[] f9558b;

    /* JADX INFO: renamed from: c */
    public boolean f9559c = true;

    /* JADX INFO: renamed from: c1.a$a */
    public static class a {

        /* JADX INFO: renamed from: s */
        public static double[] f9560s = new double[91];

        /* JADX INFO: renamed from: a */
        public double[] f9561a;

        /* JADX INFO: renamed from: b */
        public double f9562b;

        /* JADX INFO: renamed from: c */
        public double f9563c;

        /* JADX INFO: renamed from: d */
        public double f9564d;

        /* JADX INFO: renamed from: e */
        public double f9565e;

        /* JADX INFO: renamed from: f */
        public double f9566f;

        /* JADX INFO: renamed from: g */
        public double f9567g;

        /* JADX INFO: renamed from: h */
        public double f9568h;

        /* JADX INFO: renamed from: i */
        public double f9569i;

        /* JADX INFO: renamed from: j */
        public double f9570j;

        /* JADX INFO: renamed from: k */
        public double f9571k;

        /* JADX INFO: renamed from: l */
        public double f9572l;

        /* JADX INFO: renamed from: m */
        public double f9573m;

        /* JADX INFO: renamed from: n */
        public double f9574n;

        /* JADX INFO: renamed from: o */
        public double f9575o;

        /* JADX INFO: renamed from: p */
        public double f9576p;

        /* JADX INFO: renamed from: q */
        public boolean f9577q;

        /* JADX INFO: renamed from: r */
        public boolean f9578r;

        public a(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            this.f9578r = false;
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            if (i10 == 1) {
                this.f9577q = true;
            } else if (i10 == 4) {
                this.f9577q = d17 > 0.0d;
            } else if (i10 != 5) {
                this.f9577q = false;
            } else {
                this.f9577q = d17 < 0.0d;
            }
            this.f9563c = d10;
            this.f9564d = d11;
            this.f9569i = 1.0d / (d11 - d10);
            if (3 == i10) {
                this.f9578r = true;
            }
            if (!this.f9578r && Math.abs(d16) >= 0.001d && Math.abs(d17) >= 0.001d) {
                this.f9561a = new double[101];
                boolean z10 = this.f9577q;
                this.f9570j = d16 * ((double) (z10 ? -1 : 1));
                this.f9571k = d17 * ((double) (z10 ? 1 : -1));
                this.f9572l = z10 ? d14 : d12;
                this.f9573m = z10 ? d13 : d15;
                m8963a(d12, d13, d14, d15);
                this.f9574n = this.f9562b * this.f9569i;
                return;
            }
            this.f9578r = true;
            this.f9565e = d12;
            this.f9566f = d14;
            this.f9567g = d13;
            this.f9568h = d15;
            double dHypot = Math.hypot(d17, d16);
            this.f9562b = dHypot;
            this.f9574n = dHypot * this.f9569i;
            double d18 = this.f9564d;
            double d19 = this.f9563c;
            this.f9572l = d16 / (d18 - d19);
            this.f9573m = d17 / (d18 - d19);
        }

        /* JADX INFO: renamed from: a */
        public final void m8963a(double d10, double d11, double d12, double d13) {
            double d14 = d12 - d10;
            double d15 = d11 - d13;
            int i10 = 0;
            double dHypot = 0.0d;
            double d16 = 0.0d;
            double d17 = 0.0d;
            while (true) {
                double[] dArr = f9560s;
                if (i10 >= dArr.length) {
                    break;
                }
                int i11 = i10;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d14;
                double dCos = Math.cos(radians) * d15;
                if (i11 > 0) {
                    dHypot += Math.hypot(dSin - d16, dCos - d17);
                    f9560s[i11] = dHypot;
                }
                i10 = i11 + 1;
                d16 = dSin;
                d17 = dCos;
            }
            this.f9562b = dHypot;
            int i12 = 0;
            while (true) {
                double[] dArr2 = f9560s;
                if (i12 >= dArr2.length) {
                    break;
                }
                dArr2[i12] = dArr2[i12] / dHypot;
                i12++;
            }
            int i13 = 0;
            while (true) {
                double[] dArr3 = this.f9561a;
                if (i13 >= dArr3.length) {
                    return;
                }
                double length = ((double) i13) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(f9560s, length);
                if (iBinarySearch >= 0) {
                    this.f9561a[i13] = ((double) iBinarySearch) / ((double) (f9560s.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f9561a[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double[] dArr4 = f9560s;
                    double d18 = dArr4[i15];
                    this.f9561a[i13] = (((double) i15) + ((length - d18) / (dArr4[i14 - 1] - d18))) / ((double) (dArr4.length - 1));
                }
                i13++;
            }
        }

        /* JADX INFO: renamed from: b */
        public double m8964b() {
            double d10 = this.f9570j * this.f9576p;
            double dHypot = this.f9574n / Math.hypot(d10, (-this.f9571k) * this.f9575o);
            return this.f9577q ? (-d10) * dHypot : d10 * dHypot;
        }

        /* JADX INFO: renamed from: c */
        public double m8965c() {
            double d10 = this.f9570j * this.f9576p;
            double d11 = (-this.f9571k) * this.f9575o;
            double dHypot = this.f9574n / Math.hypot(d10, d11);
            return this.f9577q ? (-d11) * dHypot : d11 * dHypot;
        }

        /* JADX INFO: renamed from: d */
        public double m8966d(double d10) {
            return this.f9572l;
        }

        /* JADX INFO: renamed from: e */
        public double m8967e(double d10) {
            return this.f9573m;
        }

        /* JADX INFO: renamed from: f */
        public double m8968f(double d10) {
            double d11 = (d10 - this.f9563c) * this.f9569i;
            double d12 = this.f9565e;
            return d12 + (d11 * (this.f9566f - d12));
        }

        /* JADX INFO: renamed from: g */
        public double m8969g(double d10) {
            double d11 = (d10 - this.f9563c) * this.f9569i;
            double d12 = this.f9567g;
            return d12 + (d11 * (this.f9568h - d12));
        }

        /* JADX INFO: renamed from: h */
        public double m8970h() {
            return this.f9572l + (this.f9570j * this.f9575o);
        }

        /* JADX INFO: renamed from: i */
        public double m8971i() {
            return this.f9573m + (this.f9571k * this.f9576p);
        }

        /* JADX INFO: renamed from: j */
        public double m8972j(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f9561a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return d12 + (d11 * (dArr[i10 + 1] - d12));
        }

        /* JADX INFO: renamed from: k */
        public void m8973k(double d10) {
            double dM8972j = m8972j((this.f9577q ? this.f9564d - d10 : d10 - this.f9563c) * this.f9569i) * 1.5707963267948966d;
            this.f9575o = Math.sin(dM8972j);
            this.f9576p = Math.cos(dM8972j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    public C2084a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f9557a = dArr;
        this.f9558b = new a[dArr.length - 1];
        int i10 = 1;
        int i11 = 1;
        int i12 = 0;
        while (true) {
            a[] aVarArr = this.f9558b;
            if (i12 >= aVarArr.length) {
                return;
            }
            int i13 = iArr[i12];
            int i14 = 3;
            if (i13 != 0) {
                if (i13 == 1) {
                    i10 = 1;
                    i14 = i10;
                } else {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            i14 = 4;
                            if (i13 != 4) {
                                i14 = 5;
                                if (i13 != 5) {
                                    i14 = i11;
                                }
                            }
                        } else {
                            if (i10 != 1) {
                                i10 = 1;
                            }
                            i14 = i10;
                        }
                    }
                    i10 = 2;
                    i14 = i10;
                }
            }
            double d10 = dArr[i12];
            int i15 = i12 + 1;
            double d11 = dArr[i15];
            double[] dArr3 = dArr2[i12];
            double d12 = dArr3[0];
            double d13 = dArr3[1];
            double[] dArr4 = dArr2[i15];
            aVarArr[i12] = new a(i14, d10, d11, d12, d13, dArr4[0], dArr4[1]);
            i12 = i15;
            i11 = i14;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: c */
    public double mo8958c(double d10, int i10) {
        double dM8969g;
        double dM8967e;
        double dM8971i;
        double dM8965c;
        boolean z10 = this.f9559c;
        a[] aVarArr = this.f9558b;
        int i11 = 0;
        if (z10) {
            a aVar = aVarArr[0];
            double d11 = aVar.f9563c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (!aVar.f9578r) {
                    aVar.m8973k(d11);
                    a[] aVarArr2 = this.f9558b;
                    if (i10 == 0) {
                        dM8971i = aVarArr2[0].m8970h();
                        dM8965c = this.f9558b[0].m8964b();
                    } else {
                        dM8971i = aVarArr2[0].m8971i();
                        dM8965c = this.f9558b[0].m8965c();
                    }
                } else if (i10 == 0) {
                    dM8971i = aVar.m8968f(d11);
                    dM8965c = this.f9558b[0].m8966d(d11);
                } else {
                    dM8971i = aVar.m8969g(d11);
                    dM8965c = this.f9558b[0].m8967e(d11);
                }
                return dM8971i + (d12 * dM8965c);
            }
            if (d10 > aVarArr[aVarArr.length - 1].f9564d) {
                double d13 = aVarArr[aVarArr.length - 1].f9564d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                if (i10 == 0) {
                    dM8969g = aVarArr[length].m8968f(d13);
                    dM8967e = this.f9558b[length].m8966d(d13);
                } else {
                    dM8969g = aVarArr[length].m8969g(d13);
                    dM8967e = this.f9558b[length].m8967e(d13);
                }
                return dM8969g + (d14 * dM8967e);
            }
        } else {
            double d15 = aVarArr[0].f9563c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > aVarArr[aVarArr.length - 1].f9564d) {
                d10 = aVarArr[aVarArr.length - 1].f9564d;
            }
        }
        while (true) {
            a[] aVarArr3 = this.f9558b;
            if (i11 >= aVarArr3.length) {
                return Double.NaN;
            }
            a aVar2 = aVarArr3[i11];
            if (d10 <= aVar2.f9564d) {
                if (aVar2.f9578r) {
                    return i10 == 0 ? aVar2.m8968f(d10) : aVar2.m8969g(d10);
                }
                aVar2.m8973k(d10);
                a[] aVarArr4 = this.f9558b;
                return i10 == 0 ? aVarArr4[i11].m8970h() : aVarArr4[i11].m8971i();
            }
            i11++;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: d */
    public void mo8959d(double d10, double[] dArr) {
        boolean z10 = this.f9559c;
        a[] aVarArr = this.f9558b;
        if (z10) {
            a aVar = aVarArr[0];
            double d11 = aVar.f9563c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f9578r) {
                    dArr[0] = aVar.m8968f(d11) + (this.f9558b[0].m8966d(d11) * d12);
                    dArr[1] = this.f9558b[0].m8969g(d11) + (d12 * this.f9558b[0].m8967e(d11));
                    return;
                } else {
                    aVar.m8973k(d11);
                    dArr[0] = this.f9558b[0].m8970h() + (this.f9558b[0].m8964b() * d12);
                    dArr[1] = this.f9558b[0].m8971i() + (d12 * this.f9558b[0].m8965c());
                    return;
                }
            }
            if (d10 > aVarArr[aVarArr.length - 1].f9564d) {
                double d13 = aVarArr[aVarArr.length - 1].f9564d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.f9578r) {
                    dArr[0] = aVar2.m8968f(d13) + (this.f9558b[length].m8966d(d13) * d14);
                    dArr[1] = this.f9558b[length].m8969g(d13) + (d14 * this.f9558b[length].m8967e(d13));
                    return;
                } else {
                    aVar2.m8973k(d10);
                    dArr[0] = this.f9558b[length].m8970h() + (this.f9558b[length].m8964b() * d14);
                    dArr[1] = this.f9558b[length].m8971i() + (d14 * this.f9558b[length].m8965c());
                    return;
                }
            }
        } else {
            double d15 = aVarArr[0].f9563c;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > aVarArr[aVarArr.length - 1].f9564d) {
                d10 = aVarArr[aVarArr.length - 1].f9564d;
            }
        }
        int i10 = 0;
        while (true) {
            a[] aVarArr2 = this.f9558b;
            if (i10 >= aVarArr2.length) {
                return;
            }
            a aVar3 = aVarArr2[i10];
            if (d10 <= aVar3.f9564d) {
                if (aVar3.f9578r) {
                    dArr[0] = aVar3.m8968f(d10);
                    dArr[1] = this.f9558b[i10].m8969g(d10);
                    return;
                } else {
                    aVar3.m8973k(d10);
                    dArr[0] = this.f9558b[i10].m8970h();
                    dArr[1] = this.f9558b[i10].m8971i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: e */
    public void mo8960e(double d10, float[] fArr) {
        boolean z10 = this.f9559c;
        a[] aVarArr = this.f9558b;
        if (z10) {
            a aVar = aVarArr[0];
            double d11 = aVar.f9563c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f9578r) {
                    fArr[0] = (float) (aVar.m8968f(d11) + (this.f9558b[0].m8966d(d11) * d12));
                    fArr[1] = (float) (this.f9558b[0].m8969g(d11) + (d12 * this.f9558b[0].m8967e(d11)));
                    return;
                } else {
                    aVar.m8973k(d11);
                    fArr[0] = (float) (this.f9558b[0].m8970h() + (this.f9558b[0].m8964b() * d12));
                    fArr[1] = (float) (this.f9558b[0].m8971i() + (d12 * this.f9558b[0].m8965c()));
                    return;
                }
            }
            if (d10 > aVarArr[aVarArr.length - 1].f9564d) {
                double d13 = aVarArr[aVarArr.length - 1].f9564d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.f9578r) {
                    fArr[0] = (float) (aVar2.m8968f(d13) + (this.f9558b[length].m8966d(d13) * d14));
                    fArr[1] = (float) (this.f9558b[length].m8969g(d13) + (d14 * this.f9558b[length].m8967e(d13)));
                    return;
                } else {
                    aVar2.m8973k(d10);
                    fArr[0] = (float) this.f9558b[length].m8970h();
                    fArr[1] = (float) this.f9558b[length].m8971i();
                    return;
                }
            }
        } else {
            double d15 = aVarArr[0].f9563c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > aVarArr[aVarArr.length - 1].f9564d) {
                d10 = aVarArr[aVarArr.length - 1].f9564d;
            }
        }
        int i10 = 0;
        while (true) {
            a[] aVarArr2 = this.f9558b;
            if (i10 >= aVarArr2.length) {
                return;
            }
            a aVar3 = aVarArr2[i10];
            if (d10 <= aVar3.f9564d) {
                if (aVar3.f9578r) {
                    fArr[0] = (float) aVar3.m8968f(d10);
                    fArr[1] = (float) this.f9558b[i10].m8969g(d10);
                    return;
                } else {
                    aVar3.m8973k(d10);
                    fArr[0] = (float) this.f9558b[i10].m8970h();
                    fArr[1] = (float) this.f9558b[i10].m8971i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: f */
    public void mo8961f(double d10, double[] dArr) {
        a[] aVarArr = this.f9558b;
        double d11 = aVarArr[0].f9563c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > aVarArr[aVarArr.length - 1].f9564d) {
            d10 = aVarArr[aVarArr.length - 1].f9564d;
        }
        int i10 = 0;
        while (true) {
            a[] aVarArr2 = this.f9558b;
            if (i10 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i10];
            if (d10 <= aVar.f9564d) {
                if (aVar.f9578r) {
                    dArr[0] = aVar.m8966d(d10);
                    dArr[1] = this.f9558b[i10].m8967e(d10);
                    return;
                } else {
                    aVar.m8973k(d10);
                    dArr[0] = this.f9558b[i10].m8964b();
                    dArr[1] = this.f9558b[i10].m8965c();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: g */
    public double[] mo8962g() {
        return this.f9557a;
    }
}
