package com.baidu.navisdk.p159ui.chargelist;

import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C6658d {

    /* JADX INFO: renamed from: a */
    public static final C6658d f31480a = new C6658d();

    private C6658d() {
    }

    /* JADX INFO: renamed from: a */
    public final int m33541a(int i10, int i11, boolean z10) {
        int i12 = C4662R.drawable.nsdk_energy_charge_bg_green_top;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (i11 == 0) {
                            return C4662R.drawable.nsdk_energy_charge_bg_green_down;
                        }
                        if (i11 == 1) {
                            return C4662R.drawable.nsdk_energy_charge_bg_orange_down;
                        }
                        if (i11 == 2) {
                            return C4662R.drawable.nsdk_energy_charge_bg_red_down;
                        }
                        if (i11 == 3) {
                            return C4662R.drawable.nsdk_energy_charge_bg_green_down;
                        }
                    }
                } else {
                    if (i11 == 0) {
                        return C4662R.drawable.nsdk_energy_charge_bg_green_middle;
                    }
                    if (i11 == 1) {
                        return C4662R.drawable.nsdk_energy_charge_bg_orange_middle;
                    }
                    if (i11 == 2) {
                        return C4662R.drawable.nsdk_energy_charge_bg_red_middle;
                    }
                    if (i11 == 3) {
                        return C4662R.drawable.nsdk_energy_charge_bg_green_middle;
                    }
                }
            } else if (i11 != 0) {
                if (i11 == 1) {
                    return C4662R.drawable.nsdk_energy_charge_bg_orange_top;
                }
                if (i11 == 2) {
                    return C4662R.drawable.nsdk_energy_charge_bg_red_top;
                }
            }
        } else {
            if (i11 == 0) {
                return C4662R.drawable.nsdk_energy_charge_bg_green_middle;
            }
            if (i11 == 1) {
                return C4662R.drawable.nsdk_energy_charge_bg_orange_middle;
            }
            if (i11 == 2) {
                return C4662R.drawable.nsdk_energy_charge_bg_red_middle;
            }
            if (i11 == 3) {
                return C4662R.drawable.nsdk_energy_charge_bg_green_middle;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public final int m33543b(int i10, int i11, boolean z10) {
        int i12 = C4662R.drawable.bnav_charge_single_green_bg;
        if (i10 != 0) {
            if (i10 == 1) {
                return C4662R.drawable.bnav_charge_single_orange_bg;
            }
            if (i10 == 2) {
                return C4662R.drawable.bnav_charge_single_red_bg;
            }
            if (i10 == 3) {
                return C4662R.drawable.bnav_charge_single_route_green_bg;
            }
        } else if (!z10 && i11 == 1) {
            return C4662R.drawable.bnav_charge_single_route_green_bg;
        }
        return i12;
    }

    /* JADX INFO: renamed from: c */
    public final int m33544c(int i10) {
        return (i10 == 1 || i10 != 2) ? C4662R.color.bnav_charge_list_small_text_des_orange : C4662R.color.bnav_charge_list_small_text_des_red;
    }

    /* JADX INFO: renamed from: b */
    public final int m33542b(int i10) {
        int i11 = C4662R.drawable.bnav_energy_list_selected_green_bg;
        if (i10 != 0) {
            if (i10 == 1) {
                return C4662R.drawable.bnav_energy_list_selected_orange_bg;
            }
            if (i10 == 2) {
                return C4662R.drawable.bnav_energy_list_selected_red_bg;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m33539a(C6658d c6658d, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z10 = true;
        }
        return c6658d.m33541a(i10, i11, z10);
    }

    /* JADX INFO: renamed from: a */
    public final int m33540a(int i10) {
        int i11 = C4662R.drawable.nsdk_energy_charge_location_green;
        if (i10 != 0) {
            if (i10 == 1) {
                return C4662R.drawable.nsdk_energy_charge_location_orange;
            }
            if (i10 == 2) {
                return C4662R.drawable.nsdk_energy_charge_location_red;
            }
        }
        return i11;
    }
}
