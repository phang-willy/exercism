class SqueakyClean {
    static String clean(String identifier) {
        char[] chars = identifier.toCharArray();

        StringBuilder builder = new StringBuilder();

        for (int counter = 0; counter < chars.length; counter++){           
            if (Character.isWhitespace(chars[counter])){
                builder.append("_");
            } else if (Character.isDigit(chars[counter])) {
                switch (chars[counter]) {
                    case '4': builder.append("a"); break;
                    case '3': builder.append("e"); break;
                    case '0': builder.append("o"); break;
                    case '1': builder.append("l"); break;
                    case '7': builder.append("t"); break;
                    default: continue;
                }
            } else if (chars[counter] == '-'){
                if (counter+1 < chars.length && Character.isLetter(chars[counter+1])) {
                    chars[counter+1] = Character.toUpperCase(chars[counter+1]);
                }
            } else if (Character.isLetter(chars[counter])){
                builder.append(chars[counter]);
            }
        }

        String builtString = builder.toString();
        return builtString;
    }
}
