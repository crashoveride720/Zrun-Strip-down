package com.artillery.ctc;

import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.uitls.Base64Utils;
import com.artillery.ctc.uitls.PathUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p687vo.C19605c;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.artillery.ctc.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2708i {

    /* JADX INFO: renamed from: d */
    public static final b f12386d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i f12387e = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, a.f12391f);

    /* JADX INFO: renamed from: a */
    public KeyResult f12388a;

    /* JADX INFO: renamed from: b */
    public boolean f12389b;

    /* JADX INFO: renamed from: c */
    public boolean f12390c;

    /* JADX INFO: renamed from: com.artillery.ctc.i$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final a f12391f = new a();

        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2708i invoke() {
            return new C2708i(null);
        }
    }

    public C2708i() {
    }

    /* JADX INFO: renamed from: b */
    public final void m11272b(KeyResult keyResult) {
        keyResult.getClass();
        this.f12388a = keyResult;
    }

    /* JADX INFO: renamed from: c */
    public final void m11273c(boolean z10) {
        this.f12390c = z10;
    }

    /* JADX INFO: renamed from: d */
    public final String m11274d() {
        KeyResult keyResultM11276f = m11276f();
        String str = System.currentTimeMillis() + ",android," + keyResultM11276f.getMac() + SystemInfoUtil.COMMA + keyResultM11276f.getChannel();
        Base64Utils.Companion companion = Base64Utils.Companion;
        byte[] bytes = str.getBytes(C19605c.f98122b);
        bytes.getClass();
        return companion.encodeToString(bytes);
    }

    /* JADX INFO: renamed from: e */
    public final void m11275e(boolean z10) {
        this.f12389b = z10;
        AbstractC2713n.d dVarM11526D = AbstractC2713n.m11526D();
        dVarM11526D.m11567d(PathUtils.getExternalAppCachePath());
        dVarM11526D.m11568e(false);
        dVarM11526D.m11569g("ChatApi");
        dVarM11526D.m11566c(3);
        dVarM11526D.m11570h(z10);
    }

    /* JADX INFO: renamed from: f */
    public final KeyResult m11276f() {
        if (m11277g()) {
            return new KeyResult(null, "936ED33CAB3214575FD05078FEC2384D", "4o23zDKn19GyHIFMVoXLmaHkpZnGhMo7", "41587979", "OXTyMyngP8yBkR7X1ovZwrOPEnOoZ89t", "KzPnXSkfxgpxoWZ4VpEoYIqP9fXLWLqO", null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -63, 255, null);
        }
        KeyResult keyResult = this.f12388a;
        if (keyResult != null) {
            return keyResult;
        }
        return new KeyResult(null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 255, null);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11277g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11278h() {
        return this.f12390c;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m11279i() {
        return this.f12389b;
    }

    /* JADX INFO: renamed from: com.artillery.ctc.i$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2708i m11281a() {
            return m11282b();
        }

        /* JADX INFO: renamed from: b */
        public final C2708i m11282b() {
            return (C2708i) C2708i.f12387e.getValue();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2708i(C15509j c15509j) {
        this();
    }
}
