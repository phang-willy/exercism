import java.util.List;
import java.util.ArrayList;

class ProteinTranslator {
    private static final String INVALID_CODON_MESSAGE = "Invalid codon";

    private static String convertToAminoAcid(String codon) {
        return switch (codon) {
            case "AUG" -> "Methionine";
            case "UUU", "UUC" -> "Phenylalanine";
            case "UUA", "UUG" -> "Leucine";
            case "UCU", "UCC", "UCA", "UCG" -> "Serine";
            case "UAU", "UAC" -> "Tyrosine";
            case "UGU", "UGC" -> "Cysteine";
            case "UGG" -> "Tryptophan";
            case "UAA", "UAG", "UGA" -> "STOP";
            default -> throw new IllegalArgumentException(
                    INVALID_CODON_MESSAGE
                );
       };
    }
    
    List<String> translate(String rnaSequence) {
        List<String> sequence = new ArrayList<>();
        
        for (int i = 0; i < rnaSequence.length(); i += 3) {
            if (i + 3 > rnaSequence.length()) {
                throw new IllegalArgumentException(
                    INVALID_CODON_MESSAGE
                );
            }

            String codon = rnaSequence.substring(i, i + 3);
            String aminoAcid = convertToAminoAcid(codon);

            if (aminoAcid.equals("STOP")) {
                break;
            }

            sequence.add(aminoAcid);
        }

        return sequence;
        
    }
}
