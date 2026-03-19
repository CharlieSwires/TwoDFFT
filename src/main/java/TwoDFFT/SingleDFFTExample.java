package TwoDFFT;

import org.jtransforms.fft.DoubleFFT_1D;

public class SingleDFFTExample {

    public static void main(String[] args) {

        int N = 8;

        // Example signal (real-valued)
        double[] signal = {1, 1, 1, 1, 0, 0, 0, 0};

        // JTransforms stores complex numbers as [real, imag, real, imag, ...]
        double[] data = new double[2 * N];

        // Copy real signal into even indices (imaginary parts = 0)
        for (int i = 0; i < N; i++) {
            data[2 * i] = signal[i];     // real
            data[2 * i + 1] = 0.0;       // imaginary
        }

        DoubleFFT_1D fft = new DoubleFFT_1D(N);

        // Forward FFT
        fft.complexForward(data);

        System.out.println("FFT result:");
        for (int i = 0; i < N; i++) {
            double real = data[2 * i];
            double imag = data[2 * i + 1];
            System.out.printf("F[%d] = %.3f %.3fi%n", i, real, imag);
        }

        // Magnitude spectrum
        System.out.println("\nMagnitude:");
        for (int i = 0; i < N; i++) {
            double real = data[2 * i];
            double imag = data[2 * i + 1];
            double mag = Math.hypot(real, imag);
            System.out.printf("|F[%d]| = %.3f%n", i, mag);
        }

        // Inverse FFT (true = scale back)
        fft.complexInverse(data, true);

        System.out.println("\nReconstructed signal:");
        for (int i = 0; i < N; i++) {
            double reconstructed = data[2 * i];
            System.out.printf("%.3f ", reconstructed);
        }
    }
}