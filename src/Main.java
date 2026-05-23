//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Coche coche1 = new Coche();
    coche1.setColor("rojo");
    coche1.setAnio(2026);
    coche1.setModelo("Mustang");


    System.out.println("El coche1 tiene color: "+ coche1.getColor());
    System.out.println("El coche1 tiene el fabricante: "+coche1.getFabricante());
    coche1.arrancar();

    Coche coche2 = new Coche("Tsuru",2010,"Blanco" );
    System.out.println("El coche2 tiene el módelo: "+ coche2.getModelo());
    System.out.println("El coche2 tiene el fabricante: "+coche2.getFabricante());

    Coche coche3 = new Coche("Mitshubishi",2010,"Blanco" );
    //coche3.fabricante = "";
    System.out.println("El coche3 tiene el módelo: "+ coche3.getModelo());
    System.out.println("El coche3 tiene el fabricante: "+coche3.getFabricante());
}
