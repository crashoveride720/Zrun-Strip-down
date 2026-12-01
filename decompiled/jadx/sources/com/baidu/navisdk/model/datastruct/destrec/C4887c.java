package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.RectBoard;
import com.google.protobuf.micro.ByteStringMicro;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4887c {

    /* JADX INFO: renamed from: f */
    public static final a f23227f = new a(null);

    /* JADX INFO: renamed from: a */
    private final ArrayList<C4889e> f23228a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private int f23229b;

    /* JADX INFO: renamed from: c */
    private String f23230c;

    /* JADX INFO: renamed from: d */
    private C4890f f23231d;

    /* JADX INFO: renamed from: e */
    private int f23232e;

    /* JADX INFO: renamed from: a */
    public final int m22262a() {
        return this.f23229b;
    }

    /* JADX INFO: renamed from: b */
    public final C4890f m22266b() {
        return this.f23231d;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<C4889e> m22268c() {
        return this.f23228a;
    }

    /* JADX INFO: renamed from: d */
    public final String m22269d() {
        return this.f23230c;
    }

    /* JADX INFO: renamed from: e */
    public final int m22270e() {
        return this.f23232e;
    }

    public String toString() {
        return "DestRecBoardData(panelElementList=" + this.f23228a + ", boardColor=" + this.f23229b + ", recUid=" + this.f23230c + ", jumpInfo=" + this.f23231d + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4887c m22271a(RectBoard rectBoard) {
            if (rectBoard == null) {
                return null;
            }
            C4887c c4887c = new C4887c();
            c4887c.m22263a(rectBoard.getBoardColor());
            ByteStringMicro recUid = rectBoard.getRecUid();
            c4887c.m22265a(recUid != null ? recUid.toStringUtf8() : null);
            c4887c.m22264a(C4890f.f23248c.m22291a(rectBoard.getJumpInfo()));
            c4887c.m22267b(rectBoard.getBoardStatistic());
            int destItemsCount = rectBoard.getDestItemsCount();
            for (int i10 = 0; i10 < destItemsCount; i10++) {
                C4889e c4889eM22288a = C4889e.f23243e.m22288a(rectBoard.getDestItems(i10));
                if (c4889eM22288a != null) {
                    c4887c.m22268c().add(c4889eM22288a);
                }
            }
            return c4887c;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22263a(int i10) {
        this.f23229b = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m22267b(int i10) {
        this.f23232e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22265a(String str) {
        this.f23230c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m22264a(C4890f c4890f) {
        this.f23231d = c4890f;
    }
}
