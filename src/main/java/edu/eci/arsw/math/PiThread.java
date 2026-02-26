package edu.eci.arsw.math;

public class PiThread extends Thread {
    private static int DIGITS_PER_SUM = 8;
    private static final double Epsilon = 1e-17;
    private final int startPosition;
    private final int count;
    private final byte[] resultBuffer;
    private final int bufferOffset;
    private final PausedControl pauseControl;

    private volatile int digitsProcesed;
    
    public PiThread (int startPosition, int count, byte[] resultBuffer, int bufferOffset, PausedControl pauseControl){
        this.startPosition = startPosition;
        this.count= count;
        this.resultBuffer = resultBuffer;
        this.bufferOffset = bufferOffset;
        this.pauseControl = pauseControl;
    }

    @Override
    public void run(){
        int start = startPosition;
        double sum = 0;
        for (int i = 0; i<count ; i++){
            if (i % DIGITS_PER_SUM ==  0){
                sum = 4 * bbpSum(1, start)
                        - 2 * bbpSum(4, start)
                        - bbpSum(5, start)
                        - bbpSum(6, start);

                start += DIGITS_PER_SUM;
                pauseControl.checkPause();
            }
            sum = 16 * (sum - Math.floor(sum));
            resultBuffer[bufferOffset + i] = (byte)digitsProcesed++;
        }
    }
    public int getDigitsProcesed(){
        return digitsProcesed;
    }

    public int getStartPosition(){return startPosition;}

    public static double bbpSum(int n, int m){
        double sum = 0;
        int d = m;
        int power = n;

        while (true) {
            double term;

            if (power > 0) {
                term = (double) hexExponentModulo(power, d) / d;
            } else {
                term = Math.pow(16, power) / d;
                if (term < Epsilon) {
                    break;
                }
            }

            sum += term;
            power--;
            d += 8;
        }

        return sum;
    }


    private static int hexExponentModulo(int p, int m) {
        int power = 1;
        while (power * 2 <= p) {
            power *= 2;
        }

        int result = 1;

        while (power > 0) {
            if (p >= power) {
                result *= 16;
                result %= m;
                p -= power;
            }

            power /= 2;

            if (power > 0) {
                result *= result;
                result %= m;
            }
        }

        return result;
    }


}
