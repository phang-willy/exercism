class RaindropConverter {
    private String plong(int number){
        return toRaindrop(number, 7, "Plong");
    }

    private String plang(int number){
        return toRaindrop(number, 5, "Plang");
    }

    private String pling(int number){
        return toRaindrop(number, 3, "Pling");
    }

    private String toRaindrop(int number, int factor, String word){
        return number % factor == 0 ? word : "";
    }
    
    String convert(int number) {
        String raindrops = pling(number) + plang(number) + plong(number);
        return raindrops.isEmpty() ? Integer.toString(number) : raindrops ;
    }

}
