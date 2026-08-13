import java.security.SecureRandom;
public class GM {
private BigInteger p, q, n, x;
private SecureRandom rnd = new SecureRandom();
public GM(int bits) {
p = BigInteger.probablePrime(bits/2, rnd);
q = BigInteger.probablePrime(bits/2, rnd);
n = p.multiply(q);
do {
x = new BigInteger(bits, rnd).mod(n);
} while (!x.gcd(n).equals(BigInteger.ONE)
|| jacobi(x, n) != 1
|| isQuadraticResidue(x, p) && isQuadraticResidue(x, q));
}
private int jacobi(BigInteger a, BigInteger n) {
return a.modPow(n.subtract(BigInteger.ONE).divide(BigInteger.TWO), n).equals(n.subtract(BigInteger.ONE)) ? -1 : 1;
} private boolean isQuadraticResidue(BigInteger a, BigInteger p) {
return a.modPow(p.subtract(BigInteger.ONE).divide(BigInteger.TWO), p).equals(BigInteger.ONE);
}
public BigInteger getN() { return n; }
public BigInteger getX() { return x; }
public BigInteger encrypt(int m) {
BigInteger r;
do { r = new BigInteger(n.bitLength(), rnd).mod(n); } while (!r.gcd(n).equals(BigInteger.ONE));
BigInteger r2 = r.modPow(BigInteger.TWO, n);
return (m==0 ? r2 : r2.multiply(x).mod(n));
}
public int decrypt(BigInteger c) {
boolean qrP = isQuadraticResidue(c.mod(p), p);
boolean qrQ = isQuadraticResidue(c.mod(q), q);
return (qrP && qrQ) ? 0 : 1;
}public static void main(String[] args) {
GM gm = new GM(512);
int m = 1;
System.out.println("Public (n,x): " + gm.getN() + ", " + gm.getX());
BigInteger c = gm.encrypt(m);
System.out.println("Cipher: " + c);
System.out.println("Decrypted: " + gm.decrypt(c));
}
}