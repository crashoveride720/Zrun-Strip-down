package p585ql;

import com.zijun.zrun.model.NotDisturbModel;
import com.zijun.zrun.model.SedentaryModel;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: ql.y */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17776y {

    /* JADX INFO: renamed from: ql.y$a */
    public static final class a extends AbstractC17776y {

        /* JADX INFO: renamed from: a */
        public static final a f91513a = new a();

        public a() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -677535661;
        }

        public String toString() {
            return "AIConfigUpdated";
        }
    }

    /* JADX INFO: renamed from: ql.y$b */
    public static final class b extends AbstractC17776y {

        /* JADX INFO: renamed from: a */
        public final NotDisturbModel f91514a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(NotDisturbModel notDisturbModel) {
            super(null);
            notDisturbModel.getClass();
            this.f91514a = notDisturbModel;
        }

        /* JADX INFO: renamed from: a */
        public final NotDisturbModel m86986a() {
            return this.f91514a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C15526s.m79938b(this.f91514a, ((b) obj).f91514a);
        }

        public int hashCode() {
            return this.f91514a.hashCode();
        }

        public String toString() {
            return "Disturb(data=" + this.f91514a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.y$c */
    public static final class c extends AbstractC17776y {

        /* JADX INFO: renamed from: a */
        public final boolean f91515a;

        public c(boolean z10) {
            super(null);
            this.f91515a = z10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m86987a() {
            return this.f91515a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f91515a == ((c) obj).f91515a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f91515a);
        }

        public String toString() {
            return "DrinkSwitch(isOpen=" + this.f91515a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.y$d */
    public static final class d extends AbstractC17776y {

        /* JADX INFO: renamed from: a */
        public final SedentaryModel f91516a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(SedentaryModel sedentaryModel) {
            super(null);
            sedentaryModel.getClass();
            this.f91516a = sedentaryModel;
        }

        /* JADX INFO: renamed from: a */
        public final SedentaryModel m86988a() {
            return this.f91516a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C15526s.m79938b(this.f91516a, ((d) obj).f91516a);
        }

        public int hashCode() {
            return this.f91516a.hashCode();
        }

        public String toString() {
            return "SedentaryRemind(data=" + this.f91516a + ")";
        }
    }

    /* JADX INFO: renamed from: ql.y$e */
    public static final class e extends AbstractC17776y {

        /* JADX INFO: renamed from: a */
        public static final e f91517a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return -1158237775;
        }

        public String toString() {
            return "WeChatSdkSelected";
        }
    }

    public /* synthetic */ AbstractC17776y(C15509j c15509j) {
        this();
    }

    public AbstractC17776y() {
    }
}
