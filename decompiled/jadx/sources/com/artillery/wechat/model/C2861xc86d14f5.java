package com.artillery.wechat.model;

import java.util.Arrays;
import np.InterfaceC16580a0;

/* JADX INFO: renamed from: com.artillery.wechat.model.QueryQRResult$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0 */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class C2861xc86d14f5 implements InterfaceC16580a0 {
    private final /* synthetic */ String[] names;

    public C2861xc86d14f5(String[] strArr) {
        strArr.getClass();
        this.names = strArr;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        return InterfaceC16580a0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return (obj instanceof InterfaceC16580a0) && Arrays.equals(names(), ((InterfaceC16580a0) obj).names());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return Arrays.hashCode(this.names) ^ 397397176;
    }

    @Override // np.InterfaceC16580a0
    public final /* synthetic */ String[] names() {
        return this.names;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@kotlinx.serialization.json.JsonNames(names=" + Arrays.toString(this.names) + ")";
    }
}
