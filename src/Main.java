public class Main {
    public static void main(String [] args) {
        Vehiculos vehiculos1 = new Vehiculos("ABC-123", "Toyota", "Corolla", "Blanco", 2022);
        Vehiculos vehiculos2 = new Vehiculos("DEF-456", "Ford", "Mustang", "Rojo_vino", 2020);
        Vehiculos vehiculos3 = new Vehiculos("GHI-789", "Chevrolet", "Onix", "Gris_plata", 2023);

        System.out.println("Placa:"+ vehiculos1.getPlaca());
        System.out.println("Marca:"+ vehiculos1.getMarca());
        System.out.println("Modelo:"+ vehiculos1.getModelo());
        System.out.println("Color:"+ vehiculos1.getColor());
        System.out.println("Year:"+ vehiculos1.getYear());

        System.out.println("Placa:"+ vehiculos2.getPlaca());
        System.out.println("Marca:"+ vehiculos2.getMarca());
        System.out.println("Modelo:"+ vehiculos2.getModelo());
        System.out.println("Color:"+ vehiculos2.getColor());
        System.out.println("Year:"+ vehiculos2.getYear());

        System.out.println("Placa:"+ vehiculos3.getPlaca());
        System.out.println("Marca:"+ vehiculos3.getMarca());
        System.out.println("Modelo:"+ vehiculos3.getModelo());
        System.out.println("Color:"+ vehiculos3.getColor());
        System.out.println("Year:"+ vehiculos3.getYear());

    }
}





