package p046c8;

import com.baidu.p055ar.util.SystemInfoUtil;
import p030b8.AbstractC1545a;
import p030b8.InterfaceC1548d;

/* JADX INFO: renamed from: c8.d */
/* JADX INFO: loaded from: classes.dex */
public class C2153d implements InterfaceC1548d {
    @Override // p030b8.InterfaceC1548d
    /* JADX INFO: renamed from: a */
    public String mo8161a(StackTraceElement stackTraceElement) {
        return "";
    }

    @Override // p030b8.InterfaceC1548d
    /* JADX INFO: renamed from: b */
    public String mo8162b(StackTraceElement stackTraceElement, boolean z10, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(stackTraceElement.getClassName());
        sb2.append(".");
        sb2.append(stackTraceElement.getMethodName());
        if (stackTraceElement.isNativeMethod()) {
            sb2.append(m9147d());
        } else if (stackTraceElement.getFileName() == null || stackTraceElement.getFileName().length() <= 0) {
            sb2.append(m9148e());
        } else {
            sb2.append("(");
            sb2.append(stackTraceElement.getFileName());
            if (stackTraceElement.getLineNumber() >= 0) {
                sb2.append(SystemInfoUtil.COLON);
                sb2.append(stackTraceElement.getLineNumber());
            }
            sb2.append(")");
        }
        if (z11) {
            sb2.append(mo8163c(stackTraceElement));
        }
        return sb2.toString();
    }

    @Override // p030b8.InterfaceC1548d
    /* JADX INFO: renamed from: c */
    public String mo8163c(StackTraceElement stackTraceElement) {
        StringBuilder sb2 = new StringBuilder();
        String className = stackTraceElement.getClassName();
        Class<?> clsMo8159a = C2150a.f9798b.mo8159a(className);
        if (clsMo8159a != null) {
            sb2.append(AbstractC1545a.m8154m(AbstractC1545a.m8153l(clsMo8159a), AbstractC1545a.m8158q(C2150a.f9797a, clsMo8159a, AbstractC1545a.m8155n(className))));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public String m9147d() {
        return "(Native Method)";
    }

    /* JADX INFO: renamed from: e */
    public String m9148e() {
        return "(Unknown Source)";
    }
}
