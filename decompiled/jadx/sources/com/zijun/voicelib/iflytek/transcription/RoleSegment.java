package com.zijun.voicelib.iflytek.transcription;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
public final class RoleSegment {
    private final String roleId;
    private final List<TranscriptionSegment> segments;
    private final String track;

    public /* synthetic */ RoleSegment(String str, String str2, List list, int i10, C15509j c15509j) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? C20803r.m97725l() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoleSegment copy$default(RoleSegment roleSegment, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = roleSegment.roleId;
        }
        if ((i10 & 2) != 0) {
            str2 = roleSegment.track;
        }
        if ((i10 & 4) != 0) {
            list = roleSegment.segments;
        }
        return roleSegment.copy(str, str2, list);
    }

    public final String component1() {
        return this.roleId;
    }

    public final String component2() {
        return this.track;
    }

    public final List<TranscriptionSegment> component3() {
        return this.segments;
    }

    public final RoleSegment copy(String str, String str2, List<TranscriptionSegment> list) {
        str.getClass();
        list.getClass();
        return new RoleSegment(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoleSegment)) {
            return false;
        }
        RoleSegment roleSegment = (RoleSegment) obj;
        return C15526s.m79938b(this.roleId, roleSegment.roleId) && C15526s.m79938b(this.track, roleSegment.track) && C15526s.m79938b(this.segments, roleSegment.segments);
    }

    public final String getRoleId() {
        return this.roleId;
    }

    public final List<TranscriptionSegment> getSegments() {
        return this.segments;
    }

    public final String getTrack() {
        return this.track;
    }

    public int hashCode() {
        int iHashCode = this.roleId.hashCode() * 31;
        String str = this.track;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.segments.hashCode();
    }

    public String toString() {
        return "RoleSegment(roleId=" + this.roleId + ", track=" + this.track + ", segments=" + this.segments + ")";
    }

    public RoleSegment(String str, String str2, List<TranscriptionSegment> list) {
        str.getClass();
        list.getClass();
        this.roleId = str;
        this.track = str2;
        this.segments = list;
    }
}
