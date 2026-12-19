package com.github.tommyettinger.cringe;

public class ScramblingChecks {
    public static void mainLong(String[] args){
        long idx = 0x31000000000L;
        for (int i = 0; i < 2048; i++) {
            for (int j = 0; j < 0x40000000; j++) {
                if(idx == Scramblers.scramble(idx))
                    System.err.printf("\n\n 0x%016X is a fixed-point.\n\n", idx);
                idx++;
            }
            System.out.print((i+1) + "/2048... ");
        }
        System.out.printf("\n\n\nGot through 0x%XL indices.\n", idx);
    }

    /**
     * Checking the AEMD technique on MX3: 0x130000000000L or 20890720927744 indices without a fixed-point.
     * Over 20 trillion, but nowhere near exhaustive.
     *
     * @param args
     */
    public static void mainLongAEMD(String[] args){
        long idx = 0x130000000000L;
        for (int i = 0; i < 16384; i++) {
            for (int j = 0; j < 0x40000000; j++) {
                if(idx == scramble(idx - 1))
                    System.err.printf("\n\n 0x%016X is a fixed-point.\n\n", idx);
                idx++;
            }
            System.out.print((i+1) + "/16384... ");
        }
        System.out.printf("\n\n\nGot through 0x%XL indices.\n", idx);
    }
    public static long scramble(long x) {
        x ^= x >>> 32;
        x *= 0xBEA225F9EB34556DL;
        x ^= x >>> 29;
        x *= 0xBEA225F9EB34556DL;
        x ^= x >>> 32;
        x *= 0xBEA225F9EB34556DL;
        return x ^ x >>> 29;
    }

    public static int scrambleIntMx3Like(int x) {
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 13;
        return x;
    }

    public static int scrambleIntMx3Alt(int x) {
        x ^= x >>> 15;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 17;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 14;
        return x;
    }

