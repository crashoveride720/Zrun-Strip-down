package p409j8;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: j8.x */
/* JADX INFO: loaded from: classes3.dex */
public class C14802x {

    /* JADX INFO: renamed from: a */
    public static final String f80567a = System.getProperty("line.separator");

    /* JADX INFO: renamed from: a */
    public static String m76720a(Throwable th2) {
        List<String> listM76721b;
        ArrayList arrayList = new ArrayList();
        while (th2 != null && !arrayList.contains(th2)) {
            arrayList.add(th2);
            th2 = th2.getCause();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        int i10 = size - 1;
        List<String> listM76721b2 = m76721b((Throwable) arrayList.get(i10));
        while (true) {
            int i11 = size - 1;
            if (i11 < 0) {
                break;
            }
            if (i11 != 0) {
                listM76721b = m76721b((Throwable) arrayList.get(size - 2));
                m76722c(listM76721b2, listM76721b);
            } else {
                listM76721b = listM76721b2;
            }
            if (i11 == i10) {
                arrayList2.add(((Throwable) arrayList.get(i11)).toString());
            } else {
                arrayList2.add(" Caused by: " + ((Throwable) arrayList.get(i11)).toString());
            }
            arrayList2.addAll(listM76721b2);
            listM76721b2 = listM76721b;
            size = i11;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(f80567a);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m76721b(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        StringTokenizer stringTokenizer = new StringTokenizer(stringWriter.toString(), f80567a);
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf("at");
            if (iIndexOf != -1 && strNextToken.substring(0, iIndexOf).trim().isEmpty()) {
                arrayList.add(strNextToken);
                z10 = true;
            } else if (z10) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static void m76722c(List<String> list, List<String> list2) {
        int size = list.size() - 1;
        for (int size2 = list2.size() - 1; size >= 0 && size2 >= 0; size2--) {
            if (list.get(size).equals(list2.get(size2))) {
                list.remove(size);
            }
            size--;
        }
    }
}
