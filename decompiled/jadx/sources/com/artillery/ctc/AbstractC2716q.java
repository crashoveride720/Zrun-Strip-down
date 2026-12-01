package com.artillery.ctc;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.artillery.ctc.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2716q {

    /* JADX INFO: renamed from: a */
    public final String f12922a;

    /* JADX INFO: renamed from: com.artillery.ctc.q$a */
    public static final class a extends AbstractC2716q {

        /* JADX INFO: renamed from: b */
        public static final a f12923b = new a();

        public a() {
            super("Face_To_Face_Translation", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.q$b */
    public static final class b extends AbstractC2716q {

        /* JADX INFO: renamed from: b */
        public static final b f12924b = new b();

        public b() {
            super("TTS", null);
        }
    }

    public AbstractC2716q(String str) {
        this.f12922a = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m11691a() {
        return this.f12922a;
    }

    public /* synthetic */ AbstractC2716q(String str, C15509j c15509j) {
        this(str);
    }
}
