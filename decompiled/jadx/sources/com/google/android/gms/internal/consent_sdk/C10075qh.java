package com.google.android.gms.internal.consent_sdk;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.qh */
/* JADX INFO: loaded from: classes4.dex */
public final class C10075qh extends C10175vh {
    public C10075qh() {
        super(null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.C10175vh
    /* JADX INFO: renamed from: a */
    public final void mo59299a() {
        if (!m59419l()) {
            for (int i10 = 0; i10 < m59415c(); i10++) {
                Map.Entry entryM59418i = m59418i(i10);
                if (((InterfaceC10073qf) ((C10095rh) entryM59418i).m59340a()).mo59291i()) {
                    entryM59418i.setValue(Collections.unmodifiableList((List) entryM59418i.getValue()));
                }
            }
            for (Map.Entry entry : m59416d()) {
                if (((InterfaceC10073qf) entry.getKey()).mo59291i()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo59299a();
    }
}
