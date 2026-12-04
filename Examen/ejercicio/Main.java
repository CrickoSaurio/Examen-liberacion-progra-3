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

// Partido 1: Real Madrid (101) vs FC Barcelona (102) - 4 goles, 3 faltas
        NodoP p1 = new NodoP("12/01/2026", 101, 102);
        p1.agregarGoles(7, 5, 101, 14);
        p1.agregarGoles(9, 19, 102, 28);
        p1.agregarGoles(9, 8, 101, 61);
        p1.agregarGoles(11, 8, 102, 79);
        p1.agregarFalta(2, 101, 22, "Amarilla");
        p1.agregarFalta(4, 102, 45, "Amarilla");
        p1.agregarFalta(6, 102, 83, "Roja");
        partidos.adiFinal(p1);

// Partido 2: Manchester City (201) vs Liverpool (202) - 3 goles, 2 faltas
        NodoP p2 = new NodoP("19/01/2026", 201, 202);
        p2.agregarGoles(9, 17, 201, 19);
        p2.agregarGoles(11, 66, 202, 54);
        p2.agregarGoles(16, -1, 201, 88);
        p2.agregarFalta(3, 201, 37, "Amarilla");
        p2.agregarFalta(5, 202, 71, "Amarilla");
        partidos.adiFinal(p2);

// Partido 3: Arsenal (203) vs Manchester City (201) - 2 goles, 4 faltas
        NodoP p3 = new NodoP("26/01/2026", 203, 201);
        p3.agregarGoles(7, 8, 203, 33);
        p3.agregarGoles(9, 10, 201, 76);
        p3.agregarFalta(41, 203, 18, "Amarilla");
        p3.agregarFalta(2, 201, 49, "Amarilla");
        p3.agregarFalta(6, 203, 64, "Amarilla");
        p3.agregarFalta(5, 201, 89, "Amarilla");
        partidos.adiFinal(p3);

// Partido 4: Bayern Munich (301) vs Inter de Milan (302) - 5 goles, 1 falta
        NodoP p4 = new NodoP("02/02/2026", 301, 302);
        p4.agregarGoles(9, 42, 301, 11);
        p4.agregarGoles(10, 23, 302, 25);
        p4.agregarGoles(10, 6, 301, 40);
        p4.agregarGoles(9, 2, 302, 67);
        p4.agregarGoles(42, -1, 301, 85);
        p4.agregarFalta(2, 301, 58, "Amarilla");
        partidos.adiFinal(p4);

// Partido 5: Paris Saint-Germain (303) vs Inter Miami (304) - 4 goles, 0 faltas
        NodoP p5 = new NodoP("09/02/2026", 303, 304);
        p5.agregarGoles(10, 2, 303, 15);
        p5.agregarGoles(10, 18, 304, 39);
        p5.agregarGoles(9, 17, 303, 62);
        p5.agregarGoles(9, 10, 304, 81);
        partidos.adiFinal(p5);

// Partido 6: Liverpool (202) vs Arsenal (203) - 3 goles, 5 faltas
        NodoP p6 = new NodoP("16/02/2026", 202, 203);
        p6.agregarGoles(7, 10, 202, 21);
        p6.agregarGoles(9, 11, 203, 48);
        p6.agregarGoles(9, 11, 202, 74);
        p6.agregarFalta(4, 202, 12, "Amarilla");
        p6.agregarFalta(4, 203, 31, "Amarilla");
        p6.agregarFalta(8, 202, 55, "Amarilla");
        p6.agregarFalta(2, 203, 69, "Amarilla");
        p6.agregarFalta(41, 203, 90, "Roja");
        partidos.adiFinal(p6);

