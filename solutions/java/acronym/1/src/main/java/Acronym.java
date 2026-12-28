class Acronym {
    String accronym = "";
    
    Acronym(String phrase) {
        for (String word : phrase.split("[^a-zA-Z']+")) {
            if (!word.isEmpty()) {
                accronym += Character.toUpperCase(word.charAt(0));
            }
        }
    }

    String get() {
        return accronym;
    }

}
