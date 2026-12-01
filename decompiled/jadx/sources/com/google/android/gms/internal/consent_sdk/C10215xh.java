package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.xh */
/* JADX INFO: loaded from: classes4.dex */
public final class C10215xh {
    /* JADX INFO: renamed from: a */
    public static String m59455a(AbstractC10192we abstractC10192we) {
        StringBuilder sb2 = new StringBuilder(abstractC10192we.mo59323h());
        for (int i10 = 0; i10 < abstractC10192we.mo59323h(); i10++) {
            byte bMo59321e = abstractC10192we.mo59321e(i10);
            if (bMo59321e == 34) {
                sb2.append("\\\"");
            } else if (bMo59321e == 39) {
                sb2.append("\\'");
            } else if (bMo59321e != 92) {
                switch (bMo59321e) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo59321e < 32 || bMo59321e > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo59321e >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo59321e >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo59321e & 7) + 48));
                        } else {
                            sb2.append((char) bMo59321e);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
