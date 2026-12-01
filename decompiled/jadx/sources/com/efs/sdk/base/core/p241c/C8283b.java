package com.efs.sdk.base.core.p241c;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.secure.C8322a;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* JADX INFO: renamed from: com.efs.sdk.base.core.c.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8283b implements ILogEncryptAction {
    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] decrypt(String str, byte[] bArr) {
        try {
            return C8322a.m44072a(bArr, str);
        } catch (Exception e10) {
            Log.m44026e("efs.base", "aes decrypt error", e10);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final byte[] encrypt(String str, byte[] bArr) {
        try {
            return C8322a.m44074b(bArr, str);
        } catch (Exception e10) {
            Log.m44026e("efs.base", "aes encrypt error", e10);
            return null;
        }
    }

    @Override // com.efs.sdk.base.processor.action.ILogEncryptAction
    public final int getDeVal() {
        return 2;
    }
}
