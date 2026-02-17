import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class Main {
    static final int TAM = 12;
    static char[][] talbero = new char[TAM][TAM];
    static Scanner scanner = new Scanner(System.in);
    //Jugadores
    static final char JUGADORA = 'A';
    static int filA = 0;
    static int colA = 0;
    static int[] posJugA = new int[2];
    static final char JUGADORS = 'S';
    static int filS = 11;
    static int colS = 11;
    //Elementos
    static final char VACIO = 'L';
    static final char MUROS = '#';
    static final char MOBS = 'M';
    static final char POCIONES = 'P';
    static final char PORTALESE = 'E';
    static final char PORTALEST = 'T';
    //Cantidades
    static int cantMuros = 10;
    static int cantMobs = 12;
    static int cantPociones = 4;
    static int cantPortales = 2;
    //Vidas, Contadores y Objetivo
    static int vidasA = 5;
    static int contadorMobsA=0;
    static int vidasS = 5;
    static int contadorMobsS=0;
    static boolean escudo = false;
    static int[][] posPortalesE = new int[2][2];
    static int[][] posPortalesT = new int[2][2];


    static void rellenarTablero (){
        for (int i = 0; i < talbero.length ; i++) {
            for (int j = 0; j <talbero[i].length ; j++) {
                talbero[i][j]=VACIO;
            }
        }
    }
    static void imprimirTablero (){
        for (int i = 0; i < talbero.length ; i++) {
            for (int j = 0; j <talbero[i].length ; j++) {
                System.out.print(talbero[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void colocarMuros (){
        int i = 0;
        while (i<cantMuros){
            int f = (int)(Math.random()*TAM);
            int c = (int)(Math.random()*TAM);
            if (talbero[f][c]=='L'){
                talbero[f][c]=MUROS;
                i++;
            }
        }
    }
    static void colocarMobs (){
        int i=0;
        while (i<cantMobs){
            int f = (int)(Math.random()*TAM);
            int c = (int)(Math.random()*TAM);
            if (talbero[f][c]=='L'){
                talbero[f][c]=MOBS;
                i++;
            }
        }
    }
    static void colocarPociones (){
        int i=0;
        while (i<cantPociones){
            int f = (int)(Math.random()*TAM);
            int c = (int)(Math.random()*TAM);
            if (talbero[f][c]=='L'){
                talbero[f][c]=POCIONES;
                i++;
            }
        }
    }
    static void colocarPortalesE (){
        int i=0;

        while (i<cantPortales){
            int f = (int)(Math.random()*TAM);
            int c = (int)(Math.random()*TAM);
            if (talbero[f][c]=='L'){
                talbero[f][c]=PORTALESE;
                posPortalesE[i][0]=f;
                posPortalesE[i][1]=c;
                i++;
            }
        }
    }
    static void colocarPortalesT (){
        int i=0;
        while (i<cantPortales){
            int f = (int)(Math.random()*TAM);
            int c = (int)(Math.random()*TAM);
            if (talbero[f][c]=='L'){
                talbero[f][c]=PORTALEST;
                posPortalesT[i][0]=f;
                posPortalesT[i][1]=c;
                i++;
            }
        }
    }
    static int filNueva (String tecla, int f){
        switch (tecla){
            case"W":{
                return f-1;
            }
            case "WW":{
                return f-2;
            }
            case"S":{
                return f+1;
            }
            case"SS":{
                return f+2;
            }
        }
        return f;
    }
    static int colNueva (String tecla, int c){
        switch (tecla){
            case"A":{
                return c-1;
            }
            case"AA":{
                return c-2;
            }
            case"D":{
                return c+1;
            }
            case"DD":{
                return c+2;
            }
        }
        return c;
    }

    static boolean esMuro (char c){
        return c==MUROS;
    }
    static boolean esMob (char c){
        return c==MOBS;
    }
    static void aplicarEfectoMobA (){

        vidasA--;
        contadorMobsA++;
        cantMobs--;
    }
    static void aplicarEfectoMobS (){
        vidasS--;
        contadorMobsS++;
        cantMobs--;
    }
    static boolean esPocion (char c){
        return c==POCIONES;
    }
    static void aplicarEfectoPocionA (){
        vidasA+=2;
    }
    static void aplicarEfectoPocionS (){
        vidasS+=2;
    }
    static boolean esPortalE (char c){
        return c==PORTALESE;
    }
    static void aplicarEfectoPortalE (){
        escudo = true;
    }

    static boolean esPortalT (char c){
        return c==PORTALEST;
    }
    static void aplicarEfectoPortalT (char jugador){
        if (jugador==JUGADORA){
            System.out.println("Has entrado al portal T, tu rival pierde una vida");
            vidasS--;
        }
        if (jugador==JUGADORS){
            System.out.println("Has entrado al portal T, tu rival pierde una vida");
            vidasA--;
        }

    }

    static int[] tableroToroidal(int f, int c){
        if (f < 0) f = TAM - 1;      // 11
        if (f >= TAM) f = 0;         // 12 -> 0
        if (c < 0) c = TAM - 1;
        if (c >= TAM) c = 0;
        return new int[]{f, c};
    }

    static void moverAlex (){
        System.out.println("Mueve a Alex WASD, doble con WW...");
        String respuesta= scanner.nextLine();
        int f = filNueva(respuesta,filA);
        int c = colNueva(respuesta,colA);
        int[] pos = tableroToroidal(f,c);
        f=pos[0];
        c=pos[1];
        int fMid = (posJugA[0] + f) / 2;
        int cMid = (posJugA[1] + c) / 2;


        //2 Mov

        if (esMuro(talbero[fMid][cMid])){
            System.out.println("Te has chocado con un Muro");
            return;
        }
        if (talbero[fMid][cMid]==JUGADORS){
            System.out.println("Te has chocado con tu rival, vuelves a tu pos ");
            return;
        }

        //1 Mov
        if (esMuro(talbero[f][c])){
            System.out.println("Te has chocado con un Muro");
            return;
        }
        if (esPocion(talbero[f][c])){
            aplicarEfectoPocionA();
            System.out.println("Has cogido una poción, te ha sumado dos puntos de vida, vida total " + vidasA );
        }
        if (esMob(talbero[f][c])){
            for (int i = 0; i < 1; i++) {
                if (escudo){
                    System.out.println("Has roto tu escudo ");
                    escudo=false;
                    break;
            }else{
                    aplicarEfectoMobA();
                    System.out.println("Te has chocado con un Mob, has perdido una vida, te quedan " + vidasA + " Vidas. Tu contador de Mobs comidos es " +contadorMobsA);
                }
            }
        }
        if (esPortalE(talbero[f][c])){
            int f2=-1;
            int c2=-1;
            aplicarEfectoPortalE();

            if (f==posPortalesE[0][0] && c==posPortalesE[0][1]){
                f2 = posPortalesE[1][0];
                c2 = posPortalesE[1][1];
            }
            if (f==posPortalesE[1][0] && c==posPortalesE[1][1]){
                f2 = posPortalesE[0][0];
                c2 = posPortalesE[0][1];
            }
            talbero[posPortalesE[0][0]][posPortalesE[0][1]]='L';
            talbero[posPortalesE[1][0]][posPortalesE[1][1]]='L';
            f = f2;
            c = c2;

        }
        if (esPortalT(talbero[f][c])){
            int f2=-1;
            int c2=-1;
            aplicarEfectoPortalT(JUGADORA);
            if (f==posPortalesT[0][0] && c==posPortalesT[0][1]){
                f2 = posPortalesT[1][0];
                c2 = posPortalesT[1][1];
            }
            if (f==posPortalesT[1][1] && c==posPortalesT[0][1]){
                f2 = posPortalesT[0][0];
                c2 = posPortalesT[0][1];
            }
            talbero[posPortalesT[0][0]][posPortalesT[0][1]]='L';
            talbero[posPortalesT[1][0]][posPortalesT[1][1]]='L';
            f=f2;
            c=c2;
        }


        if (talbero[f][c]==JUGADORS){
            System.out.println("Te has chocado con tu rival, vuelves a tu pos ");
            return;
        }


        talbero[f][c]=JUGADORA;
        talbero[filA][colA]=VACIO;
        filA=f;
        colA=c;
    }

    public static void main(String[] args) {
        rellenarTablero();
        talbero[0][0]=JUGADORA;
        talbero[11][11]=JUGADORS;
        colocarMuros();
        colocarMobs();
        colocarPociones();
        colocarPortalesE();
        colocarPortalesT();
        imprimirTablero();

        do {
            moverAlex();
            imprimirTablero();

            if (vidasA<0){
                System.out.println("Steve ha ganado");
                break;
            }
            if (vidasS<0){
                System.out.println("Alex ha ganado");
                break;
            }



        }while (cantMobs>0);

        if (contadorMobsA>contadorMobsS){
            System.out.println("Ha ganado Alex, mató a " + contadorMobsA + " Mobs.");

        }else{
            System.out.println("Ha ganado Steve, mató a " +contadorMobsS + " Mobs.");
        }

    }
}