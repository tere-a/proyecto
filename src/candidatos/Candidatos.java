/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/*MODIFICACION EJEMPLO COMPARTIR ARCHIVO Y
CLONAR REPOSITORIO */
/* Modificado el martes */
package candidatos;

import java.util.Scanner;

/**
 *
 * @author Tere Arellano
 */
public class Candidatos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner Leer = new Scanner(System.in);
        int candi1 = 0, candi2 = 0, candi3 = 0, candi4 = 0;
        int voto,ganador=0,candidato=0;
        boolean noGanador;
        int totalVotantes = 0;
        do
        {
            System.out.println("PROCESO DE ELECCION");
            System.out.println("CANDIDATOS");
            System.out.println("1. Pedro");
            System.out.println("2. Pablo");
            System.out.println("3. Martha");
            System.out.println("4. Juan");
            System.out.println("5. Salir de la votacion");
            
            
            System.out.println("Ingrese su voto (1 - 4) ");
            voto = Leer.nextInt();
            totalVotantes +=1;
            switch (voto)
            {
                case 1: candi1 +=1;
                        break;
                case 2: candi2 +=1;
                        break;
                case 3: candi3 +=1;
                        break;
                case 4: candi4 +=1;
                        break;
                case 5: System.out.println("Salir para obtener la contabilizacion de los votos de los candidatos");
                        totalVotantes -=1;
                        break;
                default: System.out.println("X Voto invalido. No se contabilizara");
                         totalVotantes -=1;         
            }
        
        }while(voto!=5);
        noGanador = false;
        
        System.out.println("Candidato 1: "+candi1);
        System.out.println("Candidato 2: "+candi2);
        System.out.println("Candidato 3: "+candi3);
        System.out.println("Candidato 4: "+candi4);
        
        if ((candi1==candi2)&& (candi2==candi3)&&(candi3==candi4))
        {
            System.out.println("Empate de los 4 candidatos");
            noGanador = true;
        }
        else
        {
           if ((candi1>candi2)&&(candi1>candi3)&&(candi1>candi4))
           {
               candidato = 1;
               ganador = candi1;
           }
           else
           {
              if ((candi2>candi3)&&(candi2>candi4))
              {
                  candidato = 2;
                  ganador = candi2;
              }
              else
              {
                  if (candi3>candi4)
                  {
                      candidato = 3;
                      ganador = candi3;
                  }
                  else
                  {
                      candidato = 4;
                      ganador = candi4;
                  }
              
              }
              
              
           }    
               
        }
        
        if (noGanador == false)
        {
            System.out.println("El ganador es el candidato "+candidato+" con : "+ganador+" voto(s)");
        }
        System.out.println("Cantidad total de Votantes  "+totalVotantes);
        
        
        

      /*  System.out.println("=== Proceso de Elección ===");
        System.out.println("Candidatos:");
        System.out.println("1. Candidato A");
        System.out.println("2. Candidato B");
        System.out.println("3. Candidato C");
        System.out.println("4. Candidato D");

        do {
            System.out.print("\nIngrese su voto (1-4): ");
            voto = Leer.nextInt();
            totalVotantes++;

            switch (voto) {
                case 1:
                    candidato1++;
                    break;
                case 2:
                    candidato2++;
                    break;
                case 3:
                    candidato3++;
                    break;
                case 4:
                    candidato4++;
                    break;
                default:
                    System.out.println("❌ Voto inválido. No se contabiliza.");
                    totalVotantes--; // No contar voto inválido
            }

            System.out.print("¿Desea registrar otro voto? (S/N): ");
            continuar = Leer.next().toUpperCase().charAt(0);

        } while (continuar == 'S');

        // Mostrar resultados
        System.out.println("\n=== Resultados de la Elección ===");
        System.out.println("Candidato A: " + candidato1 + " votos");
        System.out.println("Candidato B: " + candidato2 + " votos");
        System.out.println("Candidato C: " + candidato3 + " votos");
        System.out.println("Candidato D: " + candidato4 + " votos");
        System.out.println("Total de personas que votaron: " + totalVotantes);

        // Determinar el ganador
        int maxVotos = Math.max(Math.max(candidato1, candidato2), Math.max(candidato3, candidato4));
        System.out.print("✅ El candidato ganador es: ");

        if (maxVotos == candidato1) {
            System.out.println("Candidato A");
        } else if (maxVotos == candidato2) {
            System.out.println("Candidato B");
        } else if (maxVotos == candidato3) {
            System.out.println("Candidato C");
        } else {
            System.out.println("Candidato D");
        }

        Leer.close();*/
    }
        
        
        
        
    }
    

