package com.baidu.navisdk.jni.model;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class TrajectoryRecordConfig {
    private final boolean enableEnergyPromoteEvent;
    private final String extraJson;
    private final int fromType;
    private final boolean isCarRecodingFromCloud;
    private final String startPointName;
    private final String userId;
    private final String uuid;

    public /* synthetic */ TrajectoryRecordConfig(String str, String str2, String str3, int i10, boolean z10, String str4, boolean z11, int i11, C15509j c15509j) {
        this(str, str2, str3, i10, (i11 & 16) != 0 ? false : z10, (i11 & 32) != 0 ? "" : str4, (i11 & 64) != 0 ? false : z11);
    }

    public static /* synthetic */ TrajectoryRecordConfig copy$default(TrajectoryRecordConfig trajectoryRecordConfig, String str, String str2, String str3, int i10, boolean z10, String str4, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = trajectoryRecordConfig.uuid;
        }
        if ((i11 & 2) != 0) {
            str2 = trajectoryRecordConfig.userId;
        }
        if ((i11 & 4) != 0) {
            str3 = trajectoryRecordConfig.startPointName;
        }
        if ((i11 & 8) != 0) {
            i10 = trajectoryRecordConfig.fromType;
        }
        if ((i11 & 16) != 0) {
            z10 = trajectoryRecordConfig.enableEnergyPromoteEvent;
        }
        if ((i11 & 32) != 0) {
            str4 = trajectoryRecordConfig.extraJson;
        }
        if ((i11 & 64) != 0) {
            z11 = trajectoryRecordConfig.isCarRecodingFromCloud;
        }
        String str5 = str4;
        boolean z12 = z11;
        boolean z13 = z10;
        String str6 = str3;
        return trajectoryRecordConfig.copy(str, str2, str6, i10, z13, str5, z12);
    }

    public final String component1() {
        return this.uuid;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.startPointName;
    }

    public final int component4() {
        return this.fromType;
    }

    public final boolean component5() {
        return this.enableEnergyPromoteEvent;
    }

    public final String component6() {
        return this.extraJson;
    }

    public final boolean component7() {
        return this.isCarRecodingFromCloud;
    }

    public final TrajectoryRecordConfig copy(String str, String str2, String str3, int i10, boolean z10, String str4, boolean z11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new TrajectoryRecordConfig(str, str2, str3, i10, z10, str4, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrajectoryRecordConfig)) {
            return false;
        }
        TrajectoryRecordConfig trajectoryRecordConfig = (TrajectoryRecordConfig) obj;
        return C15526s.m79938b(this.uuid, trajectoryRecordConfig.uuid) && C15526s.m79938b(this.userId, trajectoryRecordConfig.userId) && C15526s.m79938b(this.startPointName, trajectoryRecordConfig.startPointName) && this.fromType == trajectoryRecordConfig.fromType && this.enableEnergyPromoteEvent == trajectoryRecordConfig.enableEnergyPromoteEvent && C15526s.m79938b(this.extraJson, trajectoryRecordConfig.extraJson) && this.isCarRecodingFromCloud == trajectoryRecordConfig.isCarRecodingFromCloud;
    }

    public final boolean getEnableEnergyPromoteEvent() {
        return this.enableEnergyPromoteEvent;
    }

    public final String getExtraJson() {
        return this.extraJson;
    }

    public final int getFromType() {
        return this.fromType;
    }

    public final String getStartPointName() {
        return this.startPointName;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUuid() {
        return this.uuid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((this.uuid.hashCode() * 31) + this.userId.hashCode()) * 31) + this.startPointName.hashCode()) * 31) + Integer.hashCode(this.fromType)) * 31;
        boolean z10 = this.enableEnergyPromoteEvent;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iHashCode2 = (((iHashCode + r10) * 31) + this.extraJson.hashCode()) * 31;
        boolean z11 = this.isCarRecodingFromCloud;
        return iHashCode2 + (z11 ? 1 : z11);
    }

    public final boolean isCarRecodingFromCloud() {
        return this.isCarRecodingFromCloud;
    }

    public String toString() {
        return "TrajectoryRecordConfig(uuid=" + this.uuid + ", userId=" + this.userId + ", startPointName=" + this.startPointName + ", fromType=" + this.fromType + ", enableEnergyPromoteEvent=" + this.enableEnergyPromoteEvent + ", extraJson=" + this.extraJson + ", isCarRecodingFromCloud=" + this.isCarRecodingFromCloud + ')';
    }

    public TrajectoryRecordConfig(String str, String str2, String str3, int i10, boolean z10, String str4, boolean z11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.uuid = str;
        this.userId = str2;
        this.startPointName = str3;
        this.fromType = i10;
        this.enableEnergyPromoteEvent = z10;
        this.extraJson = str4;
        this.isCarRecodingFromCloud = z11;
    }
}
