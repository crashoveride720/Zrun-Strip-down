package cm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.l0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2273l0 {

    /* JADX INFO: renamed from: a */
    public final String f10205a;

    /* JADX INFO: renamed from: cm.l0$a */
    public static final class a extends AbstractC2273l0 {

        /* JADX INFO: renamed from: b */
        public static final a f10206b = new a();

        public a() {
            super("定位请求已在进行中", null);
        }
    }

    /* JADX INFO: renamed from: cm.l0$b */
    public static final class b extends AbstractC2273l0 {

        /* JADX INFO: renamed from: b */
        public static final b f10207b = new b();

        public b() {
            super("没有可用的定位服务", null);
        }
    }

    /* JADX INFO: renamed from: cm.l0$c */
    public static final class c extends AbstractC2273l0 {

        /* JADX INFO: renamed from: b */
        public static final c f10208b = new c();

        public c() {
            super("缺少定位权限", null);
        }
    }

    /* JADX INFO: renamed from: cm.l0$d */
    public static final class d extends AbstractC2273l0 {

        /* JADX INFO: renamed from: b */
        public static final d f10209b = new d();

        public d() {
            super("定位超时", null);
        }
    }

    /* JADX INFO: renamed from: cm.l0$e */
    public static final class e extends AbstractC2273l0 {

        /* JADX INFO: renamed from: b */
        public final String f10210b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(str, null);
            str.getClass();
            this.f10210b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m9505a() {
            return this.f10210b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && C15526s.m79938b(this.f10210b, ((e) obj).f10210b);
        }

        public int hashCode() {
            return this.f10210b.hashCode();
        }

        public String toString() {
            return "Unknown(raw=" + this.f10210b + ")";
        }
    }

    public AbstractC2273l0(String str) {
        this.f10205a = str;
    }

    public /* synthetic */ AbstractC2273l0(String str, C15509j c15509j) {
        this(str);
    }
}
