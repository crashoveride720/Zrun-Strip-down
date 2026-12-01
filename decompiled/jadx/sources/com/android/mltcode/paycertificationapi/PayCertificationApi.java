package com.android.mltcode.paycertificationapi;

import android.content.Context;
import androidx.annotation.Keep;
import com.android.mltcode.paycertification.call.IQueryDevicesListener;
import com.android.mltcode.paycertification.call.VerificationListener;
import com.android.mltcode.paycertification.entitys.BodyQuerySn;
import p776z7.C21096l;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class PayCertificationApi {
    public static void distributionData(byte[] bArr, VerificationListener verificationListener) {
        C21096l.m98522e().m98547x(bArr, verificationListener);
    }

    public static void init(Context context, String str, IWrite iWrite) {
        if (iWrite == null || context == null) {
            return;
        }
        C21096l.m98522e().m98543o(context, str, iWrite);
    }

    public static void querySnByMac(BodyQuerySn bodyQuerySn, IQueryDevicesListener iQueryDevicesListener) {
        C21096l.m98522e().m98539i(bodyQuerySn, iQueryDevicesListener);
    }
}
