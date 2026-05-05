package rh;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;


public class Main{
    public static void main(String[] args) {
         Locale.setDefault(new Locale("pt", "BR")) ;
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Funcionario>lista = new ArrayList<>();
        
        System.out.print("Quantos funcionarios deseja cadastrar (max 10)?");
        int qtd = sc.nextInt();
        sc.nextLine();
        
        for(int i = 0; i < qtd; i++){
            System.out.println("\nFuncionario" + (i + 1));
            System.out.print("Tipo(1-Assalariano / 2-Horista):");
            
            int tipo = sc.nextInt();
            sc.nextLine();
            
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            
            System.out.print("CPF: ");
            String cpf = sc.nextLine();
            
            System.out.print("Endereço: ");
            String endereco = sc.nextLine();
            
            System.out.print("Telefone: ");
            String telefone = sc.nextLine();
            
            System.out.print("Setor: ");
            String setor = sc.nextLine();
            
            if (tipo ==1){
                System.out.print("Salario: ");
                double salario = sc.nextDouble();
                
                lista.add(new Assalariado(nome, cpf, endereco, telefone, setor, salario));
                
            }else{
                System.out.print("Horas trabalhadas: ");
                double horas = sc.nextDouble();
                
                System.out.print("Valor por hora: ");
                double valorHora = sc.nextDouble();
                
                lista.add(new Horista(nome, cpf, endereco, telefone, setor, horas, valorHora));
            }          
        }
        
        //Mostrar dados
        System.out.println("\n---DADOS DOS FUNCIONARIOS---");
        for(Funcionario f: lista){
            f.mostrarDados();
            System.out.printf("Pagamento: R$ %.2f%n " , f.calcularPagamento());
            System.out.println("----------------------");
        }
        
        //Aumento
        System.out.println("\nDigite o percentual de aumento: ");
        
        double aumento = sc.nextDouble();
        
        for(Funcionario f: lista){
            f.aplicarAumento(aumento);
        }
        
        //Mostrar aumento
        System.out.println("\n---APÓS AUMENTO---");
        for(Funcionario f: lista){
            f.mostrarDados();
            System.out.printf("Novo pagamento: R$ %.2f%n " , f.calcularPagamento());
            System.out.println("----------------");
        }
        
        sc.close();
    }
    
}