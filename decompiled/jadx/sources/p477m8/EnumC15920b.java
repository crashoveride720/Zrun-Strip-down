package p477m8;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 m8.b, still in use, count: 1, list:
  (r0v0 m8.b) from 0x001a: SPUT (r0v0 m8.b) m8.b.c m8.b
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: m8.b */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15920b {
    PREFER_ARGB_8888,
    PREFER_RGB_565;


    /* JADX INFO: renamed from: c */
    public static final EnumC15920b f84413c = new EnumC15920b();

    static {
    }

    public EnumC15920b() {
        super(str, i);
    }

    public static EnumC15920b valueOf(String str) {
        return (EnumC15920b) Enum.valueOf(EnumC15920b.class, str);
    }

    public static EnumC15920b[] values() {
        return (EnumC15920b[]) f84414d.clone();
    }
}
