class ResistorColor {
    int colorCode(String color) {
        String[] colorCode = colors();
        
        for (int count = 0; count < colorCode.length; count++) {
            if (color == colorCode[count]){
                return count;
            }
        }

        return -1;
    }

    String[] colors() {
        return new String[] {
            "black",
            "brown",
            "red",
            "orange",
            "yellow",
            "green",
            "blue",
            "violet",
            "grey",
            "white"
        };
    }
}
