package TwoDFFT;
import org.jtransforms.fft.DoubleFFT_2D;

public class TwoDFFTExample {

    public static void main(String[] args) {
        int rows = 4;
        int cols = 4;

        // Example real-valued 2D input (e.g. tiny grayscale image)
        double[][] input = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        // JTransforms realForwardFull() expects output storage sized [rows][2 * cols]
        // Each complex number is stored as [real, imag]
        double[][] spectrum = new double[rows][2 * cols];

        // Copy real input into the left half
        for (int r = 0; r < rows; r++) {
            System.arraycopy(input[r], 0, spectrum[r], 0, cols);
        }

        DoubleFFT_2D fft = new DoubleFFT_2D(rows, cols);

        // Forward 2D FFT of real input -> full complex spectrum
        fft.realForwardFull(spectrum);

        System.out.println("2D FFT result (complex values):");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                double real = spectrum[r][2 * c];
                double imag = spectrum[r][2 * c + 1];
                System.out.printf("F[%d,%d] = %.3f %.3fi%n", r, c, real, imag);
            }
        }

        System.out.println("2D FFT result (magnitudes values):");
        double[][] magnitude = new double[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                double real = spectrum[r][2 * c];
                double imag = spectrum[r][2 * c + 1];
                magnitude[r][c] = Math.hypot(real, imag);
                System.out.printf("F[%d,%d] = %.3f%n", r, c, magnitude[r][c] );
            }
        }
        // Inverse transform needs complexInverse(..., true)
        // true = scale result back to original size
        fft.complexInverse(spectrum, true);

        System.out.println("\nReconstructed spatial-domain data:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // After inverse, real parts are at even indices
                double reconstructed = spectrum[r][2 * c];
                System.out.printf("%8.3f", reconstructed);
            }
            System.out.println();
        }
    }
}