public class Problema3 {

    public String recomendarRiego(double humedadSuelo, double temperatura, boolean previsionLluvia, int hora) {

        String recomendacion = " ";

        if (hora >= 12 && hora <= 16) {
            if (humedadSuelo < 10) {
                recomendacion = "Riego Critico";
            } else {
                recomendacion = "Posponer Riego";
            }
        } else if (humedadSuelo < 20 && temperatura > 25 && !previsionLluvia) {
            recomendacion = "Riego Intenso";
        } else if (humedadSuelo >= 20 && humedadSuelo <= 40 && temperatura > 25 && !previsionLluvia) {
            recomendacion = "Riego Ligero";
        } else if (humedadSuelo < 40 && previsionLluvia) {
            recomendacion = "No Regar";
        } else if (humedadSuelo > 60 && temperatura < 5) {
            recomendacion = "Drenaje de Emergencia";
        }
        return recomendacion;
    }

}
