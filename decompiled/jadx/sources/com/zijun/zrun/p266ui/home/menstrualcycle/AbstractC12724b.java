package com.zijun.zrun.p266ui.home.menstrualcycle;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12724b {

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.b$a */
    public static final class a extends AbstractC12724b {

        /* JADX INFO: renamed from: a */
        public static final a f71886a = new a();

        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.b$b */
    public static final class b extends AbstractC12724b {

        /* JADX INFO: renamed from: a */
        public final String f71887a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            str.getClass();
            this.f71887a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m68859a() {
            return this.f71887a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f71887a, ((b) obj).f71887a);
        }

        public int hashCode() {
            return this.f71887a.hashCode();
        }

        public String toString() {
            return "ShowError(message=" + this.f71887a + ")";
        }
    }

    public /* synthetic */ AbstractC12724b(C15509j c15509j) {
        this();
    }

    public AbstractC12724b() {
    }
}
