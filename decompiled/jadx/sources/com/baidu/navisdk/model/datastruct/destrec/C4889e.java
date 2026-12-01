package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.DestItems;
import com.google.protobuf.micro.ByteStringMicro;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4889e {

    /* JADX INFO: renamed from: e */
    public static final a f23243e = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f23244a;

    /* JADX INFO: renamed from: b */
    public final String f23245b;

    /* JADX INFO: renamed from: c */
    public final String f23246c;

    /* JADX INFO: renamed from: d */
    public final C4890f f23247d;

    public C4889e(int i10, String str, String str2, C4890f c4890f) {
        str.getClass();
        this.f23244a = i10;
        this.f23245b = str;
        this.f23246c = str2;
        this.f23247d = c4890f;
    }

    public String toString() {
        return "DestRecElementData(summaryText='" + this.f23246c + "', text='" + this.f23245b + "', pattern=" + this.f23244a + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4889e m22288a(DestItems destItems) {
            if (destItems == null) {
                return null;
            }
            ByteStringMicro tagText = destItems.getTagText();
            String stringUtf8 = tagText != null ? tagText.toStringUtf8() : null;
            ByteStringMicro summaryText = destItems.getSummaryText();
            String stringUtf9 = summaryText != null ? summaryText.toStringUtf8() : null;
            C4890f c4890fM22291a = C4890f.f23248c.m22291a(destItems.getJumpInfo());
            if (stringUtf8 == null || stringUtf8.length() == 0) {
                return null;
            }
            return new C4889e(destItems.getTextType(), stringUtf8, stringUtf9, c4890fM22291a);
        }

        private a() {
        }
    }

    public /* synthetic */ C4889e(int i10, String str, String str2, C4890f c4890f, int i11, C15509j c15509j) {
        this(i10, str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : c4890f);
    }
}
