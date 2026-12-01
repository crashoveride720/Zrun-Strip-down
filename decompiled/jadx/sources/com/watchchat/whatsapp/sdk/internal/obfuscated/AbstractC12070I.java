package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.baidu.p057b.C3582i;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.I */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC12070I {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m66441a(String str) {
        if (str == null) {
            C3582i.m15514a("Name is null");
            return 0;
        }
        if (str.equals("ALLOCATED")) {
            return 1;
        }
        if (str.equals("RETIREMENT_CONTEXT")) {
            return 2;
        }
        if (str.equals("STOP_PROOF")) {
            return 3;
        }
        if (str.equals("RETIREMENT_SUBMITTED")) {
            return 4;
        }
        if (str.equals("RETIREMENT_COMMITTED")) {
            return 5;
        }
        if (str.equals("CLAIM_CONTEXT")) {
            return 6;
        }
        if (str.equals("CLAIM_SUBMITTED")) {
            return 7;
        }
        if (str.equals("BUSINESS_COMMITTED")) {
            return 8;
        }
        if (str.equals("INSTALLED")) {
            return 9;
        }
        C16412h0.m82600a("No enum constant com.watchchat.whatsapp.sdk.IndependentAuthorizationJournal.Stage.".concat(str));
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m66442a(int i10) {
        switch (i10) {
            case 1:
                return "ALLOCATED";
            case 2:
                return "RETIREMENT_CONTEXT";
            case 3:
                return "STOP_PROOF";
            case 4:
                return "RETIREMENT_SUBMITTED";
            case 5:
                return "RETIREMENT_COMMITTED";
            case 6:
                return "CLAIM_CONTEXT";
            case 7:
                return "CLAIM_SUBMITTED";
            case 8:
                return "BUSINESS_COMMITTED";
            case 9:
                return "INSTALLED";
            default:
                throw null;
        }
    }
}
