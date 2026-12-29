public class Hamming {
    private String left;
    private String right;
    
    public Hamming(String leftStrand, String rightStrand) {
        if (leftStrand.length() != rightStrand.length()){
            throw new IllegalArgumentException("strands must be of equal length");
        }

        this.left = leftStrand;
        this.right = rightStrand;
    }

    public int getHammingDistance() {
        int hammingDistance = 0;
        
        for (int i = 0; i < this.left.length(); i++){
            if (this.left.charAt(i) != this.right.charAt(i)){
                hammingDistance++;
            }
        }

        return hammingDistance;
    }
}
