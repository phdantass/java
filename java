/**
 * 
 */
package cursodejava2;

/**
 * 
 */
public class Hello {
	public static void main(String[]args) {
		String nome;
		nome ="PEDRO HENRIQUE DANTAS SILVA";
		int idade=17;
		char sexo='M';
		double temperatura=20.8;
		double x = 10;
		
		
		System.out.println("Seja bem-vindo "+nome);
		System.out.println("Idade: "+idade);
		System.out.println("Sexo: "+sexo);
		System.out.println("Temperatura: "+temperatura+"C°");
		System.out.println();
		System.out.println("**************************************");
		System.out.println();
		System.out.println("Eu tenho 10 Reais");
		System.out.println();
		System.out.println("Meu pai me deu mais 10 reais, e eu fiquei com: R$"+(x+10));
		System.out.println();
		System.out.println("Eu comprei  3 pirulitos de 1 real, e eu fiquei com: R$"+(x+10-3));
		System.out.println();
		System.out.println("Eu investi o meu dinheiro e o que eu tinha triplicou, e eu fiquei com: R$"+((x+10-3))*3);
		System.out.println();
		System.out.println("Minha mãe falou para eu dividir com os meus três irmãos, e eu fiquei com: R$"+(((x+10-3))*3)/4);
		System.out.println();
		System.out.println("E no final sobrou: R$"+(((x+10-3))*3)%4);
		System.out.println();
		System.out.println("Pórem minha mãe pediu uma porcentagem de 17,5% do dinheiro que eu ganhei, e fiquei com: R$"+(((((x+10-3))*3)%4)-((((x+10-3))*3)%4)*0.175));
		
		
		
		
		
	}

}


Só se usa no Eclipse
