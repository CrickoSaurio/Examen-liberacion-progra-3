/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

/**
 *
 * @author Cristhian
 */
public class Main {

    public static void main(String args[]) {
        // Pila 1 (Real Madrid - 8 jugadores)
        PilaJ j1 = new PilaJ();
        j1.adi(new Jugador("Thibaut Courtois", "11/05/1992", 1));
        j1.adi(new Jugador("Dani Carvajal", "11/01/1992", 2));
        j1.adi(new Jugador("Eder Militao", "18/01/1998", 3));
        j1.adi(new Jugador("Jude Bellingham", "29/06/2003", 5));
        j1.adi(new Jugador("Vinicius Junior", "12/07/2000", 7));
        j1.adi(new Jugador("Federico Valverde", "22/07/1998", 8));
        j1.adi(new Jugador("Kylian Mbappe", "20/12/1998", 9));
        j1.adi(new Jugador("Luka Modric", "09/09/1985", 10));

// Pila 2 (FC Barcelona - 9 jugadores)
        PilaJ j2 = new PilaJ();
        j2.adi(new Jugador("Marc-Andre ter Stegen", "30/04/1992", 1));
        j2.adi(new Jugador("Pau Cubarsi", "22/01/2007", 2));
        j2.adi(new Jugador("Alejandro Balde", "18/10/2003", 3));
        j2.adi(new Jugador("Ronald Araujo", "07/03/1999", 4));
        j2.adi(new Jugador("Gavi", "05/08/2004", 6));
        j2.adi(new Jugador("Pedri", "25/11/2002", 8));
        j2.adi(new Jugador("Robert Lewandowski", "21/08/1988", 9));
        j2.adi(new Jugador("Raphinha", "14/12/1996", 11));
        j2.adi(new Jugador("Lamine Yamal", "13/07/2007", 19));

// Pila 3 (Manchester City - 7 jugadores)
        PilaJ j3 = new PilaJ();
        j3.adi(new Jugador("Kyle Walker", "28/05/1990", 2));
        j3.adi(new Jugador("Ruben Dias", "14/05/1997", 3));
        j3.adi(new Jugador("John Stones", "28/05/1994", 5));
        j3.adi(new Jugador("Erling Haaland", "21/07/2000", 9));
        j3.adi(new Jugador("Jack Grealish", "10/09/1995", 10));
        j3.adi(new Jugador("Rodri", "22/06/1996", 16));
        j3.adi(new Jugador("Kevin De Bruyne", "28/06/1991", 17));

// Pila 4 (Liverpool - 10 jugadores)
        PilaJ j4 = new PilaJ();
        j4.adi(new Jugador("Alisson Becker", "02/10/1992", 1));
        j4.adi(new Jugador("Virgil van Dijk", "08/07/1991", 4));
        j4.adi(new Jugador("Ibrahima Konate", "25/05/1999", 5));
        j4.adi(new Jugador("Luis Diaz", "13/01/1997", 7));
        j4.adi(new Jugador("Dominik Szoboszlai", "25/10/2000", 8));
        j4.adi(new Jugador("Darwin Nunez", "24/06/1999", 9));
        j4.adi(new Jugador("Alexis Mac Allister", "24/12/1998", 10));
        j4.adi(new Jugador("Mohamed Salah", "15/06/1992", 11));
        j4.adi(new Jugador("Cody Gakpo", "07/05/1999", 18));
        j4.adi(new Jugador("Trent Alexander-Arnold", "07/10/1998", 66));

// Pila 5 (Arsenal - 8 jugadores)
        PilaJ j5 = new PilaJ();
        j5.adi(new Jugador("William Saliba", "24/03/2001", 2));
        j5.adi(new Jugador("Ben White", "08/10/1997", 4));
        j5.adi(new Jugador("Gabriel Magalhaes", "19/12/1997", 6));
        j5.adi(new Jugador("Bukayo Saka", "05/09/2001", 7));
        j5.adi(new Jugador("Martin Odegaard", "17/12/1998", 8));
        j5.adi(new Jugador("Gabriel Jesus", "03/04/1997", 9));
        j5.adi(new Jugador("Gabriel Martinelli", "18/06/2001", 11));
        j5.adi(new Jugador("Declan Rice", "14/01/1999", 41));

// Pila 6 (Bayern Munich - 9 jugadores)
        PilaJ j6 = new PilaJ();
        j6.adi(new Jugador("Manuel Neuer", "27/03/1986", 1));
        j6.adi(new Jugador("Dayot Upamecano", "27/10/1998", 2));
        j6.adi(new Jugador("Kim Min-jae", "15/11/1996", 3));
        j6.adi(new Jugador("Joshua Kimmich", "08/02/1995", 6));
        j6.adi(new Jugador("Serge Gnabry", "14/07/1995", 7));
        j6.adi(new Jugador("Leon Goretzka", "06/02/1995", 8));
        j6.adi(new Jugador("Harry Kane", "28/07/1993", 9));
        j6.adi(new Jugador("Leroy Sane", "11/01/1996", 10));
        j6.adi(new Jugador("Jamal Musiala", "26/02/2003", 42));

// Pila 7 (Inter de Milan - 7 jugadores)
        PilaJ j7 = new PilaJ();
        j7.adi(new Jugador("Yann Sommer", "17/12/1988", 1));
        j7.adi(new Jugador("Denzel Dumfries", "18/04/1996", 2));
        j7.adi(new Jugador("Marcus Thuram", "06/08/1997", 9));
        j7.adi(new Jugador("Lautaro Martinez", "22/08/1997", 10));
        j7.adi(new Jugador("Hakan Calhanoglu", "08/02/1994", 20));
        j7.adi(new Jugador("Nicolo Barella", "07/02/1997", 23));
        j7.adi(new Jugador("Alessandro Bastoni", "13/04/1999", 95));

// Pila 8 (Paris Saint-Germain - 8 jugadores)
        PilaJ j8 = new PilaJ();
        j8.adi(new Jugador("Achraf Hakimi", "04/11/1998", 2));
        j8.adi(new Jugador("Marquinhos", "14/05/1994", 5));
        j8.adi(new Jugador("Fabian Ruiz", "03/04/1996", 8));
        j8.adi(new Jugador("Goncalo Ramos", "20/06/2001", 9));
        j8.adi(new Jugador("Ousmane Dembele", "15/05/1997", 10));
        j8.adi(new Jugador("Vitinha", "13/02/2000", 17));
        j8.adi(new Jugador("Bradley Barcola", "02/09/2002", 29));
        j8.adi(new Jugador("Gianluigi Donnarumma", "25/02/1999", 99));

// Pila 9 (Inter Miami - 10 jugadores)
        PilaJ j9 = new PilaJ();
        j9.adi(new Jugador("Drake Callender", "07/10/1997", 1));
        j9.adi(new Jugador("Sergio Busquets", "16/07/1988", 5));
        j9.adi(new Jugador("Tomas Aviles", "03/02/2004", 6));
        j9.adi(new Jugador("Matias Rojas", "03/11/1995", 7));
        j9.adi(new Jugador("Diego Gomez", "27/03/2003", 8));
        j9.adi(new Jugador("Luis Suarez", "24/01/1987", 9));
        j9.adi(new Jugador("Lionel Messi", "24/06/1987", 10));
        j9.adi(new Jugador("Jordi Alba", "21/03/1989", 18));
        j9.adi(new Jugador("Benjamin Cremaschi", "02/03/2005", 30));
        j9.adi(new Jugador("Federico Redondo", "18/01/2003", 55));

        // Lista Doble Circular 1 (LaLiga - Espana)
        LD_CircularE e1 = new LD_CircularE();
        e1.adiFinal(new Equipo(101, "Real Madrid", "Carlo Ancelotti", j1));
        e1.adiFinal(new Equipo(102, "FC Barcelona", "Hansi Flick", j2));

// Lista Doble Circular 2 (Premier League - Inglaterra)
        LD_CircularE e2 = new LD_CircularE();
        e2.adiFinal(new Equipo(201, "Manchester City", "Pep Guardiola", j3));
        e2.adiFinal(new Equipo(202, "Liverpool", "Arne Slot", j4));
        e2.adiFinal(new Equipo(203, "Arsenal", "Mikel Arteta", j5));

// Lista Doble Circular 3 (Resto del Mundo: Bundesliga, Serie A, Ligue 1, MLS)
        LD_CircularE e3 = new LD_CircularE();
        e3.adiFinal(new Equipo(301, "Bayern Munich", "Vincent Kompany", j6));
        e3.adiFinal(new Equipo(302, "Inter de Milan", "Simone Inzaghi", j7));
        e3.adiFinal(new Equipo(303, "Paris Saint-Germain", "Luis Enrique", j8));
        e3.adiFinal(new Equipo(304, "Inter Miami", "Gerardo Martino", j9));

        CCircularD departamentos = new CCircularD();
        departamentos.adi(new Departamento(1, "Espana", e1));
        departamentos.adi(new Departamento(2, "Inglaterra", e2));
        departamentos.adi(new Departamento(3, "Resto del Mundo", e3));

        departamentos.mostrar();
        
        
        LS_NormalP partidos = new LS_NormalP();
        
    }
}
