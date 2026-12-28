class Bob {

    Boolean isAQuesiton(String input) {
        return input.trim().endsWith("?");
    }

    Boolean isSomeoneYelling(String input) {
        return input.chars().anyMatch(Character::isLetter) && input.equals(input.toUpperCase());
    }

    Boolean isSilence(String input) {
        return (input == null || input.isBlank());
    }
    
    String hey(String input) {
        if (isSilence(input)) {
            return "Fine. Be that way!";
        }

        if (isAQuesiton(input) && isSomeoneYelling(input)){
            return "Calm down, I know what I'm doing!";
        }

        if (isAQuesiton(input)){
            return "Sure.";
        }

        if (isSomeoneYelling(input)) {
            return "Whoa, chill out!";
        }

        return "Whatever.";
    }

}