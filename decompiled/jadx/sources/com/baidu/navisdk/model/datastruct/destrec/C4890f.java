package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.JumpInfo;
import com.google.protobuf.micro.ByteStringMicro;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4890f {

    /* JADX INFO: renamed from: c */
    public static final a f23248c = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f23249a;

    /* JADX INFO: renamed from: b */
    private final String f23250b;

    public C4890f(int i10, String str) {
        this.f23249a = i10;
        this.f23250b = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m22289a() {
        return this.f23250b;
    }

    /* JADX INFO: renamed from: b */
    public final int m22290b() {
        return this.f23249a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4890f)) {
            return false;
        }
        C4890f c4890f = (C4890f) obj;
        return this.f23249a == c4890f.f23249a && C15526s.m79938b(this.f23250b, c4890f.f23250b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f23249a) * 31;
        String str = this.f23250b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "DestRecJumpInfo(type=" + this.f23249a + ", content=" + this.f23250b + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4890f m22291a(JumpInfo jumpInfo) {
            if (jumpInfo == null) {
                return null;
            }
            int jumpType = jumpInfo.getJumpType();
            ByteStringMicro jumpContent = jumpInfo.getJumpContent();
            return new C4890f(jumpType, jumpContent != null ? jumpContent.toStringUtf8() : null);
        }

        private a() {
        }
    }
}
