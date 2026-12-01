package okhttp3.internal.http2;

import androidx.recyclerview.widget.C1167l;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.IOException;
import okhttp3.internal.Util;
import p614rp.C18241o;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p765yn.C20792l;

/* JADX INFO: loaded from: classes5.dex */
public final class Huffman {
    private static final byte[] CODE_BIT_COUNTS;
    private static final Node root;
    public static final Huffman INSTANCE = new Huffman();
    private static final int[] CODES = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    static {
        byte[] bArr = {13, BTConstants.NOTIFY_TYPE_XMLY, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, BTConstants.NOTIFY_TYPE_MEITUAN, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_SPORT_MODE, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_PUSH_DIAL, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, CommandCode.COMMAND_SET_PUSH_DIAL, 20, 22, 20, 20, 22, 22, 22, BTConstants.NOTIFY_TYPE_XMLY, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, BTConstants.NOTIFY_TYPE_MEITUAN, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, 21, 22, BTConstants.NOTIFY_TYPE_XMLY, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, 22, 21, 20, 22, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, 21, BTConstants.NOTIFY_TYPE_XMLY, 22, 22, BTConstants.NOTIFY_TYPE_MEITUAN, 21, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, 21, 21, 22, 21, BTConstants.NOTIFY_TYPE_XMLY, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_XMLY, 20, 22, 22, 22, BTConstants.NOTIFY_TYPE_XMLY, 22, 22, BTConstants.NOTIFY_TYPE_XMLY, 26, 26, 20, 19, 22, BTConstants.NOTIFY_TYPE_XMLY, 22, 25, 26, 26, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 26, BTConstants.NOTIFY_TYPE_MEITUAN, 25, 19, 21, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, BTConstants.NOTIFY_TYPE_MEITUAN, 21, 21, 26, 26, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 20, BTConstants.NOTIFY_TYPE_MEITUAN, 20, 21, 22, 21, 21, BTConstants.NOTIFY_TYPE_XMLY, 22, 22, 25, 25, BTConstants.NOTIFY_TYPE_MEITUAN, BTConstants.NOTIFY_TYPE_MEITUAN, 26, BTConstants.NOTIFY_TYPE_XMLY, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 26, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 26};
        CODE_BIT_COUNTS = bArr;
        root = new Node();
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            INSTANCE.addCode(i10, CODES[i10], CODE_BIT_COUNTS[i10]);
        }
    }

    private Huffman() {
    }

    private final void addCode(int i10, int i11, int i12) {
        Node node = new Node(i10, i12);
        Node node2 = root;
        while (i12 > 8) {
            i12 -= 8;
            int i13 = (i11 >>> i12) & 255;
            Node[] children = node2.getChildren();
            children.getClass();
            Node node3 = children[i13];
            if (node3 == null) {
                node3 = new Node();
                children[i13] = node3;
            }
            node2 = node3;
        }
        int i14 = 8 - i12;
        int i15 = (i11 << i14) & 255;
        Node[] children2 = node2.getChildren();
        children2.getClass();
        C20792l.m97628o(children2, node, i15, (1 << i14) + i15);
    }

    public final void decode(InterfaceC18235l interfaceC18235l, long j10, InterfaceC18233k interfaceC18233k) throws IOException {
        interfaceC18235l.getClass();
        interfaceC18233k.getClass();
        Node node = root;
        int iAnd = 0;
        int terminalBitCount = 0;
        for (long j11 = 0; j11 < j10; j11++) {
            iAnd = (iAnd << 8) | Util.and(interfaceC18235l.readByte(), 255);
            terminalBitCount += 8;
            while (terminalBitCount >= 8) {
                Node[] children = node.getChildren();
                children.getClass();
                node = children[(iAnd >>> (terminalBitCount - 8)) & 255];
                node.getClass();
                if (node.getChildren() == null) {
                    interfaceC18233k.writeByte(node.getSymbol());
                    terminalBitCount -= node.getTerminalBitCount();
                    node = root;
                } else {
                    terminalBitCount -= 8;
                }
            }
        }
        while (terminalBitCount > 0) {
            Node[] children2 = node.getChildren();
            children2.getClass();
            Node node2 = children2[(iAnd << (8 - terminalBitCount)) & 255];
            node2.getClass();
            if (node2.getChildren() != null || node2.getTerminalBitCount() > terminalBitCount) {
                return;
            }
            interfaceC18233k.writeByte(node2.getSymbol());
            terminalBitCount -= node2.getTerminalBitCount();
            node = root;
        }
    }

    public final void encode(C18241o c18241o, InterfaceC18233k interfaceC18233k) throws IOException {
        c18241o.getClass();
        interfaceC18233k.getClass();
        int iM88719F = c18241o.m88719F();
        long j10 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iM88719F; i11++) {
            int iAnd = Util.and(c18241o.m88730f(i11), 255);
            int i12 = CODES[iAnd];
            byte b10 = CODE_BIT_COUNTS[iAnd];
            j10 = (j10 << b10) | ((long) i12);
            i10 += b10;
            while (i10 >= 8) {
                i10 -= 8;
                interfaceC18233k.writeByte((int) (j10 >> i10));
            }
        }
        if (i10 > 0) {
            interfaceC18233k.writeByte((int) ((j10 << (8 - i10)) | (255 >>> i10)));
        }
    }

    public final int encodedLength(C18241o c18241o) {
        c18241o.getClass();
        int iM88719F = c18241o.m88719F();
        long j10 = 0;
        for (int i10 = 0; i10 < iM88719F; i10++) {
            j10 += (long) CODE_BIT_COUNTS[Util.and(c18241o.m88730f(i10), 255)];
        }
        return (int) ((j10 + ((long) 7)) >> 3);
    }

    public static final class Node {
        private final Node[] children;
        private final int symbol;
        private final int terminalBitCount;

        public Node(int i10, int i11) {
            this.children = null;
            this.symbol = i10;
            int i12 = i11 & 7;
            this.terminalBitCount = i12 == 0 ? 8 : i12;
        }

        public final Node[] getChildren() {
            return this.children;
        }

        public final int getSymbol() {
            return this.symbol;
        }

        public final int getTerminalBitCount() {
            return this.terminalBitCount;
        }

        public Node() {
            this.children = new Node[256];
            this.symbol = 0;
            this.terminalBitCount = 0;
        }
    }
}
