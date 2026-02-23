import java.util.Scanner;

public class consumo {
  public static void main(String[] args) {
    // Criamos o objeto Scanner para ler o que o usuário digita.
    Scanner entrada = new Scanner(System.in);

    double mediaReferencia = 0;

    System.out.println("==== Calculadora de consumo de combustível ====");

    // Modelo do carro
    System.out.print("Digite o modelo do carro: ");
    String modelo = entrada.nextLine();

    // Entrada de dados
    System.out.print("Digite a distância percorrida (em km): ");
    double distancia = entrada.nextDouble();

    System.out.print("Digite a quantidade de combustível consumido (em litros): ");
    double litros = entrada.nextDouble();

   
    // Processamento(Cálculo)

    if (litros > 0) {
      double consumoMedio = distancia / litros;

          //Definição da média de referência por modelo
    if (modelo.equalsIgnoreCase("mobi")) {
      mediaReferencia= 12.0;

    } else if (modelo.equalsIgnoreCase("fiorino")){
      mediaReferencia = 9.0;

    } else if (modelo.equalsIgnoreCase("hb20")){
      mediaReferencia = 11.0;

    } else if (modelo.equalsIgnoreCase("polo")){
      mediaReferencia = 12.0;

    } else if (modelo.equalsIgnoreCase("argo")) {
      mediaReferencia = 12.0;

    } else if (modelo.equalsIgnoreCase("strada")) {
      mediaReferencia = 10.0;

    } else if (modelo.equalsIgnoreCase("kangoo")) {
      mediaReferencia = 9.0;

    } else {
      System.out.println("Modelo não cadastrado para operação.");

    }

    // Comparação  do consumo
    if (mediaReferencia > 0) {
      if (consumoMedio < mediaReferencia){
        System.out.println("Sua média precisa melhorar, por favor COLABORE!!!");

      } else {
        System.out.println("Parabéns! O seu consumo está dentro da média!!!");

      }

      // Saída de dados formatada
      System.out.printf(

          "\nO consumo médio do carro %s é de: %.2f km/l\n",
          modelo, consumoMedio);

    } else {
      System.out.println("\nErro: A quantidade de litros deve ser maior que zero.");

    }

    entrada.close();

  }
  }
} 