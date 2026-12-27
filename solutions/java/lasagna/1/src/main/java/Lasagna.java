public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        int cookingTime = 40;
        return cookingTime;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int timeInOven){
        return expectedMinutesInOven() - timeInOven;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layers){
        int timePerLayer = 2;
        return layers * timePerLayer;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layers, int timeInOven){
        int preparationTotalInMinutes = preparationTimeInMinutes(layers);
        return preparationTotalInMinutes + timeInOven;
    }
}
