package com.baidu.p055ar;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.ir */
/* JADX INFO: loaded from: classes.dex */
public class C3222ir {

    /* JADX INFO: renamed from: yO */
    protected C3216im f15277yO;

    /* JADX INFO: renamed from: ze */
    protected int f15278ze;

    /* JADX INFO: renamed from: zf */
    protected boolean f15279zf;

    /* JADX INFO: renamed from: zg */
    protected InterfaceC3218in f15280zg;

    public C3222ir(C3216im c3216im, int i10, InterfaceC3218in interfaceC3218in, boolean z10) {
        if (c3216im == null || interfaceC3218in == null) {
            throw null;
        }
        this.f15277yO = c3216im;
        this.f15280zg = interfaceC3218in;
        this.f15278ze = i10 <= 0 ? 10 : i10;
        this.f15279zf = z10;
    }

    /* JADX INFO: renamed from: l */
    private boolean m14202l(C3213ij c3213ij) {
        Object objM14153bC = c3213ij.m14153bC("_db_period");
        if (objM14153bC != null && (objM14153bC instanceof Number)) {
            if (System.currentTimeMillis() - c3213ij.getTimestamp() < ((Number) objM14153bC).longValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m14203a(Context context, List<C3213ij> list) {
        if (list.size() == 0) {
            return;
        }
        int size = list.size();
        InterfaceC3218in interfaceC3218in = this.f15280zg;
        if (size == 1) {
            interfaceC3218in.mo14200a(context, list.get(0));
        } else {
            interfaceC3218in.mo14201a(context, list);
        }
    }

    /* JADX INFO: renamed from: fZ */
    public List<List<C3213ij>> mo14204fZ() {
        ArrayList arrayList;
        synchronized (this.f15277yO) {
            try {
                arrayList = new ArrayList();
                if (!this.f15277yO.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    HashMap map = new HashMap();
                    int size = this.f15277yO.size();
                    ArrayList arrayList3 = new ArrayList();
                    for (int i10 = 0; i10 < size; i10++) {
                        C3213ij c3213ij = this.f15277yO.get(i10);
                        String strM14160fT = c3213ij.m14160fT();
                        if (!map.containsKey(strM14160fT)) {
                            if (m14202l(c3213ij)) {
                                arrayList3.add(Integer.valueOf(i10));
                            } else {
                                map.put(strM14160fT, 1);
                                arrayList2.add(c3213ij);
                                if (arrayList2.size() == this.f15278ze) {
                                    arrayList.add(arrayList2);
                                    arrayList2 = new ArrayList();
                                }
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList.add(arrayList2);
                    }
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList(arrayList3.size());
                        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                            arrayList4.add(this.f15277yO.remove(((Integer) arrayList3.get(size2)).intValue()));
                        }
                        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
                            this.f15277yO.m14186k((C3213ij) arrayList4.get(size3));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ga */
    public boolean m14205ga() {
        return !this.f15277yO.isEmpty();
    }

    public void save() {
        if (this.f15279zf) {
            synchronized (this.f15277yO) {
                this.f15277yO.flush();
            }
        }
    }

    public void update(int i10) {
        synchronized (this.f15277yO) {
            this.f15277yO.m14184N(i10);
        }
    }
}
