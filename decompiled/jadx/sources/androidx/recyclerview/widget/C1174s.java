package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.s */
/* JADX INFO: loaded from: classes.dex */
public class C1174s {

    /* JADX INFO: renamed from: a */
    public final a f5472a;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.s$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        C1151a.b mo6113a(int i10, int i11, int i12, Object obj);

        /* JADX INFO: renamed from: b */
        void mo6114b(C1151a.b bVar);
    }

    public C1174s(a aVar) {
        this.f5472a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final int m6359a(List<C1151a.b> list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f5215a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public void m6360b(List<C1151a.b> list) {
        while (true) {
            int iM6359a = m6359a(list);
            if (iM6359a == -1) {
                return;
            } else {
                m6362d(list, iM6359a, iM6359a + 1);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6361c(List<C1151a.b> list, int i10, C1151a.b bVar, int i11, C1151a.b bVar2) {
        int i12 = bVar.f5218d;
        int i13 = bVar2.f5216b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f5216b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f5216b = i15 + bVar2.f5218d;
        }
        int i16 = bVar2.f5216b;
        if (i16 <= i12) {
            bVar.f5218d = i12 + bVar2.f5218d;
        }
        bVar2.f5216b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m6362d(List<C1151a.b> list, int i10, int i11) {
        C1151a.b bVar = list.get(i10);
        C1151a.b bVar2 = list.get(i11);
        int i12 = bVar2.f5215a;
        if (i12 == 1) {
            m6361c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            m6363e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            m6364f(list, i10, bVar, i11, bVar2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6363e(List<C1151a.b> list, int i10, C1151a.b bVar, int i11, C1151a.b bVar2) {
        boolean z10;
        int i12 = bVar.f5216b;
        int i13 = bVar.f5218d;
        boolean z11 = false;
        if (i12 < i13) {
            if (bVar2.f5216b == i12 && bVar2.f5218d == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (bVar2.f5216b == i13 + 1 && bVar2.f5218d == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = bVar2.f5216b;
        if (i13 < i14) {
            bVar2.f5216b = i14 - 1;
        } else {
            int i15 = bVar2.f5218d;
            if (i13 < i14 + i15) {
                bVar2.f5218d = i15 - 1;
                bVar.f5215a = 2;
                bVar.f5218d = 1;
                if (bVar2.f5218d == 0) {
                    list.remove(i11);
                    this.f5472a.mo6114b(bVar2);
                    return;
                }
                return;
            }
        }
        int i16 = bVar.f5216b;
        int i17 = bVar2.f5216b;
        C1151a.b bVarMo6113a = null;
        if (i16 <= i17) {
            bVar2.f5216b = i17 + 1;
        } else {
            int i18 = bVar2.f5218d;
            if (i16 < i17 + i18) {
                bVarMo6113a = this.f5472a.mo6113a(2, i16 + 1, (i17 + i18) - i16, null);
                bVar2.f5218d = bVar.f5216b - bVar2.f5216b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f5472a.mo6114b(bVar);
            return;
        }
        if (z10) {
            if (bVarMo6113a != null) {
                int i19 = bVar.f5216b;
                if (i19 > bVarMo6113a.f5216b) {
                    bVar.f5216b = i19 - bVarMo6113a.f5218d;
                }
                int i20 = bVar.f5218d;
                if (i20 > bVarMo6113a.f5216b) {
                    bVar.f5218d = i20 - bVarMo6113a.f5218d;
                }
            }
            int i21 = bVar.f5216b;
            if (i21 > bVar2.f5216b) {
                bVar.f5216b = i21 - bVar2.f5218d;
            }
            int i22 = bVar.f5218d;
            if (i22 > bVar2.f5216b) {
                bVar.f5218d = i22 - bVar2.f5218d;
            }
        } else {
            if (bVarMo6113a != null) {
                int i23 = bVar.f5216b;
                if (i23 >= bVarMo6113a.f5216b) {
                    bVar.f5216b = i23 - bVarMo6113a.f5218d;
                }
                int i24 = bVar.f5218d;
                if (i24 >= bVarMo6113a.f5216b) {
                    bVar.f5218d = i24 - bVarMo6113a.f5218d;
                }
            }
            int i25 = bVar.f5216b;
            if (i25 >= bVar2.f5216b) {
                bVar.f5216b = i25 - bVar2.f5218d;
            }
            int i26 = bVar.f5218d;
            if (i26 >= bVar2.f5216b) {
                bVar.f5218d = i26 - bVar2.f5218d;
            }
        }
        list.set(i10, bVar2);
        if (bVar.f5216b != bVar.f5218d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVarMo6113a != null) {
            list.add(i10, bVarMo6113a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public void m6364f(List<C1151a.b> list, int i10, C1151a.b bVar, int i11, C1151a.b bVar2) {
        C1151a.b bVarMo6113a;
        int i12;
        int i13;
        int i14;
        int i15 = bVar.f5218d;
        int i16 = bVar2.f5216b;
        C1151a.b bVarMo6113a2 = null;
        if (i15 >= i16) {
            int i17 = bVar2.f5218d;
            if (i15 < i16 + i17) {
                bVar2.f5218d = i17 - 1;
                bVarMo6113a = this.f5472a.mo6113a(4, bVar.f5216b, 1, bVar2.f5217c);
            }
            i12 = bVar.f5216b;
            i13 = bVar2.f5216b;
            if (i12 <= i13) {
                bVar2.f5216b = i13 + 1;
            } else {
                i14 = bVar2.f5218d;
                if (i12 < i13 + i14) {
                    int i18 = (i13 + i14) - i12;
                    bVarMo6113a2 = this.f5472a.mo6113a(4, i12 + 1, i18, bVar2.f5217c);
                    bVar2.f5218d -= i18;
                }
            }
            list.set(i11, bVar);
            if (bVar2.f5218d > 0) {
                list.set(i10, bVar2);
            } else {
                list.remove(i10);
                this.f5472a.mo6114b(bVar2);
            }
            if (bVarMo6113a != null) {
                list.add(i10, bVarMo6113a);
            }
            if (bVarMo6113a2 != null) {
                list.add(i10, bVarMo6113a2);
            }
        }
        bVar2.f5216b = i16 - 1;
        bVarMo6113a = null;
        i12 = bVar.f5216b;
        i13 = bVar2.f5216b;
        if (i12 <= i13) {
            bVar2.f5216b = i13 + 1;
        } else {
            i14 = bVar2.f5218d;
            if (i12 < i13 + i14) {
                int i19 = (i13 + i14) - i12;
                bVarMo6113a2 = this.f5472a.mo6113a(4, i12 + 1, i19, bVar2.f5217c);
                bVar2.f5218d -= i19;
            }
        }
        list.set(i11, bVar);
        if (bVar2.f5218d > 0) {
            list.set(i10, bVar2);
        } else {
            list.remove(i10);
            this.f5472a.mo6114b(bVar2);
        }
        if (bVarMo6113a != null) {
            list.add(i10, bVarMo6113a);
        }
        if (bVarMo6113a2 != null) {
            list.add(i10, bVarMo6113a2);
        }
    }
}