    public static int scrambleIntMx3AltB(int x) {
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0x225F9EB3);
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xBEA225F9);
        x ^= x >>> 13;
        return x;
    }

    public static int scrambleIntMx3AltC(int x) {
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xBEA225F9);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xBEA225F9);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xBEA225F9);
        x ^= x >>> 16;
        return x;
    }

    public static int scrambleIntMx3AltD(int x) {
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xEB34556D);
        x ^= x >>> 16;
        return x;
    }

    public static int scrambleIntMx3AltE(int x) {
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556B);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xEB34556B);
        x ^= x >>> 13;
        x = Compatibility.imul(x, 0xEB34556B);
        x ^= x >>> 16;
        return x;
    }

    public static int scrambleIntMx3AltF(int x) {
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556B);
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556B);
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0xEB34556B);
        x ^= x >>> 16;
        return x;
    }

    public static int scrambleInt(int x) {
        x ^= x >>> 16;
        x = Compatibility.imul(x, 0x236F7153);
        x ^= x >>> 12;
        x = Compatibility.imul(x, 0x33CD8663);
        x ^= x >>> 15;
        x = Compatibility.imul(x, 0x3E06B66B);
        x ^= x >>> 16;
        return x;
    }

    public static int scrambleIntHornLike(int x) {
        x ^= x >>> 16;
        x += x * x | 99999;
        x ^= x >>> 16;
        x += x * x | 99999;
        x ^= x >>> 16;
        return x;
    }

    public static int scrambleIntHornLikeB(int x) {
        x ^= x >>> 16;
        x += x * x | 0x12345;
        x ^= x >>> 16;
        x += x * x | 0x12345;
        x ^= x >>> 16;
        return x;
    }

    /**
     * A 2-round mixer with almost the lowest bias (as measured by hash-prospector) of any 2-round function.
     * Has no fixed-points.
     * <br>
     * {@code exact bias: 0.020228232477912965}
     *
     * @param x any int
     * @return a different int than x
     */
    public static int scrambleIntDoubleQoaRotate(int x) {
        x ^= x >>> 15;
        x += x * x | 2813;
        x ^= (x << 12 | x >>> 20) ^ (x << 19 | x >>> 13);
        x += x * x | 2989;
        x ^= (x << 14 | x >>> 18) ^ (x << 19 | x >>> 13);
        return x;
    }

    /**
     * A 2-round mixer with the lowest bias (as measured by hash-prospector) of any 2-round function.
     * Has one fixed-point, 0x5C853EC1 .
     * <br>
     * {@code exact bias: 0.019965318640376234}
     *
     * @param x any int
     * @return any int
     */
    public static int scrambleIntRandomize5(int x) {
        x ^= x >>> 15;
        x += x * x | 0x2ff3;
        x ^= (x << 12 | x >>> 20) ^ (x << 19 | x >>> 13);
        x += x * x | 0x31a3;
        x ^= (x << 14 | x >>> 18) ^ (x << 19 | x >>> 13);
        return x;
    }

    /**
     * Has one fixed-point, 0x4C475D4D .
     *
     * @param x any int
     * @return any int
     */
    public static int scrambleIntTriple32Inc(int x){
        ++x;
        x = (x ^ x >>> 17) * 0xed5ad4bb;
        x = (x ^ x >>> 11) * 0xac4c1b51;
        x = (x ^ x >>> 15) * 0x31848bab;
        return x ^ x >>> 14;
    }

    /**
     * The randomize1Int(int) method from digital.
     * <br>
     * Has one fixed-point, 0 .
     *
     * @param x any int
     * @return any int
     */
    public static int scrambleIntRandomize1(int x){
        x = (x ^ x >>> 16) * 0x30fcd54d;
        x = (x ^ x >>> 15) * 0xd1ca34d7;
        return x ^ x >>> 15;
    }

    /**
     * The randomize2Int(int) method from digital.
     * <br>
     * Has one fixed-point, 0x5C94D0A1 .
     *
     * @param x any int
     * @return any int
     */
    public static int scrambleIntRandomize2(int x){
        x ^= x >>> 17;
        x += (x * x) | 0x14f3;
        x ^= x >>> 18;
        x += (x * x) | 0x1a1;
        return x ^ x >>> 13;
    }


    public static int badScramble7(int x) {
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 1;
        return x;
    }

    /**
     * This is an involution, which may explain why it doesn't work with AEMD.
     * @param x
     * @return
     */
    public static int badScramble7b(int x) {
        x ^= x >>> 31;
        x = -x;
        x ^= x >>> 31;
        x = -x;
        x ^= x >>> 31;
        x = -x;
        x ^= x >>> 31;
        return x;
    }

    public static int badScramble7c(int x) {
        x ^= x >>> 1;
        x = -x;
        x ^= x >>> 31;
        x = -x;
        x ^= x >>> 1;
        x = -x;
        x ^= x >>> 31;
        return x;
    }

    /**
     * Not an involution, but every one of its component steps is.
     * @param x
     * @return
     */
    public static int badScramble7d(int x) {
        x ^= x >>> 19;
        x = -x;
        x ^= x >>> 31;
        x = -x;
        x ^= x >>> 19;
        x = -x;
        x ^= x >>> 31;
        return x;
    }

    /**
     * Shifts are involutions, but the multiplications aren't (all by 3).
     *
     * @param x
     * @return
     */
    public static int badScramble7e(int x) {
        x ^= x >>> 19;
        x *= 3;
        x ^= x >>> 31;
        x *= 3;
        x ^= x >>> 19;
        x *= 3;
        x ^= x >>> 31;
        return x;
    }

    public static int badScramble7f(int x) {
        x ^= x >>> 19;
        x *= 5;
        x ^= x >>> 31;
        x *= 5;
        x ^= x >>> 19;
        x *= 5;
        x ^= x >>> 31;
        return x;
    }

    public static int badScramble5(int x) {
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 1;
        return x;
    }

    /**
     * Uses three different shift amounts, but always multiplies by 3.
     *
     * @param x
     * @return
     */
    public static int badScramble5b(int x) {
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 2;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 3;
        return x;
    }

    public static int leaScramble(int x) {
        x ^= x >>> 16;
        x *= 0xb09322e3;
        x ^= x >>> 16;
        x *= 0xb09322e3;
        x ^= x >>> 16;
        return x;
    }

    public static int badScramble3(int x) {
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 1;
        return x;
    }

    public static int badScramble3b(int x) {
        x ^= x >>> 1;
        x = Compatibility.imul(x, 3);
        x ^= x >>> 3;
        return x;
    }

    /**
     * 0x8329E33B is a fixed-point for a=1.
     * 0x17FD53DC is a fixed-point for a=2.
     * 0xDAC33353 is a fixed-point for a=2.
     * 0x37B8EFA7 is a fixed-point for a=4.
     * 0x976BF754 is a fixed-point for a=4.
     * 0xE4F04311 is a fixed-point for a=4.
     * 0x4428DE41 is a fixed-point for a=5.
     * 0x45AE2C1B is a fixed-point for a=5.
     * 0x8B3C89E3 is a fixed-point for a=6.
     * 0xA152A2DF is a fixed-point for a=7.
     * 0xFDEEACEC is a fixed-point for a=7.
     * 0x05DC4BBB is a fixed-point for a=12.
     * 0x29A00EC3 is a fixed-point for a=12.
     * 0x10E6F189 is a fixed-point for a=13.
     * @param args ignored
     */
    public static void mainAdding(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == scrambleInt(idx + a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * 0xD43A4C34 is a fixed-point for a=2.
     * 0x9384DF05 is a fixed-point for a=4.
     * 0x681470DC is a fixed-point for a=5.
     * 0x00ED5055 is a fixed-point for a=6.
     * 0x8C7BDA61 is a fixed-point for a=7.
     * 0x813DE4A9 is a fixed-point for a=11.
     * 0xFE70814B is a fixed-point for a=13.
     * 0x7E7264C5 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainMinus(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == scrambleInt(idx - a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * 0xEF301BF2 is a fixed-point for a=1.
     * 0x757F9AF1 is a fixed-point for a=3.
     * 0x2A9A344C is a fixed-point for a=4.
     * 0x7C6962A7 is a fixed-point for a=4.
     * 0xA5942275 is a fixed-point for a=7.
     * 0xAC82C53C is a fixed-point for a=7.
     * 0x34F36FAB is a fixed-point for a=9.
     * 0xFDFC851A is a fixed-point for a=10.
     * 0x78C5789A is a fixed-point for a=13.
     * 0x9B1DE494 is a fixed-point for a=13.
     * 0x66940A6F is a fixed-point for a=14.
     * 0x823A2A83 is a fixed-point for a=14.
     *
     * @param args
     */
    public static void mainReverseMinus(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == scrambleInt(a - idx))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Testing the xor-encrypt-xor system with the same xor value on both sides:
     * 0x00000001 is a fixed-point for a=1.
     * 0x54F4B636 is a fixed-point for a=1.
     * 0xA26E8047 is a fixed-point for a=1.
     * 0x00000002 is a fixed-point for a=2.
     * 0x54F4B635 is a fixed-point for a=2.
     * 0xA26E8044 is a fixed-point for a=2.
     * 0x00000003 is a fixed-point for a=3.
     * 0x54F4B634 is a fixed-point for a=3.
     * 0xA26E8045 is a fixed-point for a=3.
     * 0x00000004 is a fixed-point for a=4.
     * 0x54F4B633 is a fixed-point for a=4.
     * 0xA26E8042 is a fixed-point for a=4.
     * 0x00000005 is a fixed-point for a=5.
     * 0x54F4B632 is a fixed-point for a=5.
     * 0xA26E8043 is a fixed-point for a=5.
     * 0x00000006 is a fixed-point for a=6.
     * 0x54F4B631 is a fixed-point for a=6.
     * 0xA26E8040 is a fixed-point for a=6.
     * 0x00000007 is a fixed-point for a=7.
     * 0x54F4B630 is a fixed-point for a=7.
     * 0xA26E8041 is a fixed-point for a=7.
     * 0x00000008 is a fixed-point for a=8.
     * 0x54F4B63F is a fixed-point for a=8.
     * 0xA26E804E is a fixed-point for a=8.
     * 0x00000009 is a fixed-point for a=9.
     * 0x54F4B63E is a fixed-point for a=9.
     * 0xA26E804F is a fixed-point for a=9.
     * 0x0000000A is a fixed-point for a=10.
     * 0x54F4B63D is a fixed-point for a=10.
     * 0xA26E804C is a fixed-point for a=10.
     * 0x0000000B is a fixed-point for a=11.
     * 0x54F4B63C is a fixed-point for a=11.
     * 0xA26E804D is a fixed-point for a=11.
     * 0x0000000C is a fixed-point for a=12.
     * 0x54F4B63B is a fixed-point for a=12.
     * 0xA26E804A is a fixed-point for a=12.
     * 0x0000000D is a fixed-point for a=13.
     * 0x54F4B63A is a fixed-point for a=13.
     * 0xA26E804B is a fixed-point for a=13.
     * 0x0000000E is a fixed-point for a=14.
     * 0x54F4B639 is a fixed-point for a=14.
     * 0xA26E8048 is a fixed-point for a=14.
     * 0x0000000F is a fixed-point for a=15.
     * 0x54F4B638 is a fixed-point for a=15.
     * 0xA26E8049 is a fixed-point for a=15.
     * <br>
     * Exactly 3 fixed-points for each, with patterns for each!
     *
     * @param args
     */
    public static void mainXEX(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx ^ a) ^ a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Add-encrypt-add has fewer and less-predictable fixed-points than XEX.
     * Some values for {@code a} have no fixed-points.
     * <br>
     * 0x17FD53DD is a fixed-point for a=1.
     * 0xDAC33354 is a fixed-point for a=1.
     * 0x37B8EFA9 is a fixed-point for a=2.
     * 0x976BF756 is a fixed-point for a=2.
     * 0xE4F04313 is a fixed-point for a=2.
     * 0x8B3C89E6 is a fixed-point for a=3.
     * 0x05DC4BC1 is a fixed-point for a=6.
     * 0x29A00EC9 is a fixed-point for a=6.
     * 0x61C43937 is a fixed-point for a=8.
     * 0x44394305 is a fixed-point for a=10.
     * 0xB9B81C49 is a fixed-point for a=10.
     * 0xD401EE73 is a fixed-point for a=10.
     * 0x792F1D68 is a fixed-point for a=12.
     * 0xE753463C is a fixed-point for a=12.
     * 0x79248A69 is a fixed-point for a=13.
     * 0x8A06FD30 is a fixed-point for a=13.
     *
     * @param args
     */
    public static void mainAEA(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx + a) + a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Add-encrypt-minus (not calling it subtract, since the acronym would be AES) has similar traits to XEX.
     * <br>
     * 0x54F4B636 is a fixed-point for a=1.
     * 0xA26E8045 is a fixed-point for a=1.
     * 0xFFFFFFFF is a fixed-point for a=1.
     * 0x54F4B635 is a fixed-point for a=2.
     * 0xA26E8044 is a fixed-point for a=2.
     * 0xFFFFFFFE is a fixed-point for a=2.
     * 0x54F4B634 is a fixed-point for a=3.
     * 0xA26E8043 is a fixed-point for a=3.
     * 0xFFFFFFFD is a fixed-point for a=3.
     * 0x54F4B633 is a fixed-point for a=4.
     * 0xA26E8042 is a fixed-point for a=4.
     * 0xFFFFFFFC is a fixed-point for a=4.
     * 0x54F4B632 is a fixed-point for a=5.
     * 0xA26E8041 is a fixed-point for a=5.
     * 0xFFFFFFFB is a fixed-point for a=5.
     * 0x54F4B631 is a fixed-point for a=6.
     * 0xA26E8040 is a fixed-point for a=6.
     * 0xFFFFFFFA is a fixed-point for a=6.
     * 0x54F4B630 is a fixed-point for a=7.
     * 0xA26E803F is a fixed-point for a=7.
     * 0xFFFFFFF9 is a fixed-point for a=7.
     * 0x54F4B62F is a fixed-point for a=8.
     * 0xA26E803E is a fixed-point for a=8.
     * 0xFFFFFFF8 is a fixed-point for a=8.
     * 0x54F4B62E is a fixed-point for a=9.
     * 0xA26E803D is a fixed-point for a=9.
     * 0xFFFFFFF7 is a fixed-point for a=9.
     * 0x54F4B62D is a fixed-point for a=10.
     * 0xA26E803C is a fixed-point for a=10.
     * 0xFFFFFFF6 is a fixed-point for a=10.
     * 0x54F4B62C is a fixed-point for a=11.
     * 0xA26E803B is a fixed-point for a=11.
     * 0xFFFFFFF5 is a fixed-point for a=11.
     * 0x54F4B62B is a fixed-point for a=12.
     * 0xA26E803A is a fixed-point for a=12.
     * 0xFFFFFFF4 is a fixed-point for a=12.
     * 0x54F4B62A is a fixed-point for a=13.
     * 0xA26E8039 is a fixed-point for a=13.
     * 0xFFFFFFF3 is a fixed-point for a=13.
     * 0x54F4B629 is a fixed-point for a=14.
     * 0xA26E8038 is a fixed-point for a=14.
     * 0xFFFFFFF2 is a fixed-point for a=14.
     * 0x54F4B628 is a fixed-point for a=15.
     * 0xA26E8037 is a fixed-point for a=15.
     * 0xFFFFFFF1 is a fixed-point for a=15.
     * <br>
     * Exactly 3 fixed-points for each, with patterns for each!
     *
     * @param args
     */
    public static void mainAEM(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx + a) - a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Add-encrypt-minus-decrement.
     * <br>
     * NO FIXED-POINTS! Can also use {@code (encrypt(idx + a) + ~a)}
     * <br>
     * Importantly for this function, just decrementing idx is enough to ensure it has no fixed-points.
     * I'm not sure if this works for all encrypt() functions...
     * <br>
     * Checked 2304 somewhat-random values for {@code a}, and none had fixed-points.
     *
     * @param args
     */
    public static void mainAEMD(String[] args) {
        int idx = 0, a = 0x9E3779B9 * 16 * (16 + 128);
        for (int b = 0; b < 16; b++) {
            for (int c = 0; c < 128; c++) {


//        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
                a += 0x9E3779B9;
                for (int i = 0; i < 16; i++) {
                    for (int j = 0; j < 0x10000000; j++) {
                        if (idx == (scrambleInt(idx + a) - a - 1))
                            System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                        idx++;
                    }
                }
            }
            System.out.println("Completed " + (b + 1) + " of 16.");
        }
    }

    /**
     * AEMD does NOT avoid fixed-points when using MX3's style of 7-line interleave of shifts by 16, multiplications by
     * one constant, and shifts by 13. This likely carries over to long math on shifts by 32 and 29.
     * <br>
     * 0x6AE20537 is a fixed-point for a=-16.
     * 0x6AE20536 is a fixed-point for a=-15.
     * 0x6AE20535 is a fixed-point for a=-14.
     * 0x6AE20534 is a fixed-point for a=-13.
     * 0x6AE20533 is a fixed-point for a=-12.
     * 0x6AE20532 is a fixed-point for a=-11.
     * 0x6AE20531 is a fixed-point for a=-10.
     * 0x6AE20530 is a fixed-point for a=-9.
     * 0x6AE2052F is a fixed-point for a=-8.
     * 0x6AE2052E is a fixed-point for a=-7.
     * 0x6AE2052D is a fixed-point for a=-6.
     * 0x6AE2052C is a fixed-point for a=-5.
     * 0x6AE2052B is a fixed-point for a=-4.
     * 0x6AE2052A is a fixed-point for a=-3.
     * 0x6AE20529 is a fixed-point for a=-2.
     * 0x6AE20528 is a fixed-point for a=-1.
     * 0x6AE20527 is a fixed-point for a=0.
     * 0x6AE20526 is a fixed-point for a=1.
     * 0x6AE20525 is a fixed-point for a=2.
     * 0x6AE20524 is a fixed-point for a=3.
     * 0x6AE20523 is a fixed-point for a=4.
     * 0x6AE20522 is a fixed-point for a=5.
     * 0x6AE20521 is a fixed-point for a=6.
     * 0x6AE20520 is a fixed-point for a=7.
     * 0x6AE2051F is a fixed-point for a=8.
     * 0x6AE2051E is a fixed-point for a=9.
     * 0x6AE2051D is a fixed-point for a=10.
     * 0x6AE2051C is a fixed-point for a=11.
     * 0x6AE2051B is a fixed-point for a=12.
     * 0x6AE2051A is a fixed-point for a=13.
     * 0x6AE20519 is a fixed-point for a=14.
     * 0x6AE20518 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainIntMx3Like(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3Like(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Using the same multiplier seems to be a problem for MX3 with AEMD, even with 4 different shifts.
     * <br>
     * 0x78014473 is a fixed-point for a=-16.
     * 0x78014472 is a fixed-point for a=-15.
     * 0x78014471 is a fixed-point for a=-14.
     * 0x78014470 is a fixed-point for a=-13.
     * 0x7801446F is a fixed-point for a=-12.
     * 0x7801446E is a fixed-point for a=-11.
     * 0x7801446D is a fixed-point for a=-10.
     * 0x7801446C is a fixed-point for a=-9.
     * 0x7801446B is a fixed-point for a=-8.
     * 0x7801446A is a fixed-point for a=-7.
     * 0x78014469 is a fixed-point for a=-6.
     * 0x78014468 is a fixed-point for a=-5.
     * 0x78014467 is a fixed-point for a=-4.
     * 0x78014466 is a fixed-point for a=-3.
     * 0x78014465 is a fixed-point for a=-2.
     * 0x78014464 is a fixed-point for a=-1.
     * 0x78014463 is a fixed-point for a=0.
     * 0x78014462 is a fixed-point for a=1.
     * 0x78014461 is a fixed-point for a=2.
     * 0x78014460 is a fixed-point for a=3.
     * 0x7801445F is a fixed-point for a=4.
     * 0x7801445E is a fixed-point for a=5.
     * 0x7801445D is a fixed-point for a=6.
     * 0x7801445C is a fixed-point for a=7.
     * 0x7801445B is a fixed-point for a=8.
     * 0x7801445A is a fixed-point for a=9.
     * 0x78014459 is a fixed-point for a=10.
     * 0x78014458 is a fixed-point for a=11.
     * 0x78014457 is a fixed-point for a=12.
     * 0x78014456 is a fixed-point for a=13.
     * 0x78014455 is a fixed-point for a=14.
     * 0x78014454 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainIntMx3Alt(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3Alt(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Very unpredictable! Runs idx through QOA before scrambleIntMx3Alt, with strange results.
     * <br>
     * 0x0213632B is a fixed-point for a=-123.
     * 0x04E5B3E5 is a fixed-point for a=-123.
     * 0x5DC7A063 is a fixed-point for a=-123.
     * 0xBC6CDCE4 is a fixed-point for a=-123.
     * 0x0213632B is a fixed-point for a=-115.
     * 0x04E5B3E5 is a fixed-point for a=-115.
     * 0x5DC7A063 is a fixed-point for a=-115.
     * 0xED54A819 is a fixed-point for a=-115.
     * 0x0213632B is a fixed-point for a=-107.
     * 0x04E5B3E5 is a fixed-point for a=-107.
     * 0xA70BD778 is a fixed-point for a=-107.
     * 0xBC6CDCE4 is a fixed-point for a=-107.
     * 0x0213632B is a fixed-point for a=-99.
     * 0x04E5B3E5 is a fixed-point for a=-99.
     * 0x7E0EBE5E is a fixed-point for a=-99.
     * 0xED54A819 is a fixed-point for a=-99.
     * 0x0213632B is a fixed-point for a=-91.
     * 0xD298023E is a fixed-point for a=-91.
     * 0x0213632B is a fixed-point for a=-83.
     * 0xA2B901D4 is a fixed-point for a=-83.
     * 0xBDFD951F is a fixed-point for a=-83.
     * 0xED54A819 is a fixed-point for a=-83.
     * 0x0213632B is a fixed-point for a=-75.
     * 0x0213632B is a fixed-point for a=-67.
     * 0xA2B901D4 is a fixed-point for a=-67.
     * 0xED54A819 is a fixed-point for a=-67.
     * 0x04E5B3E5 is a fixed-point for a=-59.
     * 0x5DC7A063 is a fixed-point for a=-59.
     * 0x94B52E24 is a fixed-point for a=-59.
     * 0x04E5B3E5 is a fixed-point for a=-51.
     * 0x5DC7A063 is a fixed-point for a=-51.
     * 0xED54A819 is a fixed-point for a=-51.
     * 0x04E5B3E5 is a fixed-point for a=-43.
     * 0x94B52E24 is a fixed-point for a=-43.
     * 0xA70BD778 is a fixed-point for a=-43.
     * 0x04E5B3E5 is a fixed-point for a=-35.
     * 0xED54A819 is a fixed-point for a=-35.
     * 0xBDFD951F is a fixed-point for a=-19.
     * 0xED54A819 is a fixed-point for a=-19.
     * 0xED54A819 is a fixed-point for a=-3.
     * 0x1EC08042 is a fixed-point for a=5.
     * 0x73662B1D is a fixed-point for a=5.
     * 0xE1ADF823 is a fixed-point for a=5.
     * 0xFC1BF4D5 is a fixed-point for a=5.
     * 0x73662B1D is a fixed-point for a=13.
     * 0x8C36FF46 is a fixed-point for a=13.
     * 0xE1ADF823 is a fixed-point for a=13.
     * 0xFC1BF4D5 is a fixed-point for a=13.
     * 0xFC1BF4D5 is a fixed-point for a=21.
     * 0xFC1BF4D5 is a fixed-point for a=29.
     * 0xFC1BF4D5 is a fixed-point for a=37.
     * 0x8C36FF46 is a fixed-point for a=45.
     * 0xFC1BF4D5 is a fixed-point for a=45.
     * 0x9DA72B01 is a fixed-point for a=53.
     * 0xFC1BF4D5 is a fixed-point for a=53.
     * 0xE8971F20 is a fixed-point for a=61.
     * 0xFC1BF4D5 is a fixed-point for a=61.
     * 0x73662B1D is a fixed-point for a=69.
     * 0xA3250ABE is a fixed-point for a=69.
     * 0xE1ADF823 is a fixed-point for a=69.
     * 0x73662B1D is a fixed-point for a=77.
     * 0xE1ADF823 is a fixed-point for a=77.
     * 0xB2DBD5E0 is a fixed-point for a=85.
     * 0xBFEC6781 is a fixed-point for a=101.
     * @param args
     */
    public static void mainQOAIntMx3Alt(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3Alt(idx + (idx * idx | a<<3|5))))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a<<3|5);
                    idx++;
                }
            }
        }
    }

    /**
     * Scrambling and then running QOA doesn't help, either.
     * <br>
     * 0x021362E8 is a fixed-point for a=-123.
     * 0x04E5B3C2 is a fixed-point for a=-123.
     * 0x5DC7A030 is a fixed-point for a=-123.
     * 0xBC6CDC79 is a fixed-point for a=-123.
     * 0x021362E8 is a fixed-point for a=-115.
     * 0x04E5B3C2 is a fixed-point for a=-115.
     * 0x5DC7A030 is a fixed-point for a=-115.
     * 0xED54A816 is a fixed-point for a=-115.
     * 0x021362E8 is a fixed-point for a=-107.
     * 0x04E5B3C2 is a fixed-point for a=-107.
     * 0xA70BD74D is a fixed-point for a=-107.
     * 0xBC6CDC79 is a fixed-point for a=-107.
     * 0x021362E8 is a fixed-point for a=-99.
     * 0x04E5B3C2 is a fixed-point for a=-99.
     * 0x7E0EBDFB is a fixed-point for a=-99.
     * 0xED54A816 is a fixed-point for a=-99.
     * 0x021362E8 is a fixed-point for a=-91.
     * 0xD29801E3 is a fixed-point for a=-91.
     * 0x021362E8 is a fixed-point for a=-83.
     * 0xA2B90191 is a fixed-point for a=-83.
     * 0xBDFD950C is a fixed-point for a=-83.
     * 0xED54A816 is a fixed-point for a=-83.
     * 0x021362E8 is a fixed-point for a=-75.
     * 0x021362E8 is a fixed-point for a=-67.
     * 0xA2B90191 is a fixed-point for a=-67.
     * 0xED54A816 is a fixed-point for a=-67.
     * 0x04E5B3C2 is a fixed-point for a=-59.
     * 0x5DC7A030 is a fixed-point for a=-59.
     * 0x94B52DF9 is a fixed-point for a=-59.
     * 0x04E5B3C2 is a fixed-point for a=-51.
     * 0x5DC7A030 is a fixed-point for a=-51.
     * 0xED54A816 is a fixed-point for a=-51.
     * 0x04E5B3C2 is a fixed-point for a=-43.
     * 0x94B52DF9 is a fixed-point for a=-43.
     * 0xA70BD74D is a fixed-point for a=-43.
     * 0x04E5B3C2 is a fixed-point for a=-35.
     * 0xED54A816 is a fixed-point for a=-35.
     * 0xBDFD950C is a fixed-point for a=-19.
     * 0xED54A816 is a fixed-point for a=-19.
     * 0xED54A816 is a fixed-point for a=-3.
     * 0x3A029147 is a fixed-point for a=5.
     * 0xB77FCCF0 is a fixed-point for a=5.
     * 0xE330AE12 is a fixed-point for a=5.
     * 0xE3C4EC6A is a fixed-point for a=5.
     * 0xB77FCCF0 is a fixed-point for a=13.
     * 0xCC4B8673 is a fixed-point for a=13.
     * 0xE330AE12 is a fixed-point for a=13.
     * 0xE3C4EC6A is a fixed-point for a=13.
     * 0xE330AE12 is a fixed-point for a=21.
     * 0xE330AE12 is a fixed-point for a=29.
     * 0xE330AE12 is a fixed-point for a=37.
     * 0xCC4B8673 is a fixed-point for a=45.
     * 0xE330AE12 is a fixed-point for a=45.
     * 0xE330AE12 is a fixed-point for a=53.
     * 0xFA2E8136 is a fixed-point for a=53.
     * 0xA41FE35D is a fixed-point for a=61.
     * 0xE330AE12 is a fixed-point for a=61.
     * 0xB2847003 is a fixed-point for a=69.
     * 0xB77FCCF0 is a fixed-point for a=69.
     * 0xE3C4EC6A is a fixed-point for a=69.
     * 0xB77FCCF0 is a fixed-point for a=77.
     * 0xE3C4EC6A is a fixed-point for a=77.
     * 0xD2CA5A35 is a fixed-point for a=85.
     * 0x3D9D76E6 is a fixed-point for a=101.
     *
     * @param args
     */
    public static void mainIntMx3AltQOA(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    int sc = scrambleIntMx3Alt(idx);
                    if (idx == sc + (sc * sc | a<<3|5))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a<<3|5);
                    idx++;
                }
            }
        }
    }

    /**
     * Just checking the total sum of Integer.numberOfLeadingZeros(x) for all int x.
     * The sum is -1 .
     *
     * @param args
     */
    public static void mainClzSum(String[] args){
        int sum = 0;
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                sum += Integer.numberOfLeadingZeros(idx);
                idx++;
            }
            System.out.println("Completed " + (i+1) + "/16");
        }
        System.out.println("Final sum is: " + sum);
    }

    /**
     * Different multipliers means no fixed-points here.
     * @param args
     */
    public static void mainIntMx3AltB(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3AltB(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * No fixed-points; only rearranges the shifts (16, 13, 13, 16) and uses 0xBEA225F9 as the multiplier three times.
     * @param args
     */
    public static void mainIntMx3AltC(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3AltC(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * OK, it's something about the multiplier, not the shifts... This has fixed-points in a pattern.
     * <br>
     * 0xAAE7F4D0 is a fixed-point for a=-16.
     * 0xAAE7F4CF is a fixed-point for a=-15.
     * 0xAAE7F4CE is a fixed-point for a=-14.
     * 0xAAE7F4CD is a fixed-point for a=-13.
     * 0xAAE7F4CC is a fixed-point for a=-12.
     * 0xAAE7F4CB is a fixed-point for a=-11.
     * 0xAAE7F4CA is a fixed-point for a=-10.
     * 0xAAE7F4C9 is a fixed-point for a=-9.
     * 0xAAE7F4C8 is a fixed-point for a=-8.
     * 0xAAE7F4C7 is a fixed-point for a=-7.
     * 0xAAE7F4C6 is a fixed-point for a=-6.
     * 0xAAE7F4C5 is a fixed-point for a=-5.
     * 0xAAE7F4C4 is a fixed-point for a=-4.
     * 0xAAE7F4C3 is a fixed-point for a=-3.
     * 0xAAE7F4C2 is a fixed-point for a=-2.
     * 0xAAE7F4C1 is a fixed-point for a=-1.
     * 0xAAE7F4C0 is a fixed-point for a=0.
     * 0xAAE7F4BF is a fixed-point for a=1.
     * 0xAAE7F4BE is a fixed-point for a=2.
     * 0xAAE7F4BD is a fixed-point for a=3.
     * 0xAAE7F4BC is a fixed-point for a=4.
     * 0xAAE7F4BB is a fixed-point for a=5.
     * 0xAAE7F4BA is a fixed-point for a=6.
     * 0xAAE7F4B9 is a fixed-point for a=7.
     * 0xAAE7F4B8 is a fixed-point for a=8.
     * 0xAAE7F4B7 is a fixed-point for a=9.
     * 0xAAE7F4B6 is a fixed-point for a=10.
     * 0xAAE7F4B5 is a fixed-point for a=11.
     * 0xAAE7F4B4 is a fixed-point for a=12.
     * 0xAAE7F4B3 is a fixed-point for a=13.
     * 0xAAE7F4B2 is a fixed-point for a=14.
     * 0xAAE7F4B1 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainIntMx3AltD(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3AltD(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * No fixed-points despite being exactly the same as mainIntMx3AltD...
     * just using a multiplier ending in B rather than D.
     *
     * @param args
     */
    public static void mainIntMx3AltE(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3AltE(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Shifts are all involutions (all 16) and the multiplications are all by 0xEB34556B, but no fixed-points!
     * {@link #leaScramble(int)}, which also works with AEMD, also uses a multiplier ending in bits 0b011.
     *
     * @param args
     */
    public static void mainIntMx3AltF(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntMx3AltF(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Using 99999 (0x1869f) as the OR in each QOA line...
     * <br>
     * 0x6D8E6F33 is a fixed-point for scrambleIntHornLike().
     * @param args
     */
    public static void mainIntHornLike(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (scrambleIntHornLike(idx)))
                    System.err.printf("0x%08X is a fixed-point for scrambleIntHornLike().\n", idx);
                idx++;
            }
        }
    }

    /**
     * Using 0x12345 as the OR in each QOA line...
     * <br>
     * 0x45F45A33 is a fixed-point for scrambleIntHornLikeB().
     *
     * @param args
     */
    public static void mainIntHornLikeB(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (scrambleIntHornLikeB(idx)))
                    System.err.printf("0x%08X is a fixed-point for scrambleIntHornLikeB().\n", idx);
                idx++;
            }
        }
    }

    /**
     * No fixed-points.
     * @param args
     */
    public static void mainIntDoubleQoaRotate(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (scrambleIntDoubleQoaRotate(idx)))
                    System.err.printf("0x%08X is a fixed-point for scrambleIntDoubleQoaRotate().\n", idx);
                idx++;
            }
        }
    }

    /**
     * 0x4C475D4D is a fixed-point for scrambleIntTriple32Inc().
     *
     * @param args
     */
    public static void mainIntTriple32Inc(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (scrambleIntTriple32Inc(idx)))
                    System.err.printf("0x%08X is a fixed-point for scrambleIntTriple32Inc().\n", idx);
                idx++;
            }
        }
    }

    /**
     * 0x5C94D0A1 is a fixed-point for scrambleIntRandomize2().
     *
     * @param args
     */
    public static void mainIntRandomize2(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (scrambleIntRandomize2(idx)))
                    System.err.printf("0x%08X is a fixed-point for scrambleIntRandomize2().\n", idx);
                idx++;
            }
        }
    }

    /**
     * Only 0 is a fixed-point.
     * 0x00000000 is a fixed-point for scrambleIntRandomize1().
     *
     * @param args
     */
    public static void mainIntRandomize1(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (scrambleIntRandomize1(idx)))
                    System.err.printf("0x%08X is a fixed-point for scrambleIntRandomize1().\n", idx);
                idx++;
            }
        }
    }

    /**
     * 0x5C853EC1 is a fixed-point for scrambleIntRandomize5().
     *
     * @param args
     */
    public static void main(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (scrambleIntRandomize5(idx)))
                    System.err.printf("0x%08X is a fixed-point for scrambleIntRandomize5().\n", idx);
                idx++;
            }
        }
    }

    /**
     * 3 fixed-points per a-value! With patterns...
     * <br>
     * 0x15A576F6 is a fixed-point for a=-16.
     * 0x173B9FB6 is a fixed-point for a=-16.
     * 0x24617B7A is a fixed-point for a=-16.
     * 0x15A576F5 is a fixed-point for a=-15.
     * 0x173B9FB5 is a fixed-point for a=-15.
     * 0x24617B79 is a fixed-point for a=-15.
     * 0x15A576F4 is a fixed-point for a=-14.
     * 0x173B9FB4 is a fixed-point for a=-14.
     * 0x24617B78 is a fixed-point for a=-14.
     * 0x15A576F3 is a fixed-point for a=-13.
     * 0x173B9FB3 is a fixed-point for a=-13.
     * 0x24617B77 is a fixed-point for a=-13.
     * 0x15A576F2 is a fixed-point for a=-12.
     * 0x173B9FB2 is a fixed-point for a=-12.
     * 0x24617B76 is a fixed-point for a=-12.
     * 0x15A576F1 is a fixed-point for a=-11.
     * 0x173B9FB1 is a fixed-point for a=-11.
     * 0x24617B75 is a fixed-point for a=-11.
     * 0x15A576F0 is a fixed-point for a=-10.
     * 0x173B9FB0 is a fixed-point for a=-10.
     * 0x24617B74 is a fixed-point for a=-10.
     * 0x15A576EF is a fixed-point for a=-9.
     * 0x173B9FAF is a fixed-point for a=-9.
     * 0x24617B73 is a fixed-point for a=-9.
     * 0x15A576EE is a fixed-point for a=-8.
     * 0x173B9FAE is a fixed-point for a=-8.
     * 0x24617B72 is a fixed-point for a=-8.
     * 0x15A576ED is a fixed-point for a=-7.
     * 0x173B9FAD is a fixed-point for a=-7.
     * 0x24617B71 is a fixed-point for a=-7.
     * 0x15A576EC is a fixed-point for a=-6.
     * 0x173B9FAC is a fixed-point for a=-6.
     * 0x24617B70 is a fixed-point for a=-6.
     * 0x15A576EB is a fixed-point for a=-5.
     * 0x173B9FAB is a fixed-point for a=-5.
     * 0x24617B6F is a fixed-point for a=-5.
     * 0x15A576EA is a fixed-point for a=-4.
     * 0x173B9FAA is a fixed-point for a=-4.
     * 0x24617B6E is a fixed-point for a=-4.
     * 0x15A576E9 is a fixed-point for a=-3.
     * 0x173B9FA9 is a fixed-point for a=-3.
     * 0x24617B6D is a fixed-point for a=-3.
     * 0x15A576E8 is a fixed-point for a=-2.
     * 0x173B9FA8 is a fixed-point for a=-2.
     * 0x24617B6C is a fixed-point for a=-2.
     * 0x15A576E7 is a fixed-point for a=-1.
     * 0x173B9FA7 is a fixed-point for a=-1.
     * 0x24617B6B is a fixed-point for a=-1.
     * 0x15A576E6 is a fixed-point for a=0.
     * 0x173B9FA6 is a fixed-point for a=0.
     * 0x24617B6A is a fixed-point for a=0.
     * 0x15A576E5 is a fixed-point for a=1.
     * 0x173B9FA5 is a fixed-point for a=1.
     * 0x24617B69 is a fixed-point for a=1.
     * 0x15A576E4 is a fixed-point for a=2.
     * 0x173B9FA4 is a fixed-point for a=2.
     * 0x24617B68 is a fixed-point for a=2.
     * 0x15A576E3 is a fixed-point for a=3.
     * 0x173B9FA3 is a fixed-point for a=3.
     * 0x24617B67 is a fixed-point for a=3.
     * 0x15A576E2 is a fixed-point for a=4.
     * 0x173B9FA2 is a fixed-point for a=4.
     * 0x24617B66 is a fixed-point for a=4.
     * 0x15A576E1 is a fixed-point for a=5.
     * 0x173B9FA1 is a fixed-point for a=5.
     * 0x24617B65 is a fixed-point for a=5.
     * 0x15A576E0 is a fixed-point for a=6.
     * 0x173B9FA0 is a fixed-point for a=6.
     * 0x24617B64 is a fixed-point for a=6.
     * 0x15A576DF is a fixed-point for a=7.
     * 0x173B9F9F is a fixed-point for a=7.
     * 0x24617B63 is a fixed-point for a=7.
     * 0x15A576DE is a fixed-point for a=8.
     * 0x173B9F9E is a fixed-point for a=8.
     * 0x24617B62 is a fixed-point for a=8.
     * 0x15A576DD is a fixed-point for a=9.
     * 0x173B9F9D is a fixed-point for a=9.
     * 0x24617B61 is a fixed-point for a=9.
     * 0x15A576DC is a fixed-point for a=10.
     * 0x173B9F9C is a fixed-point for a=10.
     * 0x24617B60 is a fixed-point for a=10.
     * 0x15A576DB is a fixed-point for a=11.
     * 0x173B9F9B is a fixed-point for a=11.
     * 0x24617B5F is a fixed-point for a=11.
     * 0x15A576DA is a fixed-point for a=12.
     * 0x173B9F9A is a fixed-point for a=12.
     * 0x24617B5E is a fixed-point for a=12.
     * 0x15A576D9 is a fixed-point for a=13.
     * 0x173B9F99 is a fixed-point for a=13.
     * 0x24617B5D is a fixed-point for a=13.
     * 0x15A576D8 is a fixed-point for a=14.
     * 0x173B9F98 is a fixed-point for a=14.
     * 0x24617B5C is a fixed-point for a=14.
     * 0x15A576D7 is a fixed-point for a=15.
     * 0x173B9F97 is a fixed-point for a=15.
     * 0x24617B5B is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainIntHornLikeAEMD(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleIntHornLike(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }


    /**
     * A different encrypt method still has no fixed-points when pre-adding {@code a} and post-adding {@code ~a}.
     *
     * @param args
     */
    public static void mainBad7(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble7(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * There are fixed-points for this scramble with AEMD! They follow a pattern!
     * <br>
     * 0xD9B364F3 is a fixed-point for a=-16.
     * 0xD9B366D9 is a fixed-point for a=-16.
     * 0xD9B364F2 is a fixed-point for a=-15.
     * 0xD9B366D8 is a fixed-point for a=-15.
     * 0xD9B364F1 is a fixed-point for a=-14.
     * 0xD9B366D7 is a fixed-point for a=-14.
     * 0xD9B364F0 is a fixed-point for a=-13.
     * 0xD9B366D6 is a fixed-point for a=-13.
     * 0xD9B364EF is a fixed-point for a=-12.
     * 0xD9B366D5 is a fixed-point for a=-12.
     * 0xD9B364EE is a fixed-point for a=-11.
     * 0xD9B366D4 is a fixed-point for a=-11.
     * 0xD9B364ED is a fixed-point for a=-10.
     * 0xD9B366D3 is a fixed-point for a=-10.
     * 0xD9B364EC is a fixed-point for a=-9.
     * 0xD9B366D2 is a fixed-point for a=-9.
     * 0xD9B364EB is a fixed-point for a=-8.
     * 0xD9B366D1 is a fixed-point for a=-8.
     * 0xD9B364EA is a fixed-point for a=-7.
     * 0xD9B366D0 is a fixed-point for a=-7.
     * 0xD9B364E9 is a fixed-point for a=-6.
     * 0xD9B366CF is a fixed-point for a=-6.
     * 0xD9B364E8 is a fixed-point for a=-5.
     * 0xD9B366CE is a fixed-point for a=-5.
     * 0xD9B364E7 is a fixed-point for a=-4.
     * 0xD9B366CD is a fixed-point for a=-4.
     * 0xD9B364E6 is a fixed-point for a=-3.
     * 0xD9B366CC is a fixed-point for a=-3.
     * 0xD9B364E5 is a fixed-point for a=-2.
     * 0xD9B366CB is a fixed-point for a=-2.
     * 0xD9B364E4 is a fixed-point for a=-1.
     * 0xD9B366CA is a fixed-point for a=-1.
     * 0xD9B364E3 is a fixed-point for a=0.
     * 0xD9B366C9 is a fixed-point for a=0.
     * 0xD9B364E2 is a fixed-point for a=1.
     * 0xD9B366C8 is a fixed-point for a=1.
     * 0xD9B364E1 is a fixed-point for a=2.
     * 0xD9B366C7 is a fixed-point for a=2.
     * 0xD9B364E0 is a fixed-point for a=3.
     * 0xD9B366C6 is a fixed-point for a=3.
     * 0xD9B364DF is a fixed-point for a=4.
     * 0xD9B366C5 is a fixed-point for a=4.
     * 0xD9B364DE is a fixed-point for a=5.
     * 0xD9B366C4 is a fixed-point for a=5.
     * 0xD9B364DD is a fixed-point for a=6.
     * 0xD9B366C3 is a fixed-point for a=6.
     * 0xD9B364DC is a fixed-point for a=7.
     * 0xD9B366C2 is a fixed-point for a=7.
     * 0xD9B364DB is a fixed-point for a=8.
     * 0xD9B366C1 is a fixed-point for a=8.
     * 0xD9B364DA is a fixed-point for a=9.
     * 0xD9B366C0 is a fixed-point for a=9.
     * 0xD9B364D9 is a fixed-point for a=10.
     * 0xD9B366BF is a fixed-point for a=10.
     * 0xD9B364D8 is a fixed-point for a=11.
     * 0xD9B366BE is a fixed-point for a=11.
     * 0xD9B364D7 is a fixed-point for a=12.
     * 0xD9B366BD is a fixed-point for a=12.
     * 0xD9B364D6 is a fixed-point for a=13.
     * 0xD9B366BC is a fixed-point for a=13.
     * 0xD9B364D5 is a fixed-point for a=14.
     * 0xD9B366BB is a fixed-point for a=14.
     * 0xD9B364D4 is a fixed-point for a=15.
     * 0xD9B366BA is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainBad5(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble5(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * It isn't the number of operations in the scrambler, but if the shifts are all different, AEMD works.
     * No fixed-points.
     *
     * @param args
     */
    public static void mainBad5b(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble5b(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * 0x00000000 is a fixed-point for the Lea-like scramble.
     * 0x87455BF2 is a fixed-point for the Lea-like scramble.
     * 0xDF559521 is a fixed-point for the Lea-like scramble.
     * @param args
     */
    public static void mainLeaLike(String[] args) {
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if (idx == (leaScramble(idx)))
                    System.err.printf("0x%08X is a fixed-point for the Lea-like scramble.\n", idx);
                idx++;
            }
        }
    }

    /**
     * No fixed-points for an AEMD approach on the Lea-like scramble.
     *
     * @param args
     */
    public static void mainLeaLikeAEMD(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (leaScramble(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Fewer fixed-points, but following an obvious pattern here. AEMD with a 3-line scramble.
     * <br>
     * 0x00000011 is a fixed-point for a=-16.
     * 0x00000010 is a fixed-point for a=-15.
     * 0x0000000F is a fixed-point for a=-14.
     * 0x0000000E is a fixed-point for a=-13.
     * 0x0000000D is a fixed-point for a=-12.
     * 0x0000000C is a fixed-point for a=-11.
     * 0x0000000B is a fixed-point for a=-10.
     * 0x0000000A is a fixed-point for a=-9.
     * 0x00000009 is a fixed-point for a=-8.
     * 0x00000008 is a fixed-point for a=-7.
     * 0x00000007 is a fixed-point for a=-6.
     * 0x00000006 is a fixed-point for a=-5.
     * 0x00000005 is a fixed-point for a=-4.
     * 0x00000004 is a fixed-point for a=-3.
     * 0x00000003 is a fixed-point for a=-2.
     * 0x00000002 is a fixed-point for a=-1.
     * 0x00000001 is a fixed-point for a=0.
     * 0x00000000 is a fixed-point for a=1.
     * 0xFFFFFFFF is a fixed-point for a=2.
     * 0xFFFFFFFE is a fixed-point for a=3.
     * 0xFFFFFFFD is a fixed-point for a=4.
     * 0xFFFFFFFC is a fixed-point for a=5.
     * 0xFFFFFFFB is a fixed-point for a=6.
     * 0xFFFFFFFA is a fixed-point for a=7.
     * 0xFFFFFFF9 is a fixed-point for a=8.
     * 0xFFFFFFF8 is a fixed-point for a=9.
     * 0xFFFFFFF7 is a fixed-point for a=10.
     * 0xFFFFFFF6 is a fixed-point for a=11.
     * 0xFFFFFFF5 is a fixed-point for a=12.
     * 0xFFFFFFF4 is a fixed-point for a=13.
     * 0xFFFFFFF3 is a fixed-point for a=14.
     * 0xFFFFFFF2 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainBad3(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble3(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * A simple 3-line scramble with two different small xorshifts and a multiply in-between works with AEMD!
     * No fixed-points.
     *
     * @param args
     */
    public static void mainBad3b(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble3b(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * AEMD with the worst 7-line scrambler I could make; this has a fixed-point per {@code a}.
     * The scrambler only uses -1 as a multiplier and 31 as a shift.
     * <br>
     * 0x80000010 is a fixed-point for a=-16.
     * 0x8000000F is a fixed-point for a=-15.
     * 0x8000000E is a fixed-point for a=-14.
     * 0x8000000D is a fixed-point for a=-13.
     * 0x8000000C is a fixed-point for a=-12.
     * 0x8000000B is a fixed-point for a=-11.
     * 0x8000000A is a fixed-point for a=-10.
     * 0x80000009 is a fixed-point for a=-9.
     * 0x80000008 is a fixed-point for a=-8.
     * 0x80000007 is a fixed-point for a=-7.
     * 0x80000006 is a fixed-point for a=-6.
     * 0x80000005 is a fixed-point for a=-5.
     * 0x80000004 is a fixed-point for a=-4.
     * 0x80000003 is a fixed-point for a=-3.
     * 0x80000002 is a fixed-point for a=-2.
     * 0x80000001 is a fixed-point for a=-1.
     * 0x80000000 is a fixed-point for a=0.
     * 0x7FFFFFFF is a fixed-point for a=1.
     * 0x7FFFFFFE is a fixed-point for a=2.
     * 0x7FFFFFFD is a fixed-point for a=3.
     * 0x7FFFFFFC is a fixed-point for a=4.
     * 0x7FFFFFFB is a fixed-point for a=5.
     * 0x7FFFFFFA is a fixed-point for a=6.
     * 0x7FFFFFF9 is a fixed-point for a=7.
     * 0x7FFFFFF8 is a fixed-point for a=8.
     * 0x7FFFFFF7 is a fixed-point for a=9.
     * 0x7FFFFFF6 is a fixed-point for a=10.
     * 0x7FFFFFF5 is a fixed-point for a=11.
     * 0x7FFFFFF4 is a fixed-point for a=12.
     * 0x7FFFFFF3 is a fixed-point for a=13.
     * 0x7FFFFFF2 is a fixed-point for a=14.
     * 0x7FFFFFF1 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainBad7b(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble7b(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * 7-line (bad) scramble method, but this one isn't an involution. AEMD, no fixed-points.
     * {@code badScramble7c} mixes shifts of 1 and 31, and all its multiplies are by -1.
     *
     * @param args
     */
    public static void mainBad7c(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble7c(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * 7-line bad scramble method, with each line an involution but the whole thing not; AEMD.
     * <br>
     * 0x80000010 is a fixed-point for a=-16.
     * 0x80001010 is a fixed-point for a=-16.
     * 0x8000000F is a fixed-point for a=-15.
     * 0x8000100F is a fixed-point for a=-15.
     * 0x8000000E is a fixed-point for a=-14.
     * 0x8000100E is a fixed-point for a=-14.
     * 0x8000000D is a fixed-point for a=-13.
     * 0x8000100D is a fixed-point for a=-13.
     * 0x8000000C is a fixed-point for a=-12.
     * 0x8000100C is a fixed-point for a=-12.
     * 0x8000000B is a fixed-point for a=-11.
     * 0x8000100B is a fixed-point for a=-11.
     * 0x8000000A is a fixed-point for a=-10.
     * 0x8000100A is a fixed-point for a=-10.
     * 0x80000009 is a fixed-point for a=-9.
     * 0x80001009 is a fixed-point for a=-9.
     * 0x80000008 is a fixed-point for a=-8.
     * 0x80001008 is a fixed-point for a=-8.
     * 0x80000007 is a fixed-point for a=-7.
     * 0x80001007 is a fixed-point for a=-7.
     * 0x80000006 is a fixed-point for a=-6.
     * 0x80001006 is a fixed-point for a=-6.
     * 0x80000005 is a fixed-point for a=-5.
     * 0x80001005 is a fixed-point for a=-5.
     * 0x80000004 is a fixed-point for a=-4.
     * 0x80001004 is a fixed-point for a=-4.
     * 0x80000003 is a fixed-point for a=-3.
     * 0x80001003 is a fixed-point for a=-3.
     * 0x80000002 is a fixed-point for a=-2.
     * 0x80001002 is a fixed-point for a=-2.
     * 0x80000001 is a fixed-point for a=-1.
     * 0x80001001 is a fixed-point for a=-1.
     * 0x80000000 is a fixed-point for a=0.
     * 0x80001000 is a fixed-point for a=0.
     * 0x7FFFFFFF is a fixed-point for a=1.
     * 0x80000FFF is a fixed-point for a=1.
     * 0x7FFFFFFE is a fixed-point for a=2.
     * 0x80000FFE is a fixed-point for a=2.
     * 0x7FFFFFFD is a fixed-point for a=3.
     * 0x80000FFD is a fixed-point for a=3.
     * 0x7FFFFFFC is a fixed-point for a=4.
     * 0x80000FFC is a fixed-point for a=4.
     * 0x7FFFFFFB is a fixed-point for a=5.
     * 0x80000FFB is a fixed-point for a=5.
     * 0x7FFFFFFA is a fixed-point for a=6.
     * 0x80000FFA is a fixed-point for a=6.
     * 0x7FFFFFF9 is a fixed-point for a=7.
     * 0x80000FF9 is a fixed-point for a=7.
     * 0x7FFFFFF8 is a fixed-point for a=8.
     * 0x80000FF8 is a fixed-point for a=8.
     * 0x7FFFFFF7 is a fixed-point for a=9.
     * 0x80000FF7 is a fixed-point for a=9.
     * 0x7FFFFFF6 is a fixed-point for a=10.
     * 0x80000FF6 is a fixed-point for a=10.
     * 0x7FFFFFF5 is a fixed-point for a=11.
     * 0x80000FF5 is a fixed-point for a=11.
     * 0x7FFFFFF4 is a fixed-point for a=12.
     * 0x80000FF4 is a fixed-point for a=12.
     * 0x7FFFFFF3 is a fixed-point for a=13.
     * 0x80000FF3 is a fixed-point for a=13.
     * 0x7FFFFFF2 is a fixed-point for a=14.
     * 0x80000FF2 is a fixed-point for a=14.
     * 0x7FFFFFF1 is a fixed-point for a=15.
     * 0x80000FF1 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainBad7d(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble7d(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * No fixed-points! This uses a "bad" scramble that isn't an involution (it multiplies by 3, not -1). AEMD.
     *
     * @param args
     */
    public static void mainBad7e(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble7e(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Multiplying by 3 and by 5 both work equally well with AEMD scrambles; no fixed-points.
     *
     * @param args
     */
    public static void mainBad7f(String[] args) {
        int idx = 0;
        for (int a = -16; a < 16; a++) {
//        for (int a = 1; a != 0; a<<=1) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (badScramble7f(idx + a) - a - 1))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * XOR-Encrypt-(NOT-XOR) does not work very well.
     * <br>
     * 0x80BE62A8 is a fixed-point for a=0.
     * 0xE4CDBEF3 is a fixed-point for a=0.
     * 0x80BE62A9 is a fixed-point for a=1.
     * 0xE4CDBEF2 is a fixed-point for a=1.
     * 0x80BE62AA is a fixed-point for a=2.
     * 0xE4CDBEF1 is a fixed-point for a=2.
     * 0x80BE62AB is a fixed-point for a=3.
     * 0xE4CDBEF0 is a fixed-point for a=3.
     * 0x80BE62AC is a fixed-point for a=4.
     * 0xE4CDBEF7 is a fixed-point for a=4.
     * 0x80BE62AD is a fixed-point for a=5.
     * 0xE4CDBEF6 is a fixed-point for a=5.
     * 0x80BE62AE is a fixed-point for a=6.
     * 0xE4CDBEF5 is a fixed-point for a=6.
     * 0x80BE62AF is a fixed-point for a=7.
     * 0xE4CDBEF4 is a fixed-point for a=7.
     * 0x80BE62A0 is a fixed-point for a=8.
     * 0xE4CDBEFB is a fixed-point for a=8.
     * 0x80BE62A1 is a fixed-point for a=9.
     * 0xE4CDBEFA is a fixed-point for a=9.
     * 0x80BE62A2 is a fixed-point for a=10.
     * 0xE4CDBEF9 is a fixed-point for a=10.
     * 0x80BE62A3 is a fixed-point for a=11.
     * 0xE4CDBEF8 is a fixed-point for a=11.
     * 0x80BE62A4 is a fixed-point for a=12.
     * 0xE4CDBEFF is a fixed-point for a=12.
     * 0x80BE62A5 is a fixed-point for a=13.
     * 0xE4CDBEFE is a fixed-point for a=13.
     * 0x80BE62A6 is a fixed-point for a=14.
     * 0xE4CDBEFD is a fixed-point for a=14.
     * 0x80BE62A7 is a fixed-point for a=15.
     * 0xE4CDBEFC is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainXENX(String[] args){
        int idx = 0;
        for (int a = 0; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx ^ a) ^ ~a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Add-Encrypt-(NOT-XOR) has very strange results, with some patterns but not reliable ones.
     * <br>
     * 0x80BE62A8 is a fixed-point for a=0.
     * 0xE4CDBEF3 is a fixed-point for a=0.
     * 0xE4CDBEF2 is a fixed-point for a=1.
     * 0xE4CDBEF1 is a fixed-point for a=2.
     * 0xE4CDBEF0 is a fixed-point for a=3.
     * 0x537D3AC7 is a fixed-point for a=4.
     * 0x5A6BDD8E is a fixed-point for a=4.
     * 0x537D3AC6 is a fixed-point for a=5.
     * 0x537D3AC5 is a fixed-point for a=6.
     * 0x5A6BDD8C is a fixed-point for a=6.
     * 0x537D3AC4 is a fixed-point for a=7.
     * 0x80BE62A0 is a fixed-point for a=8.
     * 0x074F513F is a fixed-point for a=9.
     * 0x074F513D is a fixed-point for a=11.
     * 0x5A6BDD86 is a fixed-point for a=12.
     * 0x074F513B is a fixed-point for a=13.
     * 0x5A6BDD84 is a fixed-point for a=14.
     * 0x074F5139 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainAENX(String[] args){
        int idx = 0;
        for (int a = 0; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx + a) ^ ~a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Minus-decrement-encrypt-XOR.
     * <br>
     * 0x8AC4B1C0 is a fixed-point for a=9.
     * 0x9BF24130 is a fixed-point for a=9.
     * 0xB2F6B700 is a fixed-point for a=9.
     * 0x3A69BBC1 is a fixed-point for a=10.
     * 0xF1B88A25 is a fixed-point for a=10.
     * 0x8AC4B1C2 is a fixed-point for a=11.
     * 0x9BF24132 is a fixed-point for a=11.
     * 0xB2F6B702 is a fixed-point for a=11.
     * 0x8AC4B1C4 is a fixed-point for a=13.
     * 0x9BF24134 is a fixed-point for a=13.
     * 0xB2F6B704 is a fixed-point for a=13.
     * 0x3A69BBC5 is a fixed-point for a=14.
     * 0x8AC4B1C6 is a fixed-point for a=15.
     * 0x9BF24136 is a fixed-point for a=15.
     * 0xB2F6B706 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainMDEX(String[] args){
        int idx = 0;
        for (int a = 0; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx - a - 1) ^ a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Xor-encrypt-add has predictable fixed-points at {@code a} and sometimes more.
     * <br>
     * 0x00000001 is a fixed-point for a=1.
     * 0xA26E8047 is a fixed-point for a=1.
     * 0xDAC33354 is a fixed-point for a=1.
     * 0x00000002 is a fixed-point for a=2.
     * 0x37B8EFA9 is a fixed-point for a=2.
     * 0x00000003 is a fixed-point for a=3.
     * 0xDAC33356 is a fixed-point for a=3.
     * 0x00000004 is a fixed-point for a=4.
     * 0x00000005 is a fixed-point for a=5.
     * 0x00000006 is a fixed-point for a=6.
     * 0x05DC4BC1 is a fixed-point for a=6.
     * 0x29A00EC9 is a fixed-point for a=6.
     * 0x37B8EFAD is a fixed-point for a=6.
     * 0x00000007 is a fixed-point for a=7.
     * 0x00000008 is a fixed-point for a=8.
     * 0x54F4B63F is a fixed-point for a=8.
     * 0x61C43937 is a fixed-point for a=8.
     * 0xA26E804E is a fixed-point for a=8.
     * 0x00000009 is a fixed-point for a=9.
     * 0xA26E804F is a fixed-point for a=9.
     * 0xDAC3335C is a fixed-point for a=9.
     * 0x0000000A is a fixed-point for a=10.
     * 0x44394305 is a fixed-point for a=10.
     * 0x0000000B is a fixed-point for a=11.
     * 0xDAC3335E is a fixed-point for a=11.
     * 0x0000000C is a fixed-point for a=12.
     * 0x0000000D is a fixed-point for a=13.
     * 0x8A06FD30 is a fixed-point for a=13.
     * 0x0000000E is a fixed-point for a=14.
     * 0x05DC4BC9 is a fixed-point for a=14.
     * 0x0000000F is a fixed-point for a=15.
     * 0x8A06FD32 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainXEA(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx ^ a) + a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * Not-encrypt-add doesn't do much better, though the fixed-points are unpredictable.
     * <br>
     * 0x773D1C2F is a fixed-point for a=1.
     * 0xC9E08ACF is a fixed-point for a=1.
     * 0xD37BECDB is a fixed-point for a=2.
     * 0x0566B1F9 is a fixed-point for a=3.
     * 0x2B0288C6 is a fixed-point for a=3.
     * 0xF6484DBF is a fixed-point for a=3.
     * 0x2111917A is a fixed-point for a=7.
     * 0x5B873127 is a fixed-point for a=11.
     * 0xECE9D0E1 is a fixed-point for a=11.
     * 0x61DEEB54 is a fixed-point for a=12.
     * 0xDEB0AD17 is a fixed-point for a=12.
     * 0x354E1792 is a fixed-point for a=13.
     * 0x632B4FD2 is a fixed-point for a=13.
     * 0x0A07FE85 is a fixed-point for a=14.
     * 0x1095EFFD is a fixed-point for a=14.
     * 0x852B346F is a fixed-point for a=14.
     * 0xD1B5D799 is a fixed-point for a=14.
     * 0xDECA3C51 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainNEA(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(~idx) + a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * NOT-encrypt-XOR.
     * <br>
     * 0x773D1C2F is a fixed-point for a=1.
     * 0x796D5548 is a fixed-point for a=1.
     * 0xC9E08ACF is a fixed-point for a=1.
     * 0xD37BECDB is a fixed-point for a=2.
     * 0xEF301BF0 is a fixed-point for a=2.
     * 0xF6484DBF is a fixed-point for a=3.
     * 0x2B0288C6 is a fixed-point for a=5.
     * 0x7C6962A2 is a fixed-point for a=5.
     * 0xAC82C534 is a fixed-point for a=8.
     * 0x2111917A is a fixed-point for a=9.
     * 0x34F36FA1 is a fixed-point for a=10.
     * 0x2A9A3447 is a fixed-point for a=11.
     * 0x852B346F is a fixed-point for a=14.
     * 0x0566B1F9 is a fixed-point for a=15.
     * 0x66940A60 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainNEX(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(~idx) ^ a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * NOT-Encrypt-Minus.
     * <br>
     * 0x796D5548 is a fixed-point for a=1.
     * 0xFFFFFFFF is a fixed-point for a=1.
     * 0xEF301BF0 is a fixed-point for a=2.
     * 0x757F9AED is a fixed-point for a=4.
     * 0x2A9A3447 is a fixed-point for a=5.
     * 0x7C6962A2 is a fixed-point for a=5.
     * 0xA594226D is a fixed-point for a=8.
     * 0xAC82C534 is a fixed-point for a=8.
     * 0x34F36FA1 is a fixed-point for a=10.
     * 0xFDFC850F is a fixed-point for a=11.
     * 0x78C5788C is a fixed-point for a=14.
     * 0x9B1DE486 is a fixed-point for a=14.
     * 0x66940A60 is a fixed-point for a=15.
     * 0x823A2A74 is a fixed-point for a=15.
     *
     * @param args
     */
    public static void mainNEM(String[] args){
        int idx = 0;
        for (int a = 1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(~idx) - a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * XOR with {@code a} before passing to scrambleInt().
     * <br>
     * 0x1B32410C is a fixed-point for a=-1.
     * 0x7F419D57 is a fixed-point for a=-1.
     * 0x00000000 is a fixed-point for a=0.
     * 0x54F4B637 is a fixed-point for a=0.
     * 0xA26E8046 is a fixed-point for a=0.
     * 0x17FD53DC is a fixed-point for a=2.
     * 0x9384DF05 is a fixed-point for a=4.
     * 0xE4F04311 is a fixed-point for a=4.
     * 0xD43A4C34 is a fixed-point for a=6.
     * 0xDAC33353 is a fixed-point for a=6.
     * 0x4428DE41 is a fixed-point for a=7.
     * 0x8329E33B is a fixed-point for a=7.
     * 0x8B3C89E3 is a fixed-point for a=10.
     * 0x681470DC is a fixed-point for a=11.
     * 0x29A00EC3 is a fixed-point for a=12.
     * 0x37B8EFA7 is a fixed-point for a=12.
     * 0x976BF754 is a fixed-point for a=12.
     *
     * @param args
     */
    public static void mainPreXor(String[] args){
        int idx = 0;
        for (int a = -1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx ^ a)))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * XOR with {@code a} after passing to scrambleInt().
     * <br>
     * 0x80BE62A8 is a fixed-point for a=-1.
     * 0xE4CDBEF3 is a fixed-point for a=-1.
     * 0x00000000 is a fixed-point for a=0.
     * 0x54F4B637 is a fixed-point for a=0.
     * 0xA26E8046 is a fixed-point for a=0.
     * 0x17FD53DE is a fixed-point for a=2.
     * 0x9384DF01 is a fixed-point for a=4.
     * 0xE4F04315 is a fixed-point for a=4.
     * 0xD43A4C32 is a fixed-point for a=6.
     * 0xDAC33355 is a fixed-point for a=6.
     * 0x4428DE46 is a fixed-point for a=7.
     * 0x8329E33C is a fixed-point for a=7.
     * 0x8B3C89E9 is a fixed-point for a=10.
     * 0x681470D7 is a fixed-point for a=11.
     * 0x29A00ECF is a fixed-point for a=12.
     * 0x37B8EFAB is a fixed-point for a=12.
     * 0x976BF758 is a fixed-point for a=12.
     * <br>
     * The fixed-points for pre- and post-XOR are just one XOR with {@code a} apart.
     *
     * @param args
     */
    public static void mainPostXor(String[] args){
        int idx = 0;
        for (int a = -1; a < 16; a++) {
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 0x10000000; j++) {
                    if (idx == (scrambleInt(idx) ^ a))
                        System.err.printf("0x%08X is a fixed-point for a=%d.\n", idx, a);
                    idx++;
                }
            }
        }
    }

    /**
     * In 0.3.1: 0xBD0F4FA9 and 0xE7AFC875 are fixed-points for scrambleInt().
     */
    public static void mainInt(String[] args){
        int idx = 0;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 0x10000000; j++) {
                if(idx == Scramblers.scrambleInt(idx))
                    System.err.printf(" 0x%08X is a fixed-point.\n", idx);
                idx++;
            }
            System.out.println("Completed " + (i+1) + "/16");
        }
    }
}
