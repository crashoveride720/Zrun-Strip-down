package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.qix.library.command.CommandCode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9115jg implements InterfaceC8821bi {

    /* JADX INFO: renamed from: a */
    public final List f50790a;

    public C9115jg(int i10, List list) {
        this.f50790a = list;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8821bi
    /* JADX INFO: renamed from: a */
    public final InterfaceC8895di mo46997a(int i10, C8783ai c8783ai) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new C9006gh(new C9712zg(c8783ai.f42772b, c8783ai.m46267a(), "video/mp2t"));
            }
            if (i10 == 21) {
                return new C9006gh(new C9601wg("video/mp2t"));
            }
            if (i10 == 27) {
                return new C9006gh(new C9489tg(m51339b(c8783ai), false, false, "video/mp2t"));
            }
            if (i10 == 36) {
                return new C9006gh(new C9563vg(m51339b(c8783ai), "video/mp2t"));
            }
            if (i10 == 45) {
                return new C9006gh(new C8782ah("video/mp2t"));
            }
            if (i10 == 89) {
                return new C9006gh(new C9190lg(c8783ai.f42774d, "video/mp2t"));
            }
            if (i10 == 172) {
                return new C9006gh(new C8967fg(c8783ai.f42772b, c8783ai.m46267a(), "video/mp2t"));
            }
            if (i10 == 257) {
                return new C9303oh(new C8968fh("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i10 != 128) {
                if (i10 != 129) {
                    if (i10 != 138) {
                        if (i10 == 139) {
                            return new C9006gh(new C9152kg(c8783ai.f42772b, c8783ai.m46267a(), 5408, "video/mp2t"));
                        }
                        switch (i10) {
                            case 15:
                                return new C9006gh(new C9079ig(false, c8783ai.f42772b, c8783ai.m46267a(), "video/mp2t"));
                            case 16:
                                return new C9006gh(new C9414rg(m51340c(c8783ai), "video/mp2t"));
                            case 17:
                                return new C9006gh(new C9675yg(c8783ai.f42772b, c8783ai.m46267a(), "video/mp2t"));
                            default:
                                switch (i10) {
                                    case 134:
                                        return new C9303oh(new C8968fh("application/x-scte35", "video/mp2t"));
                                    case 135:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                    }
                    return new C9006gh(new C9152kg(c8783ai.f42772b, c8783ai.m46267a(), 4096, "video/mp2t"));
                }
                return new C9006gh(new C8855cg(c8783ai.f42772b, c8783ai.m46267a(), "video/mp2t"));
            }
        }
        return new C9006gh(new C9302og(m51340c(c8783ai), "video/mp2t"));
    }

    /* JADX INFO: renamed from: b */
    public final C9378qh m51339b(C8783ai c8783ai) {
        return new C9378qh(m51341d(c8783ai), "video/mp2t");
    }

    /* JADX INFO: renamed from: c */
    public final C9007gi m51340c(C8783ai c8783ai) {
        return new C9007gi(m51341d(c8783ai), "video/mp2t");
    }

    /* JADX INFO: renamed from: d */
    public final List m51341d(C8783ai c8783ai) {
        String str;
        int i10;
        List listSingletonList;
        rq2 rq2Var = new rq2(c8783ai.f42775e);
        List arrayList = this.f50790a;
        while (rq2Var.m55234C() > 0) {
            int iM55249R = rq2Var.m55249R();
            int iM55237F = rq2Var.m55237F() + rq2Var.m55249R();
            if (iM55249R == 134) {
                arrayList = new ArrayList();
                int iM55249R2 = rq2Var.m55249R() & 31;
                for (int i11 = 0; i11 < iM55249R2; i11++) {
                    String strM55267k = rq2Var.m55267k(3, StandardCharsets.UTF_8);
                    int iM55249R3 = rq2Var.m55249R();
                    boolean z10 = (iM55249R3 & 128) != 0;
                    if (z10) {
                        i10 = iM55249R3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bM55249R = (byte) rq2Var.m55249R();
                    rq2Var.m55241J(1);
                    if (z10) {
                        int i12 = bM55249R & CommandCode.COMMAND_SET_NOTIFY;
                        byte[] bArr = bs1.f44668a;
                        listSingletonList = Collections.singletonList(i12 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    gt5 gt5Var = new gt5();
                    gt5Var.m50022u0(str);
                    gt5Var.m50002k0(strM55267k);
                    gt5Var.m50007n(i10);
                    gt5Var.m50028x0(listSingletonList);
                    arrayList.add(gt5Var.m50013q());
                }
            }
            rq2Var.m55238G(iM55237F);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8821bi
    /* JADX INFO: renamed from: k */
    public final SparseArray mo46998k() {
        return new SparseArray();
    }
}
