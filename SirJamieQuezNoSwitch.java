/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sir.jamie.quez.no.pkgswitch;
import java.util.Scanner;
import static java.lang.Math.*;

/**
 *
 * @author Student
 */
public class SirJamieQuezNoSwitch {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ================================
        // Problem 1: Trigonometric Function Calculator
        // ================================
        System.out.println("Problem 1: Trigonometric Function Calculator");
        System.out.print("Enter angle in degrees: ");
        double angleDeg = input.nextDouble();
        double angleRad = toRadians(angleDeg);

        System.out.println("Choose function (1: Sine, 2: Cosine, 3: Tangent, 4: All three): ");
        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("sin(" + angleDeg + ") = " + sin(angleRad));
        } else if (choice == 2) {
            System.out.println("cos(" + angleDeg + ") = " + cos(angleRad));
        } else if (choice == 3) {
            // Tangent undefined at 90° and 270°
            if (abs(angleDeg % 180 - 90) < 1e-6) {
                System.out.println("Warning: Tangent is undefined at " + angleDeg + "°");
            } else {
                System.out.println("tan(" + angleDeg + ") = " + tan(angleRad));
            }
        } else {
            System.out.println("sin(" + angleDeg + ") = " + sin(angleRad));
            System.out.println("cos(" + angleDeg + ") = " + cos(angleRad));
            if (abs(angleDeg % 180 - 90) < 1e-6) {
                System.out.println("Warning: Tangent is undefined at " + angleDeg + "°");
            } else {
                System.out.println("tan(" + angleDeg + ") = " + tan(angleRad));
            }
        }

        // --- Critical Thinking Answers ---
        // Q1: Why convert degrees to radians? -> Math trig functions in Java use radians.
        // Q2: Why tangent undefined at 90° & 270°? -> cos = 0, dividing by 0 is undefined.
        // Q3: How to add reciprocal functions? -> Use 1/sin, 1/cos, 1/tan.

        // ================================
        // Problem 2: Angle Quadrant Detector
        // ================================
        System.out.println("\nProblem 2: Angle Quadrant Detector");
        System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();

        // Normalize angle between 0° and 360°
        angle = ((angle % 360) + 360) % 360;

        if (angle == 0 || angle == 180) {
            System.out.println("Angle is on the X-axis");
        } else if (angle == 90 || angle == 270) {
            System.out.println("Angle is on the Y-axis");
        } else if (angle > 0 && angle < 90) {
            System.out.println("Quadrant I: sin +, cos +, tan +");
        } else if (angle > 90 && angle < 180) {
            System.out.println("Quadrant II: sin +, cos -, tan -");
        } else if (angle > 180 && angle < 270) {
            System.out.println("Quadrant III: sin -, cos -, tan +");
        } else {
            System.out.println("Quadrant IV: sin -, cos +, tan -");
        }

        // --- Critical Thinking Answers ---
        // Q1: Why normalize angle? -> To make calculations easier (keep within 0–360).
        // Q2: How signs change? -> Each quadrant flips sine, cosine, tangent signs.
        // Q3: Special axes? -> Need separate handling (angle exactly 0°, 90°, 180°, 270°).

        // ================================
        // Problem 3: Right Triangle Solver
        // ================================
        System.out.println("\nProblem 3: Right Triangle Solver");
        System.out.println("Enter two sides of a right triangle:");
        System.out.print("Side a: ");
        double a = input.nextDouble();
        System.out.print("Side b: ");
        double b = input.nextDouble();

        double c = sqrt(pow(a, 2) + pow(b, 2));
        double angleA = toDegrees(atan(a / b));
        double angleB = 90 - angleA;
        double area = (a * b) / 2;

        System.out.println("Hypotenuse c = " + c);
        System.out.println("Angle A = " + angleA);
        System.out.println("Angle B = " + angleB);
        System.out.println("Area = " + area);

        // --- Critical Thinking Answers ---
        // Q1: Why angles < 90°? -> In a right triangle, only one 90° allowed.
        // Q2: Different cases? -> Program must check which values are given.
        // Q3: Invalid triangle? -> Wrong inputs break Pythagoras relationship.

        // ================================
        // Problem 4: Trigonometric Identity Verifier
        // ================================
        System.out.println("\nProblem 4: Trigonometric Identity Verifier");
        System.out.print("Enter angle in degrees: ");
        double thetaDeg = input.nextDouble();
        double theta = toRadians(thetaDeg);

        double lhs1 = pow(sin(theta), 2) + pow(cos(theta), 2);
        System.out.println("Identity 1: sin²θ + cos²θ = 1 → " + lhs1);

        if (abs(lhs1 - 1) < 1e-6) {
            System.out.println("✔ Holds true");
        } else {
            System.out.println("✘ Difference = " + (lhs1 - 1));
        }

        // --- Critical Thinking Answers ---
        // Q1: Why tolerance? -> Floating-point errors (e.g., 0.9999999 instead of 1).
        // Q2: Most error? -> Tangent/secant identity (division amplifies errors).
        // Q3: Extend? -> Add sin(3θ), cos(2θ), etc.

        // ================================
        // Problem 5: Wave Properties Analyzer
        // ================================
        System.out.println("\nProblem 5: Wave Properties Analyzer");
        System.out.print("Enter amplitude: ");
        double A = input.nextDouble();
        System.out.print("Enter frequency (Hz): ");
        double f = input.nextDouble();
        System.out.print("Enter phase shift (radians): ");
        double phi = input.nextDouble();
        System.out.print("Enter time (seconds): ");
        double t = input.nextDouble();

        double value = A * sin(2 * PI * f * t + phi);
        System.out.println("Wave value at time " + t + " = " + value);

        // --- Critical Thinking Answers ---
        // Q1: Peak/trough detection? -> Check if sin(...) = ±1.
        // Q2: Next peak? -> Solve 2πft + φ = π/2 + 2kπ.
        // Q3: Non-sinusoidal? -> Replace sin with other functions (square, sawtooth).

        // ================================
        // EXTRA REVIEW QUIZ (with answers)
        // ================================
        // Q1: Convert 180° to radians. -> Answer: π radians (≈ 3.14159)
        // Q2: What is sin(90°)? -> Answer: 1
        // Q3: Which quadrant is 200° in? -> Answer: Quadrant III
        // Q4: Formula for hypotenuse? -> Answer: c² = a² + b²
        // Q5: Identity check: sin²θ + cos²θ = ? -> Answer: 1

        input.close();
    }
}
    
    