// Partido 7: FC Barcelona (102) vs Bayern Munich (301) - 5 goles, 2 faltas
        NodoP p7 = new NodoP("23/02/2026", 102, 301);
        p7.agregarGoles(9, 8, 102, 9);
        p7.agregarGoles(19, -1, 102, 27);
        p7.agregarGoles(9, 7, 301, 51);
        p7.agregarGoles(8, 10, 301, 68);
        p7.agregarGoles(11, 19, 102, 84);
        p7.agregarFalta(3, 301, 35, "Amarilla");
        p7.agregarFalta(2, 102, 77, "Amarilla");
        partidos.adiFinal(p7);

// Partido 8: Inter de Milan (302) vs Paris Saint-Germain (303) - 2 goles, 6 faltas
        NodoP p8 = new NodoP("02/03/2026", 302, 303);
        p8.agregarGoles(20, -1, 302, 43);
        p8.agregarGoles(29, 8, 303, 72);
        p8.agregarFalta(95, 302, 16, "Amarilla");
        p8.agregarFalta(5, 303, 29, "Amarilla");
        p8.agregarFalta(23, 302, 50, "Amarilla");
        p8.agregarFalta(2, 303, 63, "Amarilla");
        p8.agregarFalta(2, 302, 78, "Amarilla");
        p8.agregarFalta(5, 303, 86, "Roja");
        partidos.adiFinal(p8);

// Partido 9: Inter Miami (304) vs Real Madrid (101) - 4 goles, 1 falta
        NodoP p9 = new NodoP("09/03/2026", 304, 101);
        p9.agregarGoles(10, 5, 304, 17);
        p9.agregarGoles(5, 10, 101, 34);
        p9.agregarGoles(7, 9, 101, 59);
        p9.agregarGoles(9, 7, 101, 82);
        p9.agregarFalta(6, 304, 65, "Amarilla");
        partidos.adiFinal(p9);

// Partido 10: Real Madrid (101) vs Manchester City (201) - 4 goles, 3 faltas
        NodoP p10 = new NodoP("16/03/2026", 101, 201);
        p10.agregarGoles(8, -1, 101, 13);
        p10.agregarGoles(17, 10, 201, 38);
        p10.agregarGoles(9, 17, 201, 66);
        p10.agregarGoles(9, 7, 101, 91);
        p10.agregarFalta(3, 101, 24, "Amarilla");
        p10.agregarFalta(16, 201, 53, "Amarilla");
        p10.agregarFalta(2, 101, 80, "Amarilla");
        partidos.adiFinal(p10);

// Partido 11: FC Barcelona (102) vs Liverpool (202) - 3 goles, 2 faltas
        NodoP p11 = new NodoP("23/03/2026", 102, 202);
        p11.agregarGoles(11, 3, 102, 20);
        p11.agregarGoles(18, 7, 202, 47);
        p11.agregarGoles(11, -1, 202, 75);
        p11.agregarFalta(4, 102, 41, "Amarilla");
        p11.agregarFalta(5, 202, 87, "Amarilla");
        partidos.adiFinal(p11);

// Partido 12: Arsenal (203) vs Bayern Munich (301) - 2 goles, 4 faltas
        NodoP p12 = new NodoP("30/03/2026", 203, 301);
        p12.agregarGoles(8, 7, 203, 30);
        p12.agregarGoles(9, -1, 301, 60);
        p12.agregarFalta(4, 203, 15, "Amarilla");
        p12.agregarFalta(6, 301, 44, "Amarilla");
        p12.agregarFalta(41, 203, 70, "Amarilla");
        p12.agregarFalta(2, 301, 88, "Roja");
        partidos.adiFinal(p12);

// Partido 13: Inter de Milan (302) vs Inter Miami (304) - 3 goles, 2 faltas
        NodoP p13 = new NodoP("06/04/2026", 302, 304);
        p13.agregarGoles(10, 20, 302, 18);
        p13.agregarGoles(8, 10, 304, 52);
        p13.agregarGoles(9, 23, 302, 79);
        p13.agregarFalta(55, 304, 36, "Amarilla");
        p13.agregarFalta(95, 302, 84, "Amarilla");
        partidos.adiFinal(p13);

    }
}
